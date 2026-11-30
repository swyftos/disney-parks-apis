package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListSectionResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\tH¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\tH¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u0018\u0010\fJ\u001f\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$LocationCardActionListener;", "listener", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchFromRemote", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderListSectionResponse;", "getList", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$LocationCardActionListener;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "getMobileOrderLocations", "()Ljava/util/List;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", "Lro/x;", "getFinderItem", "(Ljava/lang/String;)Lro/x;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "existingSections", "applyNearbyFilterIfEnabled", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateListSort", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnalyticsAffiliationsValue", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMapOfAffiliations", "()Ljava/util/Map;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FetchHomeLocationsUseCase {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object applyNearbyFilterIfEnabled$default(FetchHomeLocationsUseCase fetchHomeLocationsUseCase, List list, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyNearbyFilterIfEnabled");
        }
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return fetchHomeLocationsUseCase.applyNearbyFilterIfEnabled(list, continuation);
    }

    static /* synthetic */ Object getList$default(FetchHomeLocationsUseCase fetchHomeLocationsUseCase, FetchHomeLocationsUseCaseImpl.LocationCardActionListener locationCardActionListener, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getList");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fetchHomeLocationsUseCase.getList(locationCardActionListener, z, continuation);
    }

    @Nullable
    Object applyNearbyFilterIfEnabled(@NotNull List<MobileOrderListSectionModel> list, @NotNull Continuation<? super List<MobileOrderListSectionModel>> continuation);

    @NotNull
    List<String> getAnalyticsAffiliationsValue();

    @Nullable
    x getFinderItem(@Nullable String id);

    @Nullable
    Object getList(@NotNull FetchHomeLocationsUseCaseImpl.LocationCardActionListener locationCardActionListener, boolean z, @NotNull Continuation<? super MobileOrderListSectionResponse> continuation);

    @NotNull
    Map<String, String> getMapOfAffiliations();

    @NotNull
    List<MobileOrderLocation> getMobileOrderLocations();

    @Nullable
    Object updateListSort(@NotNull Continuation<? super List<MobileOrderListSectionModel>> continuation);
}
