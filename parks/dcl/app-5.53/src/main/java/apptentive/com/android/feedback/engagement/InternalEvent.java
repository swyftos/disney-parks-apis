package apptentive.com.android.feedback.engagement;

import kotlin.Metadata;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/InternalEvent;", "", "labelName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabelName", "()Ljava/lang/String;", "EVENT_REQUEST", "EVENT_SHOWN", "EVENT_NOT_SHOWN", "EVENT_NOT_SUPPORTED", "EVENT_LAUNCH", "APP_LAUNCH", "APP_EXIT", "SDK_LOGOUT", "SDK_LOGIN", "EVENT_MESSAGE_HTTP_ERROR", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum InternalEvent {
    EVENT_REQUEST("request"),
    EVENT_SHOWN("shown"),
    EVENT_NOT_SHOWN("not_shown"),
    EVENT_NOT_SUPPORTED("not_supported"),
    EVENT_LAUNCH("launch"),
    APP_LAUNCH("launch"),
    APP_EXIT("exit"),
    SDK_LOGOUT("logout"),
    SDK_LOGIN("login"),
    EVENT_MESSAGE_HTTP_ERROR("message_http_error");

    private final String labelName;

    InternalEvent(String str) {
        this.labelName = str;
    }

    public final String getLabelName() {
        return this.labelName;
    }
}
