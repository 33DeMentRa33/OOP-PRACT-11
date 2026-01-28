import java.util.ArrayList;

public class NamesFilter {
    public static void main(String[] args) {
        // Создаём список имён
        ArrayList<String> names = new ArrayList<>();
        names.add("Александр");
        names.add("Анна");
        names.add("Михаил");
        names.add("Алексей");
        names.add("Елена");
        names.add("Алина");
        names.add("Дмитрий");

        // Выводим имена, начинающиеся на "А"
        System.out.println("Имена, начинающиеся на 'А':");
        for (String name : names) {
            if (name.startsWith("А")) {
                System.out.println("- " + name);
            }
        }
    }
}
