package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002'(B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay;", "", "bannerPurchasedDisplayState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainBannerPurchasedDisplayState;", "bannerNextRedeemableExperiences", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainRedeemableExperience;", "facilityName", "", "redemptionInfos", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLaneBundleDisplay;", "externalBenefitList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "modifiableProducts", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePurchasedBannerModifiableProduct;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainBannerPurchasedDisplayState;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBannerPurchasedDisplayState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainBannerPurchasedDisplayState;", "getBannerNextRedeemableExperiences", "()Ljava/util/List;", "getFacilityName", "()Ljava/lang/String;", "getRedemptionInfos", "getExternalBenefitList", "getModifiableProducts", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "DomainBannerPurchasedDisplayState", "DomainExternalBenefits", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LightningLanePurchasedBannerDisplay {

    @Nullable
    private final List<DomainRedeemableExperience> bannerNextRedeemableExperiences;

    @Nullable
    private final DomainBannerPurchasedDisplayState bannerPurchasedDisplayState;

    @Nullable
    private final List<DomainExternalBenefits> externalBenefitList;

    @Nullable
    private final String facilityName;

    @Nullable
    private final List<DomainLightningLanePurchasedBannerModifiableProduct> modifiableProducts;

    @Nullable
    private final List<DomainLightningLaneBundleDisplay> redemptionInfos;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainBannerPurchasedDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "NOT_AVAILABLE", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DomainBannerPurchasedDisplayState {
        BOOK_LL_NOW,
        BOOK_LL_AFTER_REDEEMING,
        NOT_AVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DomainBannerPurchasedDisplayState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTO_PASS_LENSES", "PHOTO_PASS_PHOTOS", "AUDIO_TALES", "MODIFY", "MODIFY_CHANGE_DATE", "PURCHASE_ANOTHER", "SHOW_EXPERIENCE", "REDEEM", "SHOW_PARTY", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DomainExternalBenefits {
        PHOTO_PASS_LENSES,
        PHOTO_PASS_PHOTOS,
        AUDIO_TALES,
        MODIFY,
        MODIFY_CHANGE_DATE,
        PURCHASE_ANOTHER,
        SHOW_EXPERIENCE,
        REDEEM,
        SHOW_PARTY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DomainExternalBenefits> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LightningLanePurchasedBannerDisplay(@Nullable DomainBannerPurchasedDisplayState domainBannerPurchasedDisplayState, @Nullable List<DomainRedeemableExperience> list, @Nullable String str, @Nullable List<DomainLightningLaneBundleDisplay> list2, @Nullable List<? extends DomainExternalBenefits> list3, @Nullable List<DomainLightningLanePurchasedBannerModifiableProduct> list4) {
        this.bannerPurchasedDisplayState = domainBannerPurchasedDisplayState;
        this.bannerNextRedeemableExperiences = list;
        this.facilityName = str;
        this.redemptionInfos = list2;
        this.externalBenefitList = list3;
        this.modifiableProducts = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightningLanePurchasedBannerDisplay copy$default(LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay, DomainBannerPurchasedDisplayState domainBannerPurchasedDisplayState, List list, String str, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            domainBannerPurchasedDisplayState = lightningLanePurchasedBannerDisplay.bannerPurchasedDisplayState;
        }
        if ((i & 2) != 0) {
            list = lightningLanePurchasedBannerDisplay.bannerNextRedeemableExperiences;
        }
        if ((i & 4) != 0) {
            str = lightningLanePurchasedBannerDisplay.facilityName;
        }
        if ((i & 8) != 0) {
            list2 = lightningLanePurchasedBannerDisplay.redemptionInfos;
        }
        if ((i & 16) != 0) {
            list3 = lightningLanePurchasedBannerDisplay.externalBenefitList;
        }
        if ((i & 32) != 0) {
            list4 = lightningLanePurchasedBannerDisplay.modifiableProducts;
        }
        List list5 = list3;
        List list6 = list4;
        return lightningLanePurchasedBannerDisplay.copy(domainBannerPurchasedDisplayState, list, str, list2, list5, list6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DomainBannerPurchasedDisplayState getBannerPurchasedDisplayState() {
        return this.bannerPurchasedDisplayState;
    }

    @Nullable
    public final List<DomainRedeemableExperience> component2() {
        return this.bannerNextRedeemableExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final List<DomainLightningLaneBundleDisplay> component4() {
        return this.redemptionInfos;
    }

    @Nullable
    public final List<DomainExternalBenefits> component5() {
        return this.externalBenefitList;
    }

    @Nullable
    public final List<DomainLightningLanePurchasedBannerModifiableProduct> component6() {
        return this.modifiableProducts;
    }

    @NotNull
    public final LightningLanePurchasedBannerDisplay copy(@Nullable DomainBannerPurchasedDisplayState bannerPurchasedDisplayState, @Nullable List<DomainRedeemableExperience> bannerNextRedeemableExperiences, @Nullable String facilityName, @Nullable List<DomainLightningLaneBundleDisplay> redemptionInfos, @Nullable List<? extends DomainExternalBenefits> externalBenefitList, @Nullable List<DomainLightningLanePurchasedBannerModifiableProduct> modifiableProducts) {
        return new LightningLanePurchasedBannerDisplay(bannerPurchasedDisplayState, bannerNextRedeemableExperiences, facilityName, redemptionInfos, externalBenefitList, modifiableProducts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightningLanePurchasedBannerDisplay)) {
            return false;
        }
        LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay = (LightningLanePurchasedBannerDisplay) other;
        return this.bannerPurchasedDisplayState == lightningLanePurchasedBannerDisplay.bannerPurchasedDisplayState && Intrinsics.areEqual(this.bannerNextRedeemableExperiences, lightningLanePurchasedBannerDisplay.bannerNextRedeemableExperiences) && Intrinsics.areEqual(this.facilityName, lightningLanePurchasedBannerDisplay.facilityName) && Intrinsics.areEqual(this.redemptionInfos, lightningLanePurchasedBannerDisplay.redemptionInfos) && Intrinsics.areEqual(this.externalBenefitList, lightningLanePurchasedBannerDisplay.externalBenefitList) && Intrinsics.areEqual(this.modifiableProducts, lightningLanePurchasedBannerDisplay.modifiableProducts);
    }

    @Nullable
    public final List<DomainRedeemableExperience> getBannerNextRedeemableExperiences() {
        return this.bannerNextRedeemableExperiences;
    }

    @Nullable
    public final DomainBannerPurchasedDisplayState getBannerPurchasedDisplayState() {
        return this.bannerPurchasedDisplayState;
    }

    @Nullable
    public final List<DomainExternalBenefits> getExternalBenefitList() {
        return this.externalBenefitList;
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final List<DomainLightningLanePurchasedBannerModifiableProduct> getModifiableProducts() {
        return this.modifiableProducts;
    }

    @Nullable
    public final List<DomainLightningLaneBundleDisplay> getRedemptionInfos() {
        return this.redemptionInfos;
    }

    public int hashCode() {
        DomainBannerPurchasedDisplayState domainBannerPurchasedDisplayState = this.bannerPurchasedDisplayState;
        int iHashCode = (domainBannerPurchasedDisplayState == null ? 0 : domainBannerPurchasedDisplayState.hashCode()) * 31;
        List<DomainRedeemableExperience> list = this.bannerNextRedeemableExperiences;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.facilityName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<DomainLightningLaneBundleDisplay> list2 = this.redemptionInfos;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DomainExternalBenefits> list3 = this.externalBenefitList;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<DomainLightningLanePurchasedBannerModifiableProduct> list4 = this.modifiableProducts;
        return iHashCode5 + (list4 != null ? list4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LightningLanePurchasedBannerDisplay(bannerPurchasedDisplayState=" + this.bannerPurchasedDisplayState + ", bannerNextRedeemableExperiences=" + this.bannerNextRedeemableExperiences + ", facilityName=" + this.facilityName + ", redemptionInfos=" + this.redemptionInfos + ", externalBenefitList=" + this.externalBenefitList + ", modifiableProducts=" + this.modifiableProducts + ")";
    }
}
