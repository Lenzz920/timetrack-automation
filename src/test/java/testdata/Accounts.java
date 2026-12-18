package testdata;

public final class Accounts {
    private Accounts() {
    }

    public static final String OWNER_USERNAME = getOwnerUsername();
    public static final String OWNER_PASSWORD = getPassword();
    public static final String OTHER_USERNAME = getOtherOwnerUsername();
    public static final String OTHER_PASSWORD = getPassword();
    public static final String STATISTICS_USERNAME = getStatisticUsername();

    private static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(name + " is not set: add it to your environment variables");
        }
        return value;
    }

    public static String getOwnerUsername() {
        return required("TIMETRACK_TEST_OWNER_USERNAME");
    }

    public static String getOtherOwnerUsername() {
        return required("TIMETRACK_TEST_OTHER_OWNER_USERNAME");
    }

    public static String getStatisticUsername() {
        return required("TIMETRACK_TEST_STATISTICS_USERNAME");
    }

    public static String getPassword() {
        return required("TIMETRACK_TEST_PASSWORD");
    }
}
