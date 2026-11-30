package com.disney.wdpro.ma.orion.ui.pricing_segments.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionDataKt;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.maps.OrionPricingSegmentsAnalyticsPurchaseButtonContextMap;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.maps.OrionPricingSegmentsAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.product_string_providers.OrionPricingSegmentsScreenProductStringProvider;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/MAPricingSegmentsAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/product_string_providers/OrionPricingSegmentsScreenProductStringProvider;", "productStringProvider", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/product_string_providers/OrionPricingSegmentsScreenProductStringProvider;)V", "", "partySize", "", "isPrimaryIncluded", "getDiffPricingScreenProductString", "(IZ)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getDiffPricingScreenEventsString", "(Z)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "isOnboarded", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "segments", "", "trackStateScreenLoad", "(ZLjava/util/List;)V", "segmentNumber", "trackActionPurchaseButtonClicked", "(ILjava/util/List;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/product_string_providers/OrionPricingSegmentsScreenProductStringProvider;", "getProductStringProvider", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/product_string_providers/OrionPricingSegmentsScreenProductStringProvider;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPricingSegmentsAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final OrionPricingSegmentsScreenProductStringProvider productStringProvider;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MAPricingSegmentsAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar, @NotNull x xVar, @NotNull OrionPricingSegmentsScreenProductStringProvider orionPricingSegmentsScreenProductStringProvider) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionPricingSegmentsScreenProductStringProvider, "productStringProvider");
        this.callingClass = str;
        this.time = xVar;
        this.productStringProvider = orionPricingSegmentsScreenProductStringProvider;
    }

    private final MAAnalyticsEventString getDiffPricingScreenEventsString(boolean isPrimaryIncluded) {
        return this.productStringProvider.getEventsString(isPrimaryIncluded);
    }

    private final String getDiffPricingScreenProductString(int partySize, boolean isPrimaryIncluded) {
        return this.productStringProvider.getProductString(partySize, getDiffPricingScreenEventsString(isPrimaryIncluded));
    }

    @NotNull
    public final OrionPricingSegmentsScreenProductStringProvider getProductStringProvider() {
        return this.productStringProvider;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    public final void trackActionPurchaseButtonClicked(int segmentNumber, @NotNull List<MAPricingSegmentsSectionData> segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        getAnalyticsHelper().b(OrionPricingSegmentsAnalyticsConstants.ACTION_CLICK_PURCHASE_BTN, new OrionPricingSegmentsAnalyticsPurchaseButtonContextMap(segmentNumber, segments, getDiffPricingScreenProductString(MAPricingSegmentsSectionDataKt.partySize(segments), MAPricingSegmentsSectionDataKt.includesPrimaryGuest(segments))).build());
    }

    public final void trackStateScreenLoad(boolean isOnboarded, @NotNull List<MAPricingSegmentsSectionData> segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        int iPartySize = MAPricingSegmentsSectionDataKt.partySize(segments);
        boolean zIncludesPrimaryGuest = MAPricingSegmentsSectionDataKt.includesPrimaryGuest(segments);
        String str = TimeExtensionsKt.toLocalDateTime(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(OrionPricingSegmentsAnalyticsConstants.STATE, this.callingClass, new OrionPricingSegmentsAnalyticsScreenLoadContextMap("0", str, getAnalyticsOnboardingStatus(isOnboarded), segments, iPartySize, getDiffPricingScreenProductString(iPartySize, zIncludesPrimaryGuest), getDiffPricingScreenEventsString(zIncludesPrimaryGuest).toString()).build());
    }
}
