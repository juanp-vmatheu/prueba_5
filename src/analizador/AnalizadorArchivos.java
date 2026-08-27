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

    public void contarArchivos(File carpeta) {
        File[] archivos = carpeta.listFiles();
        if (archivos == null) {
            return;
        }
        for (File archivo : archivos) {
            if (archivo.isDirectory()) {
                contarArchivos(archivo);
            } else {
                clasificarArchivo(archivo.getName());
            }
        }
    }

    private void clasificarArchivo(String nombre) {
        String nombreMinuscula = nombre.toLowerCase();
        if (nombreMinuscula.endsWith(".txt")) {
            txt++;
        } else if (nombreMinuscula.endsWith(".java")) {
            java++;
        } else if (nombreMinuscula.endsWith(".pdf")) {
            pdf++;
        } else {
            otros++;
        }
    }

    public String buscarArchivos(File carpeta, String texto) {
        String resultado = "";
        File[] archivos = carpeta.listFiles();
        if (archivos == null) {
            return resultado;
        }
        String textoMinuscula = texto.toLowerCase();
        for (File archivo : archivos) {
            if (archivo.isDirectory()) {
                resultado = resultado + buscarArchivos(archivo, texto);
            } else if (archivo.getName().toLowerCase().contains(textoMinuscula)) {
                resultado = resultado + archivo.getAbsolutePath() + "\n";
            }
        }
        return resultado;
    }

    public String resumen() {
        String texto = "";
        texto = texto + "TXT: " + txt + " archivos\n";
        texto = texto + "JAVA: " + java + " archivos\n";
        texto = texto + "PDF: " + pdf + " archivos\n";
        texto = texto + "OTROS: " + otros + " archivos\n";
        return texto;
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
