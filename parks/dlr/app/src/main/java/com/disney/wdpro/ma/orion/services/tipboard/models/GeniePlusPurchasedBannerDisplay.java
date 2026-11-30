package com.disney.wdpro.ma.orion.services.tipboard.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/GeniePlusPurchasedBannerDisplay;", "", "bannerBookingSelectionDisplayState", "", "bannerCTADisplayState", "purchasedFooterDisplayState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBannerBookingSelectionDisplayState", "()Ljava/lang/String;", "getBannerCTADisplayState", "getPurchasedFooterDisplayState", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusPurchasedBannerDisplay {

    @NotNull
    private final String bannerBookingSelectionDisplayState;

    @NotNull
    private final String bannerCTADisplayState;

    @Nullable
    private final String purchasedFooterDisplayState;

    public GeniePlusPurchasedBannerDisplay(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "bannerBookingSelectionDisplayState");
        Intrinsics.checkNotNullParameter(str2, "bannerCTADisplayState");
        this.bannerBookingSelectionDisplayState = str;
        this.bannerCTADisplayState = str2;
        this.purchasedFooterDisplayState = str3;
    }

    public static /* synthetic */ GeniePlusPurchasedBannerDisplay copy$default(GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = geniePlusPurchasedBannerDisplay.bannerBookingSelectionDisplayState;
        }
        if ((i & 2) != 0) {
            str2 = geniePlusPurchasedBannerDisplay.bannerCTADisplayState;
        }
        if ((i & 4) != 0) {
            str3 = geniePlusPurchasedBannerDisplay.purchasedFooterDisplayState;
        }
        return geniePlusPurchasedBannerDisplay.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBannerBookingSelectionDisplayState() {
        return this.bannerBookingSelectionDisplayState;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBannerCTADisplayState() {
        return this.bannerCTADisplayState;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPurchasedFooterDisplayState() {
        return this.purchasedFooterDisplayState;
    }

    @NotNull
    public final GeniePlusPurchasedBannerDisplay copy(@NotNull String bannerBookingSelectionDisplayState, @NotNull String bannerCTADisplayState, @Nullable String purchasedFooterDisplayState) {
        Intrinsics.checkNotNullParameter(bannerBookingSelectionDisplayState, "bannerBookingSelectionDisplayState");
        Intrinsics.checkNotNullParameter(bannerCTADisplayState, "bannerCTADisplayState");
        return new GeniePlusPurchasedBannerDisplay(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusPurchasedBannerDisplay)) {
            return false;
        }
        GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay = (GeniePlusPurchasedBannerDisplay) other;
        return Intrinsics.areEqual(this.bannerBookingSelectionDisplayState, geniePlusPurchasedBannerDisplay.bannerBookingSelectionDisplayState) && Intrinsics.areEqual(this.bannerCTADisplayState, geniePlusPurchasedBannerDisplay.bannerCTADisplayState) && Intrinsics.areEqual(this.purchasedFooterDisplayState, geniePlusPurchasedBannerDisplay.purchasedFooterDisplayState);
    }

    @NotNull
    public final String getBannerBookingSelectionDisplayState() {
        return this.bannerBookingSelectionDisplayState;
    }

    @NotNull
    public final String getBannerCTADisplayState() {
        return this.bannerCTADisplayState;
    }

    @Nullable
    public final String getPurchasedFooterDisplayState() {
        return this.purchasedFooterDisplayState;
    }

    public int hashCode() {
        int iHashCode = ((this.bannerBookingSelectionDisplayState.hashCode() * 31) + this.bannerCTADisplayState.hashCode()) * 31;
        String str = this.purchasedFooterDisplayState;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "GeniePlusPurchasedBannerDisplay(bannerBookingSelectionDisplayState=" + this.bannerBookingSelectionDisplayState + ", bannerCTADisplayState=" + this.bannerCTADisplayState + ", purchasedFooterDisplayState=" + this.purchasedFooterDisplayState + ")";
    }
}
