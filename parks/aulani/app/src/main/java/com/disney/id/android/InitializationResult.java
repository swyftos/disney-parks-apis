package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Identity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/InitializationResult;", "", "siteConfig", "", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Ljava/lang/String;Lcom/disney/id/android/error/InternalSDKError;)V", "getSiteConfig", "()Ljava/lang/String;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class InitializationResult {
    public static final int $stable = 0;
    private final InternalSDKError error;
    private final String siteConfig;

    public static /* synthetic */ InitializationResult copy$default(InitializationResult initializationResult, String str, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            str = initializationResult.siteConfig;
        }
        if ((i & 2) != 0) {
            internalSDKError = initializationResult.error;
        }
        return initializationResult.copy(str, internalSDKError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSiteConfig() {
        return this.siteConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    public final InitializationResult copy(String siteConfig, InternalSDKError error) {
        return new InitializationResult(siteConfig, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitializationResult)) {
            return false;
        }
        InitializationResult initializationResult = (InitializationResult) other;
        return Intrinsics.areEqual(this.siteConfig, initializationResult.siteConfig) && Intrinsics.areEqual(this.error, initializationResult.error);
    }

    public int hashCode() {
        String str = this.siteConfig;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    public String toString() {
        return "InitializationResult(siteConfig=" + this.siteConfig + ", error=" + this.error + ")";
    }

    public InitializationResult(String str, InternalSDKError internalSDKError) {
        this.siteConfig = str;
        this.error = internalSDKError;
    }

    public final String getSiteConfig() {
        return this.siteConfig;
    }

    public final InternalSDKError getError() {
        return this.error;
    }
}
