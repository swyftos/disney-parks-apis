package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.InternalSDKError;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/session/TokenResult;", C4Constants.LogDomain.DEFAULT, "token", "Lcom/disney/id/android/core/token/Token;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "errorHttpCode", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)V", "getToken", "()Lcom/disney/id/android/core/token/Token;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "getErrorHttpCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)Lcom/disney/id/android/session/TokenResult;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TokenResult {
    public static final int $stable = 0;

    @SerializedName("error")
    @Nullable
    private final InternalSDKError error;

    @SerializedName("errorHttpCode")
    @Nullable
    private final Integer errorHttpCode;

    @SerializedName("token")
    @Nullable
    private final Token token;

    public TokenResult(@Nullable Token token, @Nullable InternalSDKError internalSDKError, @Nullable Integer num) {
        this.token = token;
        this.error = internalSDKError;
        this.errorHttpCode = num;
    }

    public static /* synthetic */ TokenResult copy$default(TokenResult tokenResult, Token token, InternalSDKError internalSDKError, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            token = tokenResult.token;
        }
        if ((i & 2) != 0) {
            internalSDKError = tokenResult.error;
        }
        if ((i & 4) != 0) {
            num = tokenResult.errorHttpCode;
        }
        return tokenResult.copy(token, internalSDKError, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Token getToken() {
        return this.token;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getErrorHttpCode() {
        return this.errorHttpCode;
    }

    @NotNull
    public final TokenResult copy(@Nullable Token token, @Nullable InternalSDKError error, @Nullable Integer errorHttpCode) {
        return new TokenResult(token, error, errorHttpCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) other;
        return Intrinsics.areEqual(this.token, tokenResult.token) && Intrinsics.areEqual(this.error, tokenResult.error) && Intrinsics.areEqual(this.errorHttpCode, tokenResult.errorHttpCode);
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    public final Integer getErrorHttpCode() {
        return this.errorHttpCode;
    }

    @Nullable
    public final Token getToken() {
        return this.token;
    }

    public int hashCode() {
        Token token = this.token;
        int iHashCode = (token == null ? 0 : token.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        int iHashCode2 = (iHashCode + (internalSDKError == null ? 0 : internalSDKError.hashCode())) * 31;
        Integer num = this.errorHttpCode;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TokenResult(token=" + this.token + ", error=" + this.error + ", errorHttpCode=" + this.errorHttpCode + ")";
    }
}
