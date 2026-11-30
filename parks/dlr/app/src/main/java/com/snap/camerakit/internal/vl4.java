package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vl4 extends sm1 {
    private static final vl4 DEFAULT_INSTANCE;
    public static final int ENDPOINTS_FIELD_NUMBER = 3;
    public static final int HOST_FIELD_NUMBER = 2;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private String id_ = Utils.Str.EMPTY_STRING;
    private String host_ = Utils.Str.EMPTY_STRING;
    private b75 endpoints_ = mz.d;

    static {
        vl4 vl4Var = new vl4();
        DEFAULT_INSTANCE = vl4Var;
        sm1.j(vl4.class, vl4Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (xy3.a[lc1Var.ordinal()]) {
            case 1:
                return new vl4();
            case 2:
                return new p94();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b", new Object[]{"id_", "host_", "endpoints_", z55.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (vl4.class) {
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

    public final b75 t() {
        return this.endpoints_;
    }

    public final String u() {
        return this.host_;
    }

    public final String v() {
        return this.id_;
    }
}
