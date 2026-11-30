package com.disney.wdpro.recommender.domain.genie_day;

import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryDeferred$1", f = "RecommenderGenieDayRepository.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryDeferred$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends V1ItineraryResponse>>, Object> {
    final /* synthetic */ RecommenderMyDayDataParams $params;
    int label;
    final /* synthetic */ RecommenderAggregatorGenieDayRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryDeferred$1(RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, RecommenderMyDayDataParams recommenderMyDayDataParams, Continuation<? super RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderAggregatorGenieDayRepository;
        this.$params = recommenderMyDayDataParams;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderAggregatorGenieDayRepository$get$2$1$getItineraryDeferred$1(this.this$0, this.$params, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objMo137getItineraryBWLJW6A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecommenderManager recommenderManager = this.this$0.recommenderManager;
            String itineraryDate = this.$params.getItineraryDate();
            List<String> guestAffiliations = this.$params.getGuestAffiliations();
            List<String> regionIds = this.$params.getRegionIds();
            this.label = 1;
            objMo137getItineraryBWLJW6A = recommenderManager.mo137getItineraryBWLJW6A(itineraryDate, guestAffiliations, regionIds, this);
            if (objMo137getItineraryBWLJW6A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo137getItineraryBWLJW6A = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objMo137getItineraryBWLJW6A);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<V1ItineraryResponse>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
