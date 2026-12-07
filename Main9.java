
abstract class Insurance {
    private String policyHolder;
    private double insuredAmount;

    Insurance(String policyHolder, double insuredAmount) {
        this.policyHolder = policyHolder;
        this.insuredAmount = insuredAmount;
    }

    String getPolicyHolder() {
        return policyHolder;
    }

    double getInsuredAmount() {
        return insuredAmount;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("Policy Holder: " + policyHolder);
        System.out.println("Insured Amount: Rs. " +
                           insuredAmount);
        System.out.println("Premium: Rs. " +
                           calculatePremium());
    }
}

class CarInsurance extends Insurance {
    CarInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return getInsuredAmount() * 0.05;
    }
}

class BikeInsurance extends Insurance {
    BikeInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return getInsuredAmount() * 0.03;
    }
}

class HealthInsurance extends Insurance {
    HealthInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return getInsuredAmount() * 0.08;
    }
}

public class Main9 {
    public static void main(String[] args) {

        Insurance i1 = new CarInsurance("Rahul", 500000);
        Insurance i2 = new BikeInsurance("Priya", 100000);
        Insurance i3 = new HealthInsurance("Kiran", 300000);

        System.out.println("Car Insurance");
        i1.displayReport();

        System.out.println("\nBike Insurance");
        i2.displayReport();

        System.out.println("\nHealth Insurance");
        i3.displayReport();
    }
}
