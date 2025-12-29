import java.time.Duration;
import java.time.LocalDate;

public class ReportGenerator {
    public static void printMemberUsage(Member member) {
        System.out.println("會員：" + member.getName());
        Duration total = member.getMembership().getTotalUsageThisMonth();
        System.out.println("本月使用總時數：" + total.toHours() + " 小時");

        System.out.println("使用明細：");
        for (UsageRecord record : member.getMembership().getUsageHistory()) {
            if (record.getTimestamp().getMonth() == LocalDate.now().getMonth()) {
                long minutes = record.getDuration().toMinutes();
                System.out.println("- " + record.getFacility().getName() + "：" + minutes + " 分鐘");
            }
        }
    }


    public static void printClassStatus(GymClass gymClass) {
        System.out.println("課程：" + gymClass.getTitle());
        System.out.println("剩餘名額：" + gymClass.getAvailableCapacity());
        System.out.println("候補人數：" + gymClass.getWaitlist().size());
    }
}
