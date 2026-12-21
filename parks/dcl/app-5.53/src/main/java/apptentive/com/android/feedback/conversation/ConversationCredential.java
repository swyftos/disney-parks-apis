package apptentive.com.android.feedback.conversation;

import apptentive.com.android.encryption.EncryptionKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationCredential.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationCredential;", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "conversationToken", "", "conversationId", "payloadEncryptionKey", "Lapptentive/com/android/encryption/EncryptionKey;", "conversationPath", "(Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/encryption/EncryptionKey;Ljava/lang/String;)V", "getConversationId", "()Ljava/lang/String;", "getConversationPath", "getConversationToken", "getPayloadEncryptionKey", "()Lapptentive/com/android/encryption/EncryptionKey;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConversationCredential implements ConversationCredentialProvider {
    private final String conversationId;
    private final String conversationPath;
    private final String conversationToken;
    private final EncryptionKey payloadEncryptionKey;

    public static /* synthetic */ ConversationCredential copy$default(ConversationCredential conversationCredential, String str, String str2, EncryptionKey encryptionKey, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversationCredential.getConversationToken();
        }
        if ((i & 2) != 0) {
            str2 = conversationCredential.getConversationId();
        }
        if ((i & 4) != 0) {
            encryptionKey = conversationCredential.getPayloadEncryptionKey();
        }
        if ((i & 8) != 0) {
            str3 = conversationCredential.getConversationPath();
        }
        return conversationCredential.copy(str, str2, encryptionKey, str3);
    }

    public final String component1() {
        return getConversationToken();
    }

    public final String component2() {
        return getConversationId();
    }

    public final EncryptionKey component3() {
        return getPayloadEncryptionKey();
    }

    public final String component4() {
        return getConversationPath();
    }

    public final ConversationCredential copy(String conversationToken, String conversationId, EncryptionKey payloadEncryptionKey, String conversationPath) {
        Intrinsics.checkNotNullParameter(conversationPath, "conversationPath");
        return new ConversationCredential(conversationToken, conversationId, payloadEncryptionKey, conversationPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationCredential)) {
            return false;
        }
        ConversationCredential conversationCredential = (ConversationCredential) other;
        return Intrinsics.areEqual(getConversationToken(), conversationCredential.getConversationToken()) && Intrinsics.areEqual(getConversationId(), conversationCredential.getConversationId()) && Intrinsics.areEqual(getPayloadEncryptionKey(), conversationCredential.getPayloadEncryptionKey()) && Intrinsics.areEqual(getConversationPath(), conversationCredential.getConversationPath());
    }

    public int hashCode() {
        return ((((((getConversationToken() == null ? 0 : getConversationToken().hashCode()) * 31) + (getConversationId() == null ? 0 : getConversationId().hashCode())) * 31) + (getPayloadEncryptionKey() != null ? getPayloadEncryptionKey().hashCode() : 0)) * 31) + getConversationPath().hashCode();
    }

    public String toString() {
        return "ConversationCredential(conversationToken=" + getConversationToken() + ", conversationId=" + getConversationId() + ", payloadEncryptionKey=" + getPayloadEncryptionKey() + ", conversationPath=" + getConversationPath() + ')';
    }

    public ConversationCredential(String str, String str2, EncryptionKey encryptionKey, String str3) {
        Intrinsics.checkNotNullParameter(str3, "conversationPath");
        this.conversationToken = str;
        this.conversationId = str2;
        this.payloadEncryptionKey = encryptionKey;
        this.conversationPath = str3;
    }

    public /* synthetic */ ConversationCredential(String str, String str2, EncryptionKey encryptionKey, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : encryptionKey, str3);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationCredentialProvider
    public String getConversationToken() {
        return this.conversationToken;
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationCredentialProvider
    public String getConversationId() {
        return this.conversationId;
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationCredentialProvider
    public EncryptionKey getPayloadEncryptionKey() {
        return this.payloadEncryptionKey;
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationCredentialProvider
    public String getConversationPath() {
        return this.conversationPath;
    }
}
