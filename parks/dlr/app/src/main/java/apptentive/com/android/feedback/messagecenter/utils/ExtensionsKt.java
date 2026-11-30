package apptentive.com.android.feedback.messagecenter.utils;

import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.model.MessageCenterModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"convertToMessageCenterModel", "Lapptentive/com/android/feedback/model/MessageCenterModel;", "Lapptentive/com/android/feedback/message/MessageCenterInteraction;", "apptentive-message-center_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ExtensionsKt {
    @NotNull
    public static final MessageCenterModel convertToMessageCenterModel(@NotNull MessageCenterInteraction messageCenterInteraction) {
        Intrinsics.checkNotNullParameter(messageCenterInteraction, "<this>");
        return new MessageCenterModel(messageCenterInteraction.getMessageCenterId(), messageCenterInteraction.getTitle(), messageCenterInteraction.getBranding(), messageCenterInteraction.getComposer(), messageCenterInteraction.getGreeting(), messageCenterInteraction.getStatus(), messageCenterInteraction.getAutomatedMessage(), messageCenterInteraction.getErrorMessage(), messageCenterInteraction.getProfile());
    }
}
