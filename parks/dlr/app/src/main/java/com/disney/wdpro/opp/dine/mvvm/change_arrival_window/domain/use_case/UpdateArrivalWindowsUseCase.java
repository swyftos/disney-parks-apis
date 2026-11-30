package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH¦B¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/UpdateArrivalWindowsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "order", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "newOfferId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke-0E7RQCE", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UpdateArrivalWindowsUseCase {
    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    Object mo82invoke0E7RQCE(@Nullable OppOrder oppOrder, @Nullable String str, @NotNull Continuation<? super Result<ModifyArrivalWindowResponseModel>> continuation);
}
