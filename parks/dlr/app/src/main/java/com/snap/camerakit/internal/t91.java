package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t91 extends sm1 {
    private static final t91 DEFAULT_INSTANCE;
    public static final int EVENTS_FIELD_NUMBER = 1;
    public static final int EXTENSION_EVENT_BASE_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER;
    private b75 events_ = mz.d;
    private y85 extensionEventBase_;

    static {
        t91 t91Var = new t91();
        DEFAULT_INSTANCE = t91Var;
        sm1.j(t91.class, t91Var);
    }

    public static void s(t91 t91Var, ArrayList arrayList) {
        b75 b75Var = t91Var.events_;
        if (!((a91) b75Var).a) {
            int size = b75Var.size();
            t91Var.events_ = b75Var.c(size == 0 ? 10 : size * 2);
        }
        t40.d(arrayList, t91Var.events_);
    }

    public static t91 u() {
        return DEFAULT_INSTANCE;
    }

    public static vz0 v() {
        return (vz0) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (xp0.a[lc1Var.ordinal()]) {
            case 1:
                return new t91();
            case 2:
                return new vz0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\t", new Object[]{"events_", xj5.class, "extensionEventBase_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (t91.class) {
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
