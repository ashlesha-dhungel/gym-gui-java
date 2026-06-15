 

public class RegularMember extends GymMember{
    //private attributes
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    //constructor
    public RegularMember(int id, String name, String location, String phone, String email, String gender,
    String dob, String membershipStartDate, String referralSource){
     super(id, name, location, phone, email, gender, dob, membershipStartDate);// Called superclass constructor
     this.referralSource = referralSource;
     this.isEligibleForUpgrade = false; // initially false
     this.plan = "basic"; // initial plan
     this.price = 6500; // initial price
     this.removalReason = ""; // initially empty 
     this.attendanceLimit = 30; 
    }
    
    // Accessor methods (getters)
    public int getAttendanceLimit() {
        return attendanceLimit; 
    }
    public boolean getIsEligibleForUpgrade() { 
        return isEligibleForUpgrade; 
    }
    public String getRemovalReason() { 
        return removalReason;
    }
    public String getReferralSource() { 
        return referralSource;
    }
    public String getPlan() { 
        return plan; 
    }
    public double getPrice() {
        return price; 
    }
    
    public void activateMembership() {
    this.activeStatus=true;
    }
     // Implementation of markAttendance() - 
     //Increments attendance & adds loyalty points
    @Override
    public void markAttendance() {
        if (activeStatus) { // Only mark attendance if the membership is active
            attendance++;
            loyaltyPoints += 5;
            if (attendance >= attendanceLimit) {
                isEligibleForUpgrade = true;
            }
        } else {
            System.out.println("Membership is not active. Cannot mark attendance.");
        }
    }
    
     // Method to get the price of a plan using switch statement
      public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                System.out.println("Invalid plan selected.");
                return -1;
        }
    }
    
    // Method to upgrade the plan
    public String upgradePlan(String newPlan) {
        if (!activeStatus) {
            return "Cannot upgrade plan: Membership is inactive.";
        }
        
        if (!isEligibleForUpgrade) {
            return "not eligible";
        }

        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1)//-1 cuz default returns -1 in switch statement
        {
            return "Invalid";
        }
        
         //to see if they chose the same plan they are in currently
        if (this.plan.equalsIgnoreCase(newPlan)) {
            return "Already subscribed to" + newPlan;
        }

        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded to " + newPlan + " with price: " + newPrice;
    }

    // Method to revert member status
    public void revertRegularMember() {
        super.resetMember(); // Call superclass resetMember() with additional attributes.
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }

    // Display method (calls superclass displayMemberInfo() and adds extra attributes)
    @Override
    public void displayMemberInfo() {
        super.displayMemberInfo(); // Call superclass method
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);

        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}
