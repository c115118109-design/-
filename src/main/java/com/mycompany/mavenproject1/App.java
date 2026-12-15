package com.mycompany.mavenproject1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Label lblUnits = new Label("用電度數：");
        TextField txtUnits = new TextField();
        txtUnits.setPromptText("請輸入整數度數");

        Button btnCalc = new Button("計算");
        Label lblResult = new Label("請輸入度數後按計算");
        lblResult.getStyleClass().add("result-label");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        grid.add(lblUnits, 0, 0);
        grid.add(txtUnits, 1, 0);
        grid.add(btnCalc, 1, 1);
        grid.add(lblResult, 0, 2, 2, 1);

        Bill bill = new Bill();

        btnCalc.setOnAction(e -> {
            try {
                int units = Integer.parseInt(txtUnits.getText().trim());
                if (units < 0) {
                    lblResult.setText("度數不能為負數！");
                    return;
                }
                bill.setUnits(units);
                int fee = bill.getFee();
                lblResult.setText("本期電費：" + fee + " 元");
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入正確的整數數字！");
            }
        });

        Scene scene = new Scene(grid, 350, 220);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("電費計算器");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}