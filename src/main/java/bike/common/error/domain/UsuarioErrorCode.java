package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum UsuarioErrorCode implements ErrorCode {

    // ── Usuario ──────────────────────────────────────────────
    USUARIO_NO_ENCONTRADO         ("APP-USR-001", "Usuario no encontrado"),
    NICKNAME_DUPLICADO            ("APP-USR-002", "El nickname ya está en uso"),
    USUARIO_YA_EXISTE             ("APP-USR-003", "Ya existe un usuario con estos datos"),
    FECHA_NACIMIENTO_INVALIDA     ("DOM-USR-001", "Fecha de nacimiento inválida"),
    TARJETA_FORMATO_INVALIDO      ("DOM-USR-002", "Formato de tarjeta de crédito inválido"),

    // ── Fidelización ──────────────────────────────────────────────
    FIDELIZACION_NO_ENCONTRADA    ("APP-FID-001", "Registro de fidelización no encontrado"),
    PUNTOS_INSUFICIENTES          ("DOM-FID-001", "Puntos insuficientes para el canje"),
    PUNTOS_NEGATIVOS              ("DOM-FID-002", "El saldo de puntos no puede ser negativo");

    private final String codeSuffix;
    private final String defaultMessage;

    UsuarioErrorCode(String codeSuffix, String defaultMessage) {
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
        return "USUARIO";
    }
}