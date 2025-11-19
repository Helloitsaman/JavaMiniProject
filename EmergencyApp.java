import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;
import java.util.*;

public class EmergencyApp extends Application {

    private TableView<ServiceRecord> table = new TableView<>();

    @Override
    public void start(Stage stage) {

        // --- Table Columns ---
        TableColumn<ServiceRecord, String> nameCol = new TableColumn<>("Service");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("serviceName"));

        TableColumn<ServiceRecord, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("typeName"));

        TableColumn<ServiceRecord, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));

        TableColumn<ServiceRecord, String> cityCol = new TableColumn<>("City");
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));

        TableColumn<ServiceRecord, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));

        TableColumn<ServiceRecord, String> hoursCol = new TableColumn<>("Hours");
        hoursCol.setCellValueFactory(new PropertyValueFactory<>("hours"));

        table.getColumns().addAll(nameCol, typeCol, addressCol, cityCol, phoneCol, hoursCol);

        Button loadBtn = new Button("Load Emergency Data");
        loadBtn.setOnAction(e -> loadData());

        VBox root = new VBox(10, loadBtn, table);
        root.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(root, 900, 500));
        stage.setTitle("Emergency Directory");
        stage.show();
    }

    // =======================
    // LOAD DATA FROM DATABASE
    // =======================
    private void loadData() {
        table.getItems().clear();

        String query =
                "SELECT s.ServiceName, st.TypeName, l.Address, l.City, " +
                "c.PhoneNo, a.Hours " +
                "FROM Service s " +
                "JOIN ServiceType st ON s.TypeID = st.TypeID " +
                "JOIN Location l ON s.LocationID = l.LocationID " +
                "JOIN Contact c ON c.ServiceID = s.ServiceID " +
                "JOIN Availability a ON a.ServiceID = s.ServiceID";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // IMPORTANT
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/emergency_dir",
                    "root",
                    ""  // <-- password if you have one
            );

            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                table.getItems().add(new ServiceRecord(
                        rs.getString("ServiceName"),
                        rs.getString("TypeName"),
                        rs.getString("Address"),
                        rs.getString("City"),
                        rs.getString("PhoneNo"),
                        rs.getString("Hours")
                ));
            }

            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ===========================
    // DATA CLASS FOR TABLEVIEW
    // ===========================
    public static class ServiceRecord {
        private String serviceName, typeName, address, city, phone, hours;

        public ServiceRecord(String serviceName, String typeName, String address,
                             String city, String phone, String hours) {
            this.serviceName = serviceName;
            this.typeName = typeName;
            this.address = address;
            this.city = city;
            this.phone = phone;
            this.hours = hours;
        }

        public String getServiceName() { return serviceName; }
        public String getTypeName() { return typeName; }
        public String getAddress() { return address; }
        public String getCity() { return city; }
        public String getPhone() { return phone; }
        public String getHours() { return hours; }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
