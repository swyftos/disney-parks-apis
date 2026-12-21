package apptentive.com.android.feedback.platform;

import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultStateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKState;", "", "(Ljava/lang/String;I)V", "UNINITIALIZED", "LOADING_APPTENTIVE_CLIENT_DEPENDENCIES", "LOADING_CONVERSATION_MANAGER_DEPENDENCIES", "LOADING_CONVERSATION", "LOADING_LEGACY_ROSTER", "PENDING_TOKEN", "READY", "ANONYMOUS", "LOGGED_IN", "LOGGED_OUT", "ERROR", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum SDKState {
    UNINITIALIZED,
    LOADING_APPTENTIVE_CLIENT_DEPENDENCIES,
    LOADING_CONVERSATION_MANAGER_DEPENDENCIES,
    LOADING_CONVERSATION,
    LOADING_LEGACY_ROSTER,
    PENDING_TOKEN,
    READY,
    ANONYMOUS,
    LOGGED_IN,
    LOGGED_OUT,
    ERROR
}
