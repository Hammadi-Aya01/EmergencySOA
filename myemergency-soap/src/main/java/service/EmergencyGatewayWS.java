package service;

import jakarta.jws.WebService;
import metier.GatewayMetier;
import metier.UrgenceInvalideException;
import model.EmergencyResponse;


@WebService(endpointInterface = "service.IEmergencyGatewayWS",
        serviceName = "EmergencyGatewayWS",
        portName = "EmergencyGatewayPort",
        targetNamespace = "http://service/")
public class EmergencyGatewayWS implements IEmergencyGatewayWS {

    private final GatewayMetier gateway = new GatewayMetier();

    @Override
    public EmergencyResponse submitEmergency(String description, String location, int priority)
            throws UrgenceInvalideException {
        return gateway.submitEmergency(description, location, priority);
    }

    @Override
    public String getServiceStatus(String serviceType) throws UrgenceInvalideException {
        return gateway.getServiceStatus(serviceType);
    }

    @Override
    public int getTotalRequestsHandled() {
        return gateway.getTotalRequestsHandled();
    }
}
