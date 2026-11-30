package _1_Creaitonal._1_Singleton.Problem_1;

public class Main {
    static void main() {
        AppConfig1 appConfig1 = AppConfig1.getInstance();
        String environemnt1 = appConfig1.getEnvironment();
        IO.println("Environment 1: %s".formatted(environemnt1));

        AppConfig2 appConfig2 = AppConfig2.INSTANCE;
        String environemnt2 = appConfig2.getEnvironment();
        IO.println("Environment 2: %s".formatted(environemnt2));
    }
}

/**
 * Thread synchronization based Singleton class
 */
class AppConfig1 {
    private static volatile AppConfig1 instance = null;
    private final String environment;

    private AppConfig1() {
        environment = "PROD";
    }

    public static AppConfig1 getInstance() {
        if (instance != null) return instance;

        synchronized (AppConfig1.class) {
            if (instance == null) instance = new AppConfig1();
        }

        return instance;
    }

    public String getEnvironment() {
        return environment;
    }
}

/**
 * Enum based Singleton class
 */
enum AppConfig2 {
    INSTANCE;
    private final String environment;

    private AppConfig2() {
        environment = "qa";
    }

    public String getEnvironment() {
        return environment;
    }
}
