package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003JW\u0010\u0011\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2PurchasedRaw;", "", "bannerBookingSelectionDisplayState", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionGeniePurchasedV2BannerRawContent;", "bannerPurchaseCTA", "purchasedFooter", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getBannerBookingSelectionDisplayState", "()Ljava/util/Map;", "getBannerPurchaseCTA", "getPurchasedFooter", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCMSBannerGeniePlusV2PurchasedRaw {

    @Nullable
    private final Map<String, OrionGeniePurchasedV2BannerRawContent> bannerBookingSelectionDisplayState;

    @Nullable
    private final Map<String, OrionGeniePurchasedV2BannerRawContent> bannerPurchaseCTA;

    @Nullable
    private final Map<String, OrionGeniePurchasedV2BannerRawContent> purchasedFooter;

    public OrionCMSBannerGeniePlusV2PurchasedRaw(@Nullable Map<String, OrionGeniePurchasedV2BannerRawContent> map, @Nullable Map<String, OrionGeniePurchasedV2BannerRawContent> map2, @Nullable Map<String, OrionGeniePurchasedV2BannerRawContent> map3) {
        this.bannerBookingSelectionDisplayState = map;
        this.bannerPurchaseCTA = map2;
        this.purchasedFooter = map3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionCMSBannerGeniePlusV2PurchasedRaw copy$default(OrionCMSBannerGeniePlusV2PurchasedRaw orionCMSBannerGeniePlusV2PurchasedRaw, Map map, Map map2, Map map3, int i, Object obj) {
        if ((i & 1) != 0) {
            map = orionCMSBannerGeniePlusV2PurchasedRaw.bannerBookingSelectionDisplayState;
        }
        if ((i & 2) != 0) {
            map2 = orionCMSBannerGeniePlusV2PurchasedRaw.bannerPurchaseCTA;
        }
        if ((i & 4) != 0) {
            map3 = orionCMSBannerGeniePlusV2PurchasedRaw.purchasedFooter;
        }
        return orionCMSBannerGeniePlusV2PurchasedRaw.copy(map, map2, map3);
    }

    @Nullable
    public final Map<String, OrionGeniePurchasedV2BannerRawContent> component1() {
        return this.bannerBookingSelectionDisplayState;
    }

    @Nullable
    public final Map<String, OrionGeniePurchasedV2BannerRawContent> component2() {
        return this.bannerPurchaseCTA;
    }

    @Nullable
    public final Map<String, OrionGeniePurchasedV2BannerRawContent> component3() {
        return this.purchasedFooter;
    }

    @NotNull
    public final OrionCMSBannerGeniePlusV2PurchasedRaw copy(@Nullable Map<String, OrionGeniePurchasedV2BannerRawContent> bannerBookingSelectionDisplayState, @Nullable Map<String, OrionGeniePurchasedV2BannerRawContent> bannerPurchaseCTA, @Nullable Map<String, OrionGeniePurchasedV2BannerRawContent> purchasedFooter) {
        return new OrionCMSBannerGeniePlusV2PurchasedRaw(bannerBookingSelectionDisplayState, bannerPurchaseCTA, purchasedFooter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCMSBannerGeniePlusV2PurchasedRaw)) {
            return false;
        }
        OrionCMSBannerGeniePlusV2PurchasedRaw orionCMSBannerGeniePlusV2PurchasedRaw = (OrionCMSBannerGeniePlusV2PurchasedRaw) other;
        return Intrinsics.areEqual(this.bannerBookingSelectionDisplayState, orionCMSBannerGeniePlusV2PurchasedRaw.bannerBookingSelectionDisplayState) && Intrinsics.areEqual(this.bannerPurchaseCTA, orionCMSBannerGeniePlusV2PurchasedRaw.bannerPurchaseCTA) && Intrinsics.areEqual(this.purchasedFooter, orionCMSBannerGeniePlusV2PurchasedRaw.purchasedFooter);
    }

    @Nullable
    public final Map<String, OrionGeniePurchasedV2BannerRawContent> getBannerBookingSelectionDisplayState() {
        return this.bannerBookingSelectionDisplayState;
    }

    @Nullable
    public final Map<String, OrionGeniePurchasedV2BannerRawContent> getBannerPurchaseCTA() {
        return this.bannerPurchaseCTA;
    }

    @Nullable
    public final Map<String, OrionGeniePurchasedV2BannerRawContent> getPurchasedFooter() {
        return this.purchasedFooter;
    }

    public int hashCode() {
        Map<String, OrionGeniePurchasedV2BannerRawContent> map = this.bannerBookingSelectionDisplayState;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, OrionGeniePurchasedV2BannerRawContent> map2 = this.bannerPurchaseCTA;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, OrionGeniePurchasedV2BannerRawContent> map3 = this.purchasedFooter;
        return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionCMSBannerGeniePlusV2PurchasedRaw(bannerBookingSelectionDisplayState=" + this.bannerBookingSelectionDisplayState + ", bannerPurchaseCTA=" + this.bannerPurchaseCTA + ", purchasedFooter=" + this.purchasedFooter + ")";
    }
}
