package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pf4 extends sm1 {
    public static final int APP_BUILD_FIELD_NUMBER = 15;
    public static final int APP_TYPE_FIELD_NUMBER = 114;
    public static final int APP_VERSION_FIELD_NUMBER = 14;
    public static final int CITY_FIELD_NUMBER = 7;
    public static final int COLLECTION_FIELD_NUMBER = 109;
    public static final int COUNTRY_FIELD_NUMBER = 6;
    private static final pf4 DEFAULT_INSTANCE;
    public static final int EVENT_DATA_FIELD_NUMBER = 100;
    public static final int EVENT_ID_FIELD_NUMBER = 9;
    public static final int EVENT_NAME_FIELD_NUMBER = 1;
    public static final int EVENT_TIME_FIELD_NUMBER = 102;
    public static final int INSTANCE_ID_FIELD_NUMBER = 10;
    public static final int MAX_SEQUENCE_ID_ON_INSTANCE_FIELD_NUMBER = 104;
    public static final int OS_TYPE_FIELD_NUMBER = 12;
    public static final int OS_VERSION_FIELD_NUMBER = 13;
    private static volatile cs0 PARSER = null;
    public static final int REGION_FIELD_NUMBER = 8;
    public static final int SEQUENCE_ID_FIELD_NUMBER = 11;
    public static final int SERVER_RECEIPT_TIME_FIELD_NUMBER = 103;
    public static final int SERVER_TS_FIELD_NUMBER = 3;
    public static final int SERVER_UPLOAD_TS_FIELD_NUMBER = 101;
    public static final int SERVICE_ID_FIELD_NUMBER = 111;
    public static final int SPECTRUM_INSTANCE_ID_FIELD_NUMBER = 116;
    public static final int SPECTRUM_SEQUENCE_ID_FIELD_NUMBER = 118;
    public static final int USER_AGENT_FIELD_NUMBER = 5;
    public static final int USER_GUID_FIELD_NUMBER = 106;
    public static final int USER_ID_FIELD_NUMBER = 4;
    private int appType_;
    private int collection_;
    private n36 eventData_;
    private double eventTime_;
    private long maxSequenceIdOnInstance_;
    private long sequenceId_;
    private double serverReceiptTime_;
    private double serverTs_;
    private double serverUploadTs_;
    private long spectrumSequenceId_;
    private String eventName_ = Utils.Str.EMPTY_STRING;
    private String userId_ = Utils.Str.EMPTY_STRING;
    private String userAgent_ = Utils.Str.EMPTY_STRING;
    private String country_ = Utils.Str.EMPTY_STRING;
    private String city_ = Utils.Str.EMPTY_STRING;
    private String region_ = Utils.Str.EMPTY_STRING;
    private String eventId_ = Utils.Str.EMPTY_STRING;
    private String instanceId_ = Utils.Str.EMPTY_STRING;
    private String osType_ = Utils.Str.EMPTY_STRING;
    private String osVersion_ = Utils.Str.EMPTY_STRING;
    private String appVersion_ = Utils.Str.EMPTY_STRING;
    private String appBuild_ = Utils.Str.EMPTY_STRING;
    private String userGuid_ = Utils.Str.EMPTY_STRING;
    private String serviceId_ = Utils.Str.EMPTY_STRING;
    private String spectrumInstanceId_ = Utils.Str.EMPTY_STRING;

    static {
        pf4 pf4Var = new pf4();
        DEFAULT_INSTANCE = pf4Var;
        sm1.j(pf4.class, pf4Var);
    }

    public static pf4 s(byte[] bArr) {
        return (pf4) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    public static void t(pf4 pf4Var) {
        pf4Var.getClass();
        pf4Var.osType_ = "Android";
    }

    public static void u(pf4 pf4Var, long j) {
        pf4Var.sequenceId_ = j;
    }

    public static void v(pf4 pf4Var, n36 n36Var) {
        pf4Var.getClass();
        pf4Var.eventData_ = n36Var;
    }

    public static void w(pf4 pf4Var, String str) {
        pf4Var.getClass();
        str.getClass();
        pf4Var.osVersion_ = str;
    }

    public static m34 z() {
        return (m34) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (js3.a[lc1Var.ordinal()]) {
            case 1:
                return new pf4();
            case 2:
                return new m34();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0019\u0000\u0000\u0001v\u0019\u0000\u0000\u0000\u0001Ȉ\u0003\u0000\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000b\u0003\fȈ\rȈ\u000eȈ\u000fȈd\te\u0000f\u0000g\u0000h\u0003jȈm\foȈr\ftȈv\u0003", new Object[]{"eventName_", "serverTs_", "userId_", "userAgent_", "country_", "city_", "region_", "eventId_", "instanceId_", "sequenceId_", "osType_", "osVersion_", "appVersion_", "appBuild_", "eventData_", "serverUploadTs_", "eventTime_", "serverReceiptTime_", "maxSequenceIdOnInstance_", "userGuid_", "collection_", "serviceId_", "appType_", "spectrumInstanceId_", "spectrumSequenceId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (pf4.class) {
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

    public final n36 y() {
        n36 n36Var = this.eventData_;
        return n36Var == null ? n36.q0() : n36Var;
    }
}
