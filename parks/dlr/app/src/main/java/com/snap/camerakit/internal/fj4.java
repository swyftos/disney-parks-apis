package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fj4 extends sm1 {
    private static final fj4 DEFAULT_INSTANCE;
    public static final int LOCALTIMESTAMP_FIELD_NUMBER = 2;
    public static final int LOCATIONID_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private String locationId_ = Utils.Str.EMPTY_STRING;
    private String localTimestamp_ = Utils.Str.EMPTY_STRING;

    static {
        fj4 fj4Var = new fj4();
        DEFAULT_INSTANCE = fj4Var;
        sm1.j(fj4.class, fj4Var);
    }

    public static fj4 s(byte[] bArr) {
        return (fj4) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    public static fj4 u() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ew3.a[lc1Var.ordinal()]) {
            case 1:
                return new fj4();
            case 2:
                return new b74();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"locationId_", "localTimestamp_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (fj4.class) {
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
