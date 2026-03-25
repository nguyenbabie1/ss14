import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    public BigDecimal getBalanceForUpdate(Connection conn, String accountId) throws SQLException {
        String sql = "SELECT Balance FROM Accounts WHERE AccountId = ? FOR UPDATE";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("Balance");
                }
            }
        }
        return null;
    }

    public boolean exists(Connection conn, String accountId) throws SQLException {
        String sql = "SELECT 1 FROM Accounts WHERE AccountId = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void printAccounts(Connection conn, String acc1, String acc2) throws SQLException {
        String sql = "SELECT AccountId, FullName, Balance FROM Accounts WHERE AccountId IN (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, acc1);
            ps.setString(2, acc2);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n===== KET QUA =====");
                while (rs.next()) {
                    System.out.println(
                            rs.getString("AccountId") + " | " +
                            rs.getString("FullName") + " | " +
                            rs.getBigDecimal("Balance")
                    );
                }
            }
        }
    }
}
