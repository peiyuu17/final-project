public class BookingResult {
    private final BookingStatus status;
    private final int position;

    public BookingResult(BookingStatus status, int position) {
        this.status = status;
        this.position = position;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public int getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return "BookingResult{" +
                "status=" + status +
                ", position=" + position +
                '}';
    }
}
