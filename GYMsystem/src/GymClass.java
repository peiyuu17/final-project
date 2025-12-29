import java.util.ArrayList;

public class GymClass {
    private final String title;
    private final int capacity;
    private final ArrayList<Member> participants = new ArrayList<>();
    private final ArrayList<Member> waitlist = new ArrayList<>();

    public GymClass(String title, int capacity) {
        this.title = title;
        this.capacity = capacity;
    }

    public BookingResult book(Member member) {
        if (participants.contains(member) || waitlist.contains(member)) {
            return new BookingResult(BookingStatus.FAILED, -1);
        }

        if (participants.size() < capacity) {
            participants.add(member);
            return new BookingResult(BookingStatus.SUCCESS, participants.size());
        } else {
            waitlist.add(member);
            return new BookingResult(BookingStatus.WAITLISTED, waitlist.size());
        }
    }

    public boolean cancel(Member member) {
        if (participants.remove(member)) {
            if (!waitlist.isEmpty()) {
                Member promoted = waitlist.remove(0);
                participants.add(promoted);
                System.out.println("[通知] " + promoted.getName() + " 已從候補轉為正式參加 " + title);
            }
            return true;
        }
        return waitlist.remove(member);
    }

    public void printStatus() {
        System.out.println("課程：" + title);
        System.out.println("參加者：" + participants.size() + "/" + capacity);
        System.out.println("候補人數：" + waitlist.size());
    }
    public int getAvailableCapacity() { return capacity - participants.size(); }
    public ArrayList<Member> getWaitlist() { return waitlist; }
    public String getTitle() { return title; }
}
