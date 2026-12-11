package serveur;

import jakarta.xml.ws.Endpoint;
import service.EmergencyGatewayWS;

//Publie le Gateway comme service SOAP avec Endpoint.publish 
public class ServeurSOAP {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        String url = "http://" + host + ":8686/EmergencyGateway";
        Endpoint.publish(url, new EmergencyGatewayWS());
        System.out.println("[SERVER] Service SOAP publié à : " + url);
        System.out.println("[SERVER] WSDL : " + url + "?wsdl");
        System.out.println("[SERVER] XSD  : " + url + "?xsd=1");
    }
}
