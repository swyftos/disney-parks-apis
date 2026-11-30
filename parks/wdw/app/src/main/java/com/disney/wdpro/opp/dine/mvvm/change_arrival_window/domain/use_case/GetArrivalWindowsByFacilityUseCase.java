package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H¦B¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/GetArrivalWindowsByFacilityUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTime", "endTime", "invoke-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GetArrivalWindowsByFacilityUseCase {
    @Nullable
    /* JADX INFO: renamed from: invoke-BWLJW6A, reason: not valid java name */
    Object mo80invokeBWLJW6A(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<ArrivalWindowResponseModel>> continuation);
}
