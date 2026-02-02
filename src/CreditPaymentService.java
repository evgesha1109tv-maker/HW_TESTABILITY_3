public class CreditPaymentService {
    public int calculate(int loanTermMonths, int loanAmountRub, double interestRate) {
        double monthlyInterestRate = interestRate / (100 * 12);// месячная процентная ставка
        double monthlyPayment = loanAmountRub * ((monthlyInterestRate * Math.pow((1 + monthlyInterestRate), loanTermMonths)) / (Math.pow((1 + monthlyInterestRate), loanTermMonths) - 1)); //ежемесячный платеж
        return (int) monthlyPayment;


    }

}