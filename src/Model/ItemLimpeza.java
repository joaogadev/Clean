package Model;

public class ItemLimpeza {
    private String nome;
    private String caminho;
    private long tamanhoBytes;
    private long ultimoAcesso;
    private boolean isApp;
    private String tipo;

    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public String getCaminho() {return caminho;}
    public void setCaminho(String caminho) {this.caminho = caminho;}
    public long getTamanhoBytes() {return tamanhoBytes;}
    public void setTamanhoBytes(long tamanhoBytes) {this.tamanhoBytes = tamanhoBytes;}
    public long getUltimoAcesso() {return ultimoAcesso;}
    public void setUltimoAcesso(long ultimoAcesso) {this.ultimoAcesso = ultimoAcesso;}
    public boolean isApp() {return isApp;}
    public void setApp(boolean app) {isApp = app;}
    public String getTipo() {return tipo;}
    public void setTipo(String tipo) {this.tipo = tipo;}

    public String getTamanhoFormato(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        String[] unidades = {"KB", "MB", "GB", "TB"};
        tamanhoBytes = (long) bytes / 1024;
        int index = 0;

        while (tamanhoBytes >= 1024 && index < unidades.length) {
            tamanhoBytes /= 1024;
            index++;
        }
        return String.format("%.2f %s", tamanhoBytes, unidades[index]);
    }
}
