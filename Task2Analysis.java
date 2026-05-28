/**
 * Task2Analysis.java
 *
 * 1. What is the exact cause of ConcurrentModificationException in Java?
 * ----------------------------------------------------------------------
 * A ConcurrentModificationException is thrown when a collection is
 * structurally modified (elements added or removed) while an active
 * iteration over that collection is in progress, and the modification
 * is done directly on the collection rather than through the iterator's
 * own methods. Java's fail-fast iterators track structural changes using
 * an internal counter. If the collection is modified directly, the
 * iterator detects the mismatch on its next operation and throws the exception.
 *
 *
 * 2. What code pattern at line 142 most likely triggered this error?
 * ----------------------------------------------------------------------
 * Given the method name `filterTransactions` and the stack trace pointing
 * to `ArrayList$Itr.next`, the code is likely using a standard enhanced
 * for-loop (which implicitly creates an Iterator under the hood) and
 * directly calling `.remove()` on the underlying ArrayList when a
 * filtering condition is met.
 * * Example of the problematic pattern:
 * for (Transaction t : transactions) {
 * if (conditionToFilter(t)) {
 * transactions.remove(t); // <-- Modifies list directly, triggering CME
 * }
 * }
 *
 *
 * 3. Provide the minimal code change (one or two lines) that resolves this safely.
 *
 * The most concise and robust modern approach is to replace
 * the loop entirely with the `removeIf` method, which safely handles
 * the iteration and removal internally:
 * * transactions.removeIf(t -> conditionToFilter(t));
 * * Alternatively, if maintaining a loop is required, explicitly use an
 * Iterator and its safe remove method:
 * * Iterator<Transaction> iter = transactions.iterator();
 * while (iter.hasNext()) {
 * if (conditionToFilter(iter.next())) {
 * iter.remove(); // <-- Safe removal via the iterator's own method
 * }
 * }
 */