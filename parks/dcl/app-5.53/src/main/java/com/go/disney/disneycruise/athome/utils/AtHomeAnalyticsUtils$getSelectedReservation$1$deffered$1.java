package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getSelectedReservation$1$deffered$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {DelegateType.NO_RESERVATION}, m = "invokeSuspend", n = {}, s = {})
final class AtHomeAnalyticsUtils$getSelectedReservation$1$deffered$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Item>, Object> {
    int label;
    final /* synthetic */ AtHomeAnalyticsUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AtHomeAnalyticsUtils$getSelectedReservation$1$deffered$1(AtHomeAnalyticsUtils atHomeAnalyticsUtils, Continuation<? super AtHomeAnalyticsUtils$getSelectedReservation$1$deffered$1> continuation) {
        super(2, continuation);
        this.this$0 = atHomeAnalyticsUtils;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AtHomeAnalyticsUtils$getSelectedReservation$1$deffered$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Item> continuation) {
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
        ReservationsRepository reservationsRepository = this.this$0.reservationsRepository;
        this.label = 1;
        Object selectedReservation = reservationsRepository.getSelectedReservation(this);
        return selectedReservation == coroutine_suspended ? coroutine_suspended : selectedReservation;
    }
}
