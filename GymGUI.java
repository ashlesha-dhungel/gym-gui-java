 

//IMPORTING ARRAYLIST PACKAGE
import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.awt.event.*;
import java.io.*;

public class GymGUI{
    //istance variables
    private ArrayList<GymMember> memberList=new ArrayList<GymMember>();
    
    private JLabel id, name, location, phone, email, gender, dob, membershipStartDate, referralSource, paidAmount, removalReason, trainerName;
    private JTextField idTxt, nameTxt, locationTxt, phoneTxt, emailTxt, referralSourceTxt, paidAmountTxt, removalReasonTxt, trainerNameTxt, priceTxt;
    private JComboBox dobYearCB, dobMonthCB, dobDayCB, membershipYearCB, membershipMonthCB, membershipDayCB;
    private JRadioButton maleRadioButton, femaleRadioButton;
    private JButton addRegularMember, toRegularPanel, toPremiumPanel, backToHomeFromRegular; 
    private JFrame frame;
    private JPanel homePanel, regularPanel, premiumPanel;
    
    // Instance variables for Premium Member
    private JLabel premiumName, premiumLocation, premiumPhone, premiumEmail, premiumGender, premiumDob, premiumMembershipStartDate, premiumReferralSource, premiumRemovalReason;
    private JTextField premiumIdTxt, premiumNameTxt, premiumLocationTxt, premiumPhoneTxt, premiumEmailTxt, premiumReferralSourceTxt, premiumRemovalReasonTxt;
    private JComboBox<String> premiumDobYearCB, premiumDobMonthCB, premiumDobDayCB, premiumMembershipYearCB, premiumMembershipMonthCB, premiumMembershipDayCB;
    private JRadioButton premiumMaleRadioButton, premiumFemaleRadioButton;
    private JButton addPremiumMember, backToHomeFromPremium;
    
    private JPanel displayPanel;
    private JTextArea displayTextArea;
    private JButton backToRegularPanel, backToPremiumPanel;
    private JLabel regularDisplayLabel, premiumDisplayLabel; // Added labels for display panel

    //constructor
    public GymGUI(){
        //implementatiom
        // Frame setup
        frame = new JFrame("24046361 Ashlesha Dhungel");
        frame.setSize(900, 600);
        frame.setLayout(null);
        frame.setResizable(false);
        
        // Home Panel
        homePanel = new JPanel(null);
        homePanel.setBounds(0, 0, 900, 600);
        homePanel.setBackground(new Color(245, 240, 255)); // Light gray background

        // Welcome label with styling
        JLabel homeLabel = new JLabel("Welcome to Ashlesha's Gym ");
        homeLabel.setBounds(250, 30, 900, 50); // Centered
        homeLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
        homeLabel.setForeground(new Color(0, 102, 204)); // Blue color
        homePanel.add(homeLabel);

        try {
            ImageIcon icon = new ImageIcon("gym.jpg");
            JLabel imageLabel = new JLabel(icon);
            imageLabel.setBounds(300, 100, 300, 200);
            homePanel.add(imageLabel);
        } catch (Exception e) {
            JLabel noImageLabel = new JLabel("No Image");
            noImageLabel.setBounds(300, 100, 300, 200);
            homePanel.add(noImageLabel);
        }

        // Description text area with adjusted position
        JTextArea descriptionArea = new JTextArea();
        descriptionArea.setText("Welcome to Ashlesha's Gym!\n" +
            "We offer state-of-the-art facilities with:\n" +
            "- Premium workout equipment\n" +
            "- Certified personal trainers\n" +
            "- Group fitness classes\n" +
            "- 24/7 access for premium members\n" +
            "Choose between our Regular or Premium membership options below.");
        descriptionArea.setBounds(150, 320, 600, 150);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionArea.setEditable(false);
        homePanel.add(descriptionArea);

        // Styled buttons (adjusted position)
        toRegularPanel = new JButton("Regular Member");
        toRegularPanel.setBounds(250, 490, 180, 40); 
        toRegularPanel.setFont(new Font("Arial", Font.BOLD, 14));
        toRegularPanel.setBackground(new Color(0, 153, 76)); // Green color
        toRegularPanel.setForeground(Color.WHITE);
        homePanel.add(toRegularPanel);

        toPremiumPanel = new JButton("Premium Member");
        toPremiumPanel.setBounds(470, 490, 180, 40);
        toPremiumPanel.setFont(new Font("Arial", Font.BOLD, 14));
        toPremiumPanel.setBackground(new Color(204, 0, 0)); // Red color
        toPremiumPanel.setForeground(Color.WHITE);
        homePanel.add(toPremiumPanel);      

        frame.add(homePanel);
        homePanel.setVisible(true);
        
        // Regular Panel
        regularPanel = new JPanel(null);
        regularPanel.setBounds(0, 0, 900, 600);

        // Add label at the top of regularPanel
        JLabel regularFormLabel = new JLabel("Regular Membership Form", SwingConstants.CENTER);
        regularFormLabel.setFont(new Font("Arial", Font.BOLD, 13));
        regularFormLabel.setBounds(0, 0, 900, 30);
        regularPanel.add(regularFormLabel);

        // Left Panel
        id = new JLabel("ID:");
        id.setBounds(50, 30, 100, 25);
        regularPanel.add(id);
        idTxt = new JTextField();
        idTxt.setBounds(150, 30, 150, 25);
        regularPanel.add(idTxt);

        name = new JLabel("Name:");
        name.setBounds(50, 70, 100, 25);
        regularPanel.add(name);
        nameTxt = new JTextField();
        nameTxt.setBounds(150, 70, 150, 25);
        regularPanel.add(nameTxt);

        location = new JLabel("Location:");
        location.setBounds(50, 110, 100, 25);
        regularPanel.add(location);
        locationTxt = new JTextField();
        locationTxt.setBounds(150, 110, 150, 25);
        regularPanel.add(locationTxt);

        phone = new JLabel("Phone:");
        phone.setBounds(50, 150, 100, 25);
        regularPanel.add(phone);
        phoneTxt = new JTextField();
        phoneTxt.setBounds(150, 150, 150, 25);
        regularPanel.add(phoneTxt);

        email = new JLabel("Email:");
        email.setBounds(50, 190, 100, 25);
        regularPanel.add(email);
        emailTxt = new JTextField();
        emailTxt.setBounds(150, 190, 150, 25);
        regularPanel.add(emailTxt);

        gender = new JLabel("Gender:");
        gender.setBounds(50, 230, 100, 25);
        regularPanel.add(gender);
        maleRadioButton = new JRadioButton("Male");
        femaleRadioButton = new JRadioButton("Female");
        maleRadioButton.setBounds(150, 230, 70, 25);
        femaleRadioButton.setBounds(230, 230, 80, 25);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadioButton);
        genderGroup.add(femaleRadioButton);
        regularPanel.add(maleRadioButton);
        regularPanel.add(femaleRadioButton);

