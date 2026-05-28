import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

// FIX: Initialized SLF4J logger to properly manage log levels and outputs.
private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

public ValidationResult validate(Document doc) {
    try {
        if (doc == null) {
            // FIX: Use IllegalArgumentException to uniquely identify expected validation failures.
            throw new IllegalArgumentException("Document is null");
        }
        String content = doc.extractContent();
        if (content.isEmpty()) {
            // FIX: Use IllegalArgumentException to uniquely identify expected validation failures.
            throw new IllegalArgumentException("Empty content");
        }
        return runValidationRules(content);

    } catch (IllegalArgumentException e) {
        // FIX: Log expected failures at WARN level without polluting the logs with stack traces.
        logger.warn("Validation skipped: {}", e.getMessage());        // issue 1

        // FIX: Rethrow the exception to prevent passing a null state back to the caller.
        throw e;                                                      // issue 2

    } catch (Exception e) {
        // FIX: Log unexpected runtime errors (e.g., extraction failure) with the full stack trace.
        logger.error("Unexpected error during validation", e);        // issue 1

        // FIX: Rethrow as RuntimeException to safely abort instead of returning null.
        throw new RuntimeException("Validation failed", e);           // issue 2
    }
}

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX: Added a null-check to explicitly guard against NullPointerExceptions.
                if (r != null && r.isValid()) {                           // issue 3
                    saveResult(r);
                }

            } catch (IllegalArgumentException e) {
                // FIX: Do not swallow silently. Log the expected validation warning.
                logger.warn("Batch item invalid: {}", e.getMessage());    // silent - swallowed completely  // issue 4

            } catch (Exception e) {
                // FIX: Do not swallow silently. Log the unexpected runtime error.
                logger.error("Batch item encountered an error", e);       // silent - swallowed completely  // issue 4
            }
        }
    }