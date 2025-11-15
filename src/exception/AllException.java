package exception;

public class AllException {


    public static class MenuSelectionException extends RuntimeException {
        public MenuSelectionException(String message) {
            super(message);
        }
    }

    public static class DuplicateEntryException extends RuntimeException {
        public DuplicateEntryException(String message) {
            super(message);
        }
    }

    public static class ResourceNotFoundException extends RuntimeException {
        public ResourceNotFoundException(String message) {
            super(message);
        }
    }
}
