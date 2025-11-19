import javafx.beans.property.SimpleStringProperty;

public class ServiceContact {

    private SimpleStringProperty serviceName;
    private SimpleStringProperty typeName;
    private SimpleStringProperty phone;
    private SimpleStringProperty city;

    public ServiceContact(String serviceName, String typeName, String phone, String city) {
        this.serviceName = new SimpleStringProperty(serviceName);
        this.typeName = new SimpleStringProperty(typeName);
        this.phone = new SimpleStringProperty(phone);
        this.city = new SimpleStringProperty(city);
    }

    public SimpleStringProperty serviceNameProperty() { return serviceName; }
    public SimpleStringProperty typeNameProperty() { return typeName; }
    public SimpleStringProperty phoneProperty() { return phone; }
    public SimpleStringProperty cityProperty() { return city; }
}
