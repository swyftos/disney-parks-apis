package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.token.TokenResponse;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/LegacyTokenResponse;", C4Constants.LogDomain.DEFAULT, "token", "Lcom/disney/id/android/core/token/TokenResponse;", "<init>", "(Lcom/disney/id/android/core/token/TokenResponse;)V", "getToken", "()Lcom/disney/id/android/core/token/TokenResponse;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LegacyTokenResponse {
    public static final int $stable = 8;

    @SerializedName("token")
    @NotNull
    private final TokenResponse token;

    public LegacyTokenResponse(@NotNull TokenResponse tokenResponse) {
        Intrinsics.checkNotNullParameter(tokenResponse, "token");
        this.token = tokenResponse;
    }

    public static /* synthetic */ LegacyTokenResponse copy$default(LegacyTokenResponse legacyTokenResponse, TokenResponse tokenResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            tokenResponse = legacyTokenResponse.token;
        }
        return legacyTokenResponse.copy(tokenResponse);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TokenResponse getToken() {
        return this.token;
    }

    @NotNull
    public final LegacyTokenResponse copy(@NotNull TokenResponse token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new LegacyTokenResponse(token);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LegacyTokenResponse) && Intrinsics.areEqual(this.token, ((LegacyTokenResponse) other).token);
    }

    @NotNull
    public final TokenResponse getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "LegacyTokenResponse(token=" + this.token + ")";
    }
}
