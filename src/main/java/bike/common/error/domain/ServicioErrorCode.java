package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum ServicioErrorCode implements ErrorCode {

    // ── Servicio ──────────────────────────────────────────────
    SERVICIO_NO_ENCONTRADO        ("APP-SRV-001", "Servicio no encontrado"),
    TIPO_SERVICIO_NO_ENCONTRADO   ("APP-SRV-002", "Tipo de servicio no encontrado"),
    TARIFA_NO_ENCONTRADA          ("APP-SRV-003", "Tarifa no encontrada para el tipo de servicio"),
    TARIFA_NO_VIGENTE             ("APP-SRV-004", "No existe tarifa vigente para el período solicitado"),
    SERVICIO_YA_ACTIVO            ("DOM-SRV-001", "Ya existe un servicio activo para esta reserva"),
    SERVICIO_YA_FINALIZADO        ("DOM-SRV-002", "El servicio ya fue finalizado"),
    ESTACION_FIN_REQUERIDA        ("DOM-SRV-003", "Se requiere estación de destino para finalizar el servicio"),
    DURACION_INVALIDA             ("DOM-SRV-004", "La duración del servicio es inválida"),
    MILLAS_INVALIDAS              ("DOM-SRV-005", "El valor de millas recorridas es inválido");

    private final String codeSuffix;
    private final String defaultMessage;

    ServicioErrorCode(String codeSuffix, String defaultMessage) {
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
        return "SERVICIO";
    }
}