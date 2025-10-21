package ees.etg.dam.fich;

import java.io.RandomAccessFile;

public class Main_JoseAntonioSanchaChausal {

    public static void main(String[] args) throws Exception {
        // Datos que se guardan en el archivo "musica.dat"
        int[] musica = {1, 2, 3, 4, 5}; // Identificador de cada canción
        String[] nombre = {"Luis Miguel", "Selena Quintanilla", "P-Square", "Gerorge Michael", "PAPA BEAR"};
        String[] cancion = {"Todo por su amor", "El chico del apartamento 512", "E No Easy", "Carless Whisper", "When the Rain Begins to Fall"};
        Float[] reproducciones = {6000000000f, 3440000f, 23949322f, 2131345221f, 300024322f};
        String[] album = {"Nada es Igual", "Amor Prohibido", "Danger", "Ladies & Gentlemen", "Whats my Name"};

        // Se crea el archivo "musica.dat" en modo lectura y escritura
        RandomAccessFile random = new RandomAccessFile("musica.dat", "rw");

        // StringBuffer para crear cadenas
        StringBuffer sb = null;

        // Se recorre cada canción
        for (int i = 0; i < musica.length; i++) {
            // Escribe el nombre de la canción
            random.writeInt(musica[i]);

            // Escribe el nombre del cantante 
            sb = new StringBuffer(nombre[i]);
            sb.setLength(10); // MIra que tenga 10 caracteres
            random.writeChars(sb.toString()); // Escribe los caracteres en el archivo

            // Escribe el nombre de la canción 
            sb = new StringBuffer(cancion[i]);
            sb.setLength(10);
            random.writeChars(sb.toString());

            // Escribe el numero de reproducciones
            random.writeFloat(reproducciones[i]);

            // Escribe el nombre del album
            sb = new StringBuffer(album[i]);
            sb.setLength(10);
            random.writeChars(sb.toString());
        }

        // Se cierra el archivo
        random.close();
    }
}
