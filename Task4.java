public class ReportDAO {

    private DataSource dataSource;

    public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                int month, int year)
            throws SQLException {
        // FIX: Use try-with-resources for Connection and PreparedStatement.
        // FIX: This ensures they are automatically safely closed, preventing pool exhaustion.
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM report_entries " +
                             "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                             "AND YEAR(entry_date) = ?"
             )) {

            ps.setString(1, accountId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            // FIX: Use a nested try-with-resources for the ResultSet.
            // FIX: This guarantees the specific closure order: ResultSet -> PreparedStatement -> Connection.
            try (ResultSet rs = ps.executeQuery()) {

                List<ReportEntry> entries = new ArrayList<>();

                while (rs.next()) {
                    entries.add(mapRow(rs));
                }

                // conn, ps, rs are never closed
                // FIX: ^ The above original comment is no longer true; resources are now safely auto-closed.
                return entries;
            }
        }
    }
}