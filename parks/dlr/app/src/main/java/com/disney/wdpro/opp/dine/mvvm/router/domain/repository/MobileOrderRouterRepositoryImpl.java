package com.disney.wdpro.opp.dine.mvvm.router.domain.repository;

import com.disney.wdpro.opp.dine.data.services.order.mappers.MooOrderMapper;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.router.data.api.GetOrdersApi;
import com.disney.wdpro.opp.dine.mvvm.router.data.api.entity.GetOrdersResponse;
import com.disney.wdpro.opp.dine.mvvm.router.data.api.entity.Order;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.entity.FetchOrdersWrapper;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.entity.ShortOrder;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepository;", "ordersApi", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/GetOrdersApi;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/GetOrdersApi;)V", "fetchOrders", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/entity/FetchOrdersWrapper;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapShortOrder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/entity/ShortOrder;", "mooOrder", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Order;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRouterRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRouterRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1563#2:44\n1634#2,3:45\n*S KotlinDebug\n*F\n+ 1 MobileOrderRouterRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepositoryImpl\n*L\n34#1:44\n34#1:45,3\n*E\n"})
public final class MobileOrderRouterRepositoryImpl implements MobileOrderRouterRepository {
    public static final int $stable = 8;

    @NotNull
    private final GetOrdersApi ordersApi;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepositoryImpl$fetchOrders$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepositoryImpl", f = "MobileOrderRouterRepositoryImpl.kt", i = {}, l = {20}, m = "fetchOrders", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderRouterRepositoryImpl.this.fetchOrders(this);
        }
    }

    @Inject
    public MobileOrderRouterRepositoryImpl(@NotNull GetOrdersApi getOrdersApi) {
        Intrinsics.checkNotNullParameter(getOrdersApi, "ordersApi");
        this.ordersApi = getOrdersApi;
    }

    private final List<ShortOrder> mapShortOrder(List<Order> mooOrder) {
        List<Order> list = mooOrder;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<Order> listFilterNotNull = CollectionsKt.filterNotNull(mooOrder);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (Order order : listFilterNotNull) {
            String orderId = order.getOrderId();
            String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            if (orderId == null) {
                orderId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            String orderState = order.getOrderState();
            if (orderState != null) {
                str = orderState;
            }
            arrayList.add(new ShortOrder(orderId, MooOrderMapper.getOrderState(str)));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepository
    @Nullable
    public Object fetchOrders(@NotNull Continuation<? super FetchOrdersWrapper> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object orders = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(orders);
            GetOrdersApi getOrdersApi = this.ordersApi;
            anonymousClass1.label = 1;
            orders = getOrdersApi.getOrders(anonymousClass1);
            if (orders == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orders);
        }
        OppResponse oppResponse = (OppResponse) orders;
        if (oppResponse.getError() != null) {
            return new FetchOrdersWrapper(null, oppResponse.getError(), 1, null);
        }
        GetOrdersResponse getOrdersResponse = (GetOrdersResponse) oppResponse.getPayload();
        return new FetchOrdersWrapper(mapShortOrder(getOrdersResponse != null ? getOrdersResponse.getOrders() : null), null, 2, null);
    }
}
