package com.go.disney.disneycruise.onboard.data.magicband.updateinformation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/AssetState;", "Ljava/io/Serializable;", "totalAssetChecksum", "", "concatenatedAssetChecksum", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/Assets;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/Assets;)V", "getTotalAssetChecksum", "()Ljava/lang/String;", "setTotalAssetChecksum", "(Ljava/lang/String;)V", "getConcatenatedAssetChecksum", "setConcatenatedAssetChecksum", "getAssets", "()Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/Assets;", "setAssets", "(Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/Assets;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AssetState implements Serializable {
    private Assets assets;
    private String concatenatedAssetChecksum;
    private String totalAssetChecksum;

    public AssetState() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AssetState copy$default(AssetState assetState, String str, String str2, Assets assets, int i, Object obj) {
        if ((i & 1) != 0) {
            str = assetState.totalAssetChecksum;
        }
        if ((i & 2) != 0) {
            str2 = assetState.concatenatedAssetChecksum;
        }
        if ((i & 4) != 0) {
            assets = assetState.assets;
        }
        return assetState.copy(str, str2, assets);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalAssetChecksum() {
        return this.totalAssetChecksum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConcatenatedAssetChecksum() {
        return this.concatenatedAssetChecksum;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Assets getAssets() {
        return this.assets;
    }

    public final AssetState copy(String totalAssetChecksum, String concatenatedAssetChecksum, Assets assets) {
        return new AssetState(totalAssetChecksum, concatenatedAssetChecksum, assets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetState)) {
            return false;
        }
        AssetState assetState = (AssetState) other;
        return Intrinsics.areEqual(this.totalAssetChecksum, assetState.totalAssetChecksum) && Intrinsics.areEqual(this.concatenatedAssetChecksum, assetState.concatenatedAssetChecksum) && Intrinsics.areEqual(this.assets, assetState.assets);
    }

    public int hashCode() {
        String str = this.totalAssetChecksum;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.concatenatedAssetChecksum;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Assets assets = this.assets;
        return iHashCode2 + (assets != null ? assets.hashCode() : 0);
    }

    public String toString() {
        return "AssetState(totalAssetChecksum=" + this.totalAssetChecksum + ", concatenatedAssetChecksum=" + this.concatenatedAssetChecksum + ", assets=" + this.assets + ")";
    }

    public AssetState(String str, String str2, Assets assets) {
        this.totalAssetChecksum = str;
        this.concatenatedAssetChecksum = str2;
        this.assets = assets;
    }

    public final String getTotalAssetChecksum() {
        return this.totalAssetChecksum;
    }

    public final void setTotalAssetChecksum(String str) {
        this.totalAssetChecksum = str;
    }

    public final String getConcatenatedAssetChecksum() {
        return this.concatenatedAssetChecksum;
    }

    public final void setConcatenatedAssetChecksum(String str) {
        this.concatenatedAssetChecksum = str;
    }

    public /* synthetic */ AssetState(String str, String str2, Assets assets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? new Assets(null, 1, null) : assets);
    }

    public final Assets getAssets() {
        return this.assets;
    }

    public final void setAssets(Assets assets) {
        this.assets = assets;
    }
}
