package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH¦@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0010H&J\b\u0010\u0015\u001a\u00020\u0010H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initVnSDK", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "jwtToken", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "callback", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrders", "Lkotlin/Result;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOrders-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerListener", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "listener", "Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;", "removeListener", "orderListLoading", "isInitialized", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VnManagerUseCase {
    @Nullable
    /* JADX INFO: renamed from: getOrders-IoAF18A, reason: not valid java name */
    Object mo243getOrdersIoAF18A(@NotNull Continuation<? super Result<? extends List<OppOrder>>> continuation);

    @Nullable
    Object initVnSDK(@Nullable String str, @NotNull VnRepository.InitializationCallback initializationCallback, @NotNull Continuation<? super Unit> continuation);

    boolean isInitialized();

    boolean orderListLoading();

    boolean registerListener(@NotNull VnWebSocketListener listener);

    void removeListener(@NotNull VnWebSocketListener listener);
}
