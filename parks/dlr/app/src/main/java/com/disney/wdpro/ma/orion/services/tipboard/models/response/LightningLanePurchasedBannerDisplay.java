package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002#$BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay;", "", "bannerPurchasedDisplayState", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$BannerPurchasedDisplayState;", "bannerNextRedeemableExperiences", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RedeemableExperience;", "redemptionInfos", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBundleDisplay;", "externalBenefits", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$ExternalBenefits;", "modifiableProducts", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerModifiableProduct;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$BannerPurchasedDisplayState;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBannerPurchasedDisplayState", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$BannerPurchasedDisplayState;", "getBannerNextRedeemableExperiences", "()Ljava/util/List;", "getRedemptionInfos", "getExternalBenefits", "getModifiableProducts", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "BannerPurchasedDisplayState", "ExternalBenefits", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LightningLanePurchasedBannerDisplay {

    @Nullable
    private final List<RedeemableExperience> bannerNextRedeemableExperiences;

    @Nullable
    private final BannerPurchasedDisplayState bannerPurchasedDisplayState;

    @Nullable
    private final List<ExternalBenefits> externalBenefits;

    @Nullable
    private final List<LightningLanePurchasedBannerModifiableProduct> modifiableProducts;

    @Nullable
    private final List<LightningLaneBundleDisplay> redemptionInfos;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$BannerPurchasedDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "NOT_AVAILABLE", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BannerPurchasedDisplayState {
        BOOK_LL_NOW,
        BOOK_LL_AFTER_REDEEMING,
        NOT_AVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BannerPurchasedDisplayState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay$ExternalBenefits;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTO_PASS_LENSES", "AUDIO_TALES", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ExternalBenefits {
        PHOTO_PASS_LENSES,
        AUDIO_TALES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ExternalBenefits> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LightningLanePurchasedBannerDisplay(@Nullable BannerPurchasedDisplayState bannerPurchasedDisplayState, @Nullable List<RedeemableExperience> list, @Nullable List<LightningLaneBundleDisplay> list2, @Nullable List<? extends ExternalBenefits> list3, @Nullable List<LightningLanePurchasedBannerModifiableProduct> list4) {
        this.bannerPurchasedDisplayState = bannerPurchasedDisplayState;
        this.bannerNextRedeemableExperiences = list;
        this.redemptionInfos = list2;
        this.externalBenefits = list3;
        this.modifiableProducts = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightningLanePurchasedBannerDisplay copy$default(LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay, BannerPurchasedDisplayState bannerPurchasedDisplayState, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            bannerPurchasedDisplayState = lightningLanePurchasedBannerDisplay.bannerPurchasedDisplayState;
        }
        if ((i & 2) != 0) {
            list = lightningLanePurchasedBannerDisplay.bannerNextRedeemableExperiences;
        }
        if ((i & 4) != 0) {
            list2 = lightningLanePurchasedBannerDisplay.redemptionInfos;
        }
        if ((i & 8) != 0) {
            list3 = lightningLanePurchasedBannerDisplay.externalBenefits;
        }
        if ((i & 16) != 0) {
            list4 = lightningLanePurchasedBannerDisplay.modifiableProducts;
        }
        List list5 = list4;
        List list6 = list2;
        return lightningLanePurchasedBannerDisplay.copy(bannerPurchasedDisplayState, list, list6, list3, list5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BannerPurchasedDisplayState getBannerPurchasedDisplayState() {
        return this.bannerPurchasedDisplayState;
    }

    @Nullable
    public final List<RedeemableExperience> component2() {
        return this.bannerNextRedeemableExperiences;
    }

    @Nullable
    public final List<LightningLaneBundleDisplay> component3() {
        return this.redemptionInfos;
    }

    @Nullable
    public final List<ExternalBenefits> component4() {
        return this.externalBenefits;
    }

    @Nullable
    public final List<LightningLanePurchasedBannerModifiableProduct> component5() {
        return this.modifiableProducts;
    }

    @NotNull
    public final LightningLanePurchasedBannerDisplay copy(@Nullable BannerPurchasedDisplayState bannerPurchasedDisplayState, @Nullable List<RedeemableExperience> bannerNextRedeemableExperiences, @Nullable List<LightningLaneBundleDisplay> redemptionInfos, @Nullable List<? extends ExternalBenefits> externalBenefits, @Nullable List<LightningLanePurchasedBannerModifiableProduct> modifiableProducts) {
        return new LightningLanePurchasedBannerDisplay(bannerPurchasedDisplayState, bannerNextRedeemableExperiences, redemptionInfos, externalBenefits, modifiableProducts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightningLanePurchasedBannerDisplay)) {
            return false;
        }
        LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay = (LightningLanePurchasedBannerDisplay) other;
        return this.bannerPurchasedDisplayState == lightningLanePurchasedBannerDisplay.bannerPurchasedDisplayState && Intrinsics.areEqual(this.bannerNextRedeemableExperiences, lightningLanePurchasedBannerDisplay.bannerNextRedeemableExperiences) && Intrinsics.areEqual(this.redemptionInfos, lightningLanePurchasedBannerDisplay.redemptionInfos) && Intrinsics.areEqual(this.externalBenefits, lightningLanePurchasedBannerDisplay.externalBenefits) && Intrinsics.areEqual(this.modifiableProducts, lightningLanePurchasedBannerDisplay.modifiableProducts);
    }

    @Nullable
    public final List<RedeemableExperience> getBannerNextRedeemableExperiences() {
        return this.bannerNextRedeemableExperiences;
    }

    @Nullable
    public final BannerPurchasedDisplayState getBannerPurchasedDisplayState() {
        return this.bannerPurchasedDisplayState;
    }

    @Nullable
    public final List<ExternalBenefits> getExternalBenefits() {
        return this.externalBenefits;
    }

    @Nullable
    public final List<LightningLanePurchasedBannerModifiableProduct> getModifiableProducts() {
        return this.modifiableProducts;
    }

    @Nullable
    public final List<LightningLaneBundleDisplay> getRedemptionInfos() {
        return this.redemptionInfos;
    }

    public int hashCode() {
        BannerPurchasedDisplayState bannerPurchasedDisplayState = this.bannerPurchasedDisplayState;
        int iHashCode = (bannerPurchasedDisplayState == null ? 0 : bannerPurchasedDisplayState.hashCode()) * 31;
        List<RedeemableExperience> list = this.bannerNextRedeemableExperiences;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<LightningLaneBundleDisplay> list2 = this.redemptionInfos;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ExternalBenefits> list3 = this.externalBenefits;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<LightningLanePurchasedBannerModifiableProduct> list4 = this.modifiableProducts;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LightningLanePurchasedBannerDisplay(bannerPurchasedDisplayState=" + this.bannerPurchasedDisplayState + ", bannerNextRedeemableExperiences=" + this.bannerNextRedeemableExperiences + ", redemptionInfos=" + this.redemptionInfos + ", externalBenefits=" + this.externalBenefits + ", modifiableProducts=" + this.modifiableProducts + ")";
    }
}
