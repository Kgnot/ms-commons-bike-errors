package bike.common.error;

public interface ErrorCode {
    
    String buildCode(String servicePrefix);
    
    String defaultMessage();
    
    String getDomain();
}