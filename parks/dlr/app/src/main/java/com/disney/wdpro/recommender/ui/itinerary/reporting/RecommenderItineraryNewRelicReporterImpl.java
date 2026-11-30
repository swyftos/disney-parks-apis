package com.disney.wdpro.recommender.ui.itinerary.reporting;

import com.disney.wdpro.recommender.ui.common.reporting.RecommenderNewRelicEventType;
import com.disney.wdpro.recommender.ui.common.reporting.RecommenderNewRelicModule;
import com.disney.wdpro.recommender.ui.common.reporting.RecommenderNewRelicReporter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporterImpl;", "Lcom/disney/wdpro/recommender/ui/itinerary/reporting/RecommenderItineraryNewRelicReporter;", "newRelicReporter", "Lcom/disney/wdpro/recommender/ui/common/reporting/RecommenderNewRelicReporter;", "<init>", "(Lcom/disney/wdpro/recommender/ui/common/reporting/RecommenderNewRelicReporter;)V", "reportRecommendedActivityTap", "", "deeplinkUrl", "", "reportGpPurchaseReminderTap", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderItineraryNewRelicReporterImpl implements RecommenderItineraryNewRelicReporter {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderNewRelicReporter newRelicReporter;

    @Inject
    public RecommenderItineraryNewRelicReporterImpl(@NotNull RecommenderNewRelicReporter recommenderNewRelicReporter) {
        Intrinsics.checkNotNullParameter(recommenderNewRelicReporter, "newRelicReporter");
        this.newRelicReporter = recommenderNewRelicReporter;
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.reporting.RecommenderItineraryNewRelicReporter
    public void reportGpPurchaseReminderTap(@NotNull String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        RecommenderNewRelicReporter.reportCustomEvent$default(this.newRelicReporter, RecommenderNewRelicModule.GP_TAP.getValue(), RecommenderNewRelicEventType.DEEPLINK_EVENT_TYPE.getValue(), deeplinkUrl, null, 8, null);
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.reporting.RecommenderItineraryNewRelicReporter
    public void reportRecommendedActivityTap(@NotNull String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        RecommenderNewRelicReporter.reportCustomEvent$default(this.newRelicReporter, RecommenderNewRelicModule.RA_TAP.getValue(), RecommenderNewRelicEventType.DEEPLINK_EVENT_TYPE.getValue(), deeplinkUrl, null, 8, null);
    }
}
