package view;

import application.CurrencyConverterController;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.util.ArrayList;

public class CurrencyConverterView extends Application {

    private CurrencyConverterController controller;
    private ChoiceBox<String> currencySelector1 = new ChoiceBox<>();
    private ChoiceBox<String> currencySelector2 = new ChoiceBox<>();
    private TextField field2 = new TextField();
    private TextField field1 = new TextField();
    private Label errorMessages = new Label();
    private Button convertButton = new Button("Convert");
    private Button openWindowButton = new Button("Add a new currency");

    private Label currencyNameLabel = new Label("Currency name: ");
    private Label currencyAbbLabel = new Label("Currency abbreviation: ");
    private Label currencyRateLabel = new Label("Currency rate to 1 eur: ");
    private TextField currencyName = new TextField();
    private TextField currencyAbb = new TextField();
    private TextField currencyRate = new TextField();
    private Label error2 = new Label();

    public void init() {
        this.controller = new CurrencyConverterController(this);
    }

    public void start(Stage stage) {

        BorderPane mainLayout = new BorderPane();
        HBox from = new HBox();
        HBox to = new HBox();
        VBox fromSelector = new VBox();
        VBox toSelector = new VBox();
        HBox selectors = new HBox();
        VBox instructions = new VBox();
        VBox buttonBox = new VBox();

        Label text = new Label("From the left selector, select the the currency you want to convert from." +
                "\nInsert the amount to convert into the field next to the selector." +
                "\nFrom the right selector, select the currency you want to convert to." +
                "\nClick the \"Convert\" button." +
                "\nThe converted amount is shown on the field next to the right selector." +
                "\nTo add a new currency, click the \"Add a new currency\" button.");
        Label instLabel = new Label("HOW TO CONVERT: ");
        Label fromLabel = new Label("Convert from: ");
        Label toLabel = new Label("Convert to: ");

        errorMessages.setId("error");
        instLabel.setId("instructions");

        instructions.getChildren().add(instLabel);
        instructions.getChildren().add(text);
        text.setTextAlignment(TextAlignment.CENTER);
        instructions.setAlignment(Pos.CENTER);

        field1.setAlignment(Pos.CENTER);
        field2.setAlignment(Pos.CENTER);

        currencySelector1.setOnMouseEntered(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                controller.showFromCurrencyName();
            }
        });

        currencySelector2.setOnMouseEntered(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                controller.showToCurrencyName();
            }
        });

        from.getChildren().add(currencySelector1);
        from.getChildren().add(field1);
        fromSelector.getChildren().add(fromLabel);
        fromSelector.getChildren().add(from);
        fromSelector.setAlignment(Pos.CENTER_LEFT);

        to.getChildren().add(field2);
        to.getChildren().add(currencySelector2);
        toSelector.getChildren().add(toLabel);
        toSelector.getChildren().add(to);
        toSelector.setAlignment(Pos.CENTER_RIGHT);

        selectors.getChildren().add(fromSelector);
        selectors.getChildren().add(toSelector);
        selectors.setAlignment(Pos.CENTER);

        openWindowButton.setId("openWindowButton");

        buttonBox.getChildren().add(convertButton);
        buttonBox.getChildren().add(openWindowButton);
        buttonBox.getChildren().add(errorMessages);
        buttonBox.setAlignment(Pos.CENTER);
        VBox.setMargin(openWindowButton, new Insets(5,0,10,0));
        convertButton.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent actionEvent) {
                    displayMessage("");
                    controller.doTheConversion();
            }
        });

        openWindowButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                displayMessage("");
                openNewWindow();
                currencyName.setText("");
                currencyAbb.setText("");
                currencyRate.setText("");
                error2.setText("");
                controller.getCurrencies();
            }
        });



        mainLayout.setTop(instructions);
        mainLayout.setCenter(selectors);
        mainLayout.setBottom(buttonBox);

        HBox.setMargin(fromSelector, new Insets(0, 2,0,0));
        HBox.setMargin(toSelector, new Insets(0, 0,0,2));

        BorderPane.setMargin(instructions, new Insets(20, 20, 20,20));
        BorderPane.setMargin(selectors, new Insets(10, 30, 20,30));
        BorderPane.setMargin(buttonBox, new Insets(5, 0, 20,0));

        Scene scene = new Scene(mainLayout);
        scene.getStylesheets().add("style.css");
        stage.setTitle("Currency converter");
        stage.setScene(scene);
        stage.show();
    }

    private void openNewWindow() {
        Stage stage2 = new Stage();

        VBox windowLayout = new VBox();
        HBox name = new HBox();
        HBox abb = new HBox();
        HBox rate = new HBox();

        currencyName.setPromptText("Give currency name");
        currencyName.getStyleClass().add("addField");
        currencyAbb.setPromptText("Give currency abbreviation");
        currencyAbb.getStyleClass().add("addField");
        currencyRate.setPromptText("Give currency rate to 1 EUR");
        currencyRate.getStyleClass().add("addField");

        Button addButton = new Button("Add");
        addButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    controller.addCurrency();
                    stage2.close();
                } catch (Exception e) {
                    showAddError(e.getMessage());
                }
            }
        });

        Label title2 = new Label("HOW TO ADD A NEW CURRENCY");
        title2.setId("addTitle");
        Label text2 = new Label("Give the following information about the currency:\n" +
                "   - Name: The official name of the currency\n" +
                "   - Abbreviation: The three letter code of the currency\n" +
                "   - Rate: The amount of one currency unit in EUROS (e.g. 1 USD to EUR = 0.85)\n" +
                "Insert the information into the given fields.\n" +
                "Click the \"Add\" button.\n" +
                "The window will close if the currency is successfully added to the database.");
        text2.setTextAlignment(TextAlignment.CENTER);

        name.getChildren().addAll(currencyNameLabel, currencyName);
        name.setAlignment(Pos.CENTER);
        abb.getChildren().addAll(currencyAbbLabel, currencyAbb);
        abb.setAlignment(Pos.CENTER);
        rate.getChildren().addAll(currencyRateLabel, currencyRate);
        rate.setAlignment(Pos.CENTER);

        error2.setId("error2");

        windowLayout.getChildren().addAll(title2, text2, name, abb, rate, addButton, error2);
        VBox.setMargin(title2, new Insets(20, 20, 10, 20));
        VBox.setMargin(text2, new Insets(5, 20, 20, 20));
        VBox.setMargin(name, new Insets(0, 20, 10, 20));
        VBox.setMargin(abb, new Insets(0, 20, 10, 20));
        VBox.setMargin(rate, new Insets(0, 20, 20, 20));
        VBox.setMargin(addButton, new Insets(5, 20, 5, 20));
        VBox.setMargin(error2, new Insets(0, 20, 20, 20));

        windowLayout.setAlignment(Pos.CENTER);

        Scene scene2 = new Scene(windowLayout);
        scene2.getStylesheets().add("/style.css");
        stage2.setScene(scene2);
        stage2.setTitle("Currency Converter - Add a new currency");
        stage2.showAndWait();
    }

    public void displayMessage(String text) {
        errorMessages.setText(text);
    }

    public void disableConvertButton() {
        convertButton.setDisable(true);
    }

    public void setTooltipForSelector1(String name){
        Tooltip namePopUp = new Tooltip(name);
        currencySelector1.setTooltip(namePopUp);
    }

    public void setTooltipForSelector2(String name){
        Tooltip namePopUp = new Tooltip(name);
        currencySelector2.setTooltip(namePopUp);
    }

    public void setTextInField2(String text) {
        this.field2.setText(text);
    }

    public void updateChoiceBoxes(ArrayList<String> items) {
        currencySelector1.getItems().clear();
        currencySelector2.getItems().clear();
        currencySelector1.getItems().addAll(items);
        currencySelector2.getItems().addAll(items);
    }

    public String getFromCurrency() {
        return this.currencySelector1.getValue();
    }

    public String getToCurrency() {
        return this.currencySelector2.getValue();
    }

    public String getAmount() {
            return this.field1.getText();
    }

    public String getCurrencyName() {
        return this.currencyName.getText();
    }

    public String getCurrencyAbbreviation() {
        return this.currencyAbb.getText();
    }

    public String getCurrencyRate() {
            return this.currencyRate.getText();
    }

    public void showAddError(String error) {
        error2.setText(error);
    }
}
