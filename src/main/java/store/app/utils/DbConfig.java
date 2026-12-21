package store.app.utils;

/**
 * Đọc cấu hình từ biến môi trường, không ghi tài khoản/mật khẩu trong mã nguồn.
 */
public final class DbConfig {

    public static final String URL = env("DB_URL",
            "jdbc:sqlserver://localhost:1433;databaseName=QuanLyBanHang");
    public static final String USERNAME = env("DB_USERNAME", "sa");
    public static final String PASSWORD = env("DB_PASSWORD", "");

    public static final String MAIL_USERNAME = env("MAIL_USERNAME", "");
    public static final String MAIL_PASSWORD = env("MAIL_PASSWORD", "");

    private DbConfig() {
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
