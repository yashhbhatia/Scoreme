// Task1.java
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Defect 1 & 3: Initialize the list to prevent NullPointerException on result.add() 
        // and to ensure an empty list is returned instead of null when no accounts are overdue 
        // (e.g., when accounts have zero outstanding balance).
        List<LoanAccount> result = new ArrayList<>();
        
        // FIX: Defensive check to prevent NullPointerException if the input list is null
        if (accounts == null) {
            return result;
        }
     
        for (LoanAccount account : accounts) {
            // FIX: Defect 2: Check if account and dueDate are not null before calling before() 
            // to prevent NullPointerException for restructured accounts.
            if (account != null && account.getDueDate() != null && account.getDueDate().before(new Date())) {
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }
        return result;
    }
}

// Dummy classes to ensure compilation
class LoanAccount {
    private Date dueDate;
    private double outstandingBalance;
    private String accountId;

    public LoanAccount(Date dueDate, double outstandingBalance, String accountId) {
        this.dueDate = dueDate;
        this.outstandingBalance = outstandingBalance;
        this.accountId = accountId;
    }

    public Date getDueDate() { return dueDate; }
    public double getOutstandingBalance() { return outstandingBalance; }
    public String getAccountId() { return accountId; }
}
