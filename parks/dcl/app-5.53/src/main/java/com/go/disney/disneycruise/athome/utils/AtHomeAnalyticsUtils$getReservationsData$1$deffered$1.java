package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getReservationsData$1$deffered$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {DelegateType.RESERVATION_IMAGE_FOOTER}, m = "invokeSuspend", n = {}, s = {})
final class AtHomeAnalyticsUtils$getReservationsData$1$deffered$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReservationDataClass>, Object> {
    int label;
    final /* synthetic */ AtHomeAnalyticsUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AtHomeAnalyticsUtils$getReservationsData$1$deffered$1(AtHomeAnalyticsUtils atHomeAnalyticsUtils, Continuation<? super AtHomeAnalyticsUtils$getReservationsData$1$deffered$1> continuation) {
        super(2, continuation);
        this.this$0 = atHomeAnalyticsUtils;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AtHomeAnalyticsUtils$getReservationsData$1$deffered$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReservationDataClass> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Flow<ReservationDataClass> reservationsData = this.this$0.reservationsRepository.getReservationsData();
        this.label = 1;
        Object objFirst = FlowKt.first(reservationsData, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }
}
