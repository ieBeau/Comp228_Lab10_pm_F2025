package application;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import com.pm.lab10.LottoDatabase;
import com.pm.lab10.LottoSelection;
import com.pm.lab10.LottoThread;

import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;

class CustomGridPaneCenter extends GridPane {

    Button bySubmit = new Button("Generate Lotto Numbers");
    Text lottoTitle = new Text("Your lotto numbers are:");

    List<Text> lottoResults = new ArrayList<>();

    public CustomGridPaneCenter() {

        setAlignment(Pos.CENTER);

        setHgap(10);
        setVgap(10);
        setPadding(new Insets(40));

        // Create Data Input Field
        LottoSelection lottoSelection = new LottoSelection();
        add(lottoSelection.getTitledPane(), 0, 0, 4, 4);
        GridPane.setHalignment(lottoSelection.getTitledPane(), HPos.CENTER);

        // Create Submit Button
        bySubmit.setStyle((bySubmit.getStyle() == null ? "" : bySubmit.getStyle())
            + "-fx-cursor: hand;");
        add(bySubmit, 0, 5, 4, 1);
        GridPane.setHalignment(bySubmit, HPos.CENTER);

        // Create Lotto Games
        for (int i = 0; i < 5; i++) {
            lottoResults.add(new Text("Lotto " + (i + 1) + ":"));
            add(lottoResults.get(lottoResults.size() - 1), 0, 8 + i, 4, 1);
        }

        // Set Submit Button Actions
        bySubmit.setOnAction(e -> {
            if (!Validation(lottoSelection)) return;

            // Retrieve Values from Spinners, after validation
            int minValue = lottoSelection.getMin();
            int maxValue = lottoSelection.getMax();
            int ballQuantity = lottoSelection.getQty();

            // Check Value Validation
            if (ballQuantity <= 0 || minValue > maxValue || (maxValue - minValue + 1) < ballQuantity) {
                Alert error = new Alert(AlertType.ERROR);
                error.setTitle("Error");
                error.setHeaderText(null);
                error.setContentText("Invalid parameters for lotto number generation.");
                error.showAndWait();
                return;
            }

            // Run through 5 threads to generate lotto numbers
            Hashtable<Integer, LottoThread> lottoTable = new Hashtable<>();

            for (int i = 0; i < 5; i++) {
                LottoThread lottoThread = new LottoThread(minValue, maxValue, ballQuantity);
                lottoTable.put(i, lottoThread);
            }
            
            // Start Lotto Threads
            for (Integer key : lottoTable.keySet()) {
                lottoTable.get(key).start();

                // Initial Lotto Game placeholder text
                lottoResults.get(key).setText("Lotto " + (key + 1) + ":    Generating...");
            }

            // Unique instance ID for this set of lotto generations
            SecureRandom instance = new SecureRandom();
            long instanceId = Math.abs(instance.nextLong());

            // Wait for Lotto Threads to complete and update UI
            try {
                for (Integer key : lottoTable.keySet()) {
                    LottoThread lotto = lottoTable.get(key);
    
                    // Create a new thread to wait for lotto thread to finish
                    new Thread(() -> {
                        try {
                            lotto.join();
                            
                            // Retrieve generated numbers
                            List<Integer> numbers = lotto.getLottoNumbers();
                            
                            // Format numbers as comma-separated string
                            StringBuilder sb = new StringBuilder();
                            for (int i = 0; i < numbers.size(); i++) {
                                if (i > 0) sb.append(", ");
                                sb.append(numbers.get(i));
                            }
                            String numberString = sb.toString();
    
                            // Store in Database
                            LottoDatabase.Insert(instanceId, minValue, maxValue, ballQuantity, numbers);
                            System.out.println("Lotto " + (key + 1) + " numbers " + numberString + " stored in database.");
    
                            // Update UI with generated numbers
                            Platform.runLater(() -> {
                                lottoResults.get(key).setText("Lotto " + (key + 1) + ":    " + numberString);
                            });
    
                        } catch (InterruptedException ex) {
                            Thread.currentThread().interrupt();
                            ex.printStackTrace();
                        }
                    }).start();
                }

                // Notify user when all lotto results have been saved
                new Thread(() -> {
                    try {
                        // Wait for all LottoThread instances to finish
                        for (Integer key : lottoTable.keySet()) {
                            LottoThread lt = lottoTable.get(key);
                            if (lt != null) lt.join();
                        }

                        Platform.runLater(() -> {
                            Alert info = new Alert(AlertType.INFORMATION);
                            info.setTitle("Save Complete");
                            info.setHeaderText(null);
                            info.setContentText("All lotto results have been saved to the database.");
                            info.showAndWait();
                        });
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }).start();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });   

    }

    private boolean Validation(LottoSelection lottoSelection) {
        // Validate spinner inputs
        List<String> missing = new ArrayList<>();

        if (lottoSelection.isEmptyMin()) missing.add("Min");

        if (lottoSelection.isEmptyMax()) missing.add("Max");

        if (lottoSelection.isEmptyQty()) missing.add("Qty");

        if (!missing.isEmpty()) {
            // Point to the first missing control and show an alert
            String first = missing.get(0);
            if (first.equals("Min")) lottoSelection.focusMin();
            else if (first.equals("Max")) lottoSelection.focusMax();
            else lottoSelection.focusQty();

            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Missing Input");
            alert.setHeaderText(null);
            alert.setContentText("Please fill the following required field(s): " + String.join(", ", missing));
            alert.showAndWait();
            return false;
        }
        return true;
    }

}
