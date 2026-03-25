package bike.common.error;

public class AppException extends RuntimeException {

    private final String errorCode;
    private final String msName;

    public AppException(CommonErrorCode code, String servicePrefix, String msName) {
        super(code.defaultMessage());
        this.errorCode = code.buildCode(servicePrefix);
        this.msName = msName;
    }

    public AppException(CommonErrorCode code, String servicePrefix, String msName, String customMessage) {
        super(customMessage);
        this.errorCode = code.buildCode(servicePrefix);
        this.msName = msName;
    }

    public String getErrorCode() { return errorCode; }
    public String getMsName() { return msName; }
}
