
package client.generated;

import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebEndpoint;
import jakarta.xml.ws.WebServiceClient;
import jakarta.xml.ws.WebServiceException;
import jakarta.xml.ws.WebServiceFeature;

@WebServiceClient(name = "EmergencyGatewayWS", targetNamespace = "http://service/", wsdlLocation = "http://localhost:8686/EmergencyGateway?wsdl")
public class EmergencyGatewayWS
    extends Service
{

    private static final URL EMERGENCYGATEWAYWS_WSDL_LOCATION;
    private static final WebServiceException EMERGENCYGATEWAYWS_EXCEPTION;
    private static final QName EMERGENCYGATEWAYWS_QNAME = new QName("http://service/", "EmergencyGatewayWS");

    static {
        URL url = null;
        WebServiceException e = null;
        try {
            url = new URL("http://localhost:8686/EmergencyGateway?wsdl");
        } catch (MalformedURLException ex) {
            e = new WebServiceException(ex);
        }
        EMERGENCYGATEWAYWS_WSDL_LOCATION = url;
        EMERGENCYGATEWAYWS_EXCEPTION = e;
    }

    public EmergencyGatewayWS() {
        super(__getWsdlLocation(), EMERGENCYGATEWAYWS_QNAME);
    }

    public EmergencyGatewayWS(WebServiceFeature... features) {
        super(__getWsdlLocation(), EMERGENCYGATEWAYWS_QNAME, features);
    }

    public EmergencyGatewayWS(URL wsdlLocation) {
        super(wsdlLocation, EMERGENCYGATEWAYWS_QNAME);
    }

    public EmergencyGatewayWS(URL wsdlLocation, WebServiceFeature... features) {
        super(wsdlLocation, EMERGENCYGATEWAYWS_QNAME, features);
    }

    public EmergencyGatewayWS(URL wsdlLocation, QName serviceName) {
        super(wsdlLocation, serviceName);
    }

    public EmergencyGatewayWS(URL wsdlLocation, QName serviceName, WebServiceFeature... features) {
        super(wsdlLocation, serviceName, features);
    }

    /**
     * 
     * @return
     *     returns IEmergencyGatewayWS
     */
    @WebEndpoint(name = "EmergencyGatewayPort")
    public IEmergencyGatewayWS getEmergencyGatewayPort() {
        return super.getPort(new QName("http://service/", "EmergencyGatewayPort"), IEmergencyGatewayWS.class);
    }

    // returns IEmergencyGatewayWS
    @WebEndpoint(name = "EmergencyGatewayPort")
    public IEmergencyGatewayWS getEmergencyGatewayPort(WebServiceFeature... features) {
        return super.getPort(new QName("http://service/", "EmergencyGatewayPort"), IEmergencyGatewayWS.class, features);
    }

    private static URL __getWsdlLocation() {
        if (EMERGENCYGATEWAYWS_EXCEPTION!= null) {
            throw EMERGENCYGATEWAYWS_EXCEPTION;
        }
        return EMERGENCYGATEWAYWS_WSDL_LOCATION;
    }

}
