package lap4;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
/**
 * @description:  BankAccountTest.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      28 Sept 2025 18:21:40
 */

public class BankAccountTest {
	private BankAccount acc1, acc2;

    @Before
    public void setUp() {
        acc1 = new BankAccount("123", "Alice", 1000);
        acc2 = new BankAccount("456", "Bob", 500);
    }

    @Test
    public void testDepositValid() {
        acc1.deposit(200);
        assertEquals(1200, acc1.getBalance(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDepositInvalid() {
        acc1.deposit(0);
    }

    @Test
    public void testWithdrawValid() {
        acc1.withdraw(500);
        assertEquals(500, acc1.getBalance(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testWithdrawInvalid() {
        acc1.withdraw(2000);
    }

    @Test
    public void testTransferValid() {
        acc1.transfer(acc2, 300);
        assertEquals(700, acc1.getBalance(), 0.001);
        assertEquals(800, acc2.getBalance(), 0.001);
    }

}
