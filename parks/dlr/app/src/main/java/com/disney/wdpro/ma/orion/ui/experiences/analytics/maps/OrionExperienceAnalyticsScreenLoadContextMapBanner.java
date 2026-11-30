package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceAnalyticsScreenLoadContextMapBanner;", "", OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE, "", OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE, "flexEligibilityWindowTime", "flexEligibilityWindowTimeStatus", "lightningLaneBannerDisplay", "premierPassBannerDisplay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBannerBookingSelectionDisplayState", "()Ljava/lang/String;", "getBannerCTADisplayState", "getPurchasedFooterDisplayState", "getBannerNotPurchasedDisplayState", "getFlexEligibilityWindowTime", "getFlexEligibilityWindowTimeStatus", "getLightningLaneBannerDisplay", "getPremierPassBannerDisplay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceAnalyticsScreenLoadContextMapBanner {
    public static final int $stable = 0;

    @NotNull
    private final String bannerBookingSelectionDisplayState;

    @NotNull
    private final String bannerCTADisplayState;

    @NotNull
    private final String bannerNotPurchasedDisplayState;

    @NotNull
    private final String flexEligibilityWindowTime;

    @NotNull
    private final String flexEligibilityWindowTimeStatus;

    @Nullable
    private final String lightningLaneBannerDisplay;

    @Nullable
    private final String premierPassBannerDisplay;

    @NotNull
    private final String purchasedFooterDisplayState;

    public OrionExperienceAnalyticsScreenLoadContextMapBanner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(str, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(str2, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(str3, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(str4, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(str5, "flexEligibilityWindowTime");
        Intrinsics.checkNotNullParameter(str6, "flexEligibilityWindowTimeStatus");
        this.bannerBookingSelectionDisplayState = str;
        this.bannerCTADisplayState = str2;
        this.purchasedFooterDisplayState = str3;
        this.bannerNotPurchasedDisplayState = str4;
        this.flexEligibilityWindowTime = str5;
        this.flexEligibilityWindowTimeStatus = str6;
        this.lightningLaneBannerDisplay = str7;
        this.premierPassBannerDisplay = str8;
    }

    public static /* synthetic */ OrionExperienceAnalyticsScreenLoadContextMapBanner copy$default(OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionExperienceAnalyticsScreenLoadContextMapBanner.bannerBookingSelectionDisplayState;
        }
        if ((i & 2) != 0) {
            str2 = orionExperienceAnalyticsScreenLoadContextMapBanner.bannerCTADisplayState;
        }
        if ((i & 4) != 0) {
            str3 = orionExperienceAnalyticsScreenLoadContextMapBanner.purchasedFooterDisplayState;
        }
        if ((i & 8) != 0) {
            str4 = orionExperienceAnalyticsScreenLoadContextMapBanner.bannerNotPurchasedDisplayState;
        }
        if ((i & 16) != 0) {
            str5 = orionExperienceAnalyticsScreenLoadContextMapBanner.flexEligibilityWindowTime;
        }
        if ((i & 32) != 0) {
            str6 = orionExperienceAnalyticsScreenLoadContextMapBanner.flexEligibilityWindowTimeStatus;
        }
        if ((i & 64) != 0) {
            str7 = orionExperienceAnalyticsScreenLoadContextMapBanner.lightningLaneBannerDisplay;
        }
        if ((i & 128) != 0) {
            str8 = orionExperienceAnalyticsScreenLoadContextMapBanner.premierPassBannerDisplay;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return orionExperienceAnalyticsScreenLoadContextMapBanner.copy(str, str2, str3, str4, str11, str12, str9, str10);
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

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPurchasedFooterDisplayState() {
        return this.purchasedFooterDisplayState;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBannerNotPurchasedDisplayState() {
        return this.bannerNotPurchasedDisplayState;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFlexEligibilityWindowTime() {
        return this.flexEligibilityWindowTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFlexEligibilityWindowTimeStatus() {
        return this.flexEligibilityWindowTimeStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLightningLaneBannerDisplay() {
        return this.lightningLaneBannerDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPremierPassBannerDisplay() {
        return this.premierPassBannerDisplay;
    }

    @NotNull
    public final OrionExperienceAnalyticsScreenLoadContextMapBanner copy(@NotNull String bannerBookingSelectionDisplayState, @NotNull String bannerCTADisplayState, @NotNull String purchasedFooterDisplayState, @NotNull String bannerNotPurchasedDisplayState, @NotNull String flexEligibilityWindowTime, @NotNull String flexEligibilityWindowTimeStatus, @Nullable String lightningLaneBannerDisplay, @Nullable String premierPassBannerDisplay) {
        Intrinsics.checkNotNullParameter(bannerBookingSelectionDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerCTADisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(purchasedFooterDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(bannerNotPurchasedDisplayState, OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE);
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTime, "flexEligibilityWindowTime");
        Intrinsics.checkNotNullParameter(flexEligibilityWindowTimeStatus, "flexEligibilityWindowTimeStatus");
        return new OrionExperienceAnalyticsScreenLoadContextMapBanner(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState, bannerNotPurchasedDisplayState, flexEligibilityWindowTime, flexEligibilityWindowTimeStatus, lightningLaneBannerDisplay, premierPassBannerDisplay);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceAnalyticsScreenLoadContextMapBanner)) {
            return false;
        }
        OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner = (OrionExperienceAnalyticsScreenLoadContextMapBanner) other;
        return Intrinsics.areEqual(this.bannerBookingSelectionDisplayState, orionExperienceAnalyticsScreenLoadContextMapBanner.bannerBookingSelectionDisplayState) && Intrinsics.areEqual(this.bannerCTADisplayState, orionExperienceAnalyticsScreenLoadContextMapBanner.bannerCTADisplayState) && Intrinsics.areEqual(this.purchasedFooterDisplayState, orionExperienceAnalyticsScreenLoadContextMapBanner.purchasedFooterDisplayState) && Intrinsics.areEqual(this.bannerNotPurchasedDisplayState, orionExperienceAnalyticsScreenLoadContextMapBanner.bannerNotPurchasedDisplayState) && Intrinsics.areEqual(this.flexEligibilityWindowTime, orionExperienceAnalyticsScreenLoadContextMapBanner.flexEligibilityWindowTime) && Intrinsics.areEqual(this.flexEligibilityWindowTimeStatus, orionExperienceAnalyticsScreenLoadContextMapBanner.flexEligibilityWindowTimeStatus) && Intrinsics.areEqual(this.lightningLaneBannerDisplay, orionExperienceAnalyticsScreenLoadContextMapBanner.lightningLaneBannerDisplay) && Intrinsics.areEqual(this.premierPassBannerDisplay, orionExperienceAnalyticsScreenLoadContextMapBanner.premierPassBannerDisplay);
    }

    @NotNull
    public final String getBannerBookingSelectionDisplayState() {
        return this.bannerBookingSelectionDisplayState;
    }

    @NotNull
    public final String getBannerCTADisplayState() {
        return this.bannerCTADisplayState;
    }

    @NotNull
    public final String getBannerNotPurchasedDisplayState() {
        return this.bannerNotPurchasedDisplayState;
    }

    @NotNull
    public final String getFlexEligibilityWindowTime() {
        return this.flexEligibilityWindowTime;
    }

    @NotNull
    public final String getFlexEligibilityWindowTimeStatus() {
        return this.flexEligibilityWindowTimeStatus;
    }

    @Nullable
    public final String getLightningLaneBannerDisplay() {
        return this.lightningLaneBannerDisplay;
    }

    @Nullable
    public final String getPremierPassBannerDisplay() {
        return this.premierPassBannerDisplay;
    }

    @NotNull
    public final String getPurchasedFooterDisplayState() {
        return this.purchasedFooterDisplayState;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.bannerBookingSelectionDisplayState.hashCode() * 31) + this.bannerCTADisplayState.hashCode()) * 31) + this.purchasedFooterDisplayState.hashCode()) * 31) + this.bannerNotPurchasedDisplayState.hashCode()) * 31) + this.flexEligibilityWindowTime.hashCode()) * 31) + this.flexEligibilityWindowTimeStatus.hashCode()) * 31;
        String str = this.lightningLaneBannerDisplay;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.premierPassBannerDisplay;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionExperienceAnalyticsScreenLoadContextMapBanner(bannerBookingSelectionDisplayState=" + this.bannerBookingSelectionDisplayState + ", bannerCTADisplayState=" + this.bannerCTADisplayState + ", purchasedFooterDisplayState=" + this.purchasedFooterDisplayState + ", bannerNotPurchasedDisplayState=" + this.bannerNotPurchasedDisplayState + ", flexEligibilityWindowTime=" + this.flexEligibilityWindowTime + ", flexEligibilityWindowTimeStatus=" + this.flexEligibilityWindowTimeStatus + ", lightningLaneBannerDisplay=" + this.lightningLaneBannerDisplay + ", premierPassBannerDisplay=" + this.premierPassBannerDisplay + ")";
    }

    public /* synthetic */ OrionExperienceAnalyticsScreenLoadContextMapBanner(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8);
    }
}
