package co.ujet.android.api.lib;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lco/ujet/android/api/lib/AuthToken;", "", "<init>", "()V", "", "<set-?>", "authToken", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Lco/ujet/android/api/lib/AuthTokenPayload;", "payload", "Lco/ujet/android/api/lib/AuthTokenPayload;", "b", "()Lco/ujet/android/api/lib/AuthTokenPayload;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class AuthToken {

    @SerializedName("authToken")
    private String authToken;

    @SerializedName("payload")
    private AuthTokenPayload payload;

    @Keep
    public AuthToken() {
        this.authToken = "";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AuthTokenPayload getPayload() {
        return this.payload;
    }

    public AuthToken(String authToken, AuthTokenPayload payload) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.authToken = authToken;
        this.payload = payload;
    }
}
