package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/AppSessionResponse;", "", "appSessionId", "", "appHash", "sessionUpdated", "", "appClientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAppSessionId", "()Ljava/lang/String;", "getAppHash", "getSessionUpdated", "()Z", "getAppClientId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class AppSessionResponse {
    public static final int $stable = 0;

    @NotNull
    private final String appClientId;

    @NotNull
    private final String appHash;

    @NotNull
    private final String appSessionId;
    private final boolean sessionUpdated;

    public AppSessionResponse(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "appSessionId");
        Intrinsics.checkNotNullParameter(str2, "appHash");
        Intrinsics.checkNotNullParameter(str3, "appClientId");
        this.appSessionId = str;
        this.appHash = str2;
        this.sessionUpdated = z;
        this.appClientId = str3;
    }

    public static /* synthetic */ AppSessionResponse copy$default(AppSessionResponse appSessionResponse, String str, String str2, boolean z, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appSessionResponse.appSessionId;
        }
        if ((i & 2) != 0) {
            str2 = appSessionResponse.appHash;
        }
        if ((i & 4) != 0) {
            z = appSessionResponse.sessionUpdated;
        }
        if ((i & 8) != 0) {
            str3 = appSessionResponse.appClientId;
        }
        return appSessionResponse.copy(str, str2, z, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppHash() {
        return this.appHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSessionUpdated() {
        return this.sessionUpdated;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final AppSessionResponse copy(@NotNull String appSessionId, @NotNull String appHash, boolean sessionUpdated, @NotNull String appClientId) {
        Intrinsics.checkNotNullParameter(appSessionId, "appSessionId");
        Intrinsics.checkNotNullParameter(appHash, "appHash");
        Intrinsics.checkNotNullParameter(appClientId, "appClientId");
        return new AppSessionResponse(appSessionId, appHash, sessionUpdated, appClientId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSessionResponse)) {
            return false;
        }
        AppSessionResponse appSessionResponse = (AppSessionResponse) other;
        return Intrinsics.areEqual(this.appSessionId, appSessionResponse.appSessionId) && Intrinsics.areEqual(this.appHash, appSessionResponse.appHash) && this.sessionUpdated == appSessionResponse.sessionUpdated && Intrinsics.areEqual(this.appClientId, appSessionResponse.appClientId);
    }

    @NotNull
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final String getAppHash() {
        return this.appHash;
    }

    @NotNull
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    public final boolean getSessionUpdated() {
        return this.sessionUpdated;
    }

    public int hashCode() {
        return (((((this.appSessionId.hashCode() * 31) + this.appHash.hashCode()) * 31) + Boolean.hashCode(this.sessionUpdated)) * 31) + this.appClientId.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppSessionResponse(appSessionId=" + this.appSessionId + ", appHash=" + this.appHash + ", sessionUpdated=" + this.sessionUpdated + ", appClientId=" + this.appClientId + ")";
    }
}
