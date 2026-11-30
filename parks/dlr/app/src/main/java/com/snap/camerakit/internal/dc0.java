package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dc0 extends sm1 {
    public static final int BIRTHDATE_FIELD_NUMBER = 3;
    public static final int BITMOJI_INFO_FIELD_NUMBER = 8;
    public static final int COUNTRYCODE_FIELD_NUMBER = 5;
    private static final dc0 DEFAULT_INSTANCE;
    public static final int DISPLAY_NAME_FIELD_NUMBER = 4;
    public static final int FRIEND_INFO_FIELD_NUMBER = 9;
    private static volatile cs0 PARSER = null;
    public static final int SCORE_FIELD_NUMBER = 7;
    public static final int USERNAME_FIELD_NUMBER = 2;
    public static final int USER_ID_FIELD_NUMBER = 1;
    public static final int ZODIAC_FIELD_NUMBER = 10;
    private z76 bitmojiInfo_;
    private o2 friendInfo_;
    private long score_;
    private int zodiac_;
    private String userId_ = Utils.Str.EMPTY_STRING;
    private String username_ = Utils.Str.EMPTY_STRING;
    private String birthdate_ = Utils.Str.EMPTY_STRING;
    private String displayName_ = Utils.Str.EMPTY_STRING;
    private String countrycode_ = Utils.Str.EMPTY_STRING;

    static {
        dc0 dc0Var = new dc0();
        DEFAULT_INSTANCE = dc0Var;
        sm1.j(dc0.class, dc0Var);
    }

    public static void s(dc0 dc0Var, String str) {
        dc0Var.getClass();
        str.getClass();
        dc0Var.displayName_ = str;
    }

    public static void t(dc0 dc0Var, String str) {
        dc0Var.getClass();
        str.getClass();
        dc0Var.birthdate_ = str;
    }

    public static b20 v() {
        return (b20) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (or.a[lc1Var.ordinal()]) {
            case 1:
                return new dc0();
            case 2:
                return new b20();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\n\t\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0007\u0003\b\t\t\t\n\f", new Object[]{"userId_", "username_", "birthdate_", "displayName_", "countrycode_", "score_", "bitmojiInfo_", "friendInfo_", "zodiac_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (dc0.class) {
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
