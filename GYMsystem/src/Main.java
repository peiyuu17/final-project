import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 建立會員與會籍
        Member alice = new Member("Alice", false);
        Member bob = new Member("Bob", false);
        Member charlie = new Member("Charlie", true);

        alice.setMembership(new BasicMembership(LocalDate.now().minusMonths(1)));
        bob.setMembership(new PremiumMembership(LocalDate.now().minusDays(5)));
        charlie.setMembership(new VIPMembership(LocalDate.now().plusMonths(1)));

        // 建立課程
        GymClass yoga = new GymClass("瑜珈課", 2);

        System.out.println("=== 預約流程 ===");
        System.out.println("Alice 預約：" + yoga.book(alice));
        System.out.println("Bob 預約：" + yoga.book(bob));
        System.out.println("Charlie 預約：" + yoga.book(charlie)); // 應該進入候補

        System.out.println("\n=== 課程狀態 ===");
        ReportGenerator.printClassStatus(yoga);

        System.out.println("\n=== Alice 取消預約 ===");
        yoga.cancel(alice); // Charlie 應該被遞補

        System.out.println("\n=== 課程狀態更新後 ===");
        ReportGenerator.printClassStatus(yoga);

        //會籍是否可使用游泳池
        System.out.println("\n=== 會籍是否可使用游泳池 ===");
        Facility pool = new Facility("游泳池");

        if (alice.getMembership().canAccess(pool)) {
            alice.getMembership().logUsage(pool, Duration.ofMinutes(30));
            System.out.println("Alice 成功使用游泳池");
        } else {
            System.out.println("⚠️ Alice 無法使用游泳池（權限不足）");
        }

        // 使用紀錄
        System.out.println("\n=== 使用紀錄 ===");
        alice.getMembership().logUsage(new Facility("重訓區"), Duration.ofMinutes(45));
        alice.getMembership().logUsage(new Facility("游泳池"), Duration.ofMinutes(30));
        ReportGenerator.printMemberUsage(alice);

        // 尖峰/離峰定價
        System.out.println("\n=== 定價策略 ===");
        PricingPolicy pricing = new PricingPolicy(new BigDecimal("1.5"), new BigDecimal("1.0"));
        BigDecimal basePrice = new BigDecimal("500");
        LocalDateTime peakTime = LocalDateTime.of(2025, 12, 29, 18, 0);
        LocalDateTime offPeakTime = LocalDateTime.of(2025, 12, 29, 10, 0);
        System.out.println("尖峰時段價格：" + pricing.calculatePrice(basePrice, peakTime) + " 元");
        System.out.println("離峰時段價格：" + pricing.calculatePrice(basePrice, offPeakTime) + " 元");

        // 續約提醒
        System.out.println("\n=== 續約提醒 ===");
        ReminderService.checkRenewalReminder(bob);
        for (Notification n : bob.getNotifications()) {
            System.out.println(n);
        }


    }
}
