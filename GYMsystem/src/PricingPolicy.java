import java.math.BigDecimal;
import java.time.LocalDateTime;
public class PricingPolicy {
    private final BigDecimal peakMultiplier;
    private final BigDecimal offPeakMultiplier;

    public PricingPolicy(BigDecimal peakMultiplier, BigDecimal offPeakMultiplier) {
        this.peakMultiplier = peakMultiplier;
        this.offPeakMultiplier = offPeakMultiplier;
    }

    public boolean isPeak(LocalDateTime time) {
        int hour = time.getHour();
        return hour >= 17 && hour <= 21;
    }

    public BigDecimal calculatePrice(BigDecimal basePrice, LocalDateTime time) {
        return isPeak(time) ? basePrice.multiply(peakMultiplier) : basePrice.multiply(offPeakMultiplier);
    }
}
