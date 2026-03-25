package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum SuscripcionErrorCode implements ErrorCode {

    // ── Suscripción ──────────────────────────────────────────────
    PLAN_NO_ENCONTRADO            ("APP-SUS-001", "Plan de suscripción no encontrado"),
    PLAN_INACTIVO                 ("APP-SUS-002", "El plan de suscripción no está activo"),
    SUSCRIPCION_NO_ENCONTRADA     ("APP-SUS-003", "Suscripción no encontrada"),
    SUSCRIPCION_YA_ACTIVA         ("DOM-SUS-001", "El usuario ya tiene una suscripción activa"),
    SUSCRIPCION_EXPIRADA          ("DOM-SUS-002", "La suscripción ha expirado"),
    SUSCRIPCION_CANCELADA         ("DOM-SUS-003", "La suscripción fue cancelada"),
    VIAJES_AGOTADOS               ("DOM-SUS-004", "El plan no tiene viajes disponibles"),
    DURACION_VIAJE_EXCEDIDA       ("DOM-SUS-005", "Se superó la duración máxima de viaje del plan"),
    FECHA_VIGENCIA_INVALIDA       ("DOM-SUS-006", "Las fechas de vigencia del plan son inválidas");

    private final String codeSuffix;
    private final String defaultMessage;

    SuscripcionErrorCode(String codeSuffix, String defaultMessage) {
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
        return "SUSCRIPCION";
    }
}