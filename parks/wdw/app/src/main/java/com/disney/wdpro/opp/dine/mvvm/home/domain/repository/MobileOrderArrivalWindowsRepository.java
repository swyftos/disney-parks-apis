package com.disney.wdpro.opp.dine.mvvm.home.domain.repository;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowRequestModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ThawArrivalWindowResponseModel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\fJ:\u0010\r\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "freeze", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "offerId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "swid", "facilityId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "thawArrivalWindow", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "requestId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getArrivalWindowsByFacility", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "startTime", "endTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateArrivalWindows", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "modifyArrivalWindowRequestModel", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderArrivalWindowsRepository {
    static /* synthetic */ Object getArrivalWindowsByFacility$default(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getArrivalWindowsByFacility");
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return mobileOrderArrivalWindowsRepository.getArrivalWindowsByFacility(str, str2, str3, str4, continuation);
    }

    @Nullable
    Object freeze(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super FreezeArrivalWindowResponseModel> continuation);

    @Nullable
    Object getArrivalWindowsByFacility(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super ArrivalWindowResponseModel> continuation);

    @Nullable
    Object thawArrivalWindow(@Nullable String str, @NotNull Continuation<? super ThawArrivalWindowResponseModel> continuation) throws IOException;

    @Nullable
    Object updateArrivalWindows(@NotNull ModifyArrivalWindowRequestModel modifyArrivalWindowRequestModel, @NotNull Continuation<? super ModifyArrivalWindowResponseModel> continuation);
}
