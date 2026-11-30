package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@@X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/error/IdentitySDKError;", "Ljava/lang/Error;", "Lkotlin/Error;", SensitiveDataObfuscator.SharedKeys.CODE, "Lcom/disney/id/android/error/IdentitySDKErrorCode;", "developerMessage", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/error/IdentitySDKErrorCode;Ljava/lang/String;)V", "getCode", "()Lcom/disney/id/android/error/IdentitySDKErrorCode;", "getDeveloperMessage", "()Ljava/lang/String;", "value", "Lcom/disney/id/android/error/IdentitySDKErrorDetails;", UXProxyConstants.InvisibleChallenge.DETAILS_KEY, "getDetails", "()Lcom/disney/id/android/error/IdentitySDKErrorDetails;", "setDetails$IdentitySDK_release", "(Lcom/disney/id/android/error/IdentitySDKErrorDetails;)V", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class IdentitySDKError extends Error {
    public static final int $stable = 8;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    @NotNull
    private final IdentitySDKErrorCode code;

    @SerializedName(UXProxyConstants.InvisibleChallenge.DETAILS_KEY)
    @Nullable
    private IdentitySDKErrorDetails details;

    @SerializedName("developerMessage")
    @NotNull
    private final String developerMessage;

    public IdentitySDKError(@NotNull IdentitySDKErrorCode identitySDKErrorCode, @NotNull String str) {
        Intrinsics.checkNotNullParameter(identitySDKErrorCode, SensitiveDataObfuscator.SharedKeys.CODE);
        Intrinsics.checkNotNullParameter(str, "developerMessage");
        this.code = identitySDKErrorCode;
        this.developerMessage = str;
    }

    public static /* synthetic */ IdentitySDKError copy$default(IdentitySDKError identitySDKError, IdentitySDKErrorCode identitySDKErrorCode, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            identitySDKErrorCode = identitySDKError.code;
        }
        if ((i & 2) != 0) {
            str = identitySDKError.developerMessage;
        }
        return identitySDKError.copy(identitySDKErrorCode, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IdentitySDKErrorCode getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeveloperMessage() {
        return this.developerMessage;
    }

    @NotNull
    public final IdentitySDKError copy(@NotNull IdentitySDKErrorCode code, @NotNull String developerMessage) {
        Intrinsics.checkNotNullParameter(code, SensitiveDataObfuscator.SharedKeys.CODE);
        Intrinsics.checkNotNullParameter(developerMessage, "developerMessage");
        return new IdentitySDKError(code, developerMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySDKError)) {
            return false;
        }
        IdentitySDKError identitySDKError = (IdentitySDKError) other;
        return this.code == identitySDKError.code && Intrinsics.areEqual(this.developerMessage, identitySDKError.developerMessage);
    }

    @NotNull
    public final IdentitySDKErrorCode getCode() {
        return this.code;
    }

    @Nullable
    public final IdentitySDKErrorDetails getDetails() {
        return this.details;
    }

    @NotNull
    public final String getDeveloperMessage() {
        return this.developerMessage;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.developerMessage.hashCode();
    }

    public final void setDetails$IdentitySDK_release(@Nullable IdentitySDKErrorDetails identitySDKErrorDetails) {
        this.details = identitySDKErrorDetails;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "IdentitySDKError(code=" + this.code + ", developerMessage=" + this.developerMessage + ")";
    }
}
