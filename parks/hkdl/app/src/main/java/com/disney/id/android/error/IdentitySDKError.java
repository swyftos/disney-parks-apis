package com.disney.id.android.error;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/error/IdentitySDKError;", "Ljava/lang/Error;", "Lkotlin/Error;", SensitiveDataObfuscator.SharedKeys.CODE, "Lcom/disney/id/android/error/IdentitySDKErrorCode;", "developerMessage", "", "<init>", "(Lcom/disney/id/android/error/IdentitySDKErrorCode;Ljava/lang/String;)V", "getCode", "()Lcom/disney/id/android/error/IdentitySDKErrorCode;", "getDeveloperMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentitySDKError extends Error {
    public static final int $stable = 8;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    private final IdentitySDKErrorCode code;

    @SerializedName("developerMessage")
    private final String developerMessage;

    public IdentitySDKError(IdentitySDKErrorCode identitySDKErrorCode, String str) {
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IdentitySDKErrorCode getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeveloperMessage() {
        return this.developerMessage;
    }

    public final IdentitySDKError copy(IdentitySDKErrorCode code, String developerMessage) {
        Intrinsics.checkNotNullParameter(code, SensitiveDataObfuscator.SharedKeys.CODE);
        Intrinsics.checkNotNullParameter(developerMessage, "developerMessage");
        return new IdentitySDKError(code, developerMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySDKError)) {
            return false;
        }
        IdentitySDKError identitySDKError = (IdentitySDKError) other;
        return this.code == identitySDKError.code && Intrinsics.areEqual(this.developerMessage, identitySDKError.developerMessage);
    }

    public final IdentitySDKErrorCode getCode() {
        return this.code;
    }

    public final String getDeveloperMessage() {
        return this.developerMessage;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.developerMessage.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "IdentitySDKError(code=" + this.code + ", developerMessage=" + this.developerMessage + ")";
    }
}
