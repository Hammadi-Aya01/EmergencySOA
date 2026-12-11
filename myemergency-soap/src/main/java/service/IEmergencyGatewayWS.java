package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import metier.UrgenceInvalideException;
import model.EmergencyResponse;

@WebService(name = "IEmergencyGatewayWS", targetNamespace = "http://service/")
public interface IEmergencyGatewayWS {

    @WebMethod(operationName = "submitEmergency")
    EmergencyResponse submitEmergency(@WebParam(name = "description") String description,
                                      @WebParam(name = "location") String location,
                                      @WebParam(name = "priority") int priority)
            throws UrgenceInvalideException;

    @WebMethod(operationName = "getServiceStatus")
    String getServiceStatus(@WebParam(name = "serviceType") String serviceType)
            throws UrgenceInvalideException;

    @WebMethod(operationName = "getTotalRequestsHandled")
    int getTotalRequestsHandled();
}
