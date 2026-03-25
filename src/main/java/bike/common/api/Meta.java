package bike.common.api;

public record Meta(
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean hasNext,
        boolean hasPrevious
) {

    // Constructor simple
    public Meta(int page, int size, long totalElements, int totalPages) {
        this(page, size, totalElements, totalPages, 
             page < totalPages - 1, 
             page > 0);
    }

    // Factory method que recibe datos primitivos, no dependencias externas
    public static Meta of(int page, int size, long totalElements, int totalPages) {
        return new Meta(page, size, totalElements, totalPages);
    }

    // Factory con cálculo automático de hasNext/hasPrevious
    public static Meta of(int page, int size, long totalElements) {
        int totalPages = (int) Math.ceil((double) totalElements / size);
        return new Meta(page, size, totalElements, totalPages);
    }
}