package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.recommender.core.extensions.DateExtensionsKt;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\t\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010!\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierPassBannerAnalyticsHelper;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderCardAnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;", "trackingContent", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "clickTypeInfo", "", "", "buildBannerPressedContextMap", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)Ljava/util/Map;", "productContentId", "selectedPark", "getAnalyticParkName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "trackBannerClick", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getEventString", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "analyticsEvents", "getProductString", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;)Ljava/lang/String;", "", RecommenderThemerConstants.ORDER, "Lcom/disney/wdpro/recommender/core/model/SList1;", "getAnalyticsSList", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/core/model/SList1;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/x;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPremierPassBannerAnalyticsHelper implements RecommenderCardAnalyticsUtils {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final x time;

    @Inject
    public RecommenderPremierPassBannerAnalyticsHelper(@NotNull k kVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.time = xVar;
    }

    private final Map<String, String> buildBannerPressedContextMap(RecommenderTrackingContent.PremierBannerTrackingContent trackingContent, RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        SList1 analyticsSList$default = RecommenderCardAnalyticsUtils.getAnalyticsSList$default(this, trackingContent, null, 2, null);
        String str = DateExtensionsKt.toLocalDate(trackingContent.getSelectedDate(), this.time).format(DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern());
        String analyticParkName = getAnalyticParkName(trackingContent.getProductContentId(), trackingContent.getSelectedPark());
        String strValueOf = String.valueOf(ChronoUnit.DAYS.between(TimeExtensionsKt.toLocalDate(this.time), DateExtensionsKt.toLocalDate(trackingContent.getSelectedDate(), this.time)));
        String analyticsLinkTypeString = clickTypeInfo.toAnalyticsLinkTypeString();
        Intrinsics.checkNotNull(str);
        return new RecommenderPremierBannerPressedContextMap(analyticsLinkTypeString, analyticParkName, analyticsSList$default.toString(), str, strValueOf).build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String getAnalyticParkName(String productContentId, String selectedPark) {
        if (productContentId != null) {
            switch (productContentId.hashCode()) {
                case -1904863459:
                    if (productContentId.equals("HOLLYWOOD_STUDIOS")) {
                        return "Disney's Hollywood Studios";
                    }
                    break;
                case -1750726936:
                    if (productContentId.equals("ANIMAL_KINGDOM")) {
                        return "Disney's Animal Kingdom Theme Park";
                    }
                    break;
                case 13440377:
                    if (productContentId.equals("MAGIC_KINGDOM")) {
                        return "Magic Kingdom Park";
                    }
                    break;
                case 66173149:
                    if (productContentId.equals("EPCOT")) {
                        return "EPCOT";
                    }
                    break;
            }
        }
        return selectedPark;
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public SList1 getAnalyticsSList(@Nullable RecommenderTrackingContent trackingContent, @Nullable Integer order) {
        RecommenderTrackingContent.PremierBannerTrackingContent premierBannerTrackingContent = trackingContent instanceof RecommenderTrackingContent.PremierBannerTrackingContent ? (RecommenderTrackingContent.PremierBannerTrackingContent) trackingContent : null;
        return new SList1.Builder().order(premierBannerTrackingContent != null ? Integer.valueOf(premierBannerTrackingContent.getOrderIndex()) : null).type(premierBannerTrackingContent != null ? premierBannerTrackingContent.getType() : null).moduleTitle(premierBannerTrackingContent != null ? premierBannerTrackingContent.getModuleTitle() : null).subOrder(premierBannerTrackingContent != null ? Integer.valueOf(premierBannerTrackingContent.getSubOrderIndex()) : null).oneSourceId(premierBannerTrackingContent != null ? premierBannerTrackingContent.getOneSourceID() : null).section(premierBannerTrackingContent != null ? premierBannerTrackingContent.getSection() : null).bookedEntitlementStatus(premierBannerTrackingContent != null ? premierBannerTrackingContent.getEntitlement() : null).build();
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public MAAnalyticsEventString getEventString(@Nullable RecommenderTrackingContent trackingContent) {
        return new MAAnalyticsEventString(MapsKt.emptyMap());
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public String getProductString(@Nullable MAAnalyticsEventString analyticsEvents) {
        return "";
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public /* bridge */ String getStatus(@NotNull RecommenderThemer recommenderThemer, @Nullable Boolean bool, @Nullable VQTypeEnum vQTypeEnum) {
        return super.getStatus(recommenderThemer, bool, vQTypeEnum);
    }

    public final void trackBannerClick(@NotNull RecommenderTrackingContent.PremierBannerTrackingContent trackingContent, @NotNull RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        Intrinsics.checkNotNullParameter(trackingContent, "trackingContent");
        Intrinsics.checkNotNullParameter(clickTypeInfo, "clickTypeInfo");
        this.analyticsHelper.b("ItineraryCardClick", buildBannerPressedContextMap(trackingContent, clickTypeInfo));
    }
}
