package com.disney.wdpro.opp.dine.mvvm.commons.repository;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0018J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0005H&J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH¦@¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&R\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInitialized", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initPlatform", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "jwtToken", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "callback", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;", "pauseVNPlatform", "resumeVNPlatform", "fetchOrders", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orderListStatus", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getOrderListStatus", "()I", "addListener", "listener", "Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;", "removeListener", "InitializationCallback", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VnRepository {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSuccess", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onError", "errorType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface InitializationCallback {
        void onError(int errorType);

        void onSuccess();
    }

    boolean addListener(@Nullable VnWebSocketListener listener);

    @Nullable
    Object fetchOrders(@NotNull Continuation<? super List<OppOrder>> continuation);

    int getOrderListStatus();

    void initPlatform(@Nullable String jwtToken, @NotNull InitializationCallback callback);

    boolean isInitialized();

    void pauseVNPlatform();

    void removeListener(@Nullable VnWebSocketListener listener);

    void resumeVNPlatform();
}
