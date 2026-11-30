package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\n\u0012\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003JÇ\u0001\u00105\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\nHÆ\u0001J\u0006\u00106\u001a\u000207J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u000207HÖ\u0001J\t\u0010=\u001a\u00020\nHÖ\u0001J\u0016\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u000207R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u0015\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001e¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "Landroid/os/Parcelable;", "redemptionInfos", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleDisplay;", "externalBenefitList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "modifiableProducts", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifiableProductData;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "facilityName", OrionDeepLinkConstants.GUEST_IDS_KEY, "showPartyGuests", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "productContentId", "parkIds", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "redeemPlanId", "productId", "parkName", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRedemptionInfos", "()Ljava/util/List;", "getExternalBenefitList", "getModifiableProducts", "getOnboardedGuestIds", "getFacilityName", "()Ljava/lang/String;", "getGuestIds", "getShowPartyGuests", "getProductContentId", "getParkIds", "getModifyState", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "getRedeemPlanId", "getProductId", "getParkName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LightningLaneBundleData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<LightningLaneBundleData> CREATOR = new Creator();

    @Nullable
    private final List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> externalBenefitList;

    @Nullable
    private final String facilityName;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final List<ModifiableProductData> modifiableProducts;

    @NotNull
    private final ModifyState modifyState;

    @Nullable
    private final List<String> onboardedGuestIds;

    @Nullable
    private final List<String> parkIds;

    @NotNull
    private final String parkName;

    @Nullable
    private final String productContentId;

    @NotNull
    private final String productId;

    @NotNull
    private final String redeemPlanId;

    @Nullable
    private final List<LightningLaneBundleDisplay> redemptionInfos;

    @Nullable
    private final List<ShowPartyGuests> showPartyGuests;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LightningLaneBundleData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LightningLaneBundleData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList4 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList5.add(LightningLaneBundleDisplay.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList5;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList6.add(LightningLanePurchasedBannerDisplay.DomainExternalBenefits.valueOf(parcel.readString()));
                }
                arrayList2 = arrayList6;
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i5 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList7.add(ModifiableProductData.CREATOR.createFromParcel(parcel));
                }
                arrayList3 = arrayList7;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                int i7 = parcel.readInt();
                arrayList4 = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList4.add(ShowPartyGuests.CREATOR.createFromParcel(parcel));
                }
            }
            return new LightningLaneBundleData(arrayList, arrayList2, arrayList3, arrayListCreateStringArrayList, string, arrayListCreateStringArrayList2, arrayList4, parcel.readString(), parcel.createStringArrayList(), ModifyState.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LightningLaneBundleData[] newArray(int i) {
            return new LightningLaneBundleData[i];
        }
    }

    public LightningLaneBundleData(@Nullable List<LightningLaneBundleDisplay> list, @Nullable List<? extends LightningLanePurchasedBannerDisplay.DomainExternalBenefits> list2, @Nullable List<ModifiableProductData> list3, @Nullable List<String> list4, @Nullable String str, @Nullable List<String> list5, @Nullable List<ShowPartyGuests> list6, @Nullable String str2, @Nullable List<String> list7, @NotNull ModifyState modifyState, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        Intrinsics.checkNotNullParameter(str3, "redeemPlanId");
        Intrinsics.checkNotNullParameter(str4, "productId");
        Intrinsics.checkNotNullParameter(str5, "parkName");
        this.redemptionInfos = list;
        this.externalBenefitList = list2;
        this.modifiableProducts = list3;
        this.onboardedGuestIds = list4;
        this.facilityName = str;
        this.guestIds = list5;
        this.showPartyGuests = list6;
        this.productContentId = str2;
        this.parkIds = list7;
        this.modifyState = modifyState;
        this.redeemPlanId = str3;
        this.productId = str4;
        this.parkName = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightningLaneBundleData copy$default(LightningLaneBundleData lightningLaneBundleData, List list, List list2, List list3, List list4, String str, List list5, List list6, String str2, List list7, ModifyState modifyState, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lightningLaneBundleData.redemptionInfos;
        }
        return lightningLaneBundleData.copy(list, (i & 2) != 0 ? lightningLaneBundleData.externalBenefitList : list2, (i & 4) != 0 ? lightningLaneBundleData.modifiableProducts : list3, (i & 8) != 0 ? lightningLaneBundleData.onboardedGuestIds : list4, (i & 16) != 0 ? lightningLaneBundleData.facilityName : str, (i & 32) != 0 ? lightningLaneBundleData.guestIds : list5, (i & 64) != 0 ? lightningLaneBundleData.showPartyGuests : list6, (i & 128) != 0 ? lightningLaneBundleData.productContentId : str2, (i & 256) != 0 ? lightningLaneBundleData.parkIds : list7, (i & 512) != 0 ? lightningLaneBundleData.modifyState : modifyState, (i & 1024) != 0 ? lightningLaneBundleData.redeemPlanId : str3, (i & 2048) != 0 ? lightningLaneBundleData.productId : str4, (i & 4096) != 0 ? lightningLaneBundleData.parkName : str5);
    }

    @Nullable
    public final List<LightningLaneBundleDisplay> component1() {
        return this.redemptionInfos;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRedeemPlanId() {
        return this.redeemPlanId;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    public final List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> component2() {
        return this.externalBenefitList;
    }

    @Nullable
    public final List<ModifiableProductData> component3() {
        return this.modifiableProducts;
    }

    @Nullable
    public final List<String> component4() {
        return this.onboardedGuestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final List<String> component6() {
        return this.guestIds;
    }

    @Nullable
    public final List<ShowPartyGuests> component7() {
        return this.showPartyGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final List<String> component9() {
        return this.parkIds;
    }

    @NotNull
    public final LightningLaneBundleData copy(@Nullable List<LightningLaneBundleDisplay> redemptionInfos, @Nullable List<? extends LightningLanePurchasedBannerDisplay.DomainExternalBenefits> externalBenefitList, @Nullable List<ModifiableProductData> modifiableProducts, @Nullable List<String> onboardedGuestIds, @Nullable String facilityName, @Nullable List<String> guestIds, @Nullable List<ShowPartyGuests> showPartyGuests, @Nullable String productContentId, @Nullable List<String> parkIds, @NotNull ModifyState modifyState, @NotNull String redeemPlanId, @NotNull String productId, @NotNull String parkName) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        Intrinsics.checkNotNullParameter(redeemPlanId, "redeemPlanId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        return new LightningLaneBundleData(redemptionInfos, externalBenefitList, modifiableProducts, onboardedGuestIds, facilityName, guestIds, showPartyGuests, productContentId, parkIds, modifyState, redeemPlanId, productId, parkName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightningLaneBundleData)) {
            return false;
        }
        LightningLaneBundleData lightningLaneBundleData = (LightningLaneBundleData) other;
        return Intrinsics.areEqual(this.redemptionInfos, lightningLaneBundleData.redemptionInfos) && Intrinsics.areEqual(this.externalBenefitList, lightningLaneBundleData.externalBenefitList) && Intrinsics.areEqual(this.modifiableProducts, lightningLaneBundleData.modifiableProducts) && Intrinsics.areEqual(this.onboardedGuestIds, lightningLaneBundleData.onboardedGuestIds) && Intrinsics.areEqual(this.facilityName, lightningLaneBundleData.facilityName) && Intrinsics.areEqual(this.guestIds, lightningLaneBundleData.guestIds) && Intrinsics.areEqual(this.showPartyGuests, lightningLaneBundleData.showPartyGuests) && Intrinsics.areEqual(this.productContentId, lightningLaneBundleData.productContentId) && Intrinsics.areEqual(this.parkIds, lightningLaneBundleData.parkIds) && this.modifyState == lightningLaneBundleData.modifyState && Intrinsics.areEqual(this.redeemPlanId, lightningLaneBundleData.redeemPlanId) && Intrinsics.areEqual(this.productId, lightningLaneBundleData.productId) && Intrinsics.areEqual(this.parkName, lightningLaneBundleData.parkName);
    }

    @Nullable
    public final List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> getExternalBenefitList() {
        return this.externalBenefitList;
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final List<ModifiableProductData> getModifiableProducts() {
        return this.modifiableProducts;
    }

    @NotNull
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @Nullable
    public final List<String> getOnboardedGuestIds() {
        return this.onboardedGuestIds;
    }

    @Nullable
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getRedeemPlanId() {
        return this.redeemPlanId;
    }

    @Nullable
    public final List<LightningLaneBundleDisplay> getRedemptionInfos() {
        return this.redemptionInfos;
    }

    @Nullable
    public final List<ShowPartyGuests> getShowPartyGuests() {
        return this.showPartyGuests;
    }

    public int hashCode() {
        List<LightningLaneBundleDisplay> list = this.redemptionInfos;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> list2 = this.externalBenefitList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ModifiableProductData> list3 = this.modifiableProducts;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.onboardedGuestIds;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str = this.facilityName;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list5 = this.guestIds;
        int iHashCode6 = (iHashCode5 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<ShowPartyGuests> list6 = this.showPartyGuests;
        int iHashCode7 = (iHashCode6 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str2 = this.productContentId;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list7 = this.parkIds;
        return ((((((((iHashCode8 + (list7 != null ? list7.hashCode() : 0)) * 31) + this.modifyState.hashCode()) * 31) + this.redeemPlanId.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.parkName.hashCode();
    }

    @NotNull
    public String toString() {
        return "LightningLaneBundleData(redemptionInfos=" + this.redemptionInfos + ", externalBenefitList=" + this.externalBenefitList + ", modifiableProducts=" + this.modifiableProducts + ", onboardedGuestIds=" + this.onboardedGuestIds + ", facilityName=" + this.facilityName + ", guestIds=" + this.guestIds + ", showPartyGuests=" + this.showPartyGuests + ", productContentId=" + this.productContentId + ", parkIds=" + this.parkIds + ", modifyState=" + this.modifyState + ", redeemPlanId=" + this.redeemPlanId + ", productId=" + this.productId + ", parkName=" + this.parkName + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<LightningLaneBundleDisplay> list = this.redemptionInfos;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<LightningLaneBundleDisplay> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> list2 = this.externalBenefitList;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeString(it2.next().name());
            }
        }
        List<ModifiableProductData> list3 = this.modifiableProducts;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<ModifiableProductData> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        dest.writeStringList(this.onboardedGuestIds);
        dest.writeString(this.facilityName);
        dest.writeStringList(this.guestIds);
        List<ShowPartyGuests> list4 = this.showPartyGuests;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<ShowPartyGuests> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.productContentId);
        dest.writeStringList(this.parkIds);
        dest.writeString(this.modifyState.name());
        dest.writeString(this.redeemPlanId);
        dest.writeString(this.productId);
        dest.writeString(this.parkName);
    }

    public /* synthetic */ LightningLaneBundleData(List list, List list2, List list3, List list4, String str, List list5, List list6, String str2, List list7, ModifyState modifyState, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, (i & 8) != 0 ? null : list4, str, list5, list6, str2, list7, modifyState, str3, str4, str5);
    }
}
