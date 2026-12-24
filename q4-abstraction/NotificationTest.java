// Name: Anim Stephen | Student ID: 22477966 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to JQB 23."));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your mid-semester timetable is now available on the portal."));
        service.add(new PushNotification("tok_abc123xyz", "Assignment 1 is due soon."));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new SmsNotification("0209876543", "Reminder: register your courses. ".repeat(6)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-28 09:00");
    }
}
