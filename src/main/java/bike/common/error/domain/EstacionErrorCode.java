package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum EstacionErrorCode implements ErrorCode {

    // ── Estación ──────────────────────────────────────────────
    ESTACION_NO_ENCONTRADA        ("APP-EST-001", "Estación no encontrada"),
    ESTACION_INACTIVA             ("APP-EST-002", "La estación no está operativa"),
    ESTACION_EN_MANTENIMIENTO     ("APP-EST-003", "La estación está en mantenimiento"),
    CAPACIDAD_INSUFICIENTE        ("DOM-EST-001", "La estación no tiene capacidad disponible"),
    CAPACIDAD_EXCEDIDA            ("DOM-EST-002", "La operación excede la capacidad total de la estación"),
    COORDENADAS_INVALIDAS         ("DOM-EST-003", "Coordenadas geográficas inválidas");

    private final String codeSuffix;
    private final String defaultMessage;

    EstacionErrorCode(String codeSuffix, String defaultMessage) {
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
        return "ESTACION";
    }
}