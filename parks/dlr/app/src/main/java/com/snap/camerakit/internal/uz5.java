package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uz5 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final uz5 DEFAULT_INSTANCE;
    public static final int LEGAL_PROMPT_ID_FIELD_NUMBER = 2;
    public static final int LEGAL_PROMPT_RESULT_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER;
    private nz1 cameraKitEventBase_;
    private String legalPromptId_ = Utils.Str.EMPTY_STRING;
    private int legalPromptResult_;

    static {
        uz5 uz5Var = new uz5();
        DEFAULT_INSTANCE = uz5Var;
        sm1.j(uz5.class, uz5Var);
    }

    public static op5 A() {
        return (op5) DEFAULT_INSTANCE.n();
    }

    public static void s(uz5 uz5Var, e6 e6Var) {
        uz5Var.getClass();
        uz5Var.legalPromptResult_ = e6Var.a();
    }

    public static void t(uz5 uz5Var, nz1 nz1Var) {
        uz5Var.getClass();
        uz5Var.cameraKitEventBase_ = nz1Var;
    }

    public static void u(uz5 uz5Var, String str) {
        uz5Var.getClass();
        str.getClass();
        uz5Var.legalPromptId_ = str;
    }

    public static uz5 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (rf5.a[lc1Var.ordinal()]) {
            case 1:
                return new uz5();
            case 2:
                return new op5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\f", new Object[]{"cameraKitEventBase_", "legalPromptId_", "legalPromptResult_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (uz5.class) {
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

    public final nz1 w() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final String y() {
        return this.legalPromptId_;
    }

    public final e6 z() {
        e6 e6Var;
        int i = this.legalPromptResult_;
        if (i == 0) {
            e6Var = e6.CAMERA_KIT_LEGAL_PROMPT_MISSING;
        } else if (i != 1) {
            e6Var = i != 2 ? null : e6.CAMERA_KIT_LEGAL_PROMPT_DISMISSED;
        } else {
            e6Var = e6.CAMERA_KIT_LEGAL_PROMPT_ACCEPTED;
        }
        return e6Var == null ? e6.UNRECOGNIZED : e6Var;
    }
}
