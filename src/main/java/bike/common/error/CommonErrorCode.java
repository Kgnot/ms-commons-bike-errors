package bike.common.error;

public enum CommonErrorCode {

    // VALIDACION
    INVALID_REQUEST("APP-CMN-001", "Solicitud invalida"),
    PARAMETRO_OBLIGATORIO_FALTANTE("APP-CMN-002", "Falta un parametro obligatorio"),
    FORMATO_PARAMETRO_INVALIDO("APP-CMN-003", "Formato de parametro invalido"),

    // CUENTA
    CUENTA_NO_ENCONTRADA("APP-CTA-001", "Cuenta no encontrada"),
    USUARIO_NO_AUTORIZADO_CUENTA("APP-CTA-002", "Usuario no autorizado para operar la cuenta"),
    MONTO_INVALIDO("DOM-CTA-001", "Monto invalido"),
    SALDO_INSUFICIENTE("DOM-CTA-002", "Saldo insuficiente"),
    // MONEDA
    MONEDA_NO_ENCONTRADA("APP-MON-001", "Moneda no encontrada"),

    // TRANSACCION
    TRANSACCION_NO_ENCONTRADA("APP-TRX-001", "Transaccion no encontrada"),
    TRANSACCION_DUPLICADA("APP-TRX-002", "Transaccion duplicada"),

    // INFRAESTRUCTURA
    DB_ERROR_PERSISTENCIA("INF-DB-001", "Error de persistencia en base de datos"),
    ERROR_NO_CONTROLADO("INF-TEC-999", "Error no controlado");

    private final String codeSuffix;
    private final String defaultMessage;

    CommonErrorCode(String codeSuffix, String defaultMessage) {
        this.codeSuffix = codeSuffix;
        this.defaultMessage = defaultMessage;
    }

    // El microservicio aporta su prefijo aquí
    public String buildCode(String servicePrefix) {
        return servicePrefix + "-" + codeSuffix;
    }

    public String defaultMessage() {
        return defaultMessage;
    }
}
