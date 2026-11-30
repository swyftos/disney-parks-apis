package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.data.model.Resource;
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

/* JADX INFO: compiled from: DashboardStateroomViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1", f = "DashboardStateroomViewModel.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$2"})
final class DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Item $item;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DashboardStateroomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1(DashboardStateroomViewModel dashboardStateroomViewModel, Item item, Continuation<? super DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = dashboardStateroomViewModel;
        this.$item = item;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1(this.this$0, this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Item item;
        ReservationsRepository reservationsRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ReservationsRepository reservationsRepository2 = this.this$0.reservationsRepository;
            item = this.$item;
            this.L$0 = reservationsRepository2;
            this.L$1 = item;
            this.L$2 = reservationsRepository2;
            this.label = 1;
            if (reservationsRepository2.updateReservation(item, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            reservationsRepository = reservationsRepository2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            reservationsRepository = (ReservationsRepository) this.L$2;
            item = (Item) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        String confirmationNumber = item.getConfirmationNumber();
        Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
        reservationsRepository.setSelectedReservation(confirmationNumber);
        AtHomeGuestData atHomeGuestData = this.this$0.atHomeGuestData;
        String confirmationNumber2 = this.$item.getConfirmationNumber();
        Intrinsics.checkNotNullExpressionValue(confirmationNumber2, "getConfirmationNumber(...)");
        atHomeGuestData.setSelectedReservationCompletedNumber(confirmationNumber2);
        this.this$0._reservationDetailsState.postValue(new Resource.Success(this.$item));
        return Unit.INSTANCE;
    }
}
