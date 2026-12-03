package com.pluralsight;

import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    // saves the order to receipts/yyyyMMdd-HHmmss.txt and returns the file name
    public static String saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";

        // make the receipts folder if it doesn't exist yet
        File folder = new File("receipts");
        if (!folder.exists()) {
            folder.mkdir();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("receipts/" + fileName))) {
            writer.write("===== TACO-licious =====\n");
            writer.write("Order placed: "
                    + now.format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a")) + "\n\n");

            for (OrderItem item : order.getItems()) {
                writer.write(item.getDescription());
            }

            writer.write(String.format("%nTOTAL: $%.2f%n", order.getTotal()));
            writer.write("\nGracias! Come back soon!\n");
        } catch (IOException e) {
            System.out.println("Error saving receipt: " + e.getMessage());
            return null;
        }

        return fileName;
    }
}