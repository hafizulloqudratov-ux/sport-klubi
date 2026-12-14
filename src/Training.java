// Mashg'ulot
public class Training {
    String day;
    String time;
    Trainer trainer;

    Training(String day, String time, Trainer trainer) {
        this.day = day;
        this.time = time;
        this.trainer = trainer;
    }

    public String toString() {
        return String.format("%-10s %-6s %-9s %s", day, time, trainer.sport, trainer.name);
    }
}
