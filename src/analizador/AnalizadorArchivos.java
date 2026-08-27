package analizador;

import java.io.File;

public class AnalizadorArchivos {

    private int txt;
    private int java;
    private int pdf;
    private int otros;

    public boolean rutaValida(String ruta) {
        File carpeta = new File(ruta);
        return carpeta.exists() && carpeta.isDirectory();
    }

    public void reiniciarConteo() {
        txt = 0;
        java = 0;
        pdf = 0;
        otros = 0;
    }

    public int getTxt() {
        return txt;
    }

    public int getJava() {
        return java;
    }

    public int getPdf() {
        return pdf;
    }

    public int getOtros() {
        return otros;
    }
}
