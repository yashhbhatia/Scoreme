// Task1Test.java
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class Task1Test {

    @Test
    public void testGetOverdueLoans_Fixes() {
        Task1 task = new Task1();

        // 1. Test NPE when input list has elements but nothing overdue (tests result initialization fix)
        // This also verifies the fix for "returning incorrect results for accounts with zero outstanding balance"
        LoanAccount zeroBalanceAccount = new LoanAccount(new Date(System.currentTimeMillis() - 100000), 0.0, "ACC1");
        List<LoanAccount> input1 = Arrays.asList(zeroBalanceAccount);
        List<LoanAccount> result1 = task.getOverdueLoans(input1);
        assertNotNull("Result should not be null for zero balance accounts", result1);
        assertTrue("Result should be an empty list for zero balance accounts", result1.isEmpty());

        // 2. Test NPE fix for restructured accounts (null dueDate)
        LoanAccount restructuredAccount = new LoanAccount(null, 500.0, "ACC2");
        List<LoanAccount> input2 = Arrays.asList(restructuredAccount);
        List<LoanAccount> result2 = task.getOverdueLoans(input2);
        assertNotNull("Result should not be null", result2);
        assertTrue("Restructured account with null due date should not throw NPE", result2.isEmpty());

        // 3. Test correct behavior for valid overdue account
        LoanAccount overdueAccount = new LoanAccount(new Date(System.currentTimeMillis() - 86400000), 1000.0, "ACC3");
        List<LoanAccount> input3 = Arrays.asList(overdueAccount);
        List<LoanAccount> result3 = task.getOverdueLoans(input3);
        assertEquals("Overdue account should be returned", 1, result3.size());
        assertEquals("ACC3", result3.get(0).getAccountId());
    }
}
