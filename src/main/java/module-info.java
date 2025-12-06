module mainpackage.newspaperprintonline {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;

    opens mainpackage.newspaperprintonline to javafx.fxml;
    exports mainpackage.newspaperprintonline;

    opens Mafin.Photographer to javafx.fxml;
    exports Mafin.Photographer;

    opens Mafin.Reader to javafx.fxml;
    exports Mafin.Reader;

    opens Samiha.Journalist to javafx.fxml;
    exports Samiha.Journalist;

    opens Samiha.Editor to javafx.fxml;
    exports Samiha.Editor;
}
