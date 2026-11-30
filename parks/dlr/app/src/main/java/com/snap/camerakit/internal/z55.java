package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z55 extends sm1 {
    private static final z55 DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int PARAMETERS_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER = null;
    public static final int PATH_FIELD_NUMBER = 1;
    private static final dn4 methods_converter_ = new zo3();
    private int methodsMemoizedSerializedSize;
    private String path_ = Utils.Str.EMPTY_STRING;
    private va4 methods_ = q61.d;
    private b75 parameters_ = mz.d;

    static {
        z55 z55Var = new z55();
        DEFAULT_INSTANCE = z55Var;
        sm1.j(z55.class, z55Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (fz3.a[lc1Var.ordinal()]) {
            case 1:
                return new z55();
            case 2:
                return new w94();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001Ȉ\u0002,\u0003\u001b", new Object[]{"path_", "methods_", "parameters_", j6.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (z55.class) {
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

    public final ax4 t() {
        return new ax4(this.methods_, methods_converter_);
    }

    public final b75 u() {
        return this.parameters_;
    }

    public final String v() {
        return this.path_;
    }
}
