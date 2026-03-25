package bike.common.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import bike.common.error.AppException;
import bike.common.error.ErrorCode;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiError(
        ErrorCode code,
        String message,
        String details,
        Instant timestamp
) {

    public ApiError(String message) {
        this(null, message, null, Instant.now());
    }

    public ApiError(String message, String details) {
        this(null, message, details, Instant.now());
    }

    public ApiError(ErrorCode code, String message) {
        this(code, message, null, Instant.now());
    }

    public ApiError(ErrorCode code, String message, String details) {
        this(code, message, details, Instant.now());
    }

    public static ApiError fromAppException(AppException ex) {
        return new ApiError(
            ex.getErrorCode(),
            ex.getMessage(),
            ex.getDetails(),
            Instant.now()
        );
    }
}