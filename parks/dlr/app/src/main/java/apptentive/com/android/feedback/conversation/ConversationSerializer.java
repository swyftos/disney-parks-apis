package apptentive.com.android.feedback.conversation;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.model.Conversation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003H&¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "", "initializeSerializer", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "loadConversation", "Lapptentive/com/android/feedback/model/Conversation;", "saveConversation", "", "conversation", "saveRoster", "conversationRoster", "setEncryption", "encryption", "Lapptentive/com/android/encryption/Encryption;", "setRoster", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ConversationSerializer {
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @NotNull
    ConversationRoster initializeSerializer();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Nullable
    Conversation loadConversation();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    void saveConversation(@NotNull Conversation conversation);

    void saveRoster(@NotNull ConversationRoster conversationRoster);

    void setEncryption(@NotNull Encryption encryption);

    void setRoster(@NotNull ConversationRoster conversationRoster);
}
