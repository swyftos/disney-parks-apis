package com.onetrust.otpublishers.headless.Public.OTUIDisplayReason;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OTUIDisplayReason {
    public final String a;
    public final int b;
    public final String c;

    public OTUIDisplayReason(int i, String str) {
        this.b = i;
        this.c = str;
        this.a = i + " - " + str;
    }

    public int getResponseCode() {
        return this.b;
    }

    public String getResponseMessage() {
        return this.c;
    }

    public String logReason() {
        return this.a;
    }

    public String toString() {
        return "OTUIDisplayReason{logMessage='" + this.a + "', responseCode=" + this.b + ", responseMessage='" + this.c + "'}";
    }

    public static String getResponseMessage(int i) {
        switch (i) {
            case 101:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_GEO_RULE_ENABLED;
            case 102:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_RE_CONSENT;
            case 103:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_RE_CONSENT_EXPIRED;
            case 104:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_TC_STRING_EXPIRED;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED /* 105 */:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_CONSENT_EXPIRED;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF /* 106 */:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED /* 107 */:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_SYNC_FAILED;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_BACKWARD_COMPATIBILITY /* 108 */:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_BACKWARD_COMPATIBILITY;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_MOVED_REGION /* 109 */:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_MOVED_REGION;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED /* 110 */:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_SHOW_BANNER_CALLED;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED /* 111 */:
                return "Displaying OT Banner because new category or purpose addition is detected.";
            default:
                switch (i) {
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED /* 201 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_GEO_RULE_ENABLED;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT /* 202 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_RE_CONSENT;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED /* 203 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_RE_CONSENT_EXPIRED;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED /* 204 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_TC_STRING_EXPIRED;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED /* 205 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_CONSENT_EXPIRED;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF /* 206 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_SERVICE_SPECIFIC_OFF;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED /* 207 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_SYNC_FAILED;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY /* 208 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_BACKWARD_COMPATIBILITY;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION /* 209 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_MOVED_REGION;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED /* 210 */:
                        return OTUIDisplayReasonMessage.PC_SHOWN_SHOW_PC_CALLED;
                    case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED /* 211 */:
                        return "Displaying OT Banner because new category or purpose addition is detected.";
                    default:
                        return "Banner / PC shown, not defined reason code.";
                }
        }
    }
}
