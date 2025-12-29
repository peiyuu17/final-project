import java.time.LocalDate;

public class BasicMembership extends Membership {
    public BasicMembership(LocalDate expirationDate) {
        super(expirationDate);
    }
    @Override
    public boolean canAccess(Facility facility) {
        return !facility.getName().equals("游泳池");
    }

}
