package bike.common.error.domain;

import bike.common.error.ErrorCode;

public enum BilleteraErrorCode implements ErrorCode {

    // ── Cuenta ──────────────────────────────────────────────
    CUENTA_NO_ENCONTRADA          ("APP-CTA-001", "Cuenta no encontrada"),
    CUENTA_YA_EXISTE              ("APP-CTA-002", "Ya existe una cuenta para este usuario"),
    USUARIO_NO_AUTORIZADO_CUENTA  ("APP-CTA-003", "Usuario no autorizado para operar la cuenta"),
    SALDO_INSUFICIENTE            ("DOM-CTA-001", "Saldo insuficiente"),
    MONTO_INVALIDO                ("DOM-CTA-002", "El monto de la operación es inválido"),

    // ── Moneda ──────────────────────────────────────────────
    MONEDA_NO_ENCONTRADA          ("APP-MON-001", "Moneda no encontrada"),
    MONEDA_INVALIDA               ("DOM-MON-001", "Moneda inválida para esta operación"),

    // ── Transacción ─────────────────────────────────────────
    TRANSACCION_NO_ENCONTRADA     ("APP-TRX-001", "Transacción no encontrada"),
    TRANSACCION_DUPLICADA         ("APP-TRX-002", "Transacción duplicada"),
    TIPO_TRANSACCION_INVALIDO     ("DOM-TRX-001", "Tipo de transacción inválido"),

    // ── Entidad de pago ─────────────────────────────────────
    ENTIDAD_PAGO_NO_ENCONTRADA    ("APP-ENT-001", "Entidad de pago no encontrada"),
    ENTIDAD_PAGO_NO_SOPORTADA     ("DOM-ENT-001", "Entidad de pago no soportada");

    private final String codeSuffix;
    private final String defaultMessage;

    BilleteraErrorCode(String codeSuffix, String defaultMessage) {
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
        return "BILLETERA";
    }
}