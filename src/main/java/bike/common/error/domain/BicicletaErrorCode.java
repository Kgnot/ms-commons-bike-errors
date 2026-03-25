package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum BicicletaErrorCode implements ErrorCode {

    // ── Bicicleta ──────────────────────────────────────────────
    BICICLETA_NO_ENCONTRADA       ("APP-BIC-001", "Bicicleta no encontrada"),
    TIPO_BICICLETA_NO_ENCONTRADO  ("APP-BIC-002", "Tipo de bicicleta no encontrado"),
    BICICLETA_NO_DISPONIBLE       ("DOM-BIC-001", "La bicicleta no está disponible"),
    BICICLETA_EN_USO              ("DOM-BIC-002", "La bicicleta se encuentra en uso"),
    BICICLETA_EN_MANTENIMIENTO    ("DOM-BIC-003", "La bicicleta está en mantenimiento"),
    BICICLETA_YA_RESERVADA        ("DOM-BIC-004", "La bicicleta ya tiene una reserva activa"),
    BATERIA_INSUFICIENTE          ("DOM-BIC-005", "Nivel de batería insuficiente para iniciar el servicio"),
    NIVEL_BATERIA_INVALIDO        ("DOM-BIC-006", "El nivel de batería debe estar entre 0 y 100");

    private final String codeSuffix;
    private final String defaultMessage;

    BicicletaErrorCode(String codeSuffix, String defaultMessage) {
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
        return "BICICLETA";
    }
}