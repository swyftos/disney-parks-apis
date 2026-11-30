package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLaneBundleDisplay;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003J[\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\"HÖ\u0001J\t\u0010(\u001a\u00020\nHÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleDisplay;", "Landroid/os/Parcelable;", "guestAvatars", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "bundleStackDisplayData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PurchasedBundleBannerData;", "nextRedeemableExperiences", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/RedeemableExperience;", "facilityName", "", "parkName", "bundleStackDisplayState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PurchasedBundleBannerData;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;)V", "getGuestAvatars", "()Ljava/util/List;", "getBundleStackDisplayData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PurchasedBundleBannerData;", "getNextRedeemableExperiences", "getFacilityName", "()Ljava/lang/String;", "getParkName", "getBundleStackDisplayState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LightningLaneBundleDisplay implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<LightningLaneBundleDisplay> CREATOR = new Creator();

    @Nullable
    private final PurchasedBundleBannerData bundleStackDisplayData;

    @Nullable
    private final DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState bundleStackDisplayState;

    @Nullable
    private final String facilityName;

    @NotNull
    private final List<MAAssetType> guestAvatars;

    @Nullable
    private final List<RedeemableExperience> nextRedeemableExperiences;

    @Nullable
    private final String parkName;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LightningLaneBundleDisplay> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LightningLaneBundleDisplay createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList2.add(parcel.readParcelable(LightningLaneBundleDisplay.class.getClassLoader()));
            }
            PurchasedBundleBannerData purchasedBundleBannerDataCreateFromParcel = parcel.readInt() == 0 ? null : PurchasedBundleBannerData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList3.add(RedeemableExperience.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList3;
            }
            return new LightningLaneBundleDisplay(arrayList2, purchasedBundleBannerDataCreateFromParcel, arrayList, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LightningLaneBundleDisplay[] newArray(int i) {
            return new LightningLaneBundleDisplay[i];
        }
    }

    public LightningLaneBundleDisplay(@NotNull List<? extends MAAssetType> list, @Nullable PurchasedBundleBannerData purchasedBundleBannerData, @Nullable List<RedeemableExperience> list2, @Nullable String str, @Nullable String str2, @Nullable DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState) {
        Intrinsics.checkNotNullParameter(list, "guestAvatars");
        this.guestAvatars = list;
        this.bundleStackDisplayData = purchasedBundleBannerData;
        this.nextRedeemableExperiences = list2;
        this.facilityName = str;
        this.parkName = str2;
        this.bundleStackDisplayState = domainBundleStackDisplayState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightningLaneBundleDisplay copy$default(LightningLaneBundleDisplay lightningLaneBundleDisplay, List list, PurchasedBundleBannerData purchasedBundleBannerData, List list2, String str, String str2, DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lightningLaneBundleDisplay.guestAvatars;
        }
        if ((i & 2) != 0) {
            purchasedBundleBannerData = lightningLaneBundleDisplay.bundleStackDisplayData;
        }
        if ((i & 4) != 0) {
            list2 = lightningLaneBundleDisplay.nextRedeemableExperiences;
        }
        if ((i & 8) != 0) {
            str = lightningLaneBundleDisplay.facilityName;
        }
        if ((i & 16) != 0) {
            str2 = lightningLaneBundleDisplay.parkName;
        }
        if ((i & 32) != 0) {
            domainBundleStackDisplayState = lightningLaneBundleDisplay.bundleStackDisplayState;
        }
        String str3 = str2;
        DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState2 = domainBundleStackDisplayState;
        return lightningLaneBundleDisplay.copy(list, purchasedBundleBannerData, list2, str, str3, domainBundleStackDisplayState2);
    }

    @NotNull
    public final List<MAAssetType> component1() {
        return this.guestAvatars;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PurchasedBundleBannerData getBundleStackDisplayData() {
        return this.bundleStackDisplayData;
    }

    @Nullable
    public final List<RedeemableExperience> component3() {
        return this.nextRedeemableExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState getBundleStackDisplayState() {
        return this.bundleStackDisplayState;
    }

    @NotNull
    public final LightningLaneBundleDisplay copy(@NotNull List<? extends MAAssetType> guestAvatars, @Nullable PurchasedBundleBannerData bundleStackDisplayData, @Nullable List<RedeemableExperience> nextRedeemableExperiences, @Nullable String facilityName, @Nullable String parkName, @Nullable DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState bundleStackDisplayState) {
        Intrinsics.checkNotNullParameter(guestAvatars, "guestAvatars");
        return new LightningLaneBundleDisplay(guestAvatars, bundleStackDisplayData, nextRedeemableExperiences, facilityName, parkName, bundleStackDisplayState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightningLaneBundleDisplay)) {
            return false;
        }
        LightningLaneBundleDisplay lightningLaneBundleDisplay = (LightningLaneBundleDisplay) other;
        return Intrinsics.areEqual(this.guestAvatars, lightningLaneBundleDisplay.guestAvatars) && Intrinsics.areEqual(this.bundleStackDisplayData, lightningLaneBundleDisplay.bundleStackDisplayData) && Intrinsics.areEqual(this.nextRedeemableExperiences, lightningLaneBundleDisplay.nextRedeemableExperiences) && Intrinsics.areEqual(this.facilityName, lightningLaneBundleDisplay.facilityName) && Intrinsics.areEqual(this.parkName, lightningLaneBundleDisplay.parkName) && this.bundleStackDisplayState == lightningLaneBundleDisplay.bundleStackDisplayState;
    }

    @Nullable
    public final PurchasedBundleBannerData getBundleStackDisplayData() {
        return this.bundleStackDisplayData;
    }

    @Nullable
    public final DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState getBundleStackDisplayState() {
        return this.bundleStackDisplayState;
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final List<MAAssetType> getGuestAvatars() {
        return this.guestAvatars;
    }

    @Nullable
    public final List<RedeemableExperience> getNextRedeemableExperiences() {
        return this.nextRedeemableExperiences;
    }

    @Nullable
    public final String getParkName() {
        return this.parkName;
    }

    public int hashCode() {
        int iHashCode = this.guestAvatars.hashCode() * 31;
        PurchasedBundleBannerData purchasedBundleBannerData = this.bundleStackDisplayData;
        int iHashCode2 = (iHashCode + (purchasedBundleBannerData == null ? 0 : purchasedBundleBannerData.hashCode())) * 31;
        List<RedeemableExperience> list = this.nextRedeemableExperiences;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.facilityName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parkName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState = this.bundleStackDisplayState;
        return iHashCode5 + (domainBundleStackDisplayState != null ? domainBundleStackDisplayState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LightningLaneBundleDisplay(guestAvatars=" + this.guestAvatars + ", bundleStackDisplayData=" + this.bundleStackDisplayData + ", nextRedeemableExperiences=" + this.nextRedeemableExperiences + ", facilityName=" + this.facilityName + ", parkName=" + this.parkName + ", bundleStackDisplayState=" + this.bundleStackDisplayState + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<MAAssetType> list = this.guestAvatars;
        dest.writeInt(list.size());
        Iterator<MAAssetType> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable((Parcelable) it.next(), flags);
        }
        PurchasedBundleBannerData purchasedBundleBannerData = this.bundleStackDisplayData;
        if (purchasedBundleBannerData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            purchasedBundleBannerData.writeToParcel(dest, flags);
        }
        List<RedeemableExperience> list2 = this.nextRedeemableExperiences;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<RedeemableExperience> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.facilityName);
        dest.writeString(this.parkName);
        DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState = this.bundleStackDisplayState;
        if (domainBundleStackDisplayState == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(domainBundleStackDisplayState.name());
        }
    }
}
