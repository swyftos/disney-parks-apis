package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qu5 extends sm1 {
    public static final int CHECKSUM_FIELD_NUMBER = 2;
    private static final qu5 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int URL_FIELD_NUMBER = 1;
    private String url_ = Utils.Str.EMPTY_STRING;
    private String checksum_ = Utils.Str.EMPTY_STRING;

    static {
        qu5 qu5Var = new qu5();
        DEFAULT_INSTANCE = qu5Var;
        sm1.j(qu5.class, qu5Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ra5.a[lc1Var.ordinal()]) {
            case 1:
                return new qu5();
            case 2:
                return new sk5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"url_", "checksum_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (qu5.class) {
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
}
