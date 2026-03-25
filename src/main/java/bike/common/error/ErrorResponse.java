package bike.common.error;

import java.time.Instant;

public class ErrorResponse {

    private final String code;     
    private final String message;
    private final String msService;  
    private final Instant timestamp;

    public static ErrorResponse of(AppException ex) {
        return new ErrorResponse(
            ex.getErrorCode().toString(),
            ex.getMessage(),
            ex.getMsName(),
            Instant.now()
        );
    }

    public ErrorResponse(String code, String message, String msService, Instant timestamp) {
        this.code = code;
        this.message = message;
        this.msService = msService;
        this.timestamp = timestamp;
    }

    // getters
    public String getCode() { return code; }
    public String getMessage() { return message; }
    public String getMsService() { return msService; }
    public Instant getTimestamp() { return timestamp; }
}
