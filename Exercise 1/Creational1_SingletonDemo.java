class Database {
    private static Database instance;
    private Database() {}
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
    public void query(String sql) {
        System.out.println("Executing: " + sql);
    }
}

public class Creational1_SingletonDemo {
    public static void main(String[] args) {
        Database db1 = Database.getInstance();
        Database db2 = Database.getInstance();
        db1.query("SELECT * FROM users");
        System.out.println(db1 == db2);
    }
}

// Ensures only one database instance exists to manage queries consistently across the system.