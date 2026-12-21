package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import android.os.Parcel;
import android.os.Parcelable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenInputModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMbpAssetUpdateConfig;", "Landroid/os/Parcelable;", "", "newAssetVersion", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMbpAsset;", "assetList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNewAssetVersion", "Ljava/util/List;", "getAssetList", "()Ljava/util/List;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMbpAssetUpdateConfig implements Parcelable {
    public static final Parcelable.Creator<HawkeyeMbpAssetUpdateConfig> CREATOR = new Creator();
    private final List<HawkeyeMbpAsset> assetList;
    private final String newAssetVersion;

    /* JADX INFO: compiled from: ScreenInputModels.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Creator implements Parcelable.Creator<HawkeyeMbpAssetUpdateConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeMbpAssetUpdateConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(HawkeyeMbpAsset.CREATOR.createFromParcel(parcel));
            }
            return new HawkeyeMbpAssetUpdateConfig(string, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeMbpAssetUpdateConfig[] newArray(int i) {
            return new HawkeyeMbpAssetUpdateConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpAssetUpdateConfig)) {
            return false;
        }
        HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig = (HawkeyeMbpAssetUpdateConfig) other;
        return Intrinsics.areEqual(this.newAssetVersion, hawkeyeMbpAssetUpdateConfig.newAssetVersion) && Intrinsics.areEqual(this.assetList, hawkeyeMbpAssetUpdateConfig.assetList);
    }

    public int hashCode() {
        return (this.newAssetVersion.hashCode() * 31) + this.assetList.hashCode();
    }

    public String toString() {
        return "HawkeyeMbpAssetUpdateConfig(newAssetVersion=" + this.newAssetVersion + ", assetList=" + this.assetList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.newAssetVersion);
        List<HawkeyeMbpAsset> list = this.assetList;
        dest.writeInt(list.size());
        Iterator<HawkeyeMbpAsset> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public HawkeyeMbpAssetUpdateConfig(String str, List<HawkeyeMbpAsset> list) {
        Intrinsics.checkNotNullParameter(str, "newAssetVersion");
        Intrinsics.checkNotNullParameter(list, "assetList");
        this.newAssetVersion = str;
        this.assetList = list;
    }

    public final String getNewAssetVersion() {
        return this.newAssetVersion;
    }

    public final List<HawkeyeMbpAsset> getAssetList() {
        return this.assetList;
    }
}
