package co.ujet.android.data.constant;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum CallFailReason {
    /* JADX INFO: Fake field, exist only in values array */
    Nothing("nothing", 0),
    /* JADX INFO: Fake field, exist only in values array */
    Unknown(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN, 10001),
    /* JADX INFO: Fake field, exist only in values array */
    Expired("expired", 11001),
    EndUserCanceled("canceled", 20001),
    EndUserRejected("rejected", 20002),
    EndUserAbandoned("abandoned", 20003),
    /* JADX INFO: Fake field, exist only in values array */
    EndUserInMenuAbandoned("in_menu_abandoned", 20004),
    /* JADX INFO: Fake field, exist only in values array */
    EndUserBusy("busy", 21001),
    /* JADX INFO: Fake field, exist only in values array */
    EndUserWrongNumber("wrong_number", 21002),
    /* JADX INFO: Fake field, exist only in values array */
    EndUserNoAnswer("no_answer", 21003),
    /* JADX INFO: Fake field, exist only in values array */
    EndUserNotificationFailed("noti_failed", 22001),
    EndUserPhoneDenied("eu_phone_denied", 23001),
    VoipTwilioError("voip_twilio_error", 41001),
    /* JADX INFO: Fake field, exist only in values array */
    VoipConnectionSignal("voip_conn_signal", 44003),
    VoipNexmoError("voip_nexmo_error", 45001);

    public final String a;
    public final int b;

    CallFailReason(String str, int i2) {
        this.a = str;
        this.b = i2;
    }

    public static CallFailReason a(String str) {
        for (CallFailReason callFailReason : values()) {
            if (callFailReason.a.equals(str)) {
                return callFailReason;
            }
        }
        return null;
    }

    public final boolean a() {
        int i2 = this.b;
        return 41001 <= i2 && i2 <= 44003;
    }
}
