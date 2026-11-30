package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.model.SiteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/InitializationResult;", C4Constants.LogDomain.DEFAULT, "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/model/SiteConfig;Lcom/disney/id/android/error/InternalSDKError;)V", "getSiteConfig", "()Lcom/disney/id/android/model/SiteConfig;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final /* data */ class InitializationResult {

    @Nullable
    private final InternalSDKError error;

    @Nullable
    private final SiteConfig siteConfig;

    public InitializationResult(@Nullable SiteConfig siteConfig, @Nullable InternalSDKError internalSDKError) {
        this.siteConfig = siteConfig;
        this.error = internalSDKError;
    }

    public static /* synthetic */ InitializationResult copy$default(InitializationResult initializationResult, SiteConfig siteConfig, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            siteConfig = initializationResult.siteConfig;
        }
        if ((i & 2) != 0) {
            internalSDKError = initializationResult.error;
        }
        return initializationResult.copy(siteConfig, internalSDKError);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SiteConfig getSiteConfig() {
        return this.siteConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final InitializationResult copy(@Nullable SiteConfig siteConfig, @Nullable InternalSDKError error) {
        return new InitializationResult(siteConfig, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitializationResult)) {
            return false;
        }
        InitializationResult initializationResult = (InitializationResult) other;
        return Intrinsics.areEqual(this.siteConfig, initializationResult.siteConfig) && Intrinsics.areEqual(this.error, initializationResult.error);
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    public final SiteConfig getSiteConfig() {
        return this.siteConfig;
    }

    public int hashCode() {
        SiteConfig siteConfig = this.siteConfig;
        int iHashCode = (siteConfig == null ? 0 : siteConfig.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InitializationResult(siteConfig=" + this.siteConfig + ", error=" + this.error + ")";
    }
}
