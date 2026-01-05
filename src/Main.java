import controller.JournalController;
import storage.JsonStorage;
import view.ConsoleView;

public class Main {

    public static void main(String[] args) {

        ConsoleView view = new ConsoleView();
        JsonStorage storage = new JsonStorage();
        JournalController controller =
                new JournalController(view, storage);

        controller.run();
    }
}
