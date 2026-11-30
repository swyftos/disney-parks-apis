package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d10 extends sm1 {
    public static final int ACTION_SEQUENCE_COUNT_FIELD_NUMBER = 6;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    public static final int CAMERA_TYPE_FIELD_NUMBER = 7;
    private static final d10 DEFAULT_INSTANCE;
    public static final int INTERACTION_NAME_FIELD_NUMBER = 3;
    public static final int INTERACTION_VALUE_FIELD_NUMBER = 4;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int SESSION_TOTAL_COUNT_FIELD_NUMBER = 5;
    private long actionSequenceCount_;
    private nz1 cameraKitEventBase_;
    private int cameraType_;
    private long sessionTotalCount_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String interactionName_ = Utils.Str.EMPTY_STRING;
    private String interactionValue_ = Utils.Str.EMPTY_STRING;

    static {
        d10 d10Var = new d10();
        DEFAULT_INSTANCE = d10Var;
        sm1.j(d10.class, d10Var);
    }

    public static d10 D() {
        return DEFAULT_INSTANCE;
    }

    public static uq I() {
        return (uq) DEFAULT_INSTANCE.n();
    }

    public static void s(d10 d10Var, long j) {
        d10Var.sessionTotalCount_ = j;
    }

    public static void t(d10 d10Var, nz1 nz1Var) {
        d10Var.getClass();
        d10Var.cameraKitEventBase_ = nz1Var;
    }

    public static void u(d10 d10Var, rt2 rt2Var) {
        d10Var.getClass();
        d10Var.cameraType_ = rt2Var.a();
    }

    public static void v(d10 d10Var, String str) {
        d10Var.getClass();
        str.getClass();
        d10Var.interactionValue_ = str;
    }

    public static void w(d10 d10Var, long j) {
        d10Var.actionSequenceCount_ = j;
    }

    public static void x(d10 d10Var, String str) {
        d10Var.getClass();
        d10Var.lensId_ = str;
    }

    public static void y(d10 d10Var, String str) {
        d10Var.getClass();
        str.getClass();
        d10Var.interactionName_ = str;
    }

    public final long A() {
        return this.actionSequenceCount_;
    }

    public final nz1 B() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final rt2 C() {
        rt2 rt2Var;
        int i = this.cameraType_;
        if (i == 0) {
            rt2Var = rt2.CAMERA_KIT_CAMERA_TYPE_UNKNOWN;
        } else if (i != 1) {
            rt2Var = i != 2 ? null : rt2.CAMERA_KIT_CAMERA_TYPE_BACK;
        } else {
            rt2Var = rt2.CAMERA_KIT_CAMERA_TYPE_FRONT;
        }
        return rt2Var == null ? rt2.UNRECOGNIZED : rt2Var;
    }

    public final String E() {
        return this.interactionName_;
    }

    public final String F() {
        return this.interactionValue_;
    }

    public final String G() {
        return this.lensId_;
    }

    public final long H() {
        return this.sessionTotalCount_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (gg.a[lc1Var.ordinal()]) {
            case 1:
                return new d10();
            case 2:
                return new uq();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0003\u0006\u0003\u0007\f", new Object[]{"cameraKitEventBase_", "lensId_", "interactionName_", "interactionValue_", "sessionTotalCount_", "actionSequenceCount_", "cameraType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (d10.class) {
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
