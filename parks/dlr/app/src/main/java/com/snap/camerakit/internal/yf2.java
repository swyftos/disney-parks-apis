package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yf2 extends sm1 {
    public static final int CREATED_TIME_FIELD_NUMBER = 5;
    private static final yf2 DEFAULT_INSTANCE;
    public static final int ENCRYPTION_DATA_FIELD_NUMBER = 8;
    public static final int EXPIRE_TIME_FIELD_NUMBER = 6;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER = null;
    public static final int PLAYER_ID_FIELD_NUMBER = 3;
    public static final int SESSION_DATA_FIELD_NUMBER = 4;
    public static final int SESSION_DEPTH_FIELD_NUMBER = 9;
    public static final int SESSION_ID_FIELD_NUMBER = 2;
    public static final int VERSION_FIELD_NUMBER = 7;
    private long createdTime_;
    private n70 encryptionData_;
    private long expireTime_;
    private xv1 sessionData_;
    private int sessionDepth_;
    private int version_;
    private String id_ = Utils.Str.EMPTY_STRING;
    private String sessionId_ = Utils.Str.EMPTY_STRING;
    private String playerId_ = Utils.Str.EMPTY_STRING;

    static {
        yf2 yf2Var = new yf2();
        DEFAULT_INSTANCE = yf2Var;
        sm1.j(yf2.class, yf2Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (dc.a[lc1Var.ordinal()]) {
            case 1:
                return new yf2();
            case 2:
                return new e62();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\t\u0005\u0002\u0006\u0002\u0007\u0004\b\t\t\u0004", new Object[]{"id_", "sessionId_", "playerId_", "sessionData_", "createdTime_", "expireTime_", "version_", "encryptionData_", "sessionDepth_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (yf2.class) {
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
