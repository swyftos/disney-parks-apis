package apptentive.com.android.feedback.dependencyprovider;

import apptentive.com.android.core.s;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.messagecenter.utils.ExtensionsKt;
import apptentive.com.android.feedback.model.MessageCenterModel;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/dependencyprovider/MessageCenterModelProvider;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/dependencyprovider/MessageCenterModelFactory;", "Lapptentive/com/android/feedback/message/MessageCenterInteraction;", TextModalViewModel.CODE_POINT_INTERACTION, "<init>", "(Lapptentive/com/android/feedback/message/MessageCenterInteraction;)V", "get", "()Lapptentive/com/android/feedback/dependencyprovider/MessageCenterModelFactory;", "Lapptentive/com/android/feedback/message/MessageCenterInteraction;", "getInteraction", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterModelProvider implements s<MessageCenterModelFactory> {

    @NotNull
    private final MessageCenterInteraction interaction;

    public MessageCenterModelProvider(@NotNull MessageCenterInteraction messageCenterInteraction) {
        Intrinsics.checkNotNullParameter(messageCenterInteraction, TextModalViewModel.CODE_POINT_INTERACTION);
        this.interaction = messageCenterInteraction;
    }

    @NotNull
    public final MessageCenterInteraction getInteraction() {
        return this.interaction;
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MessageCenterModelFactory m67get() {
        return new MessageCenterModelFactory() { // from class: apptentive.com.android.feedback.dependencyprovider.MessageCenterModelProvider.get.1
            @Override // apptentive.com.android.feedback.dependencyprovider.MessageCenterModelFactory
            @NotNull
            public MessageCenterModel messageCenterModel() {
                return ExtensionsKt.convertToMessageCenterModel(MessageCenterModelProvider.this.getInteraction());
            }
        };
    }
}
