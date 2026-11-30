package com.disney.id.android.core.consenttoken;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/consenttoken/ConsentTokenResponse;", C4Constants.LogDomain.DEFAULT, "createOneTrustToken", "Lcom/disney/id/android/core/consenttoken/ConsentToken;", "<init>", "(Lcom/disney/id/android/core/consenttoken/ConsentToken;)V", "getCreateOneTrustToken", "()Lcom/disney/id/android/core/consenttoken/ConsentToken;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ConsentTokenResponse {
    public static final int $stable = 0;

    @SerializedName("createOneTrustToken")
    @NotNull
    private final ConsentToken createOneTrustToken;

    public ConsentTokenResponse(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "createOneTrustToken");
        this.createOneTrustToken = consentToken;
    }

    public static /* synthetic */ ConsentTokenResponse copy$default(ConsentTokenResponse consentTokenResponse, ConsentToken consentToken, int i, Object obj) {
        if ((i & 1) != 0) {
            consentToken = consentTokenResponse.createOneTrustToken;
        }
        return consentTokenResponse.copy(consentToken);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConsentToken getCreateOneTrustToken() {
        return this.createOneTrustToken;
    }

    @NotNull
    public final ConsentTokenResponse copy(@NotNull ConsentToken createOneTrustToken) {
        Intrinsics.checkNotNullParameter(createOneTrustToken, "createOneTrustToken");
        return new ConsentTokenResponse(createOneTrustToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConsentTokenResponse) && Intrinsics.areEqual(this.createOneTrustToken, ((ConsentTokenResponse) other).createOneTrustToken);
    }

    @NotNull
    public final ConsentToken getCreateOneTrustToken() {
        return this.createOneTrustToken;
    }

    public int hashCode() {
        return this.createOneTrustToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConsentTokenResponse(createOneTrustToken=" + this.createOneTrustToken + ")";
    }
}
