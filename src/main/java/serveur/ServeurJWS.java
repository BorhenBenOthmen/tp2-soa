package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8080/ws/calculatrice";
        System.out.println("Publication du service à l’adresse : " + url);
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Service publié avec succès !");
        System.out.println("WSDL disponible à : " + url + "?wsdl");
    }
}
