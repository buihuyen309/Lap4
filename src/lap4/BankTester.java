package lap4;

import java.util.Scanner;

/**
 * @description:  BankTester.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      28 Sept 2025 18:10:16
 */

public class BankTester {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Bank bank = new Bank("IUH Bank", 10);
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Mở tài khoản");
            System.out.println("2. Nạp tiền");
            System.out.println("3. Rút tiền");
            System.out.println("4. Chuyển tiền");
            System.out.println("5. Xem thông tin tài khoản");
            System.out.println("6. Tổng số tiền trong ngân hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Nhập số tài khoản: ");
                        String accNum = sc.nextLine();
                        System.out.print("Nhập tên chủ tài khoản: ");
                        String owner = sc.nextLine();
                        System.out.print("Nhập số dư: ");
                        double bal = sc.nextDouble();
                        bank.addNew(accNum, owner, bal);
                        System.out.println(">> Tạo tài khoản thành công!");
                        break;
                    case 2:
                        System.out.print("Nhập số tài khoản: ");
                        String accD = sc.nextLine();
                        BankAccount dAcc = bank.find(accD);
                        if (dAcc != null) {
                            System.out.print("Nhập số tiền nạp: ");
                            double dep = sc.nextDouble();
                            dAcc.deposit(dep);
                            System.out.println(">> Nạp tiền thành công!");
                        } else {
                            System.out.println(">> Không tìm thấy tài khoản!");
                        }
                        break;
                    case 3:
                        System.out.print("Nhập số tài khoản: ");
                        String accW = sc.nextLine();
                        BankAccount wAcc = bank.find(accW);
                        if (wAcc != null) {
                            System.out.print("Nhập số tiền rút: ");
                            double wd = sc.nextDouble();
                            wAcc.withdraw(wd);
                            System.out.println(">> Rút tiền thành công!");
                        } else {
                            System.out.println(">> Không tìm thấy tài khoản!");
                        }
                        break;
                    case 4:
                        System.out.print("Nhập số tài khoản gửi: ");
                        String from = sc.nextLine();
                        System.out.print("Nhập số tài khoản nhận: ");
                        String to = sc.nextLine();
                        System.out.print("Nhập số tiền: ");
                        double amt = sc.nextDouble();
                        BankAccount fromAcc = bank.find(from);
                        BankAccount toAcc = bank.find(to);
                        if (fromAcc != null && toAcc != null) {
                            fromAcc.transfer(toAcc, amt);
                            System.out.println(">> Chuyển tiền thành công!");
                        } else {
                            System.out.println(">> Không tìm thấy tài khoản!");
                        }
                        break;
                    case 5:
                        for (BankAccount acc : bank.getAccounts()) {
                            System.out.println(acc);
                        }
                        break;
                    case 6:
                        System.out.println(">> Tổng số tiền: " + bank.getTotalBalance());
                        break;
                    case 0:
                        System.out.println(">> Thoát chương trình.");
                        sc.close();
                        return;
                    default:
                        System.out.println(">> Lựa chọn không hợp lệ!");
                }
            } catch (Exception e) {
                System.out.println(">> Lỗi: " + e.getMessage());
            }
        }
    }
	}
