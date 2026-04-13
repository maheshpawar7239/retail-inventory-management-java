import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryManager {

    public void addProduct(String name, String category, double price, int quantity, String supplier) {
        String sql = "INSERT INTO products (name, category, price, quantity, supplier) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, category);
            ps.setDouble(3, price);
            ps.setInt(4, quantity);
            ps.setString(5, supplier);
            ps.executeUpdate();
            System.out.println("Product added successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllProducts() {
        String sql = "SELECT * FROM products";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- All Products ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Category: " + rs.getString("category") +
                    " | Price: " + rs.getDouble("price") +
                    " | Qty: " + rs.getInt("quantity") +
                    " | Supplier: " + rs.getString("supplier"));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateStock(int productId, int newQuantity) {
        String sql = "UPDATE products SET quantity = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newQuantity);
            ps.setInt(2, productId);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Stock updated successfully!");
            else System.out.println("Product not found!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteProduct(int productId) {
        String sql = "DELETE FROM products WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, productId);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Product deleted successfully!");
            else System.out.println("Product not found!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void recordSale(int productId, int quantitySold) {
        String checkSql = "SELECT price, quantity FROM products WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                double price = rs.getDouble("price");
                int available = rs.getInt("quantity");
                if (available < quantitySold) {
                    System.out.println("Insufficient stock! Available: " + available);
                    return;
                }
                double total = price * quantitySold;
                String saleSql = "INSERT INTO sales (product_id, quantity_sold, sale_date, total_amount) VALUES (?, ?, CURDATE(), ?)";
                PreparedStatement ps2 = conn.prepareStatement(saleSql);
                ps2.setInt(1, productId);
                ps2.setInt(2, quantitySold);
                ps2.setDouble(3, total);
                ps2.executeUpdate();

                String updateSql = "UPDATE products SET quantity = quantity - ? WHERE id = ?";
                PreparedStatement ps3 = conn.prepareStatement(updateSql);
                ps3.setInt(1, quantitySold);
                ps3.setInt(2, productId);
                ps3.executeUpdate();

                System.out.println("Sale recorded! Total Amount: Rs." + total);
            } else {
                System.out.println("Product not found!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewSalesReport() {
        String sql = "SELECT s.id, p.name, s.quantity_sold, s.sale_date, s.total_amount " +
                     "FROM sales s JOIN products p ON s.product_id = p.id ORDER BY s.sale_date DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Sales Report ---");
            while (rs.next()) {
                System.out.println("Sale ID: " + rs.getInt("id") +
                    " | Product: " + rs.getString("name") +
                    " | Qty Sold: " + rs.getInt("quantity_sold") +
                    " | Date: " + rs.getDate("sale_date") +
                    " | Total: Rs." + rs.getDouble("total_amount"));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}