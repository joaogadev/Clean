public class Main {
    public static void main(String[] args) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            Process process;

            if (os.contains("win")) {
                process = new ProcessBuilder("PowerShell", "-command", "Clear-RecycleBin -Force")
                        .inheritIO() //Inicia um novo processo usando os atributos desse construtor de processos.
                        .start();
            } else if (os.contains("mac")) {
                process = new ProcessBuilder("bash", "-c", "rm -rf ~/.Trash/*")
                        .inheritIO()
                        .start();

            } else {
                process = new ProcessBuilder("bash", "-c", "rm -rf ~/.local/share/Trash/*")
                        .inheritIO()
                        .start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}