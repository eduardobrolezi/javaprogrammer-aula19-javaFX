module br.com.aula.impacta.javafx.ultimateclassjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens br.com.aula.impacta.javafx.ultimateclassjavafx to javafx.fxml;
    exports br.com.aula.impacta.javafx.ultimateclassjavafx;
}