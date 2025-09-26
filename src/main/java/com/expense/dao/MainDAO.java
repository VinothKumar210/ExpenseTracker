package com.expense.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.model.Expense;
import com.model.Category;
import com.expense.util.DatabaseConnection;

public class MainDAO {
        private static final String SELECT_ALL_EXPENSE = "SELECT * FROM expenses ORDER BY date DESC";
        private static final String INSERT_EXPENSE = "INSERT INTO expenses (category_name, amount, payment, date, note) VALUES (?, ?, ?, ?, ?)";
        private static final String UPDATE_EXPENSE = "UPDATE expenses SET category_name=?, amount=?, payment=?, date=?, note=? WHERE expense_id=?";
        private static final String DELETE_EXPENSE = "DELETE FROM expenses WHERE expense_id=?";

        private static final String SELECT_ALL_CATEGORY = "SELECT category_name FROM categories";
        private static final String INSERT_CATEGORY = "INSERT INTO categories(category_name) VALUES (?)";
        private static final String DELETE_CATEGORY = "DELETE FROM categories WHERE category_name=?";

        private Expense getExpenseRow(ResultSet res) throws SQLException {
                return new Expense(
                        res.getInt("expense_id"),
                        res.getString("category_name"),
                        res.getDouble("amount"),
                        res.getString("payment"),
                        res.getDate("date").toLocalDate(),
                        res.getString("note")
                );
            }
            
            public List<Expense> getAllExpense() throws SQLException{
                List<Expense> expenses = new ArrayList<>();
                try (Connection conn = DatabaseConnection.getDBConnection();
                     PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_EXPENSE);
                     ResultSet res = stmt.executeQuery();
                ) {
                    System.out.println("Query executed successfully!");
                    while (res.next()) {
                        Expense expense = getExpenseRow(res);
                        expenses.add(expense);
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                return expenses;
            }

        public boolean addExpense(Expense expense) throws SQLException {
                try(Connection conn = DatabaseConnection.getDBConnection();
                    PreparedStatement stmt = conn.prepareStatement(INSERT_EXPENSE,Statement.RETURN_GENERATED_KEYS);
                   ){
                    System.out.println("Connecting to database...");
                    stmt.setString(1, expense.getCategoryName());
                    stmt.setDouble(2, expense.getAmount());
                    stmt.setString(3, expense.getPayment());
                    stmt.setDate(4, Date.valueOf(expense.getDate()));
                    stmt.setString(5, expense.getNote());

                    int rowsInserted = stmt.executeUpdate();
                    return rowsInserted > 0;
                }catch (SQLException e) {
                    e.printStackTrace();
                    return false;
                }
        }

    public boolean updateExpense(Expense expense) throws SQLException {
        try (Connection conn = DatabaseConnection.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(UPDATE_EXPENSE)) {

            stmt.setString(1, expense.getCategoryName());            
            stmt.setDouble(2, expense.getAmount());
            stmt.setString(3, expense.getPayment());
            stmt.setDate(4, Date.valueOf(expense.getDate()));
            stmt.setString(5, expense.getNote());
            stmt.setInt(6, expense.getExpenseId()); 
   
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteExpense(Expense expense) throws SQLException {
        try (Connection conn = DatabaseConnection.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_EXPENSE)) {

            stmt.setInt(1, expense.getExpenseId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean addCategory(Category category) throws SQLException {
        try (Connection conn = DatabaseConnection.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_CATEGORY)) {

            stmt.setString(1, category.getCategoryName());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Category> getAllCategory() throws SQLException {
        List<Category> categories = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_CATEGORY);
             ResultSet res = stmt.executeQuery();
        ) {
            System.out.println("Query executed successfully!");
            while (res.next()) {
                Category category = getCategoryRow(res);
                categories.add(category);
            }
        }
        return categories;
    }

    public boolean deleteCategory(Category category) throws SQLException {
        try (Connection conn = DatabaseConnection.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_CATEGORY)) {

            stmt.setString(1, category.getCategoryName());
            return stmt.executeUpdate() > 0;
        }
    }

    private Category getCategoryRow(ResultSet res) throws SQLException {
        return new Category(res.getString("category_name"));
    }
}
