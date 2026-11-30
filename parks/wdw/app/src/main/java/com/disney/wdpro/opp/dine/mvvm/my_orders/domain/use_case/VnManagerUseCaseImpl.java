package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository;
import com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;", "vnRepository", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository;", "liveConfigurations", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)V", "initVnSDK", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "jwtToken", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "callback", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrders", "Lkotlin/Result;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOrders-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerListener", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "listener", "Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;", "removeListener", "orderListLoading", "isInitialized", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VnManagerUseCaseImpl implements VnManagerUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;

    @NotNull
    private final VnRepository vnRepository;

    @Inject
    public VnManagerUseCaseImpl(@NotNull VnRepository vnRepository, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(vnRepository, "vnRepository");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        this.vnRepository = vnRepository;
        this.liveConfigurations = mobileOrderLiveConfigurations;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase
    @Nullable
    /* JADX INFO: renamed from: getOrders-IoAF18A */
    public Object mo243getOrdersIoAF18A(@NotNull Continuation<? super Result<? extends List<OppOrder>>> continuation) {
        VnManagerUseCaseImpl$getOrders$1 vnManagerUseCaseImpl$getOrders$1;
        if (continuation instanceof VnManagerUseCaseImpl$getOrders$1) {
            vnManagerUseCaseImpl$getOrders$1 = (VnManagerUseCaseImpl$getOrders$1) continuation;
            int i = vnManagerUseCaseImpl$getOrders$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                vnManagerUseCaseImpl$getOrders$1.label = i - Integer.MIN_VALUE;
            } else {
                vnManagerUseCaseImpl$getOrders$1 = new VnManagerUseCaseImpl$getOrders$1(this, continuation);
            }
        } else {
            vnManagerUseCaseImpl$getOrders$1 = new VnManagerUseCaseImpl$getOrders$1(this, continuation);
        }
        Object objFetchOrders = vnManagerUseCaseImpl$getOrders$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = vnManagerUseCaseImpl$getOrders$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFetchOrders);
                VnRepository vnRepository = this.vnRepository;
                vnManagerUseCaseImpl$getOrders$1.label = 1;
                objFetchOrders = vnRepository.fetchOrders(vnManagerUseCaseImpl$getOrders$1);
                if (objFetchOrders == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFetchOrders);
            }
            return Result.constructor-impl((List) objFetchOrders);
        } catch (Exception e) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase
    @Nullable
    public Object initVnSDK(@Nullable String str, @NotNull VnRepository.InitializationCallback initializationCallback, @NotNull Continuation<? super Unit> continuation) {
        if (this.vnRepository.isInitialized()) {
            initializationCallback.onSuccess();
        } else {
            VnRepository vnRepository = this.vnRepository;
            if (!this.liveConfigurations.isMobileOrderJwtTokenEnabled()) {
                str = null;
            }
            vnRepository.initPlatform(str, initializationCallback);
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase
    public boolean isInitialized() {
        return this.vnRepository.isInitialized();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase
    public boolean orderListLoading() {
        int orderListStatus = this.vnRepository.getOrderListStatus();
        return orderListStatus == 2 || orderListStatus == 0;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase
    public boolean registerListener(@NotNull VnWebSocketListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.vnRepository.addListener(listener);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase
    public void removeListener(@NotNull VnWebSocketListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.vnRepository.removeListener(listener);
    }
}
