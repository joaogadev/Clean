import Services.CleanTrash;

public class Main {
    public static void main(String[] args) {
        CleanTrash clenn = new CleanTrash();
        String os = System.getProperty("os.name").toLowerCase();
        System.out.println(clenn.cleanTrash(os));
    }
}