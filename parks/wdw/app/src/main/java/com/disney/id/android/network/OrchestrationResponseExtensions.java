package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/network/OrchestrationResponseExtensions;", C4Constants.LogDomain.DEFAULT, "latestGCResponseError", "Lcom/disney/id/android/network/LatestGCResponseError;", "<init>", "(Lcom/disney/id/android/network/LatestGCResponseError;)V", "getLatestGCResponseError", "()Lcom/disney/id/android/network/LatestGCResponseError;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrchestrationResponseExtensions {
    public static final int $stable = 8;

    @SerializedName("latestGCResponseError")
    @Nullable
    private final LatestGCResponseError latestGCResponseError;

    /* JADX WARN: Illegal instructions before constructor call */
    public OrchestrationResponseExtensions() {
        LatestGCResponseError latestGCResponseError = null;
        this(latestGCResponseError, 1, latestGCResponseError);
    }

    public static /* synthetic */ OrchestrationResponseExtensions copy$default(OrchestrationResponseExtensions orchestrationResponseExtensions, LatestGCResponseError latestGCResponseError, int i, Object obj) {
        if ((i & 1) != 0) {
            latestGCResponseError = orchestrationResponseExtensions.latestGCResponseError;
        }
        return orchestrationResponseExtensions.copy(latestGCResponseError);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatestGCResponseError getLatestGCResponseError() {
        return this.latestGCResponseError;
    }

    @NotNull
    public final OrchestrationResponseExtensions copy(@Nullable LatestGCResponseError latestGCResponseError) {
        return new OrchestrationResponseExtensions(latestGCResponseError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrchestrationResponseExtensions) && Intrinsics.areEqual(this.latestGCResponseError, ((OrchestrationResponseExtensions) other).latestGCResponseError);
    }

    @Nullable
    public final LatestGCResponseError getLatestGCResponseError() {
        return this.latestGCResponseError;
    }

    public int hashCode() {
        LatestGCResponseError latestGCResponseError = this.latestGCResponseError;
        if (latestGCResponseError == null) {
            return 0;
        }
        return latestGCResponseError.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrchestrationResponseExtensions(latestGCResponseError=" + this.latestGCResponseError + ")";
    }

    public OrchestrationResponseExtensions(@Nullable LatestGCResponseError latestGCResponseError) {
        this.latestGCResponseError = latestGCResponseError;
    }

    public /* synthetic */ OrchestrationResponseExtensions(LatestGCResponseError latestGCResponseError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : latestGCResponseError);
    }
}
