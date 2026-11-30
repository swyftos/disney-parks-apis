package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1$1$recommendedACards$2 extends FunctionReferenceImpl implements Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> {
    RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1$1$recommendedACards$2(Object obj) {
        super(2, obj, OldOnboardingViewModel.class, "trackAnalyticsCardClick", "trackAnalyticsCardClick(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((RecommenderTrackingContent) obj, (RecommenderAnalyticsCardClickTypeInfo) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(RecommenderTrackingContent recommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo) {
        Intrinsics.checkNotNullParameter(recommenderAnalyticsCardClickTypeInfo, "p1");
        ((OldOnboardingViewModel) ((CallableReference) this).receiver).trackAnalyticsCardClick(recommenderTrackingContent, recommenderAnalyticsCardClickTypeInfo);
    }
}
