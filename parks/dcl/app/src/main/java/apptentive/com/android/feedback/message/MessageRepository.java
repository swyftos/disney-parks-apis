package apptentive.com.android.feedback.message;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.model.Message;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.MMEConstants;
import java.util.List;
import kotlin.Metadata;
import org.jivesoftware.smackx.eme.element.ExplicitMessageEncryptionElement;

/* JADX INFO: compiled from: MessageRepository.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/message/MessageRepository;", "", "addOrUpdateMessages", "", MMEConstants.INAUTHENTICATE_MESSAGES, "", "Lapptentive/com/android/feedback/model/Message;", "deleteMessage", "nonce", "", "getAllMessages", "getLastReceivedMessageIDFromEntries", AnalyticsConstants.LOG_OUT, "saveMessages", "updateConversationRoster", "conversationRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "updateEncryption", ExplicitMessageEncryptionElement.ELEMENT, "Lapptentive/com/android/encryption/Encryption;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface MessageRepository {
    void addOrUpdateMessages(List<Message> messages);

    void deleteMessage(String nonce);

    List<Message> getAllMessages();

    String getLastReceivedMessageIDFromEntries();

    void logout();

    void saveMessages();

    void updateConversationRoster(ConversationRoster conversationRoster);

    void updateEncryption(Encryption encryption);
}
