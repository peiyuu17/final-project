public class ReminderService {
    public static void checkRenewalReminder(Member member) {
        if (member.getMembership() != null && member.getMembership().getDaysUntilExpiration() <= 7) {
            member.addNotification(new StringBuilder().append("您的會籍即將到期，剩餘天數：").append(member.getMembership().getDaysUntilExpiration()).append(" 天，請盡快續約！").toString());
        }
    }
}
