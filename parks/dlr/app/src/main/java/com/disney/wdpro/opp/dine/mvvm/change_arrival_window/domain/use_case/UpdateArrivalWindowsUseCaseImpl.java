package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowRequestModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096B¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCase;", "arrivalWindowsRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "order", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "newOfferId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke-0E7RQCE", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateArrivalWindowsUseCaseImpl implements UpdateArrivalWindowsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderArrivalWindowsRepository arrivalWindowsRepository;

    @Inject
    public UpdateArrivalWindowsUseCaseImpl(@NotNull MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowsRepository, "arrivalWindowsRepository");
        this.arrivalWindowsRepository = mobileOrderArrivalWindowsRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCase
    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE */
    public Object mo82invoke0E7RQCE(@Nullable OppOrder oppOrder, @Nullable String str, @NotNull Continuation<? super Result<ModifyArrivalWindowResponseModel>> continuation) {
        UpdateArrivalWindowsUseCaseImpl$invoke$1 updateArrivalWindowsUseCaseImpl$invoke$1;
        OppOrderArrivalWindow oppOrderArrivalWindow;
        if (continuation instanceof UpdateArrivalWindowsUseCaseImpl$invoke$1) {
            updateArrivalWindowsUseCaseImpl$invoke$1 = (UpdateArrivalWindowsUseCaseImpl$invoke$1) continuation;
            int i = updateArrivalWindowsUseCaseImpl$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                updateArrivalWindowsUseCaseImpl$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                updateArrivalWindowsUseCaseImpl$invoke$1 = new UpdateArrivalWindowsUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            updateArrivalWindowsUseCaseImpl$invoke$1 = new UpdateArrivalWindowsUseCaseImpl$invoke$1(this, continuation);
        }
        Object objUpdateArrivalWindows = updateArrivalWindowsUseCaseImpl$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = updateArrivalWindowsUseCaseImpl$invoke$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objUpdateArrivalWindows);
                String bookingId = null;
                ModifyArrivalWindowRequestModel.Builder orderVNId = new ModifyArrivalWindowRequestModel.Builder().setOrderVNId(oppOrder != null ? oppOrder.getId() : null);
                if (oppOrder != null && (oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow()) != null) {
                    bookingId = oppOrderArrivalWindow.getBookingId();
                }
                ModifyArrivalWindowRequestModel.Builder newOfferId = orderVNId.setCurrentBookingId(bookingId).setNewOfferId(str);
                MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository = this.arrivalWindowsRepository;
                ModifyArrivalWindowRequestModel modifyArrivalWindowRequestModelBuild = newOfferId.build();
                updateArrivalWindowsUseCaseImpl$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(oppOrder);
                updateArrivalWindowsUseCaseImpl$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                updateArrivalWindowsUseCaseImpl$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(newOfferId);
                updateArrivalWindowsUseCaseImpl$invoke$1.label = 1;
                objUpdateArrivalWindows = mobileOrderArrivalWindowsRepository.updateArrivalWindows(modifyArrivalWindowRequestModelBuild, updateArrivalWindowsUseCaseImpl$invoke$1);
                if (objUpdateArrivalWindows == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objUpdateArrivalWindows);
            }
            return Result.constructor-impl((ModifyArrivalWindowResponseModel) objUpdateArrivalWindows);
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
