package com.disney.wdpro.ma.orion.ui.experiences.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToPamPurchaseAllDataV2;", "Landroid/os/Parcelable;", "pamHalfStackData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;)V", "getPamHalfStackData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigateToPamPurchaseAllDataV2 implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<NavigateToPamPurchaseAllDataV2> CREATOR = new Creator();

    @Nullable
    private final LightningLaneBundleData pamHalfStackData;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NavigateToPamPurchaseAllDataV2> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToPamPurchaseAllDataV2 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NavigateToPamPurchaseAllDataV2(parcel.readInt() == 0 ? null : LightningLaneBundleData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToPamPurchaseAllDataV2[] newArray(int i) {
            return new NavigateToPamPurchaseAllDataV2[i];
        }
    }

    public NavigateToPamPurchaseAllDataV2(@Nullable LightningLaneBundleData lightningLaneBundleData) {
        this.pamHalfStackData = lightningLaneBundleData;
    }

    public static /* synthetic */ NavigateToPamPurchaseAllDataV2 copy$default(NavigateToPamPurchaseAllDataV2 navigateToPamPurchaseAllDataV2, LightningLaneBundleData lightningLaneBundleData, int i, Object obj) {
        if ((i & 1) != 0) {
            lightningLaneBundleData = navigateToPamPurchaseAllDataV2.pamHalfStackData;
        }
        return navigateToPamPurchaseAllDataV2.copy(lightningLaneBundleData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LightningLaneBundleData getPamHalfStackData() {
        return this.pamHalfStackData;
    }

    @NotNull
    public final NavigateToPamPurchaseAllDataV2 copy(@Nullable LightningLaneBundleData pamHalfStackData) {
        return new NavigateToPamPurchaseAllDataV2(pamHalfStackData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavigateToPamPurchaseAllDataV2) && Intrinsics.areEqual(this.pamHalfStackData, ((NavigateToPamPurchaseAllDataV2) other).pamHalfStackData);
    }

    @Nullable
    public final LightningLaneBundleData getPamHalfStackData() {
        return this.pamHalfStackData;
    }

    public int hashCode() {
        LightningLaneBundleData lightningLaneBundleData = this.pamHalfStackData;
        if (lightningLaneBundleData == null) {
            return 0;
        }
        return lightningLaneBundleData.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToPamPurchaseAllDataV2(pamHalfStackData=" + this.pamHalfStackData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        LightningLaneBundleData lightningLaneBundleData = this.pamHalfStackData;
        if (lightningLaneBundleData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            lightningLaneBundleData.writeToParcel(dest, flags);
        }
    }
}
