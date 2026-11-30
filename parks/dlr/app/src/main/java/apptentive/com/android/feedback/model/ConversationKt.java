package apptentive.com.android.feedback.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"hasConversationToken", "", "Lapptentive/com/android/feedback/model/Conversation;", "getHasConversationToken", "(Lapptentive/com/android/feedback/model/Conversation;)Z", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ConversationKt {
    public static final boolean getHasConversationToken(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        return conversation.getConversationToken() != null;
    }
}
