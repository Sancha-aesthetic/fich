package ees.etg.dam.fich;

import java.io.File;
import java.io.FileOutputStream;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

public class TransformarXML_JoseAntonioSanchaChausal {

    public static void main(String[] args) throws Exception {

        // Nombre del archivo XSL
        String musicaEstilo = "musica.xsl";

        // Archivo XML
        String datosMusica = "musica.xml";

        // Archivo HTML
        File pagHTML = new File("musica.html");

        // Salida hacia el archivo HTML
        FileOutputStream os = new FileOutputStream(pagHTML);

        // Se crean los objetos Source
        Source estilos = new StreamSource(musicaEstilo);
        Source datos = new StreamSource(datosMusica);    // Contiene los datos XML

        // Se define el destino
        Result result = new StreamResult(os);

        try {
            Transformer transformer = TransformerFactory.newInstance().newTransformer(estilos);
            transformer.transform(datos, result);

        } catch (TransformerException e1) {
            // Error por si falla
            System.err.println("Error: " + e1);
        } catch (Exception e2) {
            // Error 2 por si falla de otra forma menos especifica
            System.err.println("Error: " + e2);
        }

        // Cierra la salida
        os.close();
    }
}
