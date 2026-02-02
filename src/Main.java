//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        System.out.println("Срок кредита, месяцев: " + 12 +
                "\nСумма кредита, руб: " + 1_000_000 +
                "\nГодовая процентная ставка: " + 9.99);
        System.out.println("Ежемесячный платеж, руб: " + service.calculate(12, 1_000_000, 9.99));
        System.out.println();
        System.out.println("Срок кредита, месяцев: " + 24 +
                "\nСумма кредита, руб: " + 1_000_000 +
                "\nГодовая процентная ставка: " + 9.99);
        System.out.println("Ежемесячный платеж, руб: " + service.calculate(24, 1_000_000, 9.99));
        System.out.println();
        System.out.println("Срок кредита, месяцев: " + 36 +
                "\nСумма кредита, руб: " + 1_000_000 +
                "\nГодовая процентная ставка: " + 9.99);
        System.out.println("Ежемесячный платеж, руб: " + service.calculate(36, 1_000_000, 9.99));
        System.out.println();


    }

}
