public class Main {
    public static void main(String[] args) {
        Clenn clenn = new Clenn();
        String os = System.getProperty("os.name").toLowerCase();
        System.out.println(clenn.cleanTrash(os));
    }
}