package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum AuthErrorCode implements ErrorCode {

    // ── Autenticación ──────────────────────────────────────────────
    CREDENCIALES_INVALIDAS    ("APP-AUTH-001", "Credenciales inválidas"),
    TOKEN_INVALIDO            ("APP-AUTH-002", "Token de acceso inválido o expirado"),
    TOKEN_REQUERIDO           ("APP-AUTH-003", "Se requiere token de autenticación"),
    ROL_NO_ENCONTRADO         ("APP-AUTH-004", "Rol no encontrado"),
    ROL_SIN_PERMISO           ("APP-AUTH-005", "El rol no tiene permiso para esta operación"),
    USUARIO_INACTIVO          ("APP-AUTH-006", "La cuenta de usuario está inactiva"),
    EMAIL_YA_REGISTRADO       ("APP-AUTH-007", "El correo electrónico ya está registrado"),
    CONTRASENA_INSEGURA       ("DOM-AUTH-001", "La contraseña no cumple los requisitos mínimos");

    private final String codeSuffix;
    private final String defaultMessage;

    AuthErrorCode(String codeSuffix, String defaultMessage) {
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
        return "AUTH";
    }
}