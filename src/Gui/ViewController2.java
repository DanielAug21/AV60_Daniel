package Gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ViewController2 {

    @FXML
    private Rectangle mySquare; // Quadrado no FXML

    @FXML
    private AnchorPane root; // AnchorPane principal no FXML

    private double x;
    private double y;

    private Stage stage;
    private Scene scene;

    // ==== Movimentação do quadrado ====
    @FXML
    public void Left(ActionEvent e) {
        x -= 10;
        mySquare.setX(x);
    }

    @FXML
    public void Right(ActionEvent e) {
        x += 10;
        mySquare.setX(x);
    }

    @FXML
    public void Top(ActionEvent e) {
        y -= 10;
        mySquare.setY(y);
    }

    @FXML
    public void Bottom(ActionEvent e) {
        y += 10;
        mySquare.setY(y);
    }

    // ==== Troca de cenas ====
    public void switchScene1(ActionEvent e) throws IOException {
        Parent parent = FXMLLoader.load(getClass().getResource("View.fxml"));
        stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

    public void switchScene2(ActionEvent e) throws IOException {
        Parent parent = FXMLLoader.load(getClass().getResource("View2.fxml"));
        stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

    public void switchScene3(ActionEvent e) throws IOException {
        Parent parent = FXMLLoader.load(getClass().getResource("View3.fxml"));
        stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

    public void switchScene4(ActionEvent e) throws IOException {
        Parent parent = FXMLLoader.load(getClass().getResource("View4.fxml"));
        stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        scene = new Scene(parent);
        stage.setScene(scene);
        stage.show();
    }

    // ==== Inicialização e estilo ====
    @FXML
    public void initialize() {
        if (root != null) {
            root.setStyle("-fx-background-color: linear-gradient(to bottom right, #ffffff, #e7dbff);");
        }

        if (mySquare != null) {
            x = mySquare.getX();
            y = mySquare.getY();
        }

        DropShadow defaultShadow = new DropShadow(5, Color.rgb(122, 0, 255, 0.4));
        DropShadow clickShadow = new DropShadow(15, Color.rgb(180, 140, 255, 0.8));

        if (root != null) {
            root.lookupAll(".button").forEach(node -> {
                if (node instanceof Button btn) {
                    btn.setStyle(
                        "-fx-background-color: #7a00ff; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 10; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand;"
                    );
                    btn.setEffect(defaultShadow);

                    btn.addEventHandler(MouseEvent.MOUSE_PRESSED, ev -> {
                        btn.setEffect(clickShadow);
                        btn.setScaleX(1.08);
                        btn.setScaleY(1.08);
                        btn.setStyle(
                            "-fx-background-color: #b580ff; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-size: 14px; " +
                            "-fx-background-radius: 10; " +
                            "-fx-font-weight: bold; " +
                            "-fx-cursor: hand;"
                        );
                    });

                    btn.addEventHandler(MouseEvent.MOUSE_RELEASED, ev -> {
                        btn.setEffect(defaultShadow);
                        btn.setScaleX(1.0);
                        btn.setScaleY(1.0);
                        btn.setStyle(
                            "-fx-background-color: #7a00ff; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-size: 14px; " +
                            "-fx-background-radius: 10; " +
                            "-fx-font-weight: bold; " +
                            "-fx-cursor: hand;"
                        );
                    });
                }
            });
        }
    }
}
