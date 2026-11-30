package com.disney.wdpro.dine.mvvm.reservation.detail;

import com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.service.model.dining.DiningItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel$getCheckInStatus$1", f = "ReservationDetailViewModel.kt", i = {}, l = {1151}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ReservationDetailViewModel$getCheckInStatus$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReservationDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReservationDetailViewModel$getCheckInStatus$1(ReservationDetailViewModel reservationDetailViewModel, Continuation<? super ReservationDetailViewModel$getCheckInStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = reservationDetailViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReservationDetailViewModel$getCheckInStatus$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DineReservationCheckInInteractor dineReservationCheckInInteractor = this.this$0.dineReservationCheckInInteractor;
            DiningItem diningItem = (DiningItem) this.this$0.getDiningItemLiveData$dine_ui_release().getValue();
            x finderItem = this.this$0.getFinderItem();
            CheckInSession checkInSession = this.this$0.checkInSession;
            this.label = 1;
            if (dineReservationCheckInInteractor.getCheckInStatus(diningItem, finderItem, checkInSession, this) == coroutine_suspended) {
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
