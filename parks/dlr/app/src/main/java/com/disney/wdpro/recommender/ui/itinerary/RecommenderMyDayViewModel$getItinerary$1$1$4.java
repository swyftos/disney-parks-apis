package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class RecommenderMyDayViewModel$getItinerary$1$1$4 extends FunctionReferenceImpl implements Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> {
    RecommenderMyDayViewModel$getItinerary$1$1$4(Object obj) {
        super(2, obj, RecommenderMyDayViewModel.class, "trackAnalyticsCardClick", "trackAnalyticsCardClick(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
        invoke((RecommenderTrackingContent) obj, (RecommenderAnalyticsCardClickTypeInfo) obj2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(RecommenderTrackingContent recommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(recommenderAnalyticsCardClickTypeInfo, "p1");
        ((RecommenderMyDayViewModel) ((CallableReference) this).receiver).trackAnalyticsCardClick(recommenderTrackingContent, recommenderAnalyticsCardClickTypeInfo);
    }
}
