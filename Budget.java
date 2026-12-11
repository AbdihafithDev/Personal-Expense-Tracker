
import java.time.YearMonth;

public class Budget {

    private YearMonth month;
    private double monthlyLimit;

    public Budget(YearMonth month, double monthlyLimit) {
        this.month = month;
        this.monthlyLimit = monthlyLimit;
    }

    public YearMonth getMonth() {
        return month;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    public void setMonthlyLimit(double monthlyLimit) {
        this.monthlyLimit = monthlyLimit;
    }

}

