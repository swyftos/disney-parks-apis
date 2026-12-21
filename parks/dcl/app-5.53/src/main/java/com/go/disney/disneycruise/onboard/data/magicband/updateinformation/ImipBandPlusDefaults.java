package com.go.disney.disneycruise.onboard.data.magicband.updateinformation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImipBandPlusDefaults.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/ImipBandPlusDefaults;", "Ljava/io/Serializable;", "assetChecksum", "", "assets", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/assets/Assets;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getAssetChecksum", "()Ljava/lang/String;", "setAssetChecksum", "(Ljava/lang/String;)V", "getAssets", "()Ljava/util/ArrayList;", "setAssets", "(Ljava/util/ArrayList;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ImipBandPlusDefaults implements Serializable {
    private String assetChecksum;
    private ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets;

    /* JADX WARN: Multi-variable type inference failed */
    public ImipBandPlusDefaults() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImipBandPlusDefaults copy$default(ImipBandPlusDefaults imipBandPlusDefaults, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imipBandPlusDefaults.assetChecksum;
        }
        if ((i & 2) != 0) {
            arrayList = imipBandPlusDefaults.assets;
        }
        return imipBandPlusDefaults.copy(str, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetChecksum() {
        return this.assetChecksum;
    }

    public final ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> component2() {
        return this.assets;
    }

    public final ImipBandPlusDefaults copy(String assetChecksum, ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets) {
        Intrinsics.checkNotNullParameter(assetChecksum, "assetChecksum");
        Intrinsics.checkNotNullParameter(assets, "assets");
        return new ImipBandPlusDefaults(assetChecksum, assets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImipBandPlusDefaults)) {
            return false;
        }
        ImipBandPlusDefaults imipBandPlusDefaults = (ImipBandPlusDefaults) other;
        return Intrinsics.areEqual(this.assetChecksum, imipBandPlusDefaults.assetChecksum) && Intrinsics.areEqual(this.assets, imipBandPlusDefaults.assets);
    }

    public int hashCode() {
        return (this.assetChecksum.hashCode() * 31) + this.assets.hashCode();
    }

    public String toString() {
        return "ImipBandPlusDefaults(assetChecksum=" + this.assetChecksum + ", assets=" + this.assets + ")";
    }

    public ImipBandPlusDefaults(String str, ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> arrayList) {
        Intrinsics.checkNotNullParameter(str, "assetChecksum");
        Intrinsics.checkNotNullParameter(arrayList, "assets");
        this.assetChecksum = str;
        this.assets = arrayList;
    }

    public /* synthetic */ ImipBandPlusDefaults(String str, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new ArrayList() : arrayList);
    }

    public final String getAssetChecksum() {
        return this.assetChecksum;
    }

    public final void setAssetChecksum(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.assetChecksum = str;
    }

    public final ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> getAssets() {
        return this.assets;
    }

    public final void setAssets(ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.assets = arrayList;
    }
}
