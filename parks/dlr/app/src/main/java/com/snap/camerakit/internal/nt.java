package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nt extends sm1 {
    private static final nt DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int SNAPCODE_DEEPLINK_FIELD_NUMBER = 2;
    public static final int SNAPCODE_IMAGE_URL_FIELD_NUMBER = 1;
    private String snapcodeImageUrl_ = Utils.Str.EMPTY_STRING;
    private String snapcodeDeeplink_ = Utils.Str.EMPTY_STRING;

    static {
        nt ntVar = new nt();
        DEFAULT_INSTANCE = ntVar;
        sm1.j(nt.class, ntVar);
    }

    public static nt t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (w8.a[lc1Var.ordinal()]) {
            case 1:
                return new nt();
            case 2:
                return new aj();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"snapcodeImageUrl_", "snapcodeDeeplink_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (nt.class) {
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

    public final String u() {
        return this.snapcodeDeeplink_;
    }

    public final String v() {
        return this.snapcodeImageUrl_;
    }
}
