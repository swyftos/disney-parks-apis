package com.disney.id.android.core.oidc;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/core/oidc/FinishAuthRequestResult;", C4Constants.LogDomain.DEFAULT, "authCode", C4Constants.LogDomain.DEFAULT, "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Ljava/lang/String;Lcom/disney/id/android/error/InternalSDKError;)V", "getAuthCode", "()Ljava/lang/String;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FinishAuthRequestResult {
    public static final int $stable = 0;

    @Nullable
    private final String authCode;

    @Nullable
    private final InternalSDKError error;

    /* JADX WARN: Multi-variable type inference failed */
    public FinishAuthRequestResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FinishAuthRequestResult copy$default(FinishAuthRequestResult finishAuthRequestResult, String str, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            str = finishAuthRequestResult.authCode;
        }
        if ((i & 2) != 0) {
            internalSDKError = finishAuthRequestResult.error;
        }
        return finishAuthRequestResult.copy(str, internalSDKError);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final FinishAuthRequestResult copy(@Nullable String authCode, @Nullable InternalSDKError error) {
        return new FinishAuthRequestResult(authCode, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinishAuthRequestResult)) {
            return false;
        }
        FinishAuthRequestResult finishAuthRequestResult = (FinishAuthRequestResult) other;
        return Intrinsics.areEqual(this.authCode, finishAuthRequestResult.authCode) && Intrinsics.areEqual(this.error, finishAuthRequestResult.error);
    }

    @Nullable
    public final String getAuthCode() {
        return this.authCode;
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    public int hashCode() {
        String str = this.authCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FinishAuthRequestResult(authCode=" + this.authCode + ", error=" + this.error + ")";
    }

    public FinishAuthRequestResult(@Nullable String str, @Nullable InternalSDKError internalSDKError) {
        this.authCode = str;
        this.error = internalSDKError;
    }

    public /* synthetic */ FinishAuthRequestResult(String str, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : internalSDKError);
    }
}
