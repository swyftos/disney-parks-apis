package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ql4 extends sm1 {
    public static final int APP_ID_FIELD_NUMBER = 3;
    private static final ql4 DEFAULT_INSTANCE;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 2;
    public static final int GROUP_ID_FIELD_NUMBER = 5;
    public static final int LENS_ID_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private String sessionId_ = Utils.Str.EMPTY_STRING;
    private String deviceModel_ = Utils.Str.EMPTY_STRING;
    private String appId_ = Utils.Str.EMPTY_STRING;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String groupId_ = Utils.Str.EMPTY_STRING;

    static {
        ql4 ql4Var = new ql4();
        DEFAULT_INSTANCE = ql4Var;
        sm1.j(ql4.class, ql4Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (sy3.a[lc1Var.ordinal()]) {
            case 1:
                return new ql4();
            case 2:
                return new k94();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"sessionId_", "deviceModel_", "appId_", "lensId_", "groupId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (ql4.class) {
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
