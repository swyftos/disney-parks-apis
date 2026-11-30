package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLaneBundleDisplay;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\bHÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementBookingGroupDomain;", "Landroid/os/Parcelable;", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "guestAvatars", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "entitlementName", "", "parkName", "purchasedBundleBannerData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PurchasedBundleBannerData;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PurchasedBundleBannerData;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay$DomainBundleStackDisplayState;", "getGuestAvatars", "()Ljava/util/List;", "getEntitlementName", "()Ljava/lang/String;", "getParkName", "getPurchasedBundleBannerData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PurchasedBundleBannerData;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamPurchasedEntitlementBookingGroupDomain implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PamPurchasedEntitlementBookingGroupDomain> CREATOR = new Creator();

    @Nullable
    private final String entitlementName;

    @NotNull
    private final List<MAAssetType> guestAvatars;

    @Nullable
    private final String parkName;

    @Nullable
    private final PurchasedBundleBannerData purchasedBundleBannerData;

    @Nullable
    private final DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PamPurchasedEntitlementBookingGroupDomain> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamPurchasedEntitlementBookingGroupDomain createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayStateValueOf = parcel.readInt() == 0 ? null : DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.valueOf(parcel.readString());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(PamPurchasedEntitlementBookingGroupDomain.class.getClassLoader()));
            }
            return new PamPurchasedEntitlementBookingGroupDomain(domainBundleStackDisplayStateValueOf, arrayList, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? PurchasedBundleBannerData.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamPurchasedEntitlementBookingGroupDomain[] newArray(int i) {
            return new PamPurchasedEntitlementBookingGroupDomain[i];
        }
    }

    public PamPurchasedEntitlementBookingGroupDomain(@Nullable DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState, @NotNull List<? extends MAAssetType> list, @Nullable String str, @Nullable String str2, @Nullable PurchasedBundleBannerData purchasedBundleBannerData) {
        Intrinsics.checkNotNullParameter(list, "guestAvatars");
        this.type = domainBundleStackDisplayState;
        this.guestAvatars = list;
        this.entitlementName = str;
        this.parkName = str2;
        this.purchasedBundleBannerData = purchasedBundleBannerData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PamPurchasedEntitlementBookingGroupDomain copy$default(PamPurchasedEntitlementBookingGroupDomain pamPurchasedEntitlementBookingGroupDomain, DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState, List list, String str, String str2, PurchasedBundleBannerData purchasedBundleBannerData, int i, Object obj) {
        if ((i & 1) != 0) {
            domainBundleStackDisplayState = pamPurchasedEntitlementBookingGroupDomain.type;
        }
        if ((i & 2) != 0) {
            list = pamPurchasedEntitlementBookingGroupDomain.guestAvatars;
        }
        if ((i & 4) != 0) {
            str = pamPurchasedEntitlementBookingGroupDomain.entitlementName;
        }
        if ((i & 8) != 0) {
            str2 = pamPurchasedEntitlementBookingGroupDomain.parkName;
        }
        if ((i & 16) != 0) {
            purchasedBundleBannerData = pamPurchasedEntitlementBookingGroupDomain.purchasedBundleBannerData;
        }
        PurchasedBundleBannerData purchasedBundleBannerData2 = purchasedBundleBannerData;
        String str3 = str;
        return pamPurchasedEntitlementBookingGroupDomain.copy(domainBundleStackDisplayState, list, str3, str2, purchasedBundleBannerData2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState getType() {
        return this.type;
    }

    @NotNull
    public final List<MAAssetType> component2() {
        return this.guestAvatars;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntitlementName() {
        return this.entitlementName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PurchasedBundleBannerData getPurchasedBundleBannerData() {
        return this.purchasedBundleBannerData;
    }

    @NotNull
    public final PamPurchasedEntitlementBookingGroupDomain copy(@Nullable DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState type, @NotNull List<? extends MAAssetType> guestAvatars, @Nullable String entitlementName, @Nullable String parkName, @Nullable PurchasedBundleBannerData purchasedBundleBannerData) {
        Intrinsics.checkNotNullParameter(guestAvatars, "guestAvatars");
        return new PamPurchasedEntitlementBookingGroupDomain(type, guestAvatars, entitlementName, parkName, purchasedBundleBannerData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamPurchasedEntitlementBookingGroupDomain)) {
            return false;
        }
        PamPurchasedEntitlementBookingGroupDomain pamPurchasedEntitlementBookingGroupDomain = (PamPurchasedEntitlementBookingGroupDomain) other;
        return this.type == pamPurchasedEntitlementBookingGroupDomain.type && Intrinsics.areEqual(this.guestAvatars, pamPurchasedEntitlementBookingGroupDomain.guestAvatars) && Intrinsics.areEqual(this.entitlementName, pamPurchasedEntitlementBookingGroupDomain.entitlementName) && Intrinsics.areEqual(this.parkName, pamPurchasedEntitlementBookingGroupDomain.parkName) && Intrinsics.areEqual(this.purchasedBundleBannerData, pamPurchasedEntitlementBookingGroupDomain.purchasedBundleBannerData);
    }

    @Nullable
    public final String getEntitlementName() {
        return this.entitlementName;
    }

    @NotNull
    public final List<MAAssetType> getGuestAvatars() {
        return this.guestAvatars;
    }

    @Nullable
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    public final PurchasedBundleBannerData getPurchasedBundleBannerData() {
        return this.purchasedBundleBannerData;
    }

    @Nullable
    public final DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState getType() {
        return this.type;
    }

    public int hashCode() {
        DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState = this.type;
        int iHashCode = (((domainBundleStackDisplayState == null ? 0 : domainBundleStackDisplayState.hashCode()) * 31) + this.guestAvatars.hashCode()) * 31;
        String str = this.entitlementName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parkName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PurchasedBundleBannerData purchasedBundleBannerData = this.purchasedBundleBannerData;
        return iHashCode3 + (purchasedBundleBannerData != null ? purchasedBundleBannerData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PamPurchasedEntitlementBookingGroupDomain(type=" + this.type + ", guestAvatars=" + this.guestAvatars + ", entitlementName=" + this.entitlementName + ", parkName=" + this.parkName + ", purchasedBundleBannerData=" + this.purchasedBundleBannerData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState = this.type;
        if (domainBundleStackDisplayState == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(domainBundleStackDisplayState.name());
        }
        List<MAAssetType> list = this.guestAvatars;
        dest.writeInt(list.size());
        Iterator<MAAssetType> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable((Parcelable) it.next(), flags);
        }
        dest.writeString(this.entitlementName);
        dest.writeString(this.parkName);
        PurchasedBundleBannerData purchasedBundleBannerData = this.purchasedBundleBannerData;
        if (purchasedBundleBannerData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            purchasedBundleBannerData.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ PamPurchasedEntitlementBookingGroupDomain(DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState domainBundleStackDisplayState, List list, String str, String str2, PurchasedBundleBannerData purchasedBundleBannerData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(domainBundleStackDisplayState, list, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, purchasedBundleBannerData);
    }
}
