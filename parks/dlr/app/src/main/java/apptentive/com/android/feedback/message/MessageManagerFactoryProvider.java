package apptentive.com.android.feedback.message;

import apptentive.com.android.core.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/message/MessageManagerFactoryProvider;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/message/MessageManagerFactory;", "Lapptentive/com/android/feedback/message/MessageManager;", "messageManager", "<init>", "(Lapptentive/com/android/feedback/message/MessageManager;)V", "get", "()Lapptentive/com/android/feedback/message/MessageManagerFactory;", "Lapptentive/com/android/feedback/message/MessageManager;", "getMessageManager", "()Lapptentive/com/android/feedback/message/MessageManager;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageManagerFactoryProvider implements s<MessageManagerFactory> {

    @NotNull
    private final MessageManager messageManager;

    public MessageManagerFactoryProvider(@NotNull MessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.messageManager = messageManager;
    }

    @NotNull
    public final MessageManager getMessageManager() {
        return this.messageManager;
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MessageManagerFactory m104get() {
        return new MessageManagerFactory() { // from class: apptentive.com.android.feedback.message.MessageManagerFactoryProvider.get.1
            @Override // apptentive.com.android.feedback.message.MessageManagerFactory
            @NotNull
            public MessageManager messageManager() {
                return MessageManagerFactoryProvider.this.getMessageManager();
            }
        };
    }
}
