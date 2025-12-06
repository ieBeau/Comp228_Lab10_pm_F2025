package com.pm.lab10;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class LottoDatabase {
    private static final String url = "jdbc:mysql://localhost:3306/lab10";
    private static final String username = "root";
    private static final String password = "8272022!";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    public static void Insert(long instanceId, int minValue, int maxValue, int ballQuantity, List<Integer> numbers) {
        try (Connection conn = LottoDatabase.getConnection()) {

            // Prepare SQL Insert Statement
            String query = "INSERT INTO LottoGame "
                + "(instance_id, number_min, number_max, quantity_ball, result) "
                + "VALUES (?, ?, ?, ?, ?)";
            
            // Execute Insert
            try (PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
                ps.setLong(1, instanceId);
                ps.setInt(2, minValue);
                ps.setInt(3, maxValue);
                ps.setInt(4, ballQuantity);
                ps.setString(5, numbers.toString());
                ps.executeUpdate();

            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            Platform.runLater(() -> {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Submission Failed");
                alert.setHeaderText(null);
                alert.setContentText("There was an error submitting your application. Please try again.");
                alert.showAndWait();
            });
        }
    }
    
}