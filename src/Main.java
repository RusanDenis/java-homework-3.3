//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        double year = 3;
        double credit = 1000000;
        double percent = 9.99;

        double monthlyPayment = service.calculate(year, credit, percent);
        System.out.println((int) monthlyPayment);


    }
}