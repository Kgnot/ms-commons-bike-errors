package bike.common.error;

public class AppException extends RuntimeException {

    private final ErrorCode errorCode;
    private final String msName;
    private final String details;

    public AppException(ErrorCode code, String servicePrefix, String msName) {
        super(code.defaultMessage());
        this.errorCode = code;
        this.msName = msName;
        this.details = null;
    }

    public AppException(ErrorCode code, String servicePrefix, String msName, String customMessage) {
        super(customMessage);
        this.errorCode = code;
        this.msName = msName;
        this.details = null;
    }

    public AppException(ErrorCode code, String servicePrefix, String msName, String customMessage, String details) {
        super(customMessage);
        this.errorCode = code;
        this.msName = msName;
        this.details = details;
    }

    public ErrorCode getErrorCode() { 
        return errorCode; 
    }
    
    public String getMsName() { 
        return msName; 
    }
    
    public String getDetails() { 
        return details; 
    }
    
    public String getBuiltErrorCode() {
        return errorCode.buildCode(msName);
    }
}