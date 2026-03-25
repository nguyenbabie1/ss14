import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class TransferService {

    public void transfer(String fromAcc, String toAcc, double amount) {
        transfer(fromAcc, toAcc, BigDecimal.valueOf(amount));
    }

    public void transfer(String fromAcc, String toAcc, BigDecimal amount) {
        AccountDAO dao = new AccountDAO();

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                validateInput(fromAcc, toAcc, amount);

                BigDecimal fromBalance = dao.getBalanceForUpdate(conn, fromAcc);
                if (fromBalance == null) {
                    throw new SQLException("Tai khoan gui khong ton tai: " + fromAcc);
                }

                BigDecimal toBalance = dao.getBalanceForUpdate(conn, toAcc);
                if (toBalance == null) {
                    throw new SQLException("Tai khoan nhan khong ton tai: " + toAcc);
                }

                if (fromBalance.compareTo(amount) < 0) {
                    throw new SQLException("Khong du so du. So du hien tai: " + fromBalance);
                }

                try (CallableStatement cs = conn.prepareCall("{call sp_UpdateBalance(?, ?)}")) {
                    cs.setString(1, fromAcc);
                    cs.setBigDecimal(2, amount.negate());
                    cs.executeUpdate();

                    cs.setString(1, toAcc);
                    cs.setBigDecimal(2, amount);
                    cs.executeUpdate();
                }

                conn.commit();
                System.out.println("Chuyen tien thanh cong. Transaction da commit.");
                dao.printAccounts(conn, fromAcc, toAcc);
            } catch (Exception e) {
                conn.rollback();
                System.out.println("Chuyen tien that bai. Transaction da rollback.");
                System.out.println("Chi tiet loi: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Loi ket noi/co so du lieu: " + e.getMessage());
        }
    }

    private void validateInput(String fromAcc, String toAcc, BigDecimal amount) {
        if (fromAcc == null || fromAcc.isBlank() || toAcc == null || toAcc.isBlank()) {
            throw new IllegalArgumentException("Tai khoan gui/nhan khong duoc de trong.");
        }

        if (fromAcc.equalsIgnoreCase(toAcc)) {
            throw new IllegalArgumentException("Tai khoan gui va nhan phai khac nhau.");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("So tien chuyen phai > 0.");
        }
    }
}
