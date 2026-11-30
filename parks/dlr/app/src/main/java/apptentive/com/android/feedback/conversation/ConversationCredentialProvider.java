package apptentive.com.android.feedback.conversation;

import apptentive.com.android.encryption.EncryptionKey;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "", "conversationId", "", "getConversationId", "()Ljava/lang/String;", "conversationPath", "getConversationPath", "conversationToken", "getConversationToken", "payloadEncryptionKey", "Lapptentive/com/android/encryption/EncryptionKey;", "getPayloadEncryptionKey", "()Lapptentive/com/android/encryption/EncryptionKey;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ConversationCredentialProvider {
    @Nullable
    String getConversationId();

    @NotNull
    String getConversationPath();

    @Nullable
    String getConversationToken();

    @Nullable
    EncryptionKey getPayloadEncryptionKey();
}
