// Klub a'zosi
public class Member {
    String name;
    int months;        // abonement muddati (oy)
    Trainer trainer;   // biriktirilgan murabbiy

    Member(String name, int months) {
        this.name = name;
        this.months = months;
    }

    // Abonement narxi: oyiga 200 000 so'm
    // 6 oy va undan ko'p - 10% chegirma, 12 oy - 20% chegirma
    int price() {
        int sum = months * 200000;
        if (months >= 12) {
            sum = sum * 80 / 100;
        } else if (months >= 6) {
            sum = sum * 90 / 100;
        }
        return sum;
    }
}
