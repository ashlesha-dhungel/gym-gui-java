 

abstract class GymMember{
    //attributes
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String dob;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    //constructor
    public GymMember(int id, String name, String location, String phone,String 
                email, String gender, String dob, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.dob = dob;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;      // initially zero
        this.loyaltyPoints = 0.0; // initially zero
        this.activeStatus = false; // set to false in the beginning
    }
    
    //getter methods
    
    public int getId() {
        return id; 
    }
    public String getName() { 
        return name; 
    }
    public String getLocation() {
        return location;
    }
    public String getPhone() {
        return phone;
    }
    public String getEmail() { 
        return email;
    }
    public String getGender() {
        return gender;
    }
    public String getDob() { 
        return dob; 
    }
    public String getMembershipStartDate() {
        return membershipStartDate;
    }
    public int getAttendance() { 
        return attendance; 
    }
    public double getLoyaltyPoints() {
        return loyaltyPoints; 
    }
    public boolean getIsActiveStatus() { 
        return activeStatus; 
    }
    
    // Abstract method to mark attendance (method body in subclass)
    public abstract void markAttendance();
    // Method to activate membership
    public void activateMembership() {
        this.activeStatus = true;
    }

    // Method to deactivate membership (Only if it's active)
    public void deactivateMembership() {
        if (activeStatus) {
            this.activeStatus = false;
        }
    }
    
     // Reset member details (set attendance & loyalty points to 0, deactivate membership)
    public void resetMember() {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
    }
    
    // Display method to output member details
    public void displayMemberInfo() {
        System.out.println("Gym Member Details:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Membership Start Date: " + membershipStartDate);
        System.out.println("Attendance: " + attendance);
        System.out.println("Loyalty Points: " + loyaltyPoints);
        System.out.println("Active Status: " + activeStatus);
    }
                         
}
