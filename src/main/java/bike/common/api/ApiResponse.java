package bike.common.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import bike.common.error.AppException;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        String status,
        int code,
        T data,
        Meta meta,
        ApiError error
) {

    // Success
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("success", 200, data, null, null);
    }

    public static <T> ApiResponse<T> success(T data, Meta meta) {
        return new ApiResponse<>("success", 200, data, meta, null);
    }

    // Error con AppException
    public static <T> ApiResponse<T> error(AppException ex, int httpCode) {
        return new ApiResponse<>("error", httpCode, null, null, ApiError.fromAppException(ex));
    }

    // Error con código y mensaje (para errores simples sin ErrorCode)
    public static <T> ApiResponse<T> error(int httpCode, String message) {
        return new ApiResponse<>("error", httpCode, null, null, new ApiError(message));
    }

    public static <T> ApiResponse<T> error(int httpCode, String message, String details) {
        return new ApiResponse<>("error", httpCode, null, null, new ApiError(message, details));
    }
}