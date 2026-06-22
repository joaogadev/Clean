package Services;

public class CleanTrash {
    Process process;

    public String cleanTrash(String os) {
        String osLower = os.toLowerCase();
        try {
            if (osLower.contains("win")) {
                //Temta limpar, se ja estiver vazia ou se der um erro meh, ele caga e continua
                process = new ProcessBuilder("PowerShell.exe", "-command", "Clear-RecycleBin", "-Force", "-ErrorAction", "SilentlyContinue")
                        .inheritIO() //Inicia um novo processo usando os atributos desse construtor de processos.
                        .start();
            } else if (osLower.contains("mac")) {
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
