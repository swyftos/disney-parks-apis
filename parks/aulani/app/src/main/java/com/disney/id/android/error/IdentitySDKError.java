package com.disney.id.android.error;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentitySDKError.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/error/IdentitySDKError;", "Ljava/lang/Error;", "Lkotlin/Error;", "code", "Lcom/disney/id/android/error/IdentitySDKErrorCode;", "developerMessage", "", "<init>", "(Lcom/disney/id/android/error/IdentitySDKErrorCode;Ljava/lang/String;)V", "getCode", "()Lcom/disney/id/android/error/IdentitySDKErrorCode;", "getDeveloperMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class IdentitySDKError extends Error {
    public static final int $stable = 8;
    private final IdentitySDKErrorCode code;
    private final String developerMessage;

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
        Intrinsics.checkNotNullParameter(code, "code");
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

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.developerMessage.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "IdentitySDKError(code=" + this.code + ", developerMessage=" + this.developerMessage + ")";
    }

    public final IdentitySDKErrorCode getCode() {
        return this.code;
    }

    public final String getDeveloperMessage() {
        return this.developerMessage;
    }

    public IdentitySDKError(IdentitySDKErrorCode identitySDKErrorCode, String str) {
        Intrinsics.checkNotNullParameter(identitySDKErrorCode, "code");
        Intrinsics.checkNotNullParameter(str, "developerMessage");
        this.code = identitySDKErrorCode;
        this.developerMessage = str;
    }
}
