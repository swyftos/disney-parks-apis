package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplayV2;", "", "purchasedBanner", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusPurchasedBannerDisplay;", "notPurchasedBanner", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusNotPurchasedBannerDisplay;", "dynamicData", "", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DynamicValue;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusPurchasedBannerDisplay;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusNotPurchasedBannerDisplay;Ljava/util/Map;)V", "getPurchasedBanner", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusPurchasedBannerDisplay;", "getNotPurchasedBanner", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusNotPurchasedBannerDisplay;", "getDynamicData", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusBannerDisplayV2 {

    @Nullable
    private final Map<String, DynamicValue> dynamicData;

    @Nullable
    private final GeniePlusNotPurchasedBannerDisplay notPurchasedBanner;

    @Nullable
    private final GeniePlusPurchasedBannerDisplay purchasedBanner;

    public GeniePlusBannerDisplayV2(@Nullable GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay, @Nullable GeniePlusNotPurchasedBannerDisplay geniePlusNotPurchasedBannerDisplay, @Nullable Map<String, DynamicValue> map) {
        this.purchasedBanner = geniePlusPurchasedBannerDisplay;
        this.notPurchasedBanner = geniePlusNotPurchasedBannerDisplay;
        this.dynamicData = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeniePlusBannerDisplayV2 copy$default(GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2, GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay, GeniePlusNotPurchasedBannerDisplay geniePlusNotPurchasedBannerDisplay, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            geniePlusPurchasedBannerDisplay = geniePlusBannerDisplayV2.purchasedBanner;
        }
        if ((i & 2) != 0) {
            geniePlusNotPurchasedBannerDisplay = geniePlusBannerDisplayV2.notPurchasedBanner;
        }
        if ((i & 4) != 0) {
            map = geniePlusBannerDisplayV2.dynamicData;
        }
        return geniePlusBannerDisplayV2.copy(geniePlusPurchasedBannerDisplay, geniePlusNotPurchasedBannerDisplay, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeniePlusPurchasedBannerDisplay getPurchasedBanner() {
        return this.purchasedBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeniePlusNotPurchasedBannerDisplay getNotPurchasedBanner() {
        return this.notPurchasedBanner;
    }

    @Nullable
    public final Map<String, DynamicValue> component3() {
        return this.dynamicData;
    }

    @NotNull
    public final GeniePlusBannerDisplayV2 copy(@Nullable GeniePlusPurchasedBannerDisplay purchasedBanner, @Nullable GeniePlusNotPurchasedBannerDisplay notPurchasedBanner, @Nullable Map<String, DynamicValue> dynamicData) {
        return new GeniePlusBannerDisplayV2(purchasedBanner, notPurchasedBanner, dynamicData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusBannerDisplayV2)) {
            return false;
        }
        GeniePlusBannerDisplayV2 geniePlusBannerDisplayV2 = (GeniePlusBannerDisplayV2) other;
        return Intrinsics.areEqual(this.purchasedBanner, geniePlusBannerDisplayV2.purchasedBanner) && Intrinsics.areEqual(this.notPurchasedBanner, geniePlusBannerDisplayV2.notPurchasedBanner) && Intrinsics.areEqual(this.dynamicData, geniePlusBannerDisplayV2.dynamicData);
    }

    @Nullable
    public final Map<String, DynamicValue> getDynamicData() {
        return this.dynamicData;
    }

    @Nullable
    public final GeniePlusNotPurchasedBannerDisplay getNotPurchasedBanner() {
        return this.notPurchasedBanner;
    }

    @Nullable
    public final GeniePlusPurchasedBannerDisplay getPurchasedBanner() {
        return this.purchasedBanner;
    }

    public int hashCode() {
        GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay = this.purchasedBanner;
        int iHashCode = (geniePlusPurchasedBannerDisplay == null ? 0 : geniePlusPurchasedBannerDisplay.hashCode()) * 31;
        GeniePlusNotPurchasedBannerDisplay geniePlusNotPurchasedBannerDisplay = this.notPurchasedBanner;
        int iHashCode2 = (iHashCode + (geniePlusNotPurchasedBannerDisplay == null ? 0 : geniePlusNotPurchasedBannerDisplay.hashCode())) * 31;
        Map<String, DynamicValue> map = this.dynamicData;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GeniePlusBannerDisplayV2(purchasedBanner=" + this.purchasedBanner + ", notPurchasedBanner=" + this.notPurchasedBanner + ", dynamicData=" + this.dynamicData + ")";
    }
}
