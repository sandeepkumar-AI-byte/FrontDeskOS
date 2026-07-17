public abstract class Service {

    private String serviceName;
    private String serviceCode;

    public Service(String serviceName, String serviceCode) {
        this.serviceName = serviceName;
        this.serviceCode = serviceCode;
    }


    public abstract void processRequest(Visitor visitor);

    public void displayServiceInfo() {
        System.out.println("Service: " + serviceName + " [" + serviceCode + "]");
    }

    public String getServiceName() { return serviceName; }
    public String getServiceCode() { return serviceCode; }
}
