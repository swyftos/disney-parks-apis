package apptentive.com.android.feedback.backend;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/backend/ConversationFetchResponse;", "", "id", "", "deviceId", "personId", NotificationUtils.KEY_TOKEN, "encryptionKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getEncryptionKey", "getId", "getPersonId", "getToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConversationFetchResponse {

    @NotNull
    private final String deviceId;

    @NotNull
    private final String encryptionKey;

    @NotNull
    private final String id;

    @NotNull
    private final String personId;

    @NotNull
    private final String token;

    public ConversationFetchResponse(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "personId");
        Intrinsics.checkNotNullParameter(str4, NotificationUtils.KEY_TOKEN);
        Intrinsics.checkNotNullParameter(str5, "encryptionKey");
        this.id = str;
        this.deviceId = str2;
        this.personId = str3;
        this.token = str4;
        this.encryptionKey = str5;
    }

    public static /* synthetic */ ConversationFetchResponse copy$default(ConversationFetchResponse conversationFetchResponse, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversationFetchResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = conversationFetchResponse.deviceId;
        }
        if ((i & 4) != 0) {
            str3 = conversationFetchResponse.personId;
        }
        if ((i & 8) != 0) {
            str4 = conversationFetchResponse.token;
        }
        if ((i & 16) != 0) {
            str5 = conversationFetchResponse.encryptionKey;
        }
        String str6 = str5;
        String str7 = str3;
        return conversationFetchResponse.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPersonId() {
        return this.personId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEncryptionKey() {
        return this.encryptionKey;
    }

    @NotNull
    public final ConversationFetchResponse copy(@NotNull String id2, @NotNull String deviceId, @NotNull String personId, @NotNull String token, @NotNull String encryptionKey) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(personId, "personId");
        Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
        Intrinsics.checkNotNullParameter(encryptionKey, "encryptionKey");
        return new ConversationFetchResponse(id2, deviceId, personId, token, encryptionKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationFetchResponse)) {
            return false;
        }
        ConversationFetchResponse conversationFetchResponse = (ConversationFetchResponse) other;
        return Intrinsics.areEqual(this.id, conversationFetchResponse.id) && Intrinsics.areEqual(this.deviceId, conversationFetchResponse.deviceId) && Intrinsics.areEqual(this.personId, conversationFetchResponse.personId) && Intrinsics.areEqual(this.token, conversationFetchResponse.token) && Intrinsics.areEqual(this.encryptionKey, conversationFetchResponse.encryptionKey);
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getEncryptionKey() {
        return this.encryptionKey;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPersonId() {
        return this.personId;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.personId.hashCode()) * 31) + this.token.hashCode()) * 31) + this.encryptionKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConversationFetchResponse(id=" + this.id + ", deviceId=" + this.deviceId + ", personId=" + this.personId + ", token=" + this.token + ", encryptionKey=" + this.encryptionKey + ')';
    }
}
