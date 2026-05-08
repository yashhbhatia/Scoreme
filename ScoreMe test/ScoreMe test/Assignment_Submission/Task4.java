// Task4.java
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;

public class Task4 {

    public static class ReportDAO {
     
        private DataSource dataSource;
     
        public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                      int month, int year)
                                                      throws SQLException {
            List<ReportEntry> entries = new ArrayList<>();
            String sql = "SELECT * FROM report_entries WHERE account_id = ? AND MONTH(entry_date) = ? AND YEAR(entry_date) = ?";
            
            // FIX: Use try-with-resources to automatically and safely close the Connection, 
            // PreparedStatement, and ResultSet. Declaring them in this block guarantees 
            // they are closed in the correct reverse order (ResultSet -> PreparedStatement -> Connection)
            // even if an exception occurs, thereby fixing the connection pool exhaustion leak.
            try (Connection conn = dataSource.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setString(1, accountId);
                ps.setInt(2, month);
                ps.setInt(3, year);
     
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        entries.add(mapRow(rs));
                    }
                }
            }
            return entries;
        }

        // Dummy method to ensure compilation
        private ReportEntry mapRow(ResultSet rs) { return new ReportEntry(); }
    }
}

// Dummy class to ensure compilation
class ReportEntry { }
