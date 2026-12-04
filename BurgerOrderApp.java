import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BurgerOrderApp extends Application {

    public Burger currentBurger;

    public VBox pane;
    public Label msgLabel;
    public Label listLabel;
    public TextField qtyField;
    public TextArea totalArea;

    public VBox pane1;
    public VBox pane2;
    public VBox pane3;
    public VBox pane4;

    @Override
    public void start(Stage stage) {
        msgLabel = new Label("choose burger");
        makePane1();
        makePane2();
        makePane3();
        makePane4();

        pane = new VBox(2);
        pane.getChildren().addAll(pane1, msgLabel);

        Scene scene = new Scene(pane, 500, 250);
        stage.setTitle("ur Fkgburger");
        stage.setScene(scene);
        stage.show();
    }

    public void makePane1() {
        Button b1 = new Button("Bomb");
        Button b2 = new Button("Chicken");
        Button b3 = new Button("Fish");

        b1.setOnAction(e -> pickBurger("Bomb Burger"));
        b2.setOnAction(e -> pickBurger("Chicken Burger"));
        b3.setOnAction(e -> pickBurger("Fish Burger"));

        HBox row = new HBox(2, b1, b2, b3);
        pane1 = new VBox(2, new Label("1 burger"), row);
    }

    public void makePane2() {
        Ingredient veg = new Ingredient("Veg", 0.80, 10, "Veg", false);
        Ingredient cheese = new Ingredient("Cheese", 1.50, 110, "Dairy", false);
        Ingredient tomato = new Ingredient("Tomato", 0.90, 15, "Veg", false);
        Ingredient chili = new Ingredient("Chili", 0.60, 10, "Topping", false);
        Ingredient mayo = new Ingredient("Mayo", 0.70, 90, "Sauce", false);
        Ingredient onion = new Ingredient("Onion", 0.70, 20, "Veg", false);

        Button btnVeg = new Button("veg");
        Button btnCheese = new Button("chess");
        Button btnTomato = new Button("tomato");
        Button btnChili = new Button("cili");
        Button btnMayo = new Button("mayo");
        Button btnOnion = new Button("onion");
        Button btnDone = new Button("done");

        btnVeg.setOnAction(e -> clickIngredient(veg));
        btnCheese.setOnAction(e -> clickIngredient(cheese));
        btnTomato.setOnAction(e -> clickIngredient(tomato));
        btnChili.setOnAction(e -> clickIngredient(chili));
        btnMayo.setOnAction(e -> clickIngredient(mayo));
        btnOnion.setOnAction(e -> clickIngredient(onion));

        btnDone.setOnAction(e -> {
            pane.getChildren().setAll(pane3, msgLabel);
            msgLabel.setText("enter 1-5");
        });

        listLabel = new Label("now: ");
        HBox row1 = new HBox(2, btnVeg, btnCheese, btnTomato);
        HBox row2 = new HBox(2, btnChili, btnMayo, btnOnion);
        pane2 = new VBox(2, new Label("2 add/remove"), row1, row2, listLabel, btnDone);
    }

    public void makePane3() {
        qtyField = new TextField("1");
        qtyField.setPrefWidth(40);

        Button calcBtn = new Button("ok");
        calcBtn.setOnAction(e -> calcOrder());
        qtyField.setOnAction(e -> calcOrder());

        HBox row = new HBox(2, new Label("qty 1-5:"), qtyField, calcBtn);
        pane3 = new VBox(2, new Label("3 quantity"), row);
    }

    public void makePane4() {
        totalArea = new TextArea();
        totalArea.setEditable(false);
        totalArea.setPrefHeight(130);
        pane4 = new VBox(2, new Label("4 total"), totalArea);
    }

    public void pickBurger(String type) {
        currentBurger = Burger.createStandardBurger(type);
        refreshListLabel();
        pane.getChildren().setAll(pane2, msgLabel);
        msgLabel.setText("picked " + type);
    }

    public void clickIngredient(Ingredient ing) {
        if (currentBurger == null) {
            msgLabel.setText("pick burger first");
            return;
        }
        if (currentBurger.hasIngredient(ing)) {
            msgLabel.setText(currentBurger.removeIngredient(ing));
        } else {
            if (currentBurger.addIngredient(ing)) {
                msgLabel.setText("added " + ing.getName());
            } else {
                msgLabel.setText("already got");
            }
        }
        refreshListLabel();
    }

    public void calcOrder() {
        if (currentBurger == null) {
            msgLabel.setText("pick burger first");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(qtyField.getText().trim());
        } catch (Exception ex) {
            msgLabel.setText("wrong number");
            return;
        }

        if (qty < 1 || qty > 5) {
            msgLabel.setText("only 1 to 5");
            return;
        }

        double totalPrice = currentBurger.calculateTotalPrice()*qty;
        int totalCal = currentBurger.calculateTotalCalories()*qty;

        String out = currentBurger.getBurgerInfo()
                +"qty:"+qty+"\n"
                +"= RM"+String.format("%.2f", totalPrice)+"\n"
                +"cal:"+totalCal+" kcal";

        totalArea.setText(out);
        pane.getChildren().setAll(pane4, msgLabel);
        msgLabel.setText("done");
    }

    public void refreshListLabel() {
        if (currentBurger == null) {
            listLabel.setText("now:");
            return;
        }
        String text = "";
        for (Ingredient i : currentBurger.getIngredients()) {
            if (!text.isEmpty()) {
                text += ", ";
            }
            text += i.getName();
            if (i.isRequired()) {
                text += "(req)";
            }
        }
        listLabel.setText("now:" + text);
    }

    public static void main(String[] args) {
        launch(args);
    }
}