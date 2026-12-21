package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ProhibitedItemsContent;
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

/* JADX INFO: compiled from: AtHomeModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.di.AtHomeModule$provideDclRouter$1$7$1", f = "AtHomeModule.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
final class AtHomeModule$provideDclRouter$1$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NavigationEntry<?>>, Object> {
    final /* synthetic */ ReservationsRepository $reservationRepository;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AtHomeModule$provideDclRouter$1$7$1(ReservationsRepository reservationsRepository, Continuation<? super AtHomeModule$provideDclRouter$1$7$1> continuation) {
        super(2, continuation);
        this.$reservationRepository = reservationsRepository;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AtHomeModule$provideDclRouter$1$7$1(this.$reservationRepository, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NavigationEntry<?>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        ProhibitedItemsContent prohibitedItemsModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ReservationsRepository reservationsRepository = this.$reservationRepository;
            this.label = 1;
            obj = reservationsRepository.getSelectedReservation(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Item item = (Item) obj;
        String reviewContent = null;
        String confirmationNumber = item != null ? item.getConfirmationNumber() : null;
        if (item != null && (prohibitedItemsModel = item.getProhibitedItemsModel()) != null) {
            reviewContent = prohibitedItemsModel.getReviewContent();
        }
        if (reviewContent == null) {
            reviewContent = "";
        }
        return ProhibitedItemsDetailsFragment.INSTANCE.getNavigationEntry(confirmationNumber, reviewContent);
    }
}