        JLabel plan = new JLabel("Plan:");
        plan.setBounds(400, 230,  100, 25);
        regularPanel.add(plan);
        JComboBox<String> planCB = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});
        planCB.setBounds(550, 230, 150, 25);
        regularPanel.add(planCB);

        // Right Panel
        String[] years = new String[35];
        for (int i = 0; i <35; i++){
            years[i]= String.valueOf(1990 + i);
        }
        String[] months = {"Jan","Feb","Mar","Apr","May","June","July","Aug","Sep","Oct", "Nov", "Dec"};
        String[] day = new String[31];
        for(int i = 0; i < 31; i++){
            day[i]=String.valueOf(i+1);
        }
        dob = new JLabel("DOB:");
        dob.setBounds(400, 30, 100, 25);
        regularPanel.add(dob);
        dobYearCB = new JComboBox<>(years);
        dobMonthCB = new JComboBox<>(months);
        dobDayCB = new JComboBox<>(day);
        dobYearCB.setBounds(550, 30, 60, 25);
        dobMonthCB.setBounds(620, 30, 50, 25);
        dobDayCB.setBounds(680, 30, 50, 25);
        regularPanel.add(dobYearCB);
        regularPanel.add(dobMonthCB);
        regularPanel.add(dobDayCB);

        membershipStartDate = new JLabel("Membership Start:");
        membershipStartDate.setBounds(400, 70, 150, 25);
        regularPanel.add(membershipStartDate);
        membershipYearCB = new JComboBox<>(years);
        membershipMonthCB = new JComboBox<>(months);
        membershipDayCB = new JComboBox<>(day);
        membershipYearCB.setBounds(550, 70, 60, 25);
        membershipMonthCB.setBounds(620, 70, 50, 25);
        membershipDayCB.setBounds(680, 70, 50, 25);
        regularPanel.add(membershipYearCB);
        regularPanel.add(membershipMonthCB);
        regularPanel.add(membershipDayCB);

        referralSource = new JLabel("Referral:");
        referralSource.setBounds(400, 110, 100, 25);
        regularPanel.add(referralSource);
        referralSourceTxt = new JTextField();
        referralSourceTxt.setBounds(550, 110, 150, 25);
        regularPanel.add(referralSourceTxt);

        removalReason = new JLabel("Removal Reason:");
        removalReason.setBounds(400, 150, 150, 25);
        regularPanel.add(removalReason);
        removalReasonTxt = new JTextField();
        removalReasonTxt.setBounds(550, 150, 150, 25);
        regularPanel.add(removalReasonTxt);

        JLabel price = new JLabel("Price:");
        price.setBounds(400, 190,  100, 25);
        regularPanel.add(price);
        
        priceTxt = new JTextField();
        priceTxt.setBounds(550, 190, 150, 25);
        priceTxt.setText("6500"); // Default price for Basic plan
        priceTxt.setEditable(false);
        regularPanel.add(priceTxt);        
        
        // ActionListener for JComboBox
        planCB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedPlan = (String) planCB.getSelectedItem();
                int priceValue = 0;

                // Set price based on selected plan
                switch (selectedPlan) {
                    case "Basic":
                        priceValue = 6500;
                        break;
                    case "Standard":
                        priceValue = 12500;
                        break;
                    case "Deluxe":
                        priceValue = 18500;
                        break;
                }

                // Update the price text field
                priceTxt.setText(String.valueOf(priceValue));
            }
        });
        regularPanel.add(priceTxt);

        // Buttons
        addRegularMember = new JButton("Add Regular Member");
        addRegularMember.setBounds(350, 400, 200, 30);
        regularPanel.add(addRegularMember);

        JButton regularSaveToFile = new JButton("Save to file");
        regularSaveToFile.setBounds(100, 400, 200, 30);
        regularPanel.add(regularSaveToFile);
        
        JButton upgradePlan = new JButton("Upgrade Plan");
        upgradePlan.setBounds(600, 400, 200, 30);
        regularPanel.add(upgradePlan);
        
        JButton regularReadFile = new JButton("Read file");
        regularReadFile.setBounds(100, 440, 200, 30);
        regularPanel.add(regularReadFile);

        JButton markAttendance = new JButton("Mark Attendance");
        markAttendance.setBounds(350, 440, 200, 30);
        regularPanel.add(markAttendance);

        JButton activateMembership = new JButton("Activate Membership");
        activateMembership.setBounds(600, 440, 200, 30);
        regularPanel.add(activateMembership);

        JButton deactivateMembership = new JButton("Deactivate Membership");
        deactivateMembership.setBounds(100, 480, 200, 30);
        regularPanel.add(deactivateMembership);

        JButton display = new JButton("Display");
        display.setBounds(350, 480, 200, 30);
        regularPanel.add(display);

        JButton clear = new JButton("Clear");
        clear.setBounds(600, 480, 200, 30);
        regularPanel.add(clear);

        JButton backToHomeFromRegular = new JButton("Back to Home");
        backToHomeFromRegular.setBounds(600, 520, 200, 30);
        regularPanel.add(backToHomeFromRegular);
        
        // Premium Panel
        premiumPanel = new JPanel(null);
        premiumPanel.setBounds(0, 0, 900, 600);

        // Add label at the top of premiumPanel
        JLabel premiumFormLabel = new JLabel("Premium Membership Form", SwingConstants.CENTER);
        premiumFormLabel.setFont(new Font("Arial", Font.BOLD,13));
        premiumFormLabel.setBounds(0, 0, 900, 30);
        premiumPanel.add(premiumFormLabel);

        // Left Panel
        id = new JLabel("ID:");
        id.setBounds(50, 30, 100, 25);
        premiumPanel.add(id);
        premiumIdTxt = new JTextField();
        premiumIdTxt.setBounds(150, 30, 150, 25);
        premiumPanel.add(premiumIdTxt);

        premiumName = new JLabel("Name:");
        premiumName.setBounds(50, 70, 100, 25);
        premiumPanel.add(premiumName);
        premiumNameTxt = new JTextField();
        premiumNameTxt.setBounds(150, 70, 150, 25);
        premiumPanel.add(premiumNameTxt);

        premiumLocation = new JLabel("Location:");
        premiumLocation.setBounds(50, 110, 100, 25);
        premiumPanel.add(premiumLocation);
        premiumLocationTxt = new JTextField();
        premiumLocationTxt.setBounds(150, 110, 150, 25);
        premiumPanel.add(premiumLocationTxt);

        premiumPhone = new JLabel("Phone:");
        premiumPhone.setBounds(50, 150, 100, 25);
        premiumPanel.add(premiumPhone);
        premiumPhoneTxt = new JTextField();
        premiumPhoneTxt.setBounds(150, 150, 150, 25);
        premiumPanel.add(premiumPhoneTxt);

        premiumEmail = new JLabel("Email:");
        premiumEmail.setBounds(50, 190, 100, 25);
        premiumPanel.add(premiumEmail);
        premiumEmailTxt = new JTextField();
        premiumEmailTxt.setBounds(150, 190, 150, 25);
        premiumPanel.add(premiumEmailTxt);

        premiumGender = new JLabel("Gender:");
        premiumGender.setBounds(50, 230, 100, 25);
        premiumPanel.add(premiumGender);
        premiumMaleRadioButton = new JRadioButton("Male");
        premiumFemaleRadioButton = new JRadioButton("Female");
        premiumMaleRadioButton.setBounds(150, 230, 70, 25);
        premiumFemaleRadioButton.setBounds(230, 230, 80, 25);
        ButtonGroup premiumGenderGroup = new ButtonGroup();
        premiumGenderGroup.add(premiumMaleRadioButton);
        premiumGenderGroup.add(premiumFemaleRadioButton);
        premiumPanel.add(premiumMaleRadioButton);
        premiumPanel.add(premiumFemaleRadioButton);

        trainerName = new JLabel("Trainer Name:");
        trainerName.setBounds(50, 270, 100, 25);
        premiumPanel.add(trainerName);
        trainerNameTxt = new JTextField();
        trainerNameTxt.setBounds(150, 270, 150, 25);
        premiumPanel.add(trainerNameTxt);

        // Right Panel
        premiumDob = new JLabel("DOB:");
        premiumDob.setBounds(400, 30, 100, 25);
        premiumPanel.add(premiumDob);
        premiumDobYearCB = new JComboBox<>(years);
        premiumDobMonthCB = new JComboBox<>(months);
        premiumDobDayCB = new JComboBox<>(day);
        premiumDobYearCB.setBounds(550, 30, 60, 25);
        premiumDobMonthCB.setBounds(620, 30, 50, 25);
        premiumDobDayCB.setBounds(680, 30, 50, 25);
        premiumPanel.add(premiumDobYearCB);
        premiumPanel.add(premiumDobMonthCB);
        premiumPanel.add(premiumDobDayCB);

        premiumMembershipStartDate = new JLabel("Membership Start:");
        premiumMembershipStartDate.setBounds(400, 70, 150, 25);
        premiumPanel.add(premiumMembershipStartDate);
        premiumMembershipYearCB = new JComboBox<>(years);
        premiumMembershipMonthCB = new JComboBox<>(months);
        premiumMembershipDayCB = new JComboBox<>(day);
        premiumMembershipYearCB.setBounds(550, 70, 60, 25);
        premiumMembershipMonthCB.setBounds(620, 70, 50, 25);
        premiumMembershipDayCB.setBounds(680, 70, 50, 25);
        premiumPanel.add(premiumMembershipYearCB);
        premiumPanel.add(premiumMembershipMonthCB);
        premiumPanel.add(premiumMembershipDayCB);

        paidAmount = new JLabel("Paid Amount:");
        paidAmount.setBounds(400, 110, 100, 25);
        premiumPanel.add(paidAmount);
        paidAmountTxt = new JTextField();
        paidAmountTxt.setBounds(550, 110, 150, 25);
        premiumPanel.add(paidAmountTxt);

        premiumReferralSource = new JLabel("Referral:");
        premiumReferralSource.setBounds(400, 150, 100, 25);
        premiumPanel.add(premiumReferralSource);
        premiumReferralSourceTxt = new JTextField();
        premiumReferralSourceTxt.setBounds(550, 150, 150, 25);
        premiumPanel.add(premiumReferralSourceTxt);

        premiumRemovalReason = new JLabel("Removal Reason:");
        premiumRemovalReason.setBounds(400, 190, 150, 25);
        premiumPanel.add(premiumRemovalReason);
        premiumRemovalReasonTxt = new JTextField();
        premiumRemovalReasonTxt.setBounds(550, 190, 150, 25);
        premiumPanel.add(premiumRemovalReasonTxt);

        JLabel premiumPrice = new JLabel("Premium charge:");
        premiumPrice.setBounds(400, 230, 100, 25);
        premiumPanel.add(premiumPrice);
        JTextField premiumPriceTxt = new JTextField();
        premiumPriceTxt.setBounds(550, 230, 150, 25);
        premiumPriceTxt.setText("50000");
        premiumPriceTxt.setEditable(false);
        premiumPanel.add(premiumPriceTxt);

        JLabel discountAmount = new JLabel("discount amount:");
        discountAmount.setBounds(400, 270, 150, 25);
        premiumPanel.add(discountAmount);
        JTextField discountAmountTxt = new JTextField();
        discountAmountTxt.setBounds(550, 270, 150, 25);
        discountAmountTxt.setEditable(false);// add button for calculate disc
        premiumPanel.add(discountAmountTxt);
        
        //Buttons
        JButton addPremiumMember = new JButton("Add Premium Member");
        addPremiumMember.setBounds(350, 400, 200, 30);
        premiumPanel.add(addPremiumMember);
        
        JButton premiumSaveToFile = new JButton("Save to file");
        premiumSaveToFile.setBounds(100, 400, 200, 30);
        premiumPanel.add(premiumSaveToFile);
        
        JButton calculateDiscount = new JButton("Calculate discount");
        calculateDiscount.setBounds(600, 400, 200, 30);
        premiumPanel.add(calculateDiscount);
        
        JButton premiumReadFile = new JButton("Read file");
        premiumReadFile.setBounds(100, 440, 200, 30);
        premiumPanel.add(premiumReadFile);      

        JButton premiumMarkAttendance = new JButton("Mark Attendance");
        premiumMarkAttendance.setBounds(350, 440, 200, 30);
        premiumPanel.add(premiumMarkAttendance);

        JButton premiumActivateMembership = new JButton("Activate Membership");
        premiumActivateMembership.setBounds(600, 440, 200, 30);
        premiumPanel.add(premiumActivateMembership);

        JButton premiumDeactivateMembership = new JButton("Deactivate Membership");
        premiumDeactivateMembership.setBounds(100, 480, 200, 30);
        premiumPanel.add(premiumDeactivateMembership);

        JButton premiumDisplay = new JButton("Display");
        premiumDisplay.setBounds(350, 480, 200, 30);
        premiumPanel.add(premiumDisplay);
        
        // Add Revert Member button to regularPanel
        JButton revertRegularMember = new JButton("Revert Member");
        revertRegularMember.setBounds(100, 520 , 200, 30);
        regularPanel.add(revertRegularMember);

        // Add Revert Member button to premiumPanel
        JButton revertPremiumMember = new JButton("Revert Member");
        revertPremiumMember.setBounds(100, 520, 200, 30);
        premiumPanel.add(revertPremiumMember);

        JButton premiumClear = new JButton("Clear");
        premiumClear.setBounds(600, 480, 200, 30);
        premiumPanel.add(premiumClear);
        
        JButton payDueAmt = new JButton("Pay due amount");
        payDueAmt.setBounds(350, 520, 200, 30);
        premiumPanel.add(payDueAmt);
       
        backToHomeFromPremium = new JButton("Back to Home");
        backToHomeFromPremium.setBounds( 600, 520, 200, 30);
        premiumPanel.add(backToHomeFromPremium);

        frame.add(premiumPanel);
        frame.add(regularPanel);
        regularPanel.setVisible(false);
        premiumPanel.setVisible(false);
        
        // Display Panel
        displayPanel = new JPanel();
        displayPanel.setLayout(null);
        displayPanel.setBounds(0, 0, 900, 600); // Adjusted to match the frame size

        // Add labels for display panel (they'll be made visible based on context)
        regularDisplayLabel = new JLabel("Regular Member Details", SwingConstants.CENTER);
        regularDisplayLabel.setFont(new Font("Arial", Font.BOLD, 20));
        regularDisplayLabel.setBounds(0, 0, 900, 30);
        regularDisplayLabel.setVisible(false); // Initially hidden
        displayPanel.add(regularDisplayLabel);

        premiumDisplayLabel = new JLabel("Premium Member Details", SwingConstants.CENTER);
        premiumDisplayLabel.setFont(new Font("Arial", Font.BOLD, 20));
        premiumDisplayLabel.setBounds(0, 0, 900, 30);
        premiumDisplayLabel.setVisible(false); // Initially hidden
        displayPanel.add(premiumDisplayLabel);

        // Create a JTextArea for displaying member information
        displayTextArea = new JTextArea();
        displayTextArea.setEditable(false);
        displayTextArea.setBounds(50, 50, 800, 400); // Set bounds for JTextArea
        displayPanel.add(displayTextArea); // Add JTextArea to the displayPanel
        // Wrap the JTextArea in a JScrollPane
        JScrollPane scrollPane = new JScrollPane(displayTextArea);
        scrollPane.setBounds(50, 50, 800, 400); // Set bounds for JScrollPane

        // Add the JScrollPane to the displayPanel
        displayPanel.add(scrollPane);
        // Back button to return to the previous panel
        backToRegularPanel = new JButton("Back to Regular Panel");
        backToRegularPanel.setBounds(250, 520, 200, 30); // Set bounds for the button
        displayPanel.add(backToRegularPanel); // Add button to the displayPanel

        backToPremiumPanel = new JButton("Back to Premium Panel");
        backToPremiumPanel.setBounds(250, 520, 200, 30); // Set bounds for the button
        displayPanel.add(backToPremiumPanel); // Add button to the displayPanel
    
        // Add labels for display panel (they'll be made visible based on context)
        JLabel regularDisplayLabel = new JLabel("Regular Member Details", SwingConstants.CENTER);
        regularDisplayLabel.setFont(new Font("Arial", Font.BOLD, 20));
        regularDisplayLabel.setBounds(0, 0, 900, 30);
        regularDisplayLabel.setVisible(false); // Initially hidden
        displayPanel.add(regularDisplayLabel);

        JLabel premiumDisplayLabel = new JLabel("Premium Member Details", SwingConstants.CENTER);
        premiumDisplayLabel.setFont(new Font("Arial", Font.BOLD, 20));
        premiumDisplayLabel.setBounds(0, 0, 900, 30);
        premiumDisplayLabel.setVisible(false); // Initially hidden
        displayPanel.add(premiumDisplayLabel);
        
        
        // Add the displayPanel to the frame
        frame.add(displayPanel);
        displayPanel.setVisible(false); // Initially hide the display panel
        
        frame.setVisible(true);

        
        //buttons functionality
        
        //back to home button
        toRegularPanel.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homePanel.setVisible(false);
                regularPanel.setVisible(true);
            }
        });
        
        toPremiumPanel.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homePanel.setVisible(false);
                premiumPanel.setVisible(true);
            }
        });
        
        backToHomeFromRegular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                regularPanel.setVisible(false);
                homePanel.setVisible(true);
            }
        });
        
        backToHomeFromPremium.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                premiumPanel.setVisible(false);
                homePanel.setVisible(true);
            }
        });
            
        //clear buton
        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Clear text fields for Regular Member
                idTxt.setText("");
                nameTxt.setText("");
                locationTxt.setText("");
                phoneTxt.setText("");
                emailTxt.setText("");
                referralSourceTxt.setText("");
                dobDayCB.setSelectedIndex(0); // Reset to the first item
                dobMonthCB.setSelectedIndex(0); // Reset to the first item
                dobYearCB.setSelectedIndex(0); // Reset to the first item
                membershipDayCB.setSelectedIndex(0); // Reset to the first item
                membershipMonthCB.setSelectedIndex(0); // Reset to the first item
                membershipYearCB.setSelectedIndex(0); // Reset to the first item
                maleRadioButton.setSelected(false); // Uncheck male radio button
                femaleRadioButton.setSelected(false); // Uncheck female radio button
                removalReasonTxt.setText("");
                paidAmountTxt.setText("");
            }
        });

        premiumClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Clear text fields for Premium Member
                premiumIdTxt.setText("");
                premiumNameTxt.setText("");
                premiumLocationTxt.setText("");
                premiumPhoneTxt.setText("");
                premiumEmailTxt.setText("");
                trainerNameTxt.setText("");
                premiumDobDayCB.setSelectedIndex(0); // Reset to the first item
                premiumDobMonthCB.setSelectedIndex(0); // Reset to the first item
                premiumDobYearCB.setSelectedIndex(0); // Reset to the first item
                premiumMembershipDayCB.setSelectedIndex(0); // Reset to the first item
                premiumMembershipMonthCB.setSelectedIndex(0); // Reset to the first item
                premiumMembershipYearCB.setSelectedIndex(0); // Reset to the first item
                premiumMaleRadioButton.setSelected(false); // Uncheck male radio button
                premiumFemaleRadioButton.setSelected(false); // Uncheck female radio button
                paidAmountTxt.setText("");
                premiumReferralSourceTxt.setText("");
                premiumRemovalReasonTxt.setText("");
            }
        });      
    
        //for adding regular member button:
        addRegularMember.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Step 1: Retrieve the value required for adding regular member
                    int memberID = Integer.parseInt(idTxt.getText().trim());

                    // Step 2: Check for empty fields
                    String name = nameTxt.getText().trim();
                    String location = locationTxt.getText().trim();
                    String phone = phoneTxt.getText().trim();
                    // Phone number length validation
                    if (phone.length() != 10) {
                        JOptionPane.showMessageDialog(frame, "Phone number must be exactly 10 digits.", "Invalid Phone Number", JOptionPane.WARNING_MESSAGE);
                        return; // Stop further processing
                    }
                    // Phone number numeric validation (loop-based)
                    boolean isNumeric = true;
                    for (char c : phone.toCharArray()) {
                        if (!Character.isDigit(c)) {
                            isNumeric = false;
                            break; // No need to check further if a non-digit is found
                        }
                    }
                    if (!isNumeric) {
                        JOptionPane.showMessageDialog(frame, "Phone number must contain only numeric digits.", "Invalid Phone Number", JOptionPane.WARNING_MESSAGE);
                        return; // Stop further processing
                    }
                    // END OF NEW NUMERIC CHECK
                    String email = emailTxt.getText().trim();
                    //email validation
                     if (!email.contains("@")) {
                        JOptionPane.showMessageDialog(frame, "Invalid email format. Email must contain '@'.", "Invalid Email", JOptionPane.WARNING_MESSAGE);
                        return; // Stop further processing
                        }
                    String gender = maleRadioButton.isSelected() ? "Male" : "Female";
                    String dobDay = (String) dobDayCB.getSelectedItem();
                    String dobMonth = (String) dobMonthCB.getSelectedItem();
                    String dobYear = (String) dobYearCB.getSelectedItem();
                    String membershipStartDay = (String) membershipDayCB.getSelectedItem();
                    String membershipStartMonth = (String) membershipMonthCB.getSelectedItem();
                    String membershipStartYear = (String) membershipYearCB.getSelectedItem();
                    String referralSource = referralSourceTxt.getText().trim();

                    if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || gender.isEmpty() ||
                        dobDay.isEmpty() || dobMonth.isEmpty() || dobYear.isEmpty() || 
                        membershipStartDay.isEmpty() || membershipStartMonth.isEmpty() || membershipStartYear.isEmpty() || 
                        referralSource.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "All fields must be filled out for regular members.", "Input Error", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    // Step 3: Check for duplicate memberId
                    for (GymMember member : memberList) {
                        if (member.getId() == memberID) {
                            JOptionPane.showMessageDialog(frame, "Member ID already exists. Please use a unique ID.", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                    }

                    // Step 4: Create object of RegularMember passing all required parameters
                    String dob = dobDay + "-" + dobMonth + "-" + dobYear;
                    String membershipStartDate = membershipStartDay + "-" + membershipStartMonth + "-" + membershipStartYear;

                    RegularMember newMember = new RegularMember(memberID, name, location, phone, email, gender, dob, membershipStartDate, referralSource);

                    // Step 5: Add created object to array list
                    memberList.add(newMember);
                    JOptionPane.showMessageDialog(frame, "Regular member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid integer value for Member ID.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        //for adding premium member button
        addPremiumMember.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Step 1: Retrieve the value required for adding premium member
                    int memberID = Integer.parseInt(premiumIdTxt.getText().trim());

                    // Step 2: Check for empty fields
                    String name = premiumNameTxt.getText().trim();
                    String location = premiumLocationTxt.getText().trim();
                    String phone = premiumPhoneTxt.getText().trim();
                    // Phone number length validation
                    if (phone.length() != 10) {
                        JOptionPane.showMessageDialog(frame, "Phone number must be exactly 10 digits.", "Invalid Phone Number", JOptionPane.WARNING_MESSAGE);
                        return; // Stop further processing
                    }

                    // Phone number numeric validation (loop-based)
                    boolean isNumeric = true;
                    for (char c : phone.toCharArray()) {
                        if (!Character.isDigit(c)) {
                            isNumeric = false;
                            break; // No need to check further if a non-digit is found
                        }
                    }
                    if (!isNumeric) {
                        JOptionPane.showMessageDialog(frame, "Phone number must contain only numeric digits.", "Invalid Phone Number", JOptionPane.WARNING_MESSAGE);
                        return; // Stop further processing
                    }
                    // END OF NEW NUMERIC CHECK
                    
                    String email = premiumEmailTxt.getText().trim();
                    
                    // Email validation
                    if (!email.contains("@")) {
                        JOptionPane.showMessageDialog(frame, "Invalid email format. Email must contain '@'.", "Invalid Email", JOptionPane.WARNING_MESSAGE);
                        return; // Stop further processing
                    }
                    
                    String gender = premiumMaleRadioButton.isSelected() ? "Male" : "Female";
                    String dobDay = (String) premiumDobDayCB.getSelectedItem();
                    String dobMonth = (String) premiumDobMonthCB.getSelectedItem();
                    String dobYear = (String) premiumDobYearCB.getSelectedItem();
                    String membershipStartDay = (String) premiumMembershipDayCB.getSelectedItem();
                    String membershipStartMonth = (String) premiumMembershipMonthCB.getSelectedItem();
                    String membershipStartYear = (String) premiumMembershipYearCB.getSelectedItem();
                    String trainerName = trainerNameTxt.getText().trim();
                    String paidAmountStr = paidAmountTxt.getText().trim();

                    // Validate paid amount (default to 0 if empty)
                    double initialPaidAmount = paidAmountStr.isEmpty() ? 0.0 : Double.parseDouble(paidAmountStr);

                    if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || 
                        dobDay.isEmpty() || dobMonth.isEmpty() || dobYear.isEmpty() || 
                        membershipStartDay.isEmpty() || membershipStartMonth.isEmpty() || membershipStartYear.isEmpty() || 
                        trainerName.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "All fields must be filled out for premium members.", "Input Error", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    // Step 3: Check for duplicate memberId
                    for (GymMember member : memberList) {
                        if (member.getId() == memberID) {
                            JOptionPane.showMessageDialog(frame, "Member ID already exists. Please use a unique ID.", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                    }

                    // Step 4: Create object of PremiumMember
                    String dob = dobDay + "-" + dobMonth + "-" + dobYear;
                    String membershipStartDate = membershipStartDay + "-" + membershipStartMonth + "-" + membershipStartYear;

                    PremiumMember newPremiumMember = new PremiumMember(memberID, name, location, phone, email, gender, dob, membershipStartDate, trainerName);
                    
                    // Set initial paid amount if provided
                    if (initialPaidAmount > 0) {
                        newPremiumMember.payDueAmount(initialPaidAmount);
                    }

                    // Step 5: Add to array list
                    memberList.add(newPremiumMember);
                    JOptionPane.showMessageDialog(frame, "Premium member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers for Member ID and Payment Amount.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    
        //to activate membership(regular)
        activateMembership.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idTxt.getText().trim();
                // Validate input
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Member ID.","Missing ID",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check if the member ID exists
                int intId = Integer.parseInt(id);
                boolean memberFound = false;
                for (GymMember member : memberList) {
                    if (member.getId() == intId) {
                        member.activateMembership(); // Call the method to activate membership
                        memberFound = true;
                        JOptionPane.showMessageDialog(frame,"Membership activated for Member ID: " + intId,"Activation Confirmation",JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                if (!memberFound) {
                JOptionPane.showMessageDialog(frame, "Member ID not found. Please check and try again.","Error!!",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    
        //activate premium membership
        premiumActivateMembership.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = premiumIdTxt.getText().trim();
                // Validate input
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Member ID.","Missing ID",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check if the member ID exists
                int intId = Integer.parseInt(id);
                boolean memberFound = false;
                for (GymMember member : memberList) {
                    if (member.getId() == intId) {
                        member.activateMembership(); // Call the method to activate membership
                        memberFound = true;
                        JOptionPane.showMessageDialog(frame,"Membership activated for Member ID: " + intId,"Activation Confirmation",JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "Member ID not found. Please check and try again.","Error!!",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
         
        //to deactivate
        deactivateMembership.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = idTxt.getText().trim();
                String removalReason = removalReasonTxt.getText().trim();

                // Validate input
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Member ID.", "Missing ID", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (removalReason.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a reason for removal.", "Missing Removal Reason", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Validate that ID is numeric
                int intId;
                try {
                    intId = Integer.parseInt(id);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Member ID must be a number.", "Invalid ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if the member ID exists
                boolean memberFound = false;
                for (GymMember member : memberList) {
                    if (member.getId() == intId) {
                        member.deactivateMembership(); // Call the method to deactivate membership
                        memberFound = true;
                        JOptionPane.showMessageDialog(frame, "Membership deactivated for Member ID: " + intId, "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "Member ID not found. Please check and try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //deactivate premium member
        premiumDeactivateMembership.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = premiumIdTxt.getText().trim();
                String removalReason = premiumRemovalReasonTxt.getText().trim();

                // Validate inputs
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Member ID.", "Missing ID", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (removalReason.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a reason for removal.", "Missing Removal Reason", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Validate that ID is numeric
                int intId;
                try {
                    intId = Integer.parseInt(id);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Member ID must be a number.", "Invalid ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if the member ID exists
                boolean memberFound = false;
                for (GymMember member : memberList) {
                    if (member.getId() == intId) {
                        member.deactivateMembership(); // Call the method to deactivate membership
                        memberFound = true;
                        JOptionPane.showMessageDialog(frame, "Premium membership deactivated for Member ID: " + intId, "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "Member ID not found. Please check and try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //to mark attendance
        markAttendance.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = idTxt.getText().trim();
                
                // Validate input
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Member ID.", "Missing ID", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                try {
                    int intId = Integer.parseInt(id);
                    boolean memberFound = false;
                    
                    // Check all members
                    for (GymMember member : memberList) {
                        if (member.getId() == intId) {
                            memberFound = true;
                            if (member.getIsActiveStatus()) {
                                member.markAttendance();
                                JOptionPane.showMessageDialog(frame, 
                                    "Attendance marked for Regular Member ID: " + intId + 
                                    "\nTotal attendances: " + member.getAttendance(), 
                                    "Success!", 
                                    JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(frame, 
                                    "Membership is not active. Cannot mark attendance.", 
                                    "Activate first!", 
                                    JOptionPane.WARNING_MESSAGE);
                            }
                            break; // Exit loop once found
                        }
                    }
                    
                    // Only show "not found" after checking ALL members
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(frame, 
                            "Member ID not found. Please check and try again.", 
                            "Error!", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, 
                        "Invalid Member ID format. Please enter a number.", 
                        "Input Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });
            
        //mark attendance premium
        premiumMarkAttendance.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = premiumIdTxt.getText().trim();
                
                // Validate input
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, 
                        "Please enter a Member ID.", 
                        "Missing ID", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                try {
                    int intId = Integer.parseInt(id);
                    boolean memberFound = false;
                    
                    // Check all members
                    for (GymMember member : memberList) {
                        if (member.getId() == intId) {
                            memberFound = true;
                            if (member.getIsActiveStatus()) {
                                member.markAttendance();
                                JOptionPane.showMessageDialog(frame, 
                                    "Attendance marked for Premium Member ID: " + intId + 
                                    "\nTotal attendances: " + member.getAttendance(), 
                                    "Success!", 
                                    JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(frame, 
                                    "Membership is not active. Cannot mark attendance.", 
                                    "Activate first!", 
                                    JOptionPane.WARNING_MESSAGE);
                            }
                            break; // Exit loop once found
                        }
                    }
                    
                    // Only show "not found" after checking ALL members
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(frame, 
                            "Premium Member ID not found. Please check and try again.", 
                            "Error!", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, 
                        "Invalid Member ID format. Please enter a number.", 
                        "Input Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });
            
        // revert premium member:
        revertPremiumMember.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = premiumIdTxt.getText().trim();
                // Validate input
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Member ID.","Missing ID",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check if the member ID exists
                int intId;
                 try {
                    intId = Integer.parseInt(id);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Member ID must be a number.", "Invalid ID Format", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                boolean memberFound = false;
                for (GymMember member : memberList) {
                    if (member.getId() == intId) {
                            if (member instanceof PremiumMember) {
                            ((PremiumMember) member).revertPremiumMember(); // Call the revert method
                            memberFound = true;
                            JOptionPane.showMessageDialog(frame, "Premium Member ID: " + intId + " has been reverted.", "Success!", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                            // Member found, but it's not a PremiumMember
                            memberFound = true; // Technically found, but wrong type for this operation
                            JOptionPane.showMessageDialog(frame,
                                "Member ID " + intId + " is not a Premium Member. Cannot revert from this panel.",
                                "Incorrect Member Type",
                                JOptionPane.WARNING_MESSAGE);
                            }
                        break; // Exit loop once member is processed or identified
                    }
                    }
                    if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "Member ID not found. Please check and try again.","Error!!",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    
        //revert for regular
        revertRegularMember.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = idTxt.getText().trim();
                // Validate input
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Member ID.","Missing ID",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check if the member ID exists
                int intId;
                try {
                    intId = Integer.parseInt(id);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Member ID must be a number.", "Invalid ID Format", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                boolean memberFound = false;
                for (GymMember member : memberList) {
                    if (member.getId() == intId) {
                        if (member instanceof RegularMember) {
                            ((RegularMember) member).revertRegularMember(); // Call the revert method
                            memberFound = true;
                            JOptionPane.showMessageDialog(frame, "Regular Member ID: " + intId + " has been reverted.", "Success!", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            // Member found, but it's not a RegularMember
                            memberFound = true; // Technically found, but wrong type
                            JOptionPane.showMessageDialog(frame,
                                "Member ID " + intId + " is not a Regular Member. Cannot revert from this panel.",
                                "Incorrect Member Type",
                                JOptionPane.WARNING_MESSAGE);
                        }
                     break;
                    }
                }   
                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "Member ID not found. Please check and try again.","Error!!",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        // upgrade plan for regular member
        upgradePlan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Step 1: Ask for Member ID via JOptionPane
                String memberIdStr = JOptionPane.showInputDialog(
                    frame,
                    "Enter Member ID to Upgrade:",
                    "Upgrade Plan",
                    JOptionPane.QUESTION_MESSAGE
                );

                if (memberIdStr == null || memberIdStr.trim().isEmpty()) {
                    return; // User cancelled or left it empty
                }

                try {
                    int memberId = Integer.parseInt(memberIdStr.trim());

                    // Step 2: Find the member
                    RegularMember regularMember = null;
                    for (GymMember member : memberList) {
                        if (member.getId() == memberId && member instanceof RegularMember) {
                            regularMember = (RegularMember) member;
                            break;
                        }
                    }

                    if (regularMember == null) {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Member ID not found or not a Regular Member.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }

                    // Step 3: Check eligibility (active + attendance ≥ 30)
                    if (!regularMember.getIsActiveStatus()) {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Cannot upgrade: Membership is inactive.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }

                    if (regularMember.getAttendance() < regularMember.getAttendanceLimit()) {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Cannot upgrade: Attendance must be ≥ 30.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }

                    // Step 4: Determine allowed plans for the second popup
                    String currentPlan = regularMember.getPlan();
                    String[] allowedPlans;

                    if (currentPlan.equalsIgnoreCase("Basic")) {
                        allowedPlans = new String[]{"Standard", "Deluxe"}; // Can upgrade to Standard or Deluxe
                    } else if (currentPlan.equalsIgnoreCase("Standard")) {
                        allowedPlans = new String[]{"Deluxe"}; // Can only upgrade to Deluxe
                    } else {
                        JOptionPane.showMessageDialog(
                            frame,
                            "You are already on the highest plan (Deluxe).",
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        return;
                    }

                    // Step 5: Second popup (JComboBox with allowed plans)
                    JComboBox<String> planComboBox = new JComboBox<>(allowedPlans);
                    JOptionPane.showMessageDialog(
                        frame,
                        planComboBox,
                        "Select Plan to Upgrade To",
                        JOptionPane.QUESTION_MESSAGE
                    );

                    String selectedPlan = (String) planComboBox.getSelectedItem();

                    // Step 6: Process upgrade
                    String result = regularMember.upgradePlan(selectedPlan);
                    JOptionPane.showMessageDialog(
                        frame,
                        result,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    
                    // Update the price display
                    priceTxt.setText(String.valueOf(regularMember.getPrice())); // Refresh price

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Invalid Member ID. Please enter a number.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    
        //frame for displaying:
        // Display Button Functionality (regular)
        display.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String display = ""; // Full display string
                String display_member; // Individual member detail string

                // Check if the member list is empty
                if (memberList.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No records found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Exit the method if no members are found
                }

                // Loop through the list of members
                for (GymMember member : memberList) {
                    if (member instanceof RegularMember) { // Only display regular members
                        RegularMember regularMember = (RegularMember) member; // Cast to RegularMember

                        // Construct the member detail string
                        display_member = "Member ID: " + regularMember.getId() + "\n" +
                                        "Name: " + regularMember.getName() + "\n" +
                                        "Location: " + regularMember.getLocation() + "\n" +
                                        "Phone: " + regularMember.getPhone() + "\n" +
                                        "Email: " + regularMember.getEmail() + "\n" +
                                        "Gender: " + regularMember.getGender() + "\n" +
                                        "Date of Birth: " + regularMember.getDob() + "\n" +
                                        "Membership Start Date: " + regularMember.getMembershipStartDate() + "\n" +
                                        "Attendance: " + regularMember.getAttendance() + "\n" +
                                        "Loyalty Points: " + regularMember.getLoyaltyPoints() + "\n" +
                                        "Active Status: " + regularMember.getIsActiveStatus() + "\n" +
                                        "Plan: " + regularMember.getPlan() + "\n" +
                                        "Price: " + regularMember.getPrice() + "\n" +
                                        "Referral Source: " + regularMember.getReferralSource() + "\n" +
                                        "Membership Type: " + member.getClass().getSimpleName() + "\n\n";

                        // Append to the full display string
                        display += display_member;
                    }
                }

                // Check if any regular members were found
                if (display.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No regular members found.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Display the member details in a panel
                    displayTextArea.setText(display);
                    displayPanel.setVisible(true);
                    regularPanel.setVisible(false);
                    
                    // Set the correct back button visibility
                    backToRegularPanel.setVisible(true);
                    backToPremiumPanel.setVisible(false);
                    //labels
                    regularDisplayLabel.setVisible(true);
                    premiumDisplayLabel.setVisible(false);
                }  
            }
        });
    
        // Display Button Functionality (premium)
        premiumDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String Pdisplay = ""; // Full display string
                String Pdisplay_member; // Individual member detail string

                // Check if the member list is empty
                if (memberList.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No records found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Exit the method if no members are found
                }

                // Loop through the list of members
                for (GymMember member : memberList) {
                    if (member instanceof PremiumMember) { // Only display premium members
                        PremiumMember premiumMember = (PremiumMember) member; // Cast to PremiumMember

                        // Construct the member detail string
                        Pdisplay_member = "Member ID: " + premiumMember.getId() + "\n" +
                                        "Name: " + premiumMember.getName() + "\n" +
                                        "Location: " + premiumMember.getLocation() + "\n" +
                                        "Phone: " + premiumMember.getPhone() + "\n" +
                                        "Email: " + premiumMember.getEmail() + "\n" +
                                        "Gender: " + premiumMember.getGender() + "\n" +
                                        "Date of Birth: " + premiumMember.getDob() + "\n" +
                                        "Membership Start Date: " + premiumMember.getMembershipStartDate() + "\n" +
                                        "Paid Amount: " + premiumMember.getPaidAmount() + "\n" +
                                        "Trainer Name: " + premiumMember.getPersonalTrainer() + "\n" +
                                        "Attendance: " + member.getAttendance() + "\n" +
                                        "Loyalty Points: " + member.getLoyaltyPoints() + "\n" +
                                        "Active Status: " + member.getIsActiveStatus() + "\n" +
                                        "Full Payment Status: " + premiumMember.getIsFullPayment() + "\n" +
                                        "Remaining Amount: " + (premiumMember.getPremiumCharge() - premiumMember.getPaidAmount()) + "\n\n";

                        // Append to the full display string
                        Pdisplay += Pdisplay_member;
                    }
                }

                // Check if any premium members were found
                if (Pdisplay.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No premium members found.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Display the member details in a panel
                    // Set the text of the JTextArea and show the display panel
                    displayTextArea.setText(Pdisplay.toString());
                    displayPanel.setVisible(true);
                    premiumPanel.setVisible(false);
                    
                    backToRegularPanel.setVisible(false);
                    backToPremiumPanel.setVisible(true);
                    
                    premiumDisplayLabel.setVisible(true);
                    regularDisplayLabel.setVisible(false);
                }
            }
        });
    
        // Pay due amount button functionality for premium members (with dialogs)
        payDueAmt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // First popup for Member ID
                String memberIdStr = JOptionPane.showInputDialog(
                    frame,
                    "Enter Premium Member ID:",
                    "Pay Due Amount",
                    JOptionPane.QUESTION_MESSAGE
                );

                if (memberIdStr == null || memberIdStr.trim().isEmpty()) {
                    return; // User cancelled
                }

                try {
                    int memberId = Integer.parseInt(memberIdStr.trim());
                    PremiumMember premiumMember = null;

                    // Find member
                    for (GymMember member : memberList) {
                        if (member.getId() == memberId && member instanceof PremiumMember) {
                            premiumMember = (PremiumMember) member;
                            break;
                        }
                    }

                    if (premiumMember == null) {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Invalid Member ID or not a Premium Member",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }

                    // Show current payment status
                    double remainingAmount = premiumMember.getPremiumCharge() - premiumMember.getPaidAmount();
                    String statusMessage = "Current Payment Status:\n" +
                                        "Total Premium: " + premiumMember.getPremiumCharge() + "\n" +
                                        "Amount Paid: " + premiumMember.getPaidAmount() + "\n" +
                                        "Remaining Amount: " + remainingAmount;

                    JOptionPane.showMessageDialog(
                        frame,
                        statusMessage,
                        "Payment Status",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    // Second popup for additional payment
                    String amountStr = JOptionPane.showInputDialog(
                        frame,
                        "Enter Additional Amount to Pay (Remaining: " + remainingAmount + "):",
                        "Additional Payment",
                        JOptionPane.QUESTION_MESSAGE
                    );

                    if (amountStr == null || amountStr.trim().isEmpty()) {
                        return; // User cancelled
                    }

                    try {
                        double additionalAmount = Double.parseDouble(amountStr.trim());
                        
                        // Process payment
                        String result = premiumMember.payDueAmount(additionalAmount);
                        
                        // Update the paid amount display
                        paidAmountTxt.setText(String.format("%.2f", premiumMember.getPaidAmount()));
                        
                        // Show payment result
                        JOptionPane.showMessageDialog(
                            frame,
                            result + "\nNew Remaining Amount: " + (premiumMember.getPremiumCharge() - premiumMember.getPaidAmount()),
                            "Payment Result",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        // Calculate discount if full payment made
                        if (premiumMember.getIsFullPayment()) {
                            premiumMember.calculateDiscount();
                            discountAmountTxt.setText(String.format("%.2f", premiumMember.getDiscountAmount()));
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Please enter a valid number for amount",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Please enter a valid number for Member ID",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    
        //calculate discount button functionality
        calculateDiscount.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Step 1: Get Member ID from premiumIdTxt field
                String memberIdStr = premiumIdTxt.getText().trim();
                
                if (memberIdStr.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Please enter Member ID first",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                try {
                    int memberId = Integer.parseInt(memberIdStr);
                    
                    // Step 2: Find the member
                    for (GymMember member : memberList) {
                        if (member.getId() == memberId && member instanceof PremiumMember) {
                            PremiumMember pm = (PremiumMember) member;
                            
                            // Step 3: Check payment status using existing paidAmount
                            if (pm.getIsFullPayment()) {
                                pm.calculateDiscount();
                                discountAmountTxt.setText(String.format("%.2f", pm.getDiscountAmount()));
                                JOptionPane.showMessageDialog(
                                    frame,
                                    "10% discount (" + pm.getDiscountAmount() + ") applied!",
                                    "Discount Applied",
                                    JOptionPane.INFORMATION_MESSAGE
                                );
                            } else {
                                JOptionPane.showMessageDialog(
                                    frame,
                                    "No discount - Full payment of " + pm.getPremiumCharge() + " required",
                                    "Ineligible",
                                    JOptionPane.WARNING_MESSAGE
                                );
                            }
                            return;
                        }
                    }
                    
                    JOptionPane.showMessageDialog(
                        frame,
                        "Premium Member not found",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Invalid Member ID format",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    
        // Back button functionality for regular panel
        backToRegularPanel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayPanel.setVisible(false);
                regularPanel.setVisible(true);
                regularDisplayLabel.setVisible(false);
            }
        });
    
        // Back button functionality for premium panel
        backToPremiumPanel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayPanel.setVisible(false);
                premiumPanel.setVisible(true);
                premiumDisplayLabel.setVisible(false);
            }
        });
    
        //FILE HANDLING
        // save to file for regular
        regularSaveToFile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check if memberList is empty
                if (memberList.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, 
                        "No members to save! Please add members first.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try (BufferedWriter writer = new BufferedWriter(new FileWriter("MemberDetails.txt"))) {
                    //  header format
                    String header = String.format("%-5s | %-15s | %-15s | %-12s | %-25s | %-15s | %-8s | %-10s | %-10s | %-10s | %-8s | %-12s | %-10s | %-10s%n",
                        "ID", "Name", "Location", "Phone", "Email", "Membership", 
                        "Plan", "Price", "Attend", "Points", "Active", 
                        "Full Pay", "Discount", "Net Paid");
                    
                    // Separator line
                    String separator = "---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------";
                    
                    writer.write(header);
                    writer.write(separator + "\n");
                    
                    // Write member details
                    for (GymMember member : memberList) {
                        if (member instanceof RegularMember) {
                            RegularMember rm = (RegularMember) member;
                            writer.write(String.format("%-5d | %-15s | %-15s | %-12s | %-25s | %-15s | %-8s | %10.2f | %8d | %8.1f | %-8s | %-12s | %10.2f | %10.2f%n", 
                                rm.getId(), 
                                rm.getName(), 
                                rm.getLocation(), 
                                rm.getPhone(), 
                                rm.getEmail(),
                                rm.getMembershipStartDate(), 
                                rm.getPlan(), 
                                rm.getPrice(), 
                                rm.getAttendance(),
                                rm.getLoyaltyPoints(), 
                                rm.getIsActiveStatus() ? "Yes" : "No",
                                "N/A", 
                                0.00,
                                rm.getPrice()));
                        } else if (member instanceof PremiumMember) {
                            PremiumMember pm = (PremiumMember) member;
                            writer.write(String.format("%-5d | %-15s | %-15s | %-12s | %-25s | %-15s | %-8s | %10.2f | %8d | %8.1f | %-8s | %-12s | %10.2f | %10.2f%n", 
                                pm.getId(), 
                                pm.getName(), 
                                pm.getLocation(), 
                                pm.getPhone(), 
                                pm.getEmail(),
                                pm.getMembershipStartDate(), 
                                "Premium", 
                                pm.getPremiumCharge(), 
                                pm.getAttendance(),
                                pm.getLoyaltyPoints(), 
                                pm.getIsActiveStatus() ? "Yes" : "No",
                                pm.getIsFullPayment() ? "Yes" : "No", 
                                pm.getDiscountAmount(), 
                                pm.getPaidAmount() - pm.getDiscountAmount()));
                        }
                    }
                    
                    JOptionPane.showMessageDialog(frame, 
                        "Member details saved to MemberDetails.txt successfully!", 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, 
                        "Error saving to file: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // read from file for regular
        regularReadFile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
                    String fileContent = ""; // Initialize empty string
                    String line;
                    
                    while ((line = reader.readLine()) != null) {
                        fileContent += line + "\n"; // Concatenate each line
                    }
                    
                    displayTextArea.setText(fileContent);
                    displayPanel.setVisible(true);
                    regularPanel.setVisible(false);
                    backToRegularPanel.setVisible(true);
                    backToPremiumPanel.setVisible(false);
                    
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Error reading file: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //save to file for premium
        premiumSaveToFile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check if memberList is empty
                if (memberList.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, 
                        "No members to save! Please add members first.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try (BufferedWriter writer = new BufferedWriter(new FileWriter("MemberDetails.txt"))) {
                    // Improved header format with separators
                    String header = String.format("%-5s | %-15s | %-15s | %-12s | %-25s | %-15s | %-8s | %-10s | %-10s | %-10s | %-8s | %-12s | %-10s | %-10s%n",
                        "ID", "Name", "Location", "Phone", "Email", "Membership", 
                        "Plan", "Price", "Attend", "Points", "Active", 
                        "Full Pay", "Discount", "Net Paid");
                    
                    // Separator line
                    String separator = "-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------";
                    
                    writer.write(header);
                    writer.write(separator + "\n");
                    
                    // Write member details
                    for (GymMember member : memberList) {
                        if (member instanceof RegularMember) {
                            RegularMember rm = (RegularMember) member;
                            writer.write(String.format("%-5d | %-15s | %-15s | %-12s | %-25s | %-15s | %-8s | %10.2f | %8d | %8.1f | %-8s | %-12s | %10.2f | %10.2f%n", 
                                rm.getId(), 
                                rm.getName(), 
                                rm.getLocation(), 
                                rm.getPhone(), 
                                rm.getEmail(),
                                rm.getMembershipStartDate(), 
                                rm.getPlan(), 
                                rm.getPrice(), 
                                rm.getAttendance(),
                                rm.getLoyaltyPoints(), 
                                rm.getIsActiveStatus() ? "Yes" : "No",
                                "N/A", 
                                0.00,
                                rm.getPrice()));
                        } else if (member instanceof PremiumMember) {
                            PremiumMember pm = (PremiumMember) member;
                            writer.write(String.format("%-5d | %-15s | %-15s | %-12s | %-25s | %-15s | %-8s | %10.2f | %8d | %8.1f | %-8s | %-12s | %10.2f | %10.2f%n", 
                                pm.getId(), 
                                pm.getName(), 
                                pm.getLocation(), 
                                pm.getPhone(), 
                                pm.getEmail(),
                                pm.getMembershipStartDate(), 
                                "Premium", 
                                pm.getPremiumCharge(), 
                                pm.getAttendance(),
                                pm.getLoyaltyPoints(), 
                                pm.getIsActiveStatus() ? "Yes" : "No",
                                pm.getIsFullPayment() ? "Yes" : "No", 
                                pm.getDiscountAmount(), 
                                pm.getPaidAmount() - pm.getDiscountAmount()));
                        }
                    }
                    
                    JOptionPane.showMessageDialog(frame, 
                        "Member details saved to MemberDetails.txt successfully!", 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, 
                        "Error saving to file: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // read from file for premium
        premiumReadFile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
                    String fileContent = ""; // Initialize empty string
                    String line;
                    
                    while ((line = reader.readLine()) != null) {
                        fileContent += line + "\n"; // Concatenate each line
                    }
                    
                    displayTextArea.setText(fileContent);
                    displayPanel.setVisible(true);
                    premiumPanel.setVisible(false);
                    backToPremiumPanel.setVisible(true);
                    backToRegularPanel.setVisible(false);
                    
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Error reading file: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }//cons
    
    public static void main(String[] args){
        GymGUI gym = new GymGUI();
    }
}
