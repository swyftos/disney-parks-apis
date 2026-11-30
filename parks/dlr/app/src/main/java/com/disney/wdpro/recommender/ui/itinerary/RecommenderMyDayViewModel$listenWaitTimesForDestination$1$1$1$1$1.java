package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayViewModelEvents;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {407}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RecommenderMyDayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1(RecommenderMyDayViewModel recommenderMyDayViewModel, Continuation<? super RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderMyDayViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ym0.g gVar = this.this$0._events;
            RecommenderMyDayViewModelEvents.UpdateUIRecommenderWaitTimes updateUIRecommenderWaitTimes = RecommenderMyDayViewModelEvents.UpdateUIRecommenderWaitTimes.INSTANCE;
            this.label = 1;
            if (gVar.p(updateUIRecommenderWaitTimes, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
