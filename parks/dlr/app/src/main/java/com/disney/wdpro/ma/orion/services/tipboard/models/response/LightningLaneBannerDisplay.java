package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneBannerDisplay;", "", "purchasedBanner", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay;", "notPurchasedBanner", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneNotPurchasedBannerDisplay;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneNotPurchasedBannerDisplay;)V", "getPurchasedBanner", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerDisplay;", "getNotPurchasedBanner", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLaneNotPurchasedBannerDisplay;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LightningLaneBannerDisplay {

    @Nullable
    private final LightningLaneNotPurchasedBannerDisplay notPurchasedBanner;

    @Nullable
    private final LightningLanePurchasedBannerDisplay purchasedBanner;

    public LightningLaneBannerDisplay(@Nullable LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay, @Nullable LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay) {
        this.purchasedBanner = lightningLanePurchasedBannerDisplay;
        this.notPurchasedBanner = lightningLaneNotPurchasedBannerDisplay;
    }

    public static /* synthetic */ LightningLaneBannerDisplay copy$default(LightningLaneBannerDisplay lightningLaneBannerDisplay, LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay, LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay, int i, Object obj) {
        if ((i & 1) != 0) {
            lightningLanePurchasedBannerDisplay = lightningLaneBannerDisplay.purchasedBanner;
        }
        if ((i & 2) != 0) {
            lightningLaneNotPurchasedBannerDisplay = lightningLaneBannerDisplay.notPurchasedBanner;
        }
        return lightningLaneBannerDisplay.copy(lightningLanePurchasedBannerDisplay, lightningLaneNotPurchasedBannerDisplay);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LightningLanePurchasedBannerDisplay getPurchasedBanner() {
        return this.purchasedBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LightningLaneNotPurchasedBannerDisplay getNotPurchasedBanner() {
        return this.notPurchasedBanner;
    }

    @NotNull
    public final LightningLaneBannerDisplay copy(@Nullable LightningLanePurchasedBannerDisplay purchasedBanner, @Nullable LightningLaneNotPurchasedBannerDisplay notPurchasedBanner) {
        return new LightningLaneBannerDisplay(purchasedBanner, notPurchasedBanner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightningLaneBannerDisplay)) {
            return false;
        }
        LightningLaneBannerDisplay lightningLaneBannerDisplay = (LightningLaneBannerDisplay) other;
        return Intrinsics.areEqual(this.purchasedBanner, lightningLaneBannerDisplay.purchasedBanner) && Intrinsics.areEqual(this.notPurchasedBanner, lightningLaneBannerDisplay.notPurchasedBanner);
    }

    @Nullable
    public final LightningLaneNotPurchasedBannerDisplay getNotPurchasedBanner() {
        return this.notPurchasedBanner;
    }

    @Nullable
    public final LightningLanePurchasedBannerDisplay getPurchasedBanner() {
        return this.purchasedBanner;
    }

    public int hashCode() {
        LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay = this.purchasedBanner;
        int iHashCode = (lightningLanePurchasedBannerDisplay == null ? 0 : lightningLanePurchasedBannerDisplay.hashCode()) * 31;
        LightningLaneNotPurchasedBannerDisplay lightningLaneNotPurchasedBannerDisplay = this.notPurchasedBanner;
        return iHashCode + (lightningLaneNotPurchasedBannerDisplay != null ? lightningLaneNotPurchasedBannerDisplay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LightningLaneBannerDisplay(purchasedBanner=" + this.purchasedBanner + ", notPurchasedBanner=" + this.notPurchasedBanner + ")";
    }
}
