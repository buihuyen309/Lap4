package lap4;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
/**
 * @description:  BankTest.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      28 Sept 2025 18:32:33
 */

public class BankTest {
	private Bank bank;

    @Before
    public void setUp() {
        bank = new Bank("IUH Bank", 2);
        bank.addNew("111", "Alice", 1000);
        bank.addNew("222", "Bob", 2000);
    }

    @Test
    public void testAddNewValid() {
        Bank newBank = new Bank("New Bank", 1);
        newBank.addNew("333", "Charlie", 500);
        assertEquals(1, newBank.getNumberOfAccounts());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNewDuplicate() {
        bank.addNew("111", "David", 300);
    }

    @Test
    public void testFindAccount() {
        BankAccount acc = bank.find("111");
        assertNotNull(acc);
        assertEquals("Alice", acc.getOwnerName());
    }

    @Test
    public void testGetTotalBalance() {
        assertEquals(3000, bank.getTotalBalance(), 0.001);
    }

    @Test
    public void testGetNumberOfAccounts() {
        assertEquals(2, bank.getNumberOfAccounts());
    }

}
