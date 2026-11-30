package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o13 extends sm1 {
    private static final o13 DEFAULT_INSTANCE;
    public static final int GROUP_ID_FIELD_NUMBER = 2;
    public static final int LENS_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private String groupId_ = Utils.Str.EMPTY_STRING;
    private ue0 lens_;

    static {
        o13 o13Var = new o13();
        DEFAULT_INSTANCE = o13Var;
        sm1.j(o13.class, o13Var);
    }

    public static o13 t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (dh2.a[lc1Var.ordinal()]) {
            case 1:
                return new o13();
            case 2:
                return new qr2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002Ȉ", new Object[]{"lens_", "groupId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (o13.class) {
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

    public final ue0 u() {
        ue0 ue0Var = this.lens_;
        return ue0Var == null ? ue0.w() : ue0Var;
    }
}
