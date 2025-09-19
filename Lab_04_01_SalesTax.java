public class Lab_04_01_SalesTax {
    public static void main(String[] args) {

        double salesTax = 0.05;
        double itemPrice = 5.50;
        double itemTax = itemPrice * salesTax;
        double finalPrice = itemPrice + itemTax;

        System.out.println("Your item price is:" + " " + itemPrice);
        System.out.println("Your item tax is:" + " " + itemTax);
        System.out.println("Your total price is:" + " " + finalPrice);

    }
}

