package ees.etg.dam.fich;

import java.io.RandomAccessFile;

public class ModifFIcheroMusica_JoseAntonioSanchaChausal {

    public static void main(String[] args) throws Exception {

        if (args.length < 5) {
            System.out.println("Datos incompletos");
            return; // Sale del programa
        }

        int musica1 = Integer.parseInt(args[0]);   // ID del registro
        String nombre1 = args[1];                  // Nuevo nombre del cantante
        String cancion1 = args[2];                 // Nueva cancion
        Float reproducciones1 = Float.parseFloat(args[3]); // Nuevas reproducciones 
        String album1 = args[4];                   // Nuevo album

        // Se abre el archivo "musica.dat" en el modo lectura y escritura
        RandomAccessFile random = new RandomAccessFile("musica.dat", "rw");

        // Calcula la posicion donde comienza el registro que se quiere modificar
        long lugar = (musica1 - 1) * 68;

        if (lugar >= random.length()) {
            System.out.println("No Existe");
            random.close();
        } else {
            // Se pone el puntero en el inicio del registro
            random.seek(lugar);

            // Se leen los datos actuales para enseñarlos
            int musica2 = random.readInt(); // ID actual

            // Lee el nombre 
            char[] nombre2 = new char[10];
            for (int i = 0; i < 10; i++) {
                nombre2[i] = random.readChar();
            }

            // Lee la cancion 
            char[] cancion2 = new char[10];
            for (int i = 0; i < 10; i++) {
                cancion2[i] = random.readChar();
            }

            // Lee las reproducciones
            float reproducciones2 = random.readFloat();

            // Lee el album 
            char[] album2 = new char[10];
            for (int i = 0; i < 10; i++) {
                album2[i] = random.readChar();
            }

            // Muestra en consola los datos 
            System.out.println("Musica anterior: " + musica2);
            System.out.println("Nombre anterior: " + new String(nombre2).trim());
            System.out.println("Canción anterior: " + new String(cancion2).trim());
            System.out.println("Reproducción anterior: " + reproducciones2);
            System.out.println("Album anterior: " + new String(album2).trim());

            // Pone otra vez el puntero al inicio del registro 
            random.seek(lugar);
            StringBuffer sb = null;

            // Escribe el ID nuevo
            random.writeInt(musica1);

            // Escribe el nombre nuevo
            sb = new StringBuffer(nombre1);
            sb.setLength(10);
            random.writeChars(sb.toString());

            // Escribe la canción nueva 
            sb = new StringBuffer(cancion1);
            sb.setLength(10);
            random.writeChars(sb.toString());

            random.writeFloat(reproducciones2);

            // Escribe el album nuevo
            sb = new StringBuffer(album1);
            sb.setLength(10);
            random.writeChars(sb.toString());

            // Muestra los nuevos datos
            System.out.println("\nRegistro actualizado correctamente:");
            System.out.println("Musica nueva: " + musica1);
            System.out.println("Nombre nuevo: " + nombre1);
            System.out.println("Canción nueva: " + cancion1);
            System.out.println("Reproducciones nuevas: " + reproducciones1);
            System.out.println("Album nuevo: " + album1);

            // Cierra el archivo
            random.close();
        }
    }
}
