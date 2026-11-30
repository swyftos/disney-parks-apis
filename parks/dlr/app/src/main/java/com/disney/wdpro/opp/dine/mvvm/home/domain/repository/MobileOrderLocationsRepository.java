package com.disney.wdpro.opp.dine.mvvm.home.domain.repository;

import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderAvailabilityResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH¦@¢\u0006\u0002\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "list", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderAvailabilityResponse;", "next", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchFromRemote", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLocationWithNoArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderLocationsRepository {
    static /* synthetic */ Object list$default(MobileOrderLocationsRepository mobileOrderLocationsRepository, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: list");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return mobileOrderLocationsRepository.list(z, z2, continuation);
    }

    @Nullable
    Object getAllLocationWithNoArrivalWindows(@NotNull Continuation<? super List<MobileOrderLocation>> continuation);

    @Nullable
    Object list(boolean z, boolean z2, @NotNull Continuation<? super MobileOrderAvailabilityResponse> continuation);
}
