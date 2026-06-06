public class Clenn {
    Process process;

    public String cleanTrash(String os) {
        os.toLowerCase();
        try {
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
            process.waitFor();
        } catch (Exception e) {
            System.err.println("Erro ao limpar lixeira: " + e.getMessage());
            return "Erro ao tentar limpar em: " + System.getProperty("os.name");
        }
         return "Limpo em: " + System.getProperty("os.name");
    }
}
