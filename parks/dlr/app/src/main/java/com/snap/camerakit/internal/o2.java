package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o2 extends sm1 {
    private static final o2 DEFAULT_INSTANCE;
    public static final int FRIENDSHIP_START_FIELD_NUMBER = 1;
    public static final int LAST_INTERACTION_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int STREAK_FIELD_NUMBER = 3;
    private nk4 friendshipStart_;
    private nk4 lastInteraction_;
    private int streak_;

    static {
        o2 o2Var = new o2();
        DEFAULT_INSTANCE = o2Var;
        sm1.j(o2.class, o2Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (dw5.a[lc1Var.ordinal()]) {
            case 1:
                return new o2();
            case 2:
                return new w56();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\u000b", new Object[]{"friendshipStart_", "lastInteraction_", "streak_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (o2.class) {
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
