package ees.etg.dam.fich;

import java.io.File;
import java.io.RandomAccessFile;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

public class CrearFichXML_JoseAntonioSanchaChausal {

    public static void main(String[] args) throws Exception {
        // Se abre el archivo binario "musica.dat" para leerlo
        File fichero = new File("musica.dat");
        RandomAccessFile random = new RandomAccessFile(fichero, "r");

        // Variables para guardar los datos de cada registro
        int musica, lugar = 0;            // 'musica' entero, 'lugar' indica la posición dentro del archivo
        float reproducciones;             // Numero de reproducciones loat
        char[] nombre = new char[10];     // Nombre del artista (10 caracteres)
        char[] album = new char[10];      // Nombre del album (10 caracteres)
        char[] cancion = new char[10];    // Titulo de la cancion (10 caracteres)
        char aux;                         // Variable auxiliar para leer caracteres

        // Crear un documento XML en DOM
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            DOMImplementation implementation = builder.getDOMImplementation();      // Implementación DOM
            Document document = (Document) implementation.createDocument(null, "Empleados", null);// Creacion documento XML 

            document.setXmlVersion("1.0"); // Versión del XML

            // Bucle  para leer todos los registros del archivo.dat
            for (;;) {
                random.seek(lugar);             // Situa el puntero en lugar
                musica = random.readInt();      // Lee el número 

                // Lee el nombre
                for (int i = 0; i < nombre.length; i++) {
                    aux = random.readChar();
                    nombre[i] = aux;
                }
                String nombre3 = new String(nombre);  // Convierte el char a String

                // Lee el numero de reproducciones
                reproducciones = random.readFloat();

                // Lee el nombre de la cancion
                for (int i = 0; i < cancion.length; i++) {
                    aux = random.readChar();
                    cancion[i] = aux;
                }
                String cancion3 = new String(cancion);

                // Lee el nombre del album
                for (int i = 0; i < album.length; i++) {
                    aux = random.readChar();
                    album[i] = aux;
                }
                String album3 = new String(album);

                // Crea el elemento "musica" dentro del XML
                Element raiz = document.createElement("musica");
                document.getDocumentElement().appendChild(raiz);

                // Crea los elementos y añade los valores al XML
                CrearElemento("musica", Integer.toString(musica), raiz, document);
                CrearElemento("nombre", nombre3.trim(), raiz, document);
                CrearElemento("cancion", cancion3.trim(), raiz, document);
                CrearElemento("reproducciones", Float.toString(reproducciones), raiz, document);
                CrearElemento("album", album3.trim(), raiz, document);

                // Calcula la posición del siguiente registro
                lugar = lugar + 68;

                // Si se ha llegado al final acaba el bucle
                if (random.getFilePointer() == random.length()) {
                    break;
                }
            }

            // Transforma el documento DOM en un archivo XML 
            Source source = new DOMSource(document);
            Result result = new StreamResult(new java.io.File("musica.xml"));
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.transform(source, result);

            // Muestra el XML generado por consola
            Result console = new StreamResult(System.out);
            transformer.transform(source, console);

        } catch (ParserConfigurationException | TransformerException e) {
            // Si ocurre un error en la creación o transformación del XML, no hace nada (aunque sería mejor mostrar un mensaje)
            System.out.println("");
        }

        // Cierra el archivo
        random.close();
    }

    // Metodo para crear elementos dentro del XML
    public static void CrearElemento(String datoEmple, String valor, Element raiz, Document document) {
        Element elem = document.createElement(datoEmple); // Crea una etiqueta <datoEmple>
        Text text = document.createTextNode(valor);        // Crea el texto interior
        raiz.appendChild(elem);                            // Añade la etiqueta al elemento raíz
        elem.appendChild(text);                            // Añade el texto dentro de la etiqueta
    }
}
