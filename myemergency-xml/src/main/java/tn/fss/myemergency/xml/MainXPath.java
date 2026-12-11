package tn.fss.myemergency.xml;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.File;


public class MainXPath {

    private static final String XML_FILE = "src/main/resources/urgences.xml";
    private static final String XSD_FILE = "src/main/resources/urgences.xsd";

    public static void main(String[] args) throws Exception {
        // 1. Validation XML / XSD
        boolean valide = validerXML(XML_FILE, XSD_FILE);

        // 2. Requêtes XPath (seulement si le document est valide)
        if (valide) {
            interrogerXPath(XML_FILE);
        }
    }

    // ===================== 1. Validation XML / XSD =====================
    public static boolean validerXML(String xmlPath, String xsdPath) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsdPath));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File(xmlPath)));
            System.out.println("Le document XML est VALIDE par rapport au schéma XSD.");
            return true;
        } catch (SAXException e) {
            System.out.println("Le document XML est INVALIDE : " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            return false;
        }
    }

    // ===================== 2. Requêtes XPath =====================
    public static void interrogerXPath(String xmlPath) throws Exception {
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(new File(xmlPath));
        XPath xpath = XPathFactory.newInstance().newXPath();

        // Requête 1 : descriptions de toutes les urgences
        afficherListe(doc, xpath, "1) Toutes les urgences :",
                "/centraleUrgences/urgences/urgence/description/text()");

        // Requête 2 : urgences traitées par les pompiers (filtre sur un attribut)
        afficherListe(doc, xpath, "2) Urgences envoyées aux pompiers (FIRE) :",
                "/centraleUrgences/urgences/urgence[@service='FIRE']/localisation/text()");

        // Requête 3 : urgences critiques (priorité 1 à 3) pas encore terminées
        afficherListe(doc, xpath, "3) Urgences critiques non terminées :",
                "/centraleUrgences/urgences/urgence[@priorite <= 3 and @statut='DISPATCHED']/description/text()");

        // Requête 4 : mots-clés utilisés pour reconnaître une urgence POLICE
        afficherListe(doc, xpath, "4) Mots-clés du service POLICE :",
                "/centraleUrgences/services/service[@code='POLICE']/motsCles/motCle/text()");

        // Requête 5 : numéro du service qui a traité l'urgence EMG-3 (lien entre urgence et service)
        afficherListe(doc, xpath, "5) Numéro à appeler pour l'urgence EMG-3 :",
                "/centraleUrgences/services/service[@code = /centraleUrgences/urgences/urgence[@id='EMG-3']/@service]/@telephone");

        // Requête 6 : nombre d'urgences par service et priorité moyenne (fonctions count et sum)
        for (String code : new String[]{"AMBULANCE", "FIRE", "POLICE"}) {
            double nb = (Double) xpath.evaluate("count(/centraleUrgences/urgences/urgence[@service='" + code + "'])",
                    doc, XPathConstants.NUMBER);
            System.out.println("6) " + code + " : " + (int) nb + " urgence(s)");
        }
        double moyenne = (Double) xpath.evaluate(
                "sum(/centraleUrgences/urgences/urgence/@priorite) div count(/centraleUrgences/urgences/urgence)",
                doc, XPathConstants.NUMBER);
        System.out.println("   Priorité moyenne : " + moyenne);
    }

    private static void afficherListe(Document doc, XPath xpath, String titre, String expression) throws Exception {
        System.out.println(titre);
        NodeList resultats = (NodeList) xpath.evaluate(expression, doc, XPathConstants.NODESET);
        for (int i = 0; i < resultats.getLength(); i++) {
            System.out.println("   - " + resultats.item(i).getNodeValue());
        }
    }
}
