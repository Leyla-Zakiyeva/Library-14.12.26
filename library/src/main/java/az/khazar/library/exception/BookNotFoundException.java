package az.khazar.library.exception;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(Long id) {
        super("Kitab tapılmadı: " + id);
    }
}