import java.time.LocalDate;

public class PremiumMembership extends Membership {
    public PremiumMembership(LocalDate expirationDate) {
        super(expirationDate);
    }
    @Override
    public boolean canAccess(Facility facility) {
        return true;
    }

}
