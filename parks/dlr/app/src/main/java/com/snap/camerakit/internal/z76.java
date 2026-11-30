package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z76 extends sm1 {
    public static final int AVATAR_ID_FIELD_NUMBER = 1;
    private static final z76 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int SELFIE_ID_FIELD_NUMBER = 2;
    private String avatarId_ = Utils.Str.EMPTY_STRING;
    private String selfieId_ = Utils.Str.EMPTY_STRING;

    static {
        z76 z76Var = new z76();
        DEFAULT_INSTANCE = z76Var;
        sm1.j(z76.class, z76Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (zn5.a[lc1Var.ordinal()]) {
            case 1:
                return new z76();
            case 2:
                return new ey5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"avatarId_", "selfieId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (z76.class) {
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
