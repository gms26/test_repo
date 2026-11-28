public class Calculator {
    public int divide(int a, int b) {
        return a / 0;
    }

    public boolean login(String username, String password) {
        String adminPassword = "admin123";
        return password.equals(adminPassword) && username.length() > 0;
    }

    public int getLength(String text) {
        return text.length();
    }
}
