package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.AssetState;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.LatestFirmwarePackage;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.MinimumFirmwarePackage;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandUpdateMediaInformationResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J5\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "Ljava/io/Serializable;", "queryTime", "", "minimumFirmwarePackage", "Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/MinimumFirmwarePackage;", "latestFirmwarePackage", "Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/LatestFirmwarePackage;", "assetState", "Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/AssetState;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/MinimumFirmwarePackage;Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/LatestFirmwarePackage;Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/AssetState;)V", "getQueryTime", "()Ljava/lang/String;", "setQueryTime", "(Ljava/lang/String;)V", "getMinimumFirmwarePackage", "()Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/MinimumFirmwarePackage;", "setMinimumFirmwarePackage", "(Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/MinimumFirmwarePackage;)V", "getLatestFirmwarePackage", "()Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/LatestFirmwarePackage;", "setLatestFirmwarePackage", "(Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/LatestFirmwarePackage;)V", "getAssetState", "()Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/AssetState;", "setAssetState", "(Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/AssetState;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBandUpdateMediaInformationResponse implements Serializable {
    private AssetState assetState;
    private LatestFirmwarePackage latestFirmwarePackage;
    private MinimumFirmwarePackage minimumFirmwarePackage;
    private String queryTime;

    public MagicBandUpdateMediaInformationResponse() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MagicBandUpdateMediaInformationResponse copy$default(MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse, String str, MinimumFirmwarePackage minimumFirmwarePackage, LatestFirmwarePackage latestFirmwarePackage, AssetState assetState, int i, Object obj) {
        if ((i & 1) != 0) {
            str = magicBandUpdateMediaInformationResponse.queryTime;
        }
        if ((i & 2) != 0) {
            minimumFirmwarePackage = magicBandUpdateMediaInformationResponse.minimumFirmwarePackage;
        }
        if ((i & 4) != 0) {
            latestFirmwarePackage = magicBandUpdateMediaInformationResponse.latestFirmwarePackage;
        }
        if ((i & 8) != 0) {
            assetState = magicBandUpdateMediaInformationResponse.assetState;
        }
        return magicBandUpdateMediaInformationResponse.copy(str, minimumFirmwarePackage, latestFirmwarePackage, assetState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueryTime() {
        return this.queryTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MinimumFirmwarePackage getMinimumFirmwarePackage() {
        return this.minimumFirmwarePackage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LatestFirmwarePackage getLatestFirmwarePackage() {
        return this.latestFirmwarePackage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AssetState getAssetState() {
        return this.assetState;
    }

    public final MagicBandUpdateMediaInformationResponse copy(String queryTime, MinimumFirmwarePackage minimumFirmwarePackage, LatestFirmwarePackage latestFirmwarePackage, AssetState assetState) {
        Intrinsics.checkNotNullParameter(latestFirmwarePackage, "latestFirmwarePackage");
        Intrinsics.checkNotNullParameter(assetState, "assetState");
        return new MagicBandUpdateMediaInformationResponse(queryTime, minimumFirmwarePackage, latestFirmwarePackage, assetState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandUpdateMediaInformationResponse)) {
            return false;
        }
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = (MagicBandUpdateMediaInformationResponse) other;
        return Intrinsics.areEqual(this.queryTime, magicBandUpdateMediaInformationResponse.queryTime) && Intrinsics.areEqual(this.minimumFirmwarePackage, magicBandUpdateMediaInformationResponse.minimumFirmwarePackage) && Intrinsics.areEqual(this.latestFirmwarePackage, magicBandUpdateMediaInformationResponse.latestFirmwarePackage) && Intrinsics.areEqual(this.assetState, magicBandUpdateMediaInformationResponse.assetState);
    }

    public int hashCode() {
        String str = this.queryTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MinimumFirmwarePackage minimumFirmwarePackage = this.minimumFirmwarePackage;
        return ((((iHashCode + (minimumFirmwarePackage != null ? minimumFirmwarePackage.hashCode() : 0)) * 31) + this.latestFirmwarePackage.hashCode()) * 31) + this.assetState.hashCode();
    }

    public String toString() {
        return "MagicBandUpdateMediaInformationResponse(queryTime=" + this.queryTime + ", minimumFirmwarePackage=" + this.minimumFirmwarePackage + ", latestFirmwarePackage=" + this.latestFirmwarePackage + ", assetState=" + this.assetState + ")";
    }

    public MagicBandUpdateMediaInformationResponse(String str, MinimumFirmwarePackage minimumFirmwarePackage, LatestFirmwarePackage latestFirmwarePackage, AssetState assetState) {
        Intrinsics.checkNotNullParameter(latestFirmwarePackage, "latestFirmwarePackage");
        Intrinsics.checkNotNullParameter(assetState, "assetState");
        this.queryTime = str;
        this.minimumFirmwarePackage = minimumFirmwarePackage;
        this.latestFirmwarePackage = latestFirmwarePackage;
        this.assetState = assetState;
    }

    public final String getQueryTime() {
        return this.queryTime;
    }

    public final void setQueryTime(String str) {
        this.queryTime = str;
    }

    public /* synthetic */ MagicBandUpdateMediaInformationResponse(String str, MinimumFirmwarePackage minimumFirmwarePackage, LatestFirmwarePackage latestFirmwarePackage, AssetState assetState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new MinimumFirmwarePackage(null, null, null, null, 15, null) : minimumFirmwarePackage, (i & 4) != 0 ? new LatestFirmwarePackage(null, null, null, null, 15, null) : latestFirmwarePackage, (i & 8) != 0 ? new AssetState(null, null, null, 7, null) : assetState);
    }

    public final MinimumFirmwarePackage getMinimumFirmwarePackage() {
        return this.minimumFirmwarePackage;
    }

    public final void setMinimumFirmwarePackage(MinimumFirmwarePackage minimumFirmwarePackage) {
        this.minimumFirmwarePackage = minimumFirmwarePackage;
    }

    public final LatestFirmwarePackage getLatestFirmwarePackage() {
        return this.latestFirmwarePackage;
    }

    public final void setLatestFirmwarePackage(LatestFirmwarePackage latestFirmwarePackage) {
        Intrinsics.checkNotNullParameter(latestFirmwarePackage, "<set-?>");
        this.latestFirmwarePackage = latestFirmwarePackage;
    }

    public final AssetState getAssetState() {
        return this.assetState;
    }

    public final void setAssetState(AssetState assetState) {
        Intrinsics.checkNotNullParameter(assetState, "<set-?>");
        this.assetState = assetState;
    }
}
