package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: ReservationListViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1", f = "ReservationListViewModel.kt", i = {0}, l = {97, 104}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReservationDataClass $reservationResponse;
    final /* synthetic */ String $swidId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ReservationListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1(ReservationListViewModel reservationListViewModel, ReservationDataClass reservationDataClass, String str, Continuation<? super ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = reservationListViewModel;
        this.$reservationResponse = reservationDataClass;
        this.$swidId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1 reservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1 = new ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1(this.this$0, this.$reservationResponse, this.$swidId, continuation);
        reservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1.L$0 = obj;
        return reservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
    
        if (r12.await(r11) == r0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0._reservationsData.postValue(this.$reservationResponse);
            UserReservations.getInstance().updatedReservationDataSuccessful();
            this.this$0._reservationsServiceExecuting = false;
            UserReservations.getInstance().setReservationCallStatus(true);
            this.this$0.getProgressDialog().postValue(Boxing.boxBoolean(false));
            this.this$0.saveAtHomeToOnboardLoginData(this.$reservationResponse);
            ReservationListViewModel reservationListViewModel = this.this$0;
            List<Item> items = this.$reservationResponse.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            reservationListViewModel.updateProhibitedItemsAcknowledgments(items);
            if (this.this$0.pendingWebFlowReservationRefresh) {
                this.this$0.pendingWebFlowReservationRefresh = false;
                String str = this.this$0.pendingWebFlowRefreshSwid;
                if (str == null) {
                    str = this.$swidId;
                }
                this.this$0.pendingWebFlowRefreshSwid = null;
                this.this$0.startReservationsListAPIRequest(str);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        coroutineScope = (CoroutineScope) this.L$0;
        this.this$0.getErrorMsg().postValue(null);
        ReservationsRepository reservationsRepository = this.this$0.reservationsRepository;
        this.L$0 = coroutineScope;
        this.label = 1;
        obj = reservationsRepository.getSelectedReservation(this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        CoroutineScope coroutineScope2 = coroutineScope;
        Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1$deferred$1(this.this$0, this.$reservationResponse, (Item) obj, null), 3, (Object) null);
        this.L$0 = null;
        this.label = 2;
    }
}
