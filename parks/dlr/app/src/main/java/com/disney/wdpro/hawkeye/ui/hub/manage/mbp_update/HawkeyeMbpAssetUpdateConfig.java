package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMbpAssetUpdateConfig;", "Landroid/os/Parcelable;", "", "newAssetVersion", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMbpAsset;", "assetList", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "personalizedColor", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "c", "()Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMbpAssetUpdateConfig implements Parcelable {

    @NotNull
    private final List<HawkeyeMbpAsset> assetList;

    @NotNull
    private final String newAssetVersion;

    @Nullable
    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor personalizedColor;

    @NotNull
    public static final Parcelable.Creator<HawkeyeMbpAssetUpdateConfig> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeMbpAssetUpdateConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMbpAssetUpdateConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(HawkeyeMbpAsset.CREATOR.createFromParcel(parcel));
            }
            return new HawkeyeMbpAssetUpdateConfig(string, arrayList, parcel.readParcelable(HawkeyeMbpAssetUpdateConfig.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMbpAssetUpdateConfig[] newArray(int i) {
            return new HawkeyeMbpAssetUpdateConfig[i];
        }
    }

    public HawkeyeMbpAssetUpdateConfig(@NotNull String str, @NotNull List<HawkeyeMbpAsset> list, @Nullable HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor) {
        Intrinsics.checkNotNullParameter(str, "newAssetVersion");
        Intrinsics.checkNotNullParameter(list, "assetList");
        this.newAssetVersion = str;
        this.assetList = list;
        this.personalizedColor = hawkeyeMbpPersonalizedColor;
    }

    @NotNull
    public final List<HawkeyeMbpAsset> a() {
        return this.assetList;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNewAssetVersion() {
        return this.newAssetVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor getPersonalizedColor() {
        return this.personalizedColor;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpAssetUpdateConfig)) {
            return false;
        }
        HawkeyeMbpAssetUpdateConfig hawkeyeMbpAssetUpdateConfig = (HawkeyeMbpAssetUpdateConfig) other;
        return Intrinsics.areEqual(this.newAssetVersion, hawkeyeMbpAssetUpdateConfig.newAssetVersion) && Intrinsics.areEqual(this.assetList, hawkeyeMbpAssetUpdateConfig.assetList) && Intrinsics.areEqual(this.personalizedColor, hawkeyeMbpAssetUpdateConfig.personalizedColor);
    }

    public int hashCode() {
        int iHashCode = ((this.newAssetVersion.hashCode() * 31) + this.assetList.hashCode()) * 31;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor = this.personalizedColor;
        return iHashCode + (hawkeyeMbpPersonalizedColor == null ? 0 : hawkeyeMbpPersonalizedColor.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeMbpAssetUpdateConfig(newAssetVersion=" + this.newAssetVersion + ", assetList=" + this.assetList + ", personalizedColor=" + this.personalizedColor + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.newAssetVersion);
        List<HawkeyeMbpAsset> list = this.assetList;
        dest.writeInt(list.size());
        Iterator<HawkeyeMbpAsset> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeParcelable(this.personalizedColor, flags);
    }
}
