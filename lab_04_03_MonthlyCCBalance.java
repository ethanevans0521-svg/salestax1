public class lab_04_03_MonthlyCCBalance {
    public static void main(String[] args) {

        int balance = 5000;
        double interestRate = 0.17;
        double monthlyBalance = balance + (balance * interestRate);
        double monthlyBalance2 = monthlyBalance + (monthlyBalance * interestRate);

        System.out.println("Your balance after one month is:" + " " + monthlyBalance);
        System.out.println("Your balance after two months is:" + " " + monthlyBalance2);

    }
}