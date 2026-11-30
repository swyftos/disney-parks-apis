package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReservationListViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$makeReservationsListAPIRequest$1$onSuccess$1$deferred$1", f = "ReservationListViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
final class ReservationListViewModel$makeReservationsListAPIRequest$1$onSuccess$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReservationDataClass $reservationResponse;
    final /* synthetic */ Item $selectedReservation;
    int label;
    final /* synthetic */ ReservationListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReservationListViewModel$makeReservationsListAPIRequest$1$onSuccess$1$deferred$1(ReservationListViewModel reservationListViewModel, ReservationDataClass reservationDataClass, Item item, Continuation<? super ReservationListViewModel$makeReservationsListAPIRequest$1$onSuccess$1$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = reservationListViewModel;
        this.$reservationResponse = reservationDataClass;
        this.$selectedReservation = item;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReservationListViewModel$makeReservationsListAPIRequest$1$onSuccess$1$deferred$1(this.this$0, this.$reservationResponse, this.$selectedReservation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReservationListViewModel$makeReservationsListAPIRequest$1$onSuccess$1$deferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ReservationsRepository reservationsRepository = this.this$0.reservationsRepository;
            ReservationDataClass reservationDataClass = this.$reservationResponse;
            this.label = 1;
            if (reservationsRepository.saveReservationsData(reservationDataClass, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Item item = this.$selectedReservation;
        if (item == null) {
            return null;
        }
        ReservationsRepository reservationsRepository2 = this.this$0.reservationsRepository;
        String id = item.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        reservationsRepository2.setSelectedReservation(id);
        return Unit.INSTANCE;
    }
}
