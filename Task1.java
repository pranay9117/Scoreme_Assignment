public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
    // FIX: Initialize with a new ArrayList to prevent NullPointerException on .add()
    // and to correctly return an empty list instead of null for zero-balance accounts.
    List<LoanAccount> result = new ArrayList<>();

    // FIX: Guard against a null 'accounts' list to prevent NPE in the for-each loop.
    if (accounts == null) {
        return result;
    }

    for (LoanAccount account : accounts) {
        // FIX: Added null checks for both the account object and getDueDate().
        // The comments state dueDate may be null for restructured accounts.
        if (account != null && account.getDueDate() != null) {
            if (account.getDueDate().before(new Date())) {
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }
    }
    return result;
}
