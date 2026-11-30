package apptentive.com.android.feedback.messagecenter.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/utils/MessageCenterEvents;", "", "()V", "EVENT_NAME_ATTACH", "", "getEVENT_NAME_ATTACH", "()Ljava/lang/String;", "EVENT_NAME_ATTACHMENT_CANCEL", "getEVENT_NAME_ATTACHMENT_CANCEL", "EVENT_NAME_ATTACHMENT_DELETE", "getEVENT_NAME_ATTACHMENT_DELETE", "EVENT_NAME_CANCEL", "getEVENT_NAME_CANCEL", "EVENT_NAME_CLOSE", "getEVENT_NAME_CLOSE", "EVENT_NAME_PROFILE_CLOSE", "getEVENT_NAME_PROFILE_CLOSE", "EVENT_NAME_PROFILE_OPEN", "getEVENT_NAME_PROFILE_OPEN", "EVENT_NAME_PROFILE_SUBMIT", "getEVENT_NAME_PROFILE_SUBMIT", "EVENT_NAME_READ", "getEVENT_NAME_READ", "EVENT_NAME_SEND", "getEVENT_NAME_SEND", "EVENT_NAME_STATUS", "getEVENT_NAME_STATUS", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterEvents {

    @NotNull
    public static final MessageCenterEvents INSTANCE = new MessageCenterEvents();

    @NotNull
    private static final String EVENT_NAME_CLOSE = "close";

    @NotNull
    private static final String EVENT_NAME_CANCEL = "cancel";

    @NotNull
    private static final String EVENT_NAME_SEND = "send";

    @NotNull
    private static final String EVENT_NAME_READ = "read";

    @NotNull
    private static final String EVENT_NAME_STATUS = "status";

    @NotNull
    private static final String EVENT_NAME_PROFILE_OPEN = "profile_open";

    @NotNull
    private static final String EVENT_NAME_PROFILE_CLOSE = "profile_close";

    @NotNull
    private static final String EVENT_NAME_PROFILE_SUBMIT = "profile_submit";

    @NotNull
    private static final String EVENT_NAME_ATTACH = "attach";

    @NotNull
    private static final String EVENT_NAME_ATTACHMENT_DELETE = "attachment_delete";

    @NotNull
    private static final String EVENT_NAME_ATTACHMENT_CANCEL = "attachment_cancel";

    private MessageCenterEvents() {
    }

    @NotNull
    public final String getEVENT_NAME_ATTACH() {
        return EVENT_NAME_ATTACH;
    }

    @NotNull
    public final String getEVENT_NAME_ATTACHMENT_CANCEL() {
        return EVENT_NAME_ATTACHMENT_CANCEL;
    }

    @NotNull
    public final String getEVENT_NAME_ATTACHMENT_DELETE() {
        return EVENT_NAME_ATTACHMENT_DELETE;
    }

    @NotNull
    public final String getEVENT_NAME_CANCEL() {
        return EVENT_NAME_CANCEL;
    }

    @NotNull
    public final String getEVENT_NAME_CLOSE() {
        return EVENT_NAME_CLOSE;
    }

    @NotNull
    public final String getEVENT_NAME_PROFILE_CLOSE() {
        return EVENT_NAME_PROFILE_CLOSE;
    }

    @NotNull
    public final String getEVENT_NAME_PROFILE_OPEN() {
        return EVENT_NAME_PROFILE_OPEN;
    }

    @NotNull
    public final String getEVENT_NAME_PROFILE_SUBMIT() {
        return EVENT_NAME_PROFILE_SUBMIT;
    }

    @NotNull
    public final String getEVENT_NAME_READ() {
        return EVENT_NAME_READ;
    }

    @NotNull
    public final String getEVENT_NAME_SEND() {
        return EVENT_NAME_SEND;
    }

    @NotNull
    public final String getEVENT_NAME_STATUS() {
        return EVENT_NAME_STATUS;
    }
}
