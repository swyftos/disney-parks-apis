package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x3 extends sm1 {
    public static final int APP_VENDOR_UUID_OPT_IN_FIELD_NUMBER = 1;
    public static final int CHILDREN_PROTECTION_ACT_RESTRICTED_FIELD_NUMBER = 3;
    private static final x3 DEFAULT_INSTANCE;
    public static final int LEGAL_PROMPT_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER = null;
    public static final int WATERMARK_ENABLED_FIELD_NUMBER = 2;
    private boolean appVendorUuidOptIn_;
    private boolean childrenProtectionActRestricted_;
    private q40 legalPrompt_;
    private boolean watermarkEnabled_;

    static {
        x3 x3Var = new x3();
        DEFAULT_INSTANCE = x3Var;
        sm1.j(x3.class, x3Var);
    }

    public static x3 v() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (mx5.a[lc1Var.ordinal()]) {
            case 1:
                return new x3();
            case 2:
                return new g76();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\t", new Object[]{"appVendorUuidOptIn_", "watermarkEnabled_", "childrenProtectionActRestricted_", "legalPrompt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (x3.class) {
                    try {
                        l21Var = PARSER;
                        if (l21Var == null) {
                            l21Var = new l21(DEFAULT_INSTANCE);
                            PARSER = l21Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return l21Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean t() {
        return this.appVendorUuidOptIn_;
    }

    public final boolean u() {
        return this.childrenProtectionActRestricted_;
    }

    public final boolean w() {
        return this.watermarkEnabled_;
    }
}
