package com.pm.lab10;

import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;

public class LottoSelection {
    // GridPane layout
    private GridPane grid = new GridPane();

    // Labels
    private Label minLabel = new Label("Minimum number:");
    private Label maxLabel = new Label("Maximum number:");
    private Label qtyLabel = new Label("Quantity of balls:");

    // Spinners with numeric values
    private Spinner<Integer> minSpinner = new Spinner<>();
    private Spinner<Integer> maxSpinner = new Spinner<>();
    private Spinner<Integer> qtySpinner = new Spinner<>();

    TitledPane titledPane;

    public LottoSelection() {
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        // value factories with defaults
        minSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100));
        minSpinner.getEditor().setPromptText("Enter minimum");
        minSpinner.getEditor().setText("");
        minSpinner.getValueFactory().setValue(null);

        maxSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100));
        maxSpinner.getEditor().setPromptText("Enter maximum");
        maxSpinner.getEditor().setText("");
        maxSpinner.getValueFactory().setValue(null);

        qtySpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 6));
        qtySpinner.getEditor().setPromptText("Enter quantity");
        qtySpinner.getEditor().setText("");
        qtySpinner.getValueFactory().setValue(null);


        // allow typing into the spinners
        minSpinner.setEditable(true);
        maxSpinner.setEditable(true);
        qtySpinner.setEditable(true);

        // Add to grid
        grid.add(minLabel, 0, 0);
        grid.add(minSpinner, 1, 0);

        grid.add(maxLabel, 0, 1);
        grid.add(maxSpinner, 1, 1);

        grid.add(qtyLabel, 0, 2);
        grid.add(qtySpinner, 1, 2);

        titledPane = new TitledPane("Quick Pick Lotto:", grid);
        titledPane.setCollapsible(true);
    }

    public TitledPane getTitledPane() { return titledPane; }
    
    public int getMin() { return minSpinner.getValue(); }

    public int getMax() { return maxSpinner.getValue(); }
    
    public int getQty() { return qtySpinner.getValue(); }

    public boolean isEmptyMin() { return minSpinner.getEditor().getText().trim().isEmpty(); }

    public boolean isEmptyMax() { return maxSpinner.getEditor().getText().trim().isEmpty(); }
    
    public boolean isEmptyQty() { return qtySpinner.getEditor().getText().trim().isEmpty(); }
    
    public void focusMin() { minSpinner.requestFocus(); }

    public void focusMax() { maxSpinner.requestFocus(); }
    
    public void focusQty() { qtySpinner.requestFocus(); }

}
