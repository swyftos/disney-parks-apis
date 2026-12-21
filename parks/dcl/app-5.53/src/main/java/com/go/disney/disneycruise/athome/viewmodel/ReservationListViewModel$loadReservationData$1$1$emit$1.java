package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ReservationListViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1$1", f = "ReservationListViewModel.kt", i = {0}, l = {150}, m = "emit", n = {"this"}, s = {"L$0"})
final class ReservationListViewModel$loadReservationData$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ReservationListViewModel.C05201.C00121<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ReservationListViewModel$loadReservationData$1$1$emit$1(ReservationListViewModel.C05201.C00121<? super T> c00121, Continuation<? super ReservationListViewModel$loadReservationData$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00121;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Item) null, (Continuation<? super Unit>) this);
    }
}
