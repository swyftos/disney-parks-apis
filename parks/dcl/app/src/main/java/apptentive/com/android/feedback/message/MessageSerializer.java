package apptentive.com.android.feedback.message;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import com.inmobile.MMEConstants;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import org.jivesoftware.smackx.eme.element.ExplicitMessageEncryptionElement;

/* JADX INFO: compiled from: MessageSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/message/MessageSerializer;", "", "deleteMessageFile", "", "messageFile", "Ljava/io/File;", "loadMessages", "", "Lapptentive/com/android/feedback/message/DefaultMessageRepository$MessageEntry;", "saveMessages", MMEConstants.INAUTHENTICATE_MESSAGES, "updateConversionRoster", "conversationRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "updateEncryption", ExplicitMessageEncryptionElement.ELEMENT, "Lapptentive/com/android/encryption/Encryption;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface MessageSerializer {
    void deleteMessageFile(File messageFile);

    List<DefaultMessageRepository.MessageEntry> loadMessages() throws MessageSerializerException;

    void saveMessages(List<DefaultMessageRepository.MessageEntry> messages) throws MessageSerializerException;

    void updateConversionRoster(ConversationRoster conversationRoster);

    void updateEncryption(Encryption encryption);
}
