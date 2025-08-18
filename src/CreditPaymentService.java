import java.lang.Math;

public class CreditPaymentService {

    public double calculate(double year, double credit, double percent) {

        //Для расчёта аннуитетного платежа используется формула: сумма кредита × коэффициент аннуитета

        //ratio - коэффициент аннуитета
        //ratio = (m × (1 + m)^n) / ((1 + m)^n — 1), где: 0.83 * (1-0.83)^2)
        //m — процентная ставка в месяц (годовая ставка, разделённая на 12);
        //n — количество платежей.

        double monthPercent = percent / (100 * 12);
        double n = year * 12;
        double degree = Math.pow((1 + monthPercent), n);
        double ratio = (degree * monthPercent) / (degree - 1);
        double pay = credit * ratio;

        return (int) pay;

    }

}
