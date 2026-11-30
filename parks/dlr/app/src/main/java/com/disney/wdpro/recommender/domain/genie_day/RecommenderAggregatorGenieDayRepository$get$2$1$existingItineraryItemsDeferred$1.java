package com.disney.wdpro.recommender.domain.genie_day;

import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1", f = "RecommenderGenieDayRepository.kt", i = {0}, l = {92}, m = "invokeSuspend", n = {"$i$a$-runCatching-RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1$1"}, s = {"I$0"}, v = 1)
final class RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends ItineraryItem>>>, Object> {
    final /* synthetic */ boolean $useCache;
    int I$0;
    int label;
    final /* synthetic */ RecommenderAggregatorGenieDayRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1(RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository, boolean z, Continuation<? super RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderAggregatorGenieDayRepository;
        this.$useCache = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderAggregatorGenieDayRepository$get$2$1$existingItineraryItemsDeferred$1(this.this$0, this.$useCache, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object objMo136getExistingItineraryItemsgIAlus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderAggregatorGenieDayRepository recommenderAggregatorGenieDayRepository = this.this$0;
                boolean z = this.$useCache;
                Result.Companion companion = Result.Companion;
                RecommenderManager recommenderManager = recommenderAggregatorGenieDayRepository.recommenderManager;
                this.I$0 = 0;
                this.label = 1;
                objMo136getExistingItineraryItemsgIAlus = recommenderManager.mo136getExistingItineraryItemsgIAlus(z, this);
                if (objMo136getExistingItineraryItemsgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo136getExistingItineraryItemsgIAlus = ((Result) obj).unbox-impl();
            }
            ResultKt.throwOnFailure(objMo136getExistingItineraryItemsgIAlus);
            obj2 = Result.constructor-impl((List) objMo136getExistingItineraryItemsgIAlus);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.box-impl(obj2);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<? extends ItineraryItem>>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
