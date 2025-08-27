module PersonalFinancialManagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires fontawesomefx; // Nếu bạn đang sử dụng fontawesomefx
    
    opens application to javafx.fxml;
    exports application;
}
