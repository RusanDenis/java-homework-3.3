import java.lang.Math;

public class CreditPaymentService {

    public double calculate(double a, double b, double c) {
        // a - срок кредита
        // b - сумма кредита
        // c - процентная ставка      годовая процентная ставка  9.99%
        //Для расчёта аннуитетного платежа используется формула: сумма кредита × коэффициент аннуитета

        //ratio - коэффициент аннуитета
        //ratio = (m × (1 + m)^n / ((1 + m)^n — 1), где: 0.83 * (1-0.83)^2)
        //m — процентная ставка в месяц (годовая ставка, разделённая на 12);
        //n — количество платежей.

        double m = c / 12;  // 0.8325
        double n = a * 12;  // 24
        double degree = Math.pow((1 + m), n);
        double ratio = (degree * m) / (degree - 1);
        double pay = b * ratio;

        return pay;

    }

}
