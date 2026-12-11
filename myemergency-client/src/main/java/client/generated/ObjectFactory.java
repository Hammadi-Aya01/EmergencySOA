
package client.generated;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the client.generated package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _UrgenceInvalideException_QNAME = new QName("http://service/", "UrgenceInvalideException");
    private static final QName _EmergencyResponse_QNAME = new QName("http://service/", "emergencyResponse");
    private static final QName _GetServiceStatus_QNAME = new QName("http://service/", "getServiceStatus");
    private static final QName _GetServiceStatusResponse_QNAME = new QName("http://service/", "getServiceStatusResponse");
    private static final QName _GetTotalRequestsHandled_QNAME = new QName("http://service/", "getTotalRequestsHandled");
    private static final QName _GetTotalRequestsHandledResponse_QNAME = new QName("http://service/", "getTotalRequestsHandledResponse");
    private static final QName _SubmitEmergency_QNAME = new QName("http://service/", "submitEmergency");
    private static final QName _SubmitEmergencyResponse_QNAME = new QName("http://service/", "submitEmergencyResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: client.generated
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link UrgenceInvalideException }
     * 
     * @return
     *     the new instance of {@link UrgenceInvalideException }
     */
    public UrgenceInvalideException createUrgenceInvalideException() {
        return new UrgenceInvalideException();
    }

    /**
     * Create an instance of {@link EmergencyResponse }
     * 
     * @return
     *     the new instance of {@link EmergencyResponse }
     */
    public EmergencyResponse createEmergencyResponse() {
        return new EmergencyResponse();
    }

    /**
     * Create an instance of {@link GetServiceStatus }
     * 
     * @return
     *     the new instance of {@link GetServiceStatus }
     */
    public GetServiceStatus createGetServiceStatus() {
        return new GetServiceStatus();
    }

    /**
     * Create an instance of {@link GetServiceStatusResponse }
     * 
     * @return
     *     the new instance of {@link GetServiceStatusResponse }
     */
    public GetServiceStatusResponse createGetServiceStatusResponse() {
        return new GetServiceStatusResponse();
    }

    /**
     * Create an instance of {@link GetTotalRequestsHandled }
     * 
     * @return
     *     the new instance of {@link GetTotalRequestsHandled }
     */
    public GetTotalRequestsHandled createGetTotalRequestsHandled() {
        return new GetTotalRequestsHandled();
    }

    /**
     * Create an instance of {@link GetTotalRequestsHandledResponse }
     * 
     * @return
     *     the new instance of {@link GetTotalRequestsHandledResponse }
     */
    public GetTotalRequestsHandledResponse createGetTotalRequestsHandledResponse() {
        return new GetTotalRequestsHandledResponse();
    }

    /**
     * Create an instance of {@link SubmitEmergency }
     * 
     * @return
     *     the new instance of {@link SubmitEmergency }
     */
    public SubmitEmergency createSubmitEmergency() {
        return new SubmitEmergency();
    }

    /**
     * Create an instance of {@link SubmitEmergencyResponse }
     * 
     * @return
     *     the new instance of {@link SubmitEmergencyResponse }
     */
    public SubmitEmergencyResponse createSubmitEmergencyResponse() {
        return new SubmitEmergencyResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UrgenceInvalideException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UrgenceInvalideException }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "UrgenceInvalideException")
    public JAXBElement<UrgenceInvalideException> createUrgenceInvalideException(UrgenceInvalideException value) {
        return new JAXBElement<>(_UrgenceInvalideException_QNAME, UrgenceInvalideException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EmergencyResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EmergencyResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "emergencyResponse")
    public JAXBElement<EmergencyResponse> createEmergencyResponse(EmergencyResponse value) {
        return new JAXBElement<>(_EmergencyResponse_QNAME, EmergencyResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetServiceStatus }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetServiceStatus }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "getServiceStatus")
    public JAXBElement<GetServiceStatus> createGetServiceStatus(GetServiceStatus value) {
        return new JAXBElement<>(_GetServiceStatus_QNAME, GetServiceStatus.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetServiceStatusResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetServiceStatusResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "getServiceStatusResponse")
    public JAXBElement<GetServiceStatusResponse> createGetServiceStatusResponse(GetServiceStatusResponse value) {
        return new JAXBElement<>(_GetServiceStatusResponse_QNAME, GetServiceStatusResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetTotalRequestsHandled }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetTotalRequestsHandled }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "getTotalRequestsHandled")
    public JAXBElement<GetTotalRequestsHandled> createGetTotalRequestsHandled(GetTotalRequestsHandled value) {
        return new JAXBElement<>(_GetTotalRequestsHandled_QNAME, GetTotalRequestsHandled.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetTotalRequestsHandledResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetTotalRequestsHandledResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "getTotalRequestsHandledResponse")
    public JAXBElement<GetTotalRequestsHandledResponse> createGetTotalRequestsHandledResponse(GetTotalRequestsHandledResponse value) {
        return new JAXBElement<>(_GetTotalRequestsHandledResponse_QNAME, GetTotalRequestsHandledResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SubmitEmergency }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SubmitEmergency }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "submitEmergency")
    public JAXBElement<SubmitEmergency> createSubmitEmergency(SubmitEmergency value) {
        return new JAXBElement<>(_SubmitEmergency_QNAME, SubmitEmergency.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SubmitEmergencyResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SubmitEmergencyResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service/", name = "submitEmergencyResponse")
    public JAXBElement<SubmitEmergencyResponse> createSubmitEmergencyResponse(SubmitEmergencyResponse value) {
        return new JAXBElement<>(_SubmitEmergencyResponse_QNAME, SubmitEmergencyResponse.class, null, value);
    }

}
