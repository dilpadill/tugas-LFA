package pattern;

public class SingletonDB {
    private static SingletonDB instance;

    private SingletonDB() {
        System.out.println("Database Connected!");
    }

    public static SingletonDB getInstance() {
        if (instance == null) {
            instance = new SingletonDB();
        }
        return instance;
    }

    public void save(String data) {
        System.out.println("Saving " + data + " to database...");
    }
}
