package com.mycompany.jogodobalacobaco;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class SelecaoHistoriaController {

    @FXML private Button Voltar;
    @FXML private Button personagem1;
    @FXML private Button personagem2;
    @FXML private Button personagem3;
    @FXML private Button personagem4;
    @FXML private Button personagem5;
    @FXML private Button personagem6;
   
    @FXML
    private void initialize() {
        configurarHover(Voltar);

    }
        private void configurarHover(Button botao) {
        String estiloNormal =
            "-fx-background-color: rgba(0,0,0,0.45);" +
            "-fx-border-color: rgba(255,255,255,0.35);" +
            "-fx-border-width: 1.5px;" +
            "-fx-border-radius: 8px;" +
            "-fx-background-radius: 8px;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;";

        String estiloHover =
            "-fx-background-color: rgba(70,130,180,0.85);" +
            "-fx-border-color: rgba(255,255,255,0.9);" +
            "-fx-border-width: 1.5px;" +
            "-fx-border-radius: 8px;" +
            "-fx-background-radius: 8px;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;";

        botao.setStyle(estiloNormal);

        DropShadow sombraNormal = new DropShadow(6, Color.rgb(0, 0, 0, 0.4));
        DropShadow sombraHover = new DropShadow(12, Color.rgb(70, 130, 180, 0.7));
        botao.setEffect(sombraNormal);

        botao.setOnMouseEntered((MouseEvent e) -> {
            botao.setStyle(estiloHover);
            botao.setScaleX(1.12);
            botao.setScaleY(1.12);
            botao.setEffect(sombraHover);
        });

        botao.setOnMouseExited((MouseEvent e) -> {
            botao.setStyle(estiloNormal);
            botao.setScaleX(1.0);
            botao.setScaleY(1.0);
            botao.setEffect(sombraNormal);
        });
    }
    
    @FXML
    private void voltarAoMenu() throws IOException {
        App.setRoot("menu");
    }
    
    @FXML
    private void escolherPersonagem1() {
        System.out.println("Escolheu: " + personagem1.getText() + " | Mundo: " + App.getMundoSelecionado());
    }

    @FXML
    private void escolherPersonagem2() {
        System.out.println("Escolheu: " + personagem2.getText() + " | Mundo: " + App.getMundoSelecionado());
    }

    @FXML
    private void escolherPersonagem3() {
        System.out.println("Escolheu: " + personagem3.getText() + " | Mundo: " + App.getMundoSelecionado());
    }
    @FXML
    private void escolherPersonagem4() {
        System.out.println("Escolheu: " + personagem1.getText() + " | Mundo: " + App.getMundoSelecionado());
    }

    @FXML
    private void escolherPersonagem5() {
        System.out.println("Escolheu: " + personagem2.getText() + " | Mundo: " + App.getMundoSelecionado());
    }

    @FXML
    private void escolherPersonagem6() {
        System.out.println("Escolheu: " + personagem3.getText() + " | Mundo: " + App.getMundoSelecionado());
    }

}