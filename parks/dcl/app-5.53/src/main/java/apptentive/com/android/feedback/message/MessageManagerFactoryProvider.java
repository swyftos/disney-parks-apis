package apptentive.com.android.feedback.message;

import apptentive.com.android.core.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/message/MessageManagerFactoryProvider;", "Lapptentive/com/android/core/Provider;", "Lapptentive/com/android/feedback/message/MessageManagerFactory;", "messageManager", "Lapptentive/com/android/feedback/message/MessageManager;", "(Lapptentive/com/android/feedback/message/MessageManager;)V", "getMessageManager", "()Lapptentive/com/android/feedback/message/MessageManager;", "get", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageManagerFactoryProvider implements Provider<MessageManagerFactory> {
    private final MessageManager messageManager;

    public MessageManagerFactoryProvider(MessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.messageManager = messageManager;
    }

    public final MessageManager getMessageManager() {
        return this.messageManager;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MessageManagerFactory m100get() {
        return new MessageManagerFactory() { // from class: apptentive.com.android.feedback.message.MessageManagerFactoryProvider.get.1
            @Override // apptentive.com.android.feedback.message.MessageManagerFactory
            public MessageManager messageManager() {
                return MessageManagerFactoryProvider.this.getMessageManager();
            }
        };
    }
}
