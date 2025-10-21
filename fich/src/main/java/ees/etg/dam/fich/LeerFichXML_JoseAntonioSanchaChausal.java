package ees.etg.dam.fich;

import java.io.IOException;
import java.util.jar.Attributes;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class LeerFichXML_JoseAntonioSanchaChausal {

    public static void main(String[] args) throws Exception {
        try {
            // Se crea una fabrica de parsers SAX
            SAXParserFactory factory = SAXParserFactory.newInstance();

            // A partir de la fabrica, se obtiene un objeto SAXParser
            SAXParser parser = factory.newSAXParser();

            GestionContenido gestor = new GestionContenido();

            //Indicamos el archivo XML que se va a analizar
            parser.parse("musica.xml", gestor);

        } catch (ParserConfigurationException | SAXException | IOException ex) {
            // Si ocurre un error en la lectura del archivo, se muestra un mensaje
            System.out.println(ex.getMessage());
        }
    }

    // Clase interna que gestiona los eventos que ocurren durante el análisis del XML
    private static class GestionContenido extends DefaultHandler {

        // Constructor
        public GestionContenido() {
            super();
        }

        // Metodo que se ejecuta al iniciar el documento XML
        public void startDocument() {
            System.out.println("Comienzo del documento XML");
        }

        // Metodo que se ejecuta al finalizar el documento XML
        public void endDocument() {
            System.out.println("Fin del documento XML");
        }

        public void startElement(String uri, String nombre, String nombreC, Attributes atrbs) {
            System.out.println("\t Principio elemento: " + nombreC);
        }

        public void endElement(String uri, String nombre, String nombreC) {
            System.out.println("\t Fin elemento: " + nombreC);
        }

        public void characters(char[] ch, int inicio, int longitud) {
            // Se crea una cadena con el texto encontrado
            String car = new String(ch, inicio, longitud);

            // Se eliminan los tabuladores y saltos de linea
            car = car.replaceAll("[\t\n]", "");

            // Se imprime el texto 
            System.out.println("\t\t" + car);
        }
    }
}
