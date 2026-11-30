package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIItemFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {0, 0, 0}, l = {816}, m = "invokeSuspend", n = {"rACards", "recommendedACards", "$i$a$-let-RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
final class RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends UIRecommenderItem>>, Object> {
    final /* synthetic */ String $parkId;
    final /* synthetic */ RecommenderTrackingContent.RACardTrackingContent $raCardTrackingContent;
    final /* synthetic */ VQTypeEnum $vqTypeEnum;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RecommenderGenieNextPlanDashboardProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, String str, VQTypeEnum vQTypeEnum, RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent, Continuation<? super RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderGenieNextPlanDashboardProviderImpl;
        this.$parkId = str;
        this.$vqTypeEnum = vQTypeEnum;
        this.$raCardTrackingContent = rACardTrackingContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0$0(String str) {
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1(this.this$0, this.$parkId, this.$vqTypeEnum, this.$raCardTrackingContent, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List rACmsContentIfRACardsWhereReturned = this.this$0.getRACmsContentIfRACardsWhereReturned();
            if (rACmsContentIfRACardsWhereReturned == null) {
                return null;
            }
            RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl = this.this$0;
            String str = this.$parkId;
            VQTypeEnum vQTypeEnum = this.$vqTypeEnum;
            RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent = this.$raCardTrackingContent;
            List listTransformRACards = recommenderGenieNextPlanDashboardProviderImpl.recommenderTempRecommendedActivitiesStateFactory.transformRACards(CollectionsKt.filterNotNull(rACmsContentIfRACardsWhereReturned), str, vQTypeEnum, Intrinsics.areEqual(recommenderGenieNextPlanDashboardProviderImpl.viewModel.hasOnboarded$recommender_lib_release().getValue(), Boxing.boxBoolean(true)), recommenderGenieNextPlanDashboardProviderImpl.viewModel.getItineraryDateOrSelectedDate$recommender_lib_release(), new RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1$1$recommendedACards$1(recommenderGenieNextPlanDashboardProviderImpl.viewModel), new RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1$1$recommendedACards$2(recommenderGenieNextPlanDashboardProviderImpl.viewModel), new Function1() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.c
                public final Object invoke(Object obj2) {
                    return RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1.invokeSuspend$lambda$0$0((String) obj2);
                }
            });
            if (listTransformRACards == null) {
                return CollectionsKt.emptyList();
            }
            RecommenderRAUIItemFactory recommenderRAUIItemFactory = recommenderGenieNextPlanDashboardProviderImpl.recommenderRAUIRecommenderItemFactory;
            this.L$0 = SpillingKt.nullOutSpilledVariable(rACmsContentIfRACardsWhereReturned);
            this.L$1 = SpillingKt.nullOutSpilledVariable(listTransformRACards);
            this.I$0 = 0;
            this.label = 1;
            obj = recommenderRAUIItemFactory.getRecommendedActivities(listTransformRACards, rACardTrackingContent, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (List) obj;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<? extends UIRecommenderItem>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
