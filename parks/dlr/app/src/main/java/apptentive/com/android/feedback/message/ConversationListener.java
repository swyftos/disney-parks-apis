package apptentive.com.android.feedback.message;

import apptentive.com.android.feedback.model.Conversation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/message/ConversationListener;", "", "onConversationChanged", "", "conversation", "Lapptentive/com/android/feedback/model/Conversation;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ConversationListener {
    void onConversationChanged(@NotNull Conversation conversation);
}
