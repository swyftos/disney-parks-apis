package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.model.DSLResponse;
import com.disney.id.android.model.DSLScreenData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/uxproxy/ServiceDSLResult;", C4Constants.LogDomain.DEFAULT, "dslResponse", "Lcom/disney/id/android/model/DSLResponse;", "screenData", "Lcom/disney/id/android/model/DSLScreenData;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/model/DSLResponse;Lcom/disney/id/android/model/DSLScreenData;Lcom/disney/id/android/error/InternalSDKError;)V", "getDslResponse", "()Lcom/disney/id/android/model/DSLResponse;", "getScreenData", "()Lcom/disney/id/android/model/DSLScreenData;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ServiceDSLResult {
    public static final int $stable = 8;

    @SerializedName("dslResponse")
    @Nullable
    private final DSLResponse dslResponse;

    @SerializedName("error")
    @Nullable
    private final InternalSDKError error;

    @Nullable
    private final DSLScreenData screenData;

    public ServiceDSLResult(@Nullable DSLResponse dSLResponse, @Nullable DSLScreenData dSLScreenData, @Nullable InternalSDKError internalSDKError) {
        this.dslResponse = dSLResponse;
        this.screenData = dSLScreenData;
        this.error = internalSDKError;
    }

    public static /* synthetic */ ServiceDSLResult copy$default(ServiceDSLResult serviceDSLResult, DSLResponse dSLResponse, DSLScreenData dSLScreenData, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            dSLResponse = serviceDSLResult.dslResponse;
        }
        if ((i & 2) != 0) {
            dSLScreenData = serviceDSLResult.screenData;
        }
        if ((i & 4) != 0) {
            internalSDKError = serviceDSLResult.error;
        }
        return serviceDSLResult.copy(dSLResponse, dSLScreenData, internalSDKError);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DSLResponse getDslResponse() {
        return this.dslResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DSLScreenData getScreenData() {
        return this.screenData;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final ServiceDSLResult copy(@Nullable DSLResponse dslResponse, @Nullable DSLScreenData screenData, @Nullable InternalSDKError error) {
        return new ServiceDSLResult(dslResponse, screenData, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceDSLResult)) {
            return false;
        }
        ServiceDSLResult serviceDSLResult = (ServiceDSLResult) other;
        return Intrinsics.areEqual(this.dslResponse, serviceDSLResult.dslResponse) && Intrinsics.areEqual(this.screenData, serviceDSLResult.screenData) && Intrinsics.areEqual(this.error, serviceDSLResult.error);
    }

    @Nullable
    public final DSLResponse getDslResponse() {
        return this.dslResponse;
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    public final DSLScreenData getScreenData() {
        return this.screenData;
    }

    public int hashCode() {
        DSLResponse dSLResponse = this.dslResponse;
        int iHashCode = (dSLResponse == null ? 0 : dSLResponse.hashCode()) * 31;
        DSLScreenData dSLScreenData = this.screenData;
        int iHashCode2 = (iHashCode + (dSLScreenData == null ? 0 : dSLScreenData.hashCode())) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode2 + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ServiceDSLResult(dslResponse=" + this.dslResponse + ", screenData=" + this.screenData + ", error=" + this.error + ")";
    }

    public /* synthetic */ ServiceDSLResult(DSLResponse dSLResponse, DSLScreenData dSLScreenData, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dSLResponse, (i & 2) != 0 ? null : dSLScreenData, (i & 4) != 0 ? null : internalSDKError);
    }
}
