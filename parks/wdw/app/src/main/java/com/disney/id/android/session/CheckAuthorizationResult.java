package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.model.CheckAuthorizationResponse;
import com.disney.id.android.network.OrchestrationResponse;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/session/CheckAuthorizationResult;", C4Constants.LogDomain.DEFAULT, "error", "Lcom/disney/id/android/error/InternalSDKError;", "errorCategory", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "ppuResponse", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/PpuResponseData;", "<init>", "(Lcom/disney/id/android/error/InternalSDKError;Lcom/disney/id/android/error/TelemetryErrorCategory;Lcom/disney/id/android/network/OrchestrationResponse;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "getErrorCategory", "()Lcom/disney/id/android/error/TelemetryErrorCategory;", "getPpuResponse", "()Lcom/disney/id/android/network/OrchestrationResponse;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CheckAuthorizationResult {
    public static final int $stable = 8;

    @SerializedName("error")
    @Nullable
    private final InternalSDKError error;

    @Nullable
    private final TelemetryErrorCategory errorCategory;

    @Nullable
    private final OrchestrationResponse<CheckAuthorizationResponse> ppuResponse;

    public CheckAuthorizationResult() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckAuthorizationResult copy$default(CheckAuthorizationResult checkAuthorizationResult, InternalSDKError internalSDKError, TelemetryErrorCategory telemetryErrorCategory, OrchestrationResponse orchestrationResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            internalSDKError = checkAuthorizationResult.error;
        }
        if ((i & 2) != 0) {
            telemetryErrorCategory = checkAuthorizationResult.errorCategory;
        }
        if ((i & 4) != 0) {
            orchestrationResponse = checkAuthorizationResult.ppuResponse;
        }
        return checkAuthorizationResult.copy(internalSDKError, telemetryErrorCategory, orchestrationResponse);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TelemetryErrorCategory getErrorCategory() {
        return this.errorCategory;
    }

    @Nullable
    public final OrchestrationResponse<CheckAuthorizationResponse> component3() {
        return this.ppuResponse;
    }

    @NotNull
    public final CheckAuthorizationResult copy(@Nullable InternalSDKError error, @Nullable TelemetryErrorCategory errorCategory, @Nullable OrchestrationResponse<CheckAuthorizationResponse> ppuResponse) {
        return new CheckAuthorizationResult(error, errorCategory, ppuResponse);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckAuthorizationResult)) {
            return false;
        }
        CheckAuthorizationResult checkAuthorizationResult = (CheckAuthorizationResult) other;
        return Intrinsics.areEqual(this.error, checkAuthorizationResult.error) && this.errorCategory == checkAuthorizationResult.errorCategory && Intrinsics.areEqual(this.ppuResponse, checkAuthorizationResult.ppuResponse);
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    public final TelemetryErrorCategory getErrorCategory() {
        return this.errorCategory;
    }

    @Nullable
    public final OrchestrationResponse<CheckAuthorizationResponse> getPpuResponse() {
        return this.ppuResponse;
    }

    public int hashCode() {
        InternalSDKError internalSDKError = this.error;
        int iHashCode = (internalSDKError == null ? 0 : internalSDKError.hashCode()) * 31;
        TelemetryErrorCategory telemetryErrorCategory = this.errorCategory;
        int iHashCode2 = (iHashCode + (telemetryErrorCategory == null ? 0 : telemetryErrorCategory.hashCode())) * 31;
        OrchestrationResponse<CheckAuthorizationResponse> orchestrationResponse = this.ppuResponse;
        return iHashCode2 + (orchestrationResponse != null ? orchestrationResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckAuthorizationResult(error=" + this.error + ", errorCategory=" + this.errorCategory + ", ppuResponse=" + this.ppuResponse + ")";
    }

    public CheckAuthorizationResult(@Nullable InternalSDKError internalSDKError, @Nullable TelemetryErrorCategory telemetryErrorCategory, @Nullable OrchestrationResponse<CheckAuthorizationResponse> orchestrationResponse) {
        this.error = internalSDKError;
        this.errorCategory = telemetryErrorCategory;
        this.ppuResponse = orchestrationResponse;
    }

    public /* synthetic */ CheckAuthorizationResult(InternalSDKError internalSDKError, TelemetryErrorCategory telemetryErrorCategory, OrchestrationResponse orchestrationResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : internalSDKError, (i & 2) != 0 ? null : telemetryErrorCategory, (i & 4) != 0 ? null : orchestrationResponse);
    }
}
