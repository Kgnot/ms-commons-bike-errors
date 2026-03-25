package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum ReservaErrorCode implements ErrorCode {

    // ── Reserva ──────────────────────────────────────────────
    RESERVA_NO_ENCONTRADA         ("APP-RES-001", "Reserva no encontrada"),
    RESERVA_YA_EXISTE             ("APP-RES-002", "El usuario ya tiene una reserva activa"),
    RESERVA_EXPIRADA              ("DOM-RES-001", "La reserva ha expirado"),
    RESERVA_CANCELADA             ("DOM-RES-002", "La reserva fue cancelada"),
    RESERVA_YA_FINALIZADA         ("DOM-RES-003", "La reserva ya fue finalizada"),
    RESERVA_EN_USO                ("DOM-RES-004", "La reserva está en curso, no puede modificarse"),
    FECHA_EXPIRACION_INVALIDA     ("DOM-RES-005", "La fecha de expiración es inválida");

    private final String codeSuffix;
    private final String defaultMessage;

    ReservaErrorCode(String codeSuffix, String defaultMessage) {
        this.codeSuffix = codeSuffix;
        this.defaultMessage = defaultMessage;
    }

    @Override
    public String buildCode(String servicePrefix) {
        return servicePrefix + "-" + codeSuffix;
    }

    @Override
    public String defaultMessage() {
        return defaultMessage;
    }

    @Override
    public String getDomain() {
        return "RESERVA";
    }
}