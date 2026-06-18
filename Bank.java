//LAB 11 : 2. Write a Java program to demonstrate method overriding using a class Bank with a method getInterestRate(), and subclasses SBI, HDFC, and ICICI overriding the method to return different interest rates
class Bank {
    double getInterestRate() {
        return 0.0;
    }

    public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new HDFC();
        System.out.println("SBI Rate: " + b1.getInterestRate() + "%");
        System.out.println("HDFC Rate: " + b2.getInterestRate() + "%");
    }
}

class SBI extends Bank {
    double getInterestRate() { return 5.5; }
}

class HDFC extends Bank {
    double getInterestRate() { return 6.0; }
}

class ICICI extends Bank {
    double getInterestRate() { return 6.5; }
}
