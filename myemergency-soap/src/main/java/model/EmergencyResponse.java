package model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "emergencyResponse")
public class EmergencyResponse {
    private String requestId;
    private String serviceType;
    private String status;
    private String message;

    // Constructeur vide obligatoire pour JAXB
    public EmergencyResponse() {
    }

    public EmergencyResponse(String requestId, String serviceType, String status, String message) {
        this.requestId = requestId;
        this.serviceType = serviceType;
        this.status = status;
        this.message = message;
    }

    @XmlElement
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    @XmlElement
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    @XmlElement
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @XmlElement
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
