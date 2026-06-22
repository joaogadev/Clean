package Model;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class ItemLimpeza {
    private String nome;
    private String caminho;
    private long tamanhoBytes;
    private long ultimoAcesso;
    private boolean isApp;
    private String tipo;

    public ItemLimpeza(String nome, String caminho, long tamanhoBytes, long ultimoAcesso, boolean isApp, String tipo) {
        this.nome = nome;
        this.caminho = caminho;
        this.tamanhoBytes = tamanhoBytes;
        this.ultimoAcesso = ultimoAcesso;
        this.isApp = isApp;
        this.tipo = tipo;
    }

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

    public String getFormatSize() {
        return sizeFormat(this.getTamanhoBytes());
    }

    public static String sizeFormat(long bytes) {
        if (bytes < 0) {
            return "-----";
        }
        String[] unidades = {"b", "KB", "MB", "GB", "TB"};
        double tamanho = bytes;
        int index = 0;

        while (tamanho >= 1024 && index < unidades.length - 1) {
            tamanho /= 1024;
            index++;
        }
        if (index == 0) return String.format("%.0f %s", tamanho, unidades[index]);

        return String.format("%.2f %s", tamanho, unidades[index]);
    }

    public String getLastFormatAcess() {
        if (ultimoAcesso <= 0) return "-----";

        LocalDateTime data = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(ultimoAcesso),
                ZoneId.systemDefault()
        );
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return data.format(format);
    }
}
