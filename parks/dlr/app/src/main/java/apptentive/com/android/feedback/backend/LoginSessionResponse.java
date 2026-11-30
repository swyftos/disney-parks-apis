package apptentive.com.android.feedback.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/backend/LoginSessionResponse;", "", "encryptionKey", "", "(Ljava/lang/String;)V", "getEncryptionKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LoginSessionResponse {

    @NotNull
    private final String encryptionKey;

    public LoginSessionResponse(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "encryptionKey");
        this.encryptionKey = str;
    }

    public static /* synthetic */ LoginSessionResponse copy$default(LoginSessionResponse loginSessionResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loginSessionResponse.encryptionKey;
        }
        return loginSessionResponse.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncryptionKey() {
        return this.encryptionKey;
    }

    @NotNull
    public final LoginSessionResponse copy(@NotNull String encryptionKey) {
        Intrinsics.checkNotNullParameter(encryptionKey, "encryptionKey");
        return new LoginSessionResponse(encryptionKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoginSessionResponse) && Intrinsics.areEqual(this.encryptionKey, ((LoginSessionResponse) other).encryptionKey);
    }

    @NotNull
    public final String getEncryptionKey() {
        return this.encryptionKey;
    }

    public int hashCode() {
        return this.encryptionKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoginSessionResponse(encryptionKey=" + this.encryptionKey + ')';
    }
}
