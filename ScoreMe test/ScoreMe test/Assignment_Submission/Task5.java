// Task5.java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class Task5 {

    public static class DocumentValidator {
        // FIX: Define SLF4J logger to resolve issue 1 (e.printStackTrace()) and 4 (swallowing exceptions)
        private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

        public ValidationResult validate(Document doc) {
            try {
                if (doc == null) {
                    throw new IllegalArgumentException("Document is null");
                }
                String content = doc.extractContent();
                if (content.isEmpty()) {
                    throw new IllegalArgumentException("Empty document content");
                }
                return runValidationRules(content);
                
            } catch (IllegalArgumentException e) {
                // FIX (Performance & Issue 1): Distinguish expected validation failures from unexpected errors.
                // We log expected failures at WARN level without a stack trace to prevent log flooding.
                logger.warn("Expected validation failure: {}", e.getMessage());
                
                // FIX (Issue 2): Instead of returning null, return an invalid result explicitly
                // to avoid NullPointerException in the caller.
                return new ValidationResult(false);
                
            } catch (Exception e) {
                // FIX (Issue 1): Use SLF4J logger instead of e.printStackTrace() for unexpected errors.
                logger.error("Unexpected error during document validation", e);
                
                // FIX (Issue 2): Return a defined invalid result instead of null.
                return new ValidationResult(false); 
            }
        }
     
        public void validateBatch(List<Document> docs) {
            for (Document doc : docs) {
                try {
                    ValidationResult r = validate(doc);
                    // FIX (Issue 3): Added a null check for 'r' to prevent a NullPointerException 
                    // before invoking isValid().
                    if (r != null && r.isValid()) {                  
                        saveResult(r);
                    }
                } catch (Exception e) {
                    // FIX (Issue 4): Log the exception using the logger instead of silently swallowing it.
                    logger.error("Error processing document in batch", e);
                }
            }
        }

        // Dummy methods to ensure compilation
        private ValidationResult runValidationRules(String content) { return new ValidationResult(true); }
        private void saveResult(ValidationResult r) {}
    }
}

// Dummy classes to ensure compilation
class Document {
    public String extractContent() { return ""; }
}

class ValidationResult {
    private boolean valid;
    public ValidationResult(boolean valid) { this.valid = valid; }
    public boolean isValid() { return valid; }
}
