package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.analytics;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceAnalyticsScreenLoadContextMapBanner;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/analytics/OrionGeniePlusBannerClickedContextMap;", "", "parkName", "", "searchDate", "slist", "productString", "eventsString", "linkType", "bannerData", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceAnalyticsScreenLoadContextMapBanner;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceAnalyticsScreenLoadContextMapBanner;)V", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusBannerClickedContextMap {
    public static final int $stable = 0;

    @Nullable
    private final OrionExperienceAnalyticsScreenLoadContextMapBanner bannerData;

    @NotNull
    private final String eventsString;

    @NotNull
    private final String linkType;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productString;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String slist;

    public OrionGeniePlusBannerClickedContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "searchDate");
        Intrinsics.checkNotNullParameter(str3, "slist");
        Intrinsics.checkNotNullParameter(str4, "productString");
        Intrinsics.checkNotNullParameter(str5, "eventsString");
        Intrinsics.checkNotNullParameter(str6, "linkType");
        this.parkName = str;
        this.searchDate = str2;
        this.slist = str3;
        this.productString = str4;
        this.eventsString = str5;
        this.linkType = str6;
        this.bannerData = orionExperienceAnalyticsScreenLoadContextMapBanner;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, this.linkType), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", "0"), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_DISCOVERY_SOURCE, "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist), TuplesKt.to("&&products", this.productString), TuplesKt.to("flow.name", "Genie_TipBoard")});
        if (this.eventsString.length() > 0) {
            mapMutableMapOf.put("&&events", this.eventsString);
        }
        OrionExperienceAnalyticsScreenLoadContextMapBanner orionExperienceAnalyticsScreenLoadContextMapBanner = this.bannerData;
        if (orionExperienceAnalyticsScreenLoadContextMapBanner != null) {
            mapMutableMapOf.putAll(MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BOOKING_SELECTION_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getBannerBookingSelectionDisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_BANNER_CTA_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getBannerCTADisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_PURCHASED_FOOTER_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getPurchasedFooterDisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_NOT_PURCHASED_DISPLAY_STATE, orionExperienceAnalyticsScreenLoadContextMapBanner.getBannerNotPurchasedDisplayState()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME, orionExperienceAnalyticsScreenLoadContextMapBanner.getFlexEligibilityWindowTime()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_GENIEPLUS_BANNER_FLEX_ELIGIBILITY_WINDOW_TIME_STATUS, orionExperienceAnalyticsScreenLoadContextMapBanner.getFlexEligibilityWindowTimeStatus())}));
        }
        return mapMutableMapOf;
    }
}
