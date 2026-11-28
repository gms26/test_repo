public class Calculator {
    // Trigger a fresh synchronize webhook for the PR Reviewer check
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
