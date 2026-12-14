import java.util.ArrayList;

// Sport klubi boshqaruv tizimi
// Talaba: Qudratov Hafizullo, DI-223 guruh
public class Main {
    public static void main(String[] args) {
        // Murabbiylar
        Trainer t1 = new Trainer("Rustam", "Boks");
        Trainer t2 = new Trainer("Dilshod", "Futbol");
        Trainer t3 = new Trainer("Gulnora", "Fitnes");

        // 1. A'zolarni ro'yxatga olish
        ArrayList<Member> members = new ArrayList<>();
        members.add(new Member("Ali", 1));
        members.add(new Member("Vali", 6));
        members.add(new Member("Sardor", 12));
        members.add(new Member("Madina", 3));

        // 2. Murabbiylarni biriktirish
        members.get(0).trainer = t1;
        members.get(1).trainer = t2;
        members.get(2).trainer = t1;
        members.get(3).trainer = t3;

        // 3. Mashg'ulot jadvali
        ArrayList<Training> schedule = new ArrayList<>();
        schedule.add(new Training("Dushanba", "09:00", t1));
        schedule.add(new Training("Dushanba", "18:00", t3));
        schedule.add(new Training("Chorshanba", "17:00", t2));
        schedule.add(new Training("Juma", "09:00", t1));
        schedule.add(new Training("Shanba", "10:00", t2));

        System.out.println("--- Mashg'ulot jadvali ---");
        for (Training tr : schedule) {
            System.out.println(tr);
        }

        // 4. A'zolar va abonement narxi
        System.out.println("\n--- A'zolar ---");
        int total = 0;
        for (Member m : members) {
            System.out.printf("%-8s %-8s %-8s %2d oy  %,9d so'm%n",
                    m.name, m.trainer.sport, m.trainer.name, m.months, m.price());
            total += m.price();
        }
        System.out.printf("%nJami tushum: %,d so'm%n", total);
    }
}
