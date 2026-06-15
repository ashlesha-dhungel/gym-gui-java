 

class PremiumMember extends GymMember {
    // Private attributes
    private final double premiumCharge = 50000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    private boolean initialPaymentFull; 

    // Constructor
    public PremiumMember(int id, String name, String location, String phone, String email,
                         String gender, String dob, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, dob, membershipStartDate); // gymmember constructor
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false; // acc to question
        this.paidAmount = 0.0; //acc to question        
        this.discountAmount = 0.0; //acc to question
        this.initialPaymentFull = false;
    }

    // Accessor methods (getters)
    public double getPremiumCharge() { 
        return premiumCharge;
    }
    public String getPersonalTrainer() {
        return personalTrainer;
    }
    public boolean getIsFullPayment() {
        return isFullPayment;
    }
    public double getPaidAmount() { 
        return paidAmount; 
    }
    public double getDiscountAmount() {
        return discountAmount;
    }

    
    public void activateMembership() {
    this.activeStatus=true;
    }
    
    // Implementation of markAttendance() - Increments attendance & adds loyalty points
    @Override
    public void markAttendance() {
          if (activeStatus) { // Only mark attendance if the membership is active
            attendance++; // Increment attendance
            loyaltyPoints += 10; // Increase loyalty points (Premium members get 10 per visit)
        }
    }

    // Method to pay due amount
    public String payDueAmount(double paidAmount) {
        if (this.isFullPayment) {
            return "Full payment has already been made.";
        }

        if (paidAmount+this.paidAmount > premiumCharge) {
            return "Payment failed. Total paid amount cannot exceed " + premiumCharge;
        }

        this.paidAmount += paidAmount; //(this.paidAmount = this.paidAmount + paidAmount;)
        
        // Check if initial payment was full 50,000
        if (this.paidAmount == premiumCharge && paidAmount == premiumCharge) {
            initialPaymentFull = true;
        }
        
        // Update full payment status
        isFullPayment = (this.paidAmount >= premiumCharge);
        
        //calculate remaining amount
        double remainingAmount = premiumCharge - this.paidAmount;
        return "Payment successful. Remaining amount to be paid: " + remainingAmount;
    }

    // Method to calculate discount
    public String calculateDiscount() {
        // Check if the initial payment was exactly 50,000 (full payment)
        if (!initialPaymentFull) {
        return "Discount only available if full payment (50,000) was made initially";
        }
    
        // Check if full payment is completed (redundant check but kept for safety)
        if (isFullPayment) {
        discountAmount = premiumCharge * 0.10; // 10% discount
        return "10% discount (" + discountAmount + ") applied";
        }
    
        return "Full payment not completed";
    }

    // Method to revert premium member
    public void revertPremiumMember() {
        super.resetMember(); // Call superclass reset method
        this.personalTrainer = ""; // Reset other extra attributes 
        this.isFullPayment = false;
        this.paidAmount = 0.0;
        this.discountAmount = 0.0;
    }

    // Overridden display method
    @Override
    public void displayMemberInfo() {
        super.displayMemberInfo(); // Call superclass method
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment Status: " +isFullPayment);
        System.out.println("Remaining Amount: " + (premiumCharge - paidAmount));

        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}
