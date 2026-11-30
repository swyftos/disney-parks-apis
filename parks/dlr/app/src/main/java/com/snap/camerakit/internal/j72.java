package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j72 extends sm1 {
    private static final j72 DEFAULT_INSTANCE;
    public static final int GROUP_ID_FIELD_NUMBER = 2;
    public static final int LENS_ID_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String groupId_ = Utils.Str.EMPTY_STRING;

    static {
        j72 j72Var = new j72();
        DEFAULT_INSTANCE = j72Var;
        sm1.j(j72.class, j72Var);
    }

    public static void s(j72 j72Var, String str) {
        j72Var.getClass();
        str.getClass();
        j72Var.lensId_ = str;
    }

    public static void t(j72 j72Var, String str) {
        j72Var.getClass();
        str.getClass();
        j72Var.groupId_ = str;
    }

    public static j72 v() {
        return DEFAULT_INSTANCE;
    }

    public static ex1 w() {
        return (ex1) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (hn1.a[lc1Var.ordinal()]) {
            case 1:
                return new j72();
            case 2:
                return new ex1();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"lensId_", "groupId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (j72.class) {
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
