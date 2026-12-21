package apptentive.com.android.feedback.conversation;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.SDK;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConversationRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000eH&J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000eH&J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationRepository;", "", "createConversation", "Lapptentive/com/android/feedback/model/Conversation;", "conversationId", "", "conversationToken", "getCurrentAppRelease", "Lapptentive/com/android/feedback/model/AppRelease;", "getCurrentDevice", "Lapptentive/com/android/feedback/model/Device;", "getCurrentSdk", "Lapptentive/com/android/feedback/model/SDK;", "initializeRepositoryWithRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "loadConversation", "saveConversation", "", "conversation", "saveRoster", "conversationRoster", "updateConversationRoster", "updateEncryption", "encryption", "Lapptentive/com/android/encryption/Encryption;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ConversationRepository {
    Conversation createConversation(String conversationId, String conversationToken);

    AppRelease getCurrentAppRelease();

    Device getCurrentDevice();

    SDK getCurrentSdk();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    ConversationRoster initializeRepositoryWithRoster();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    Conversation loadConversation();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    void saveConversation(Conversation conversation);

    void saveRoster(ConversationRoster conversationRoster);

    void updateConversationRoster(ConversationRoster conversationRoster);

    void updateEncryption(Encryption encryption);

    /* JADX INFO: compiled from: ConversationRepository.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Conversation createConversation$default(ConversationRepository conversationRepository, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createConversation");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return conversationRepository.createConversation(str, str2);
        }
    }
}
