package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wa0 extends sm1 {
    public static final int API_TOKEN_SUBJECT_ENC_FIELD_NUMBER = 3;
    public static final int API_TOKEN_SUBJECT_FIELD_NUMBER = 2;
    public static final int APPLICATION_ID_ENC_FIELD_NUMBER = 5;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    public static final int CONFIGURATION_DATA_ENC_FIELD_NUMBER = 6;
    private static final wa0 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int PROCESS_NAME_ENC_FIELD_NUMBER = 7;
    public static final int USER_AGENT_ENC_FIELD_NUMBER = 4;
    private nz1 cameraKitEventBase_;
    private String apiTokenSubject_ = Utils.Str.EMPTY_STRING;
    private String apiTokenSubjectEnc_ = Utils.Str.EMPTY_STRING;
    private String userAgentEnc_ = Utils.Str.EMPTY_STRING;
    private String applicationIdEnc_ = Utils.Str.EMPTY_STRING;
    private String configurationDataEnc_ = Utils.Str.EMPTY_STRING;
    private String processNameEnc_ = Utils.Str.EMPTY_STRING;

    static {
        wa0 wa0Var = new wa0();
        DEFAULT_INSTANCE = wa0Var;
        sm1.j(wa0.class, wa0Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (rf.a[lc1Var.ordinal()]) {
            case 1:
                return new wa0();
            case 2:
                return new fq();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"cameraKitEventBase_", "apiTokenSubject_", "apiTokenSubjectEnc_", "userAgentEnc_", "applicationIdEnc_", "configurationDataEnc_", "processNameEnc_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (wa0.class) {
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
