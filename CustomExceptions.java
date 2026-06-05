public final class CustomExceptions {
    private CustomExceptions() {
    }

    public static class EmptyInputException extends Exception {
        public EmptyInputException(String msg) {
            super(msg);
        }
    }

    public static class InvalidAgeException extends Exception {
        public InvalidAgeException(String msg) {
            super(msg);
        }
    }

    public static class InvalidRoleException extends Exception {
        public InvalidRoleException(String msg) {
            super(msg);
        }
    }

    public static class UnknownCommandException extends Exception {
        public UnknownCommandException(String msg) {
            super(msg);
        }
    }
}
