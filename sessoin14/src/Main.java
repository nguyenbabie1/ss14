import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TransferService service = new TransferService();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhap tai khoan gui: ");
            String fromAcc = scanner.nextLine().trim();

            System.out.print("Nhap tai khoan nhan: ");
            String toAcc = scanner.nextLine().trim();

            System.out.print("Nhap so tien chuyen: ");
            String amountInput = scanner.nextLine().trim();

            BigDecimal amount = new BigDecimal(amountInput);
            service.transfer(fromAcc, toAcc, amount);
        } catch (NumberFormatException e) {
            System.out.println("So tien khong hop le.");
        } catch (Exception e) {
            System.out.println("Loi chuong trinh: " + e.getMessage());
        }
    }
}
