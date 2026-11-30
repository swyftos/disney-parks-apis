package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceAnalyticsScreenLoadContextMap;", "", "parkName", "", "onBoardingStatus", "productString", "eventsString", "searchDate", "availableExperiences", "", "slist1", "slist2", "bannerData", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceAnalyticsScreenLoadContextMapBanner;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceAnalyticsScreenLoadContextMapBanner;)V", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceAnalyticsScreenLoadContextMap {
    public static final int $stable = 0;
    private final int availableExperiences;

    @Nullable
    private final OrionExperienceAnalyticsScreenLoadContextMapBanner bannerData;

    @NotNull
    private final String eventsString;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productString;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String slist1;

    @NotNull
    private final String slist2;

    public OrionExperienceAnalyticsScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull String str7, @Nullable OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str3, "productString");
        Intrinsics.checkNotNullParameter(str4, "eventsString");
        Intrinsics.checkNotNullParameter(str5, "searchDate");
        Intrinsics.checkNotNullParameter(str6, "slist1");
        Intrinsics.checkNotNullParameter(str7, "slist2");
        this.parkName = str;
        this.onBoardingStatus = str2;
        this.productString = str3;
        this.eventsString = str4;
        this.searchDate = str5;
        this.availableExperiences = i;
        this.slist1 = str6;
        this.slist2 = str7;
        this.bannerData = orionExperienceAnalyticsScreenLoadContextMapBanner;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to("location", this.parkName), TuplesKt.to("search.results", String.valueOf(this.availableExperiences)), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", this.eventsString), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist1), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST2, this.slist2)});
        OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner = this.bannerData;
        if (orionExperienceAnalyticsScreenLoadContextMapBanner != null) {
            mapMutableMapOf.putAll(MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getBannerBookingSelectionDisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getBannerCTADisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getPurchasedFooterDisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getBannerNotPurchasedDisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME, orionExperienceAnalyticsScreenLoadContextMapBanner.getFlexEligibilityWindowTime()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME_STATUS, orionExperienceAnalyticsScreenLoadContextMapBanner.getFlexEligibilityWindowTimeStatus())}));
            String lightningLaneBannerDisplay = orionExperienceAnalyticsScreenLoadContextMapBanner.getLightningLaneBannerDisplay();
            if (lightningLaneBannerDisplay != null) {
                mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_LIGHTNING_LANE_BANNER_DISPLAY_STATE, lightningLaneBannerDisplay);
            }
            String premierPassBannerDisplay = orionExperienceAnalyticsScreenLoadContextMapBanner.getPremierPassBannerDisplay();
            if (premierPassBannerDisplay != null) {
                mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_PREMIER_PASS_BANNER_DISPLAY_STATE, premierPassBannerDisplay);
            }
        }
        return mapMutableMapOf;
    }
}
