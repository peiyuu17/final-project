import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

public abstract class Membership {
    protected LocalDate expirationDate;
    protected ArrayList<UsageRecord> usageHistory = new ArrayList<>();

    public Membership(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public void logUsage(Facility facility, Duration duration) {
        usageHistory.add(new UsageRecord(facility, duration));
    }

    public ArrayList<UsageRecord> getUsageHistory() {
        return usageHistory;
    }

    public Duration getTotalUsageThisMonth() {
        LocalDate now = LocalDate.now();
        Duration total = Duration.ZERO;
        for (UsageRecord record : usageHistory) {
            if (record.getTimestamp().getMonth() == now.getMonth()) {
                total = total.plus(record.getDuration());
            }
        }
        return total;
    }

    public int getDaysUntilExpiration() {
        return LocalDate.now().until(expirationDate).getDays();
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expirationDate);
    }

    public void renew(int months) {
        expirationDate = expirationDate.plusMonths(months);
    }
    public boolean canAccess(Facility facility) {
        return true; // 預設允許，子類別會覆寫
    }

}
