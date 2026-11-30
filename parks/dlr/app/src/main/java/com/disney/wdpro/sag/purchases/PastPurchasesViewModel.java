package com.disney.wdpro.sag.purchases;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.datasource.database.orders.Order;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderDelegateAdapter;
import com.disney.wdpro.sag.purchases.factory.OrderListViewDelegateFactory;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002./B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020'0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "ordersRepository", "Lcom/disney/wdpro/sag/purchases/factory/OrderListViewDelegateFactory;", "orderListViewDelegateFactory", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "scanAndGoAnalyticsHelper", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;Lcom/disney/wdpro/sag/purchases/factory/OrderListViewDelegateFactory;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", "orders", "Lkotlinx/coroutines/f2;", "createAndUpdateOrders", "(Ljava/util/List;)Lkotlinx/coroutines/f2;", "loadOrders", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$AnalyticsStatesAndActions;", "stateOrAction", "", "handleAnalytics", "(Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$AnalyticsStatesAndActions;)V", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", ScanAndGoApiPathConstants.PATH_ORDER, "recordViewDetailsEvent", "(Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;)V", "recordBackEvent", "()V", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "Lcom/disney/wdpro/sag/purchases/factory/OrderListViewDelegateFactory;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates;", "ordersStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getOrdersStatesLiveData", "()Landroidx/lifecycle/m0;", "ordersStatesLiveData", "AnalyticsStatesAndActions", "OrdersStates", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PastPurchasesViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final MobileCheckoutPastOrdersEventRecorder eventRecorder;

    @NotNull
    private final OrderListViewDelegateFactory orderListViewDelegateFactory;

    @NotNull
    private final OrdersRepository ordersRepository;

    @NotNull
    private final r0<OrdersStates> ordersStatesMutableLiveData;

    @NotNull
    private final ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$AnalyticsStatesAndActions;", "", "<init>", "(Ljava/lang/String;I)V", "STATE_PURCHASE_HISTORY", "STATE_PURCHASE_HISTORY_EMPTY", "ACTION_VIEW_DETAILS", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum AnalyticsStatesAndActions {
        STATE_PURCHASE_HISTORY,
        STATE_PURCHASE_HISTORY_EMPTY,
        ACTION_VIEW_DETAILS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnalyticsStatesAndActions> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates;", "", "<init>", "()V", "OrdersEmpty", "OrdersLoaded", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates$OrdersEmpty;", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates$OrdersLoaded;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class OrdersStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates$OrdersEmpty;", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates;", "header", "", "title", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getTitle", "getMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OrdersEmpty extends OrdersStates {
            public static final int $stable = 0;

            @NotNull
            private final String header;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrdersEmpty(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                Intrinsics.checkNotNullParameter(str2, "title");
                Intrinsics.checkNotNullParameter(str3, "message");
                this.header = str;
                this.title = str2;
                this.message = str3;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates$OrdersLoaded;", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates;", "", "header", "", "Lcom/disney/wdpro/commons/adapter/g;", "pastOrders", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "Ljava/util/List;", "getPastOrders", "()Ljava/util/List;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OrdersLoaded extends OrdersStates {
            public static final int $stable = 8;

            @NotNull
            private final String header;

            @Nullable
            private final List<g> pastOrders;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrdersLoaded(@NotNull String str, @Nullable List<? extends g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                this.header = str;
                this.pastOrders = list;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }

            @Nullable
            public final List<g> getPastOrders() {
                return this.pastOrders;
            }
        }

        public /* synthetic */ OrdersStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrdersStates() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnalyticsStatesAndActions.values().length];
            try {
                iArr[AnalyticsStatesAndActions.STATE_PURCHASE_HISTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnalyticsStatesAndActions.STATE_PURCHASE_HISTORY_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnalyticsStatesAndActions.ACTION_VIEW_DETAILS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.purchases.PastPurchasesViewModel$createAndUpdateOrders$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.purchases.PastPurchasesViewModel$createAndUpdateOrders$1", f = "PastPurchasesViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Order> $orders;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<Order> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$orders = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PastPurchasesViewModel.this.new AnonymousClass1(this.$orders, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0Var = PastPurchasesViewModel.this.ordersStatesMutableLiveData;
                String purchaseHistoryHeader = PastPurchasesViewModel.this.copyProvider.getPurchaseHistoryHeader();
                OrderListViewDelegateFactory orderListViewDelegateFactory = PastPurchasesViewModel.this.orderListViewDelegateFactory;
                List<Order> list = this.$orders;
                String purchaseHistoryViewDetailsCta = PastPurchasesViewModel.this.copyProvider.getPurchaseHistoryViewDetailsCta();
                String purchaseHistoryFooterMessage = PastPurchasesViewModel.this.copyProvider.getPurchaseHistoryFooterMessage();
                this.L$0 = r0Var;
                this.L$1 = purchaseHistoryHeader;
                this.label = 1;
                Object objCreateOrderViews = orderListViewDelegateFactory.createOrderViews(list, purchaseHistoryViewDetailsCta, purchaseHistoryFooterMessage, this);
                if (objCreateOrderViews == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = purchaseHistoryHeader;
                obj = objCreateOrderViews;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$1;
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(new OrdersStates.OrdersLoaded(str, (List) obj));
            PastPurchasesViewModel.this.handleAnalytics(AnalyticsStatesAndActions.STATE_PURCHASE_HISTORY);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.purchases.PastPurchasesViewModel$loadOrders$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.purchases.PastPurchasesViewModel$loadOrders$1", f = "PastPurchasesViewModel.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00781 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00781(Continuation<? super C00781> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PastPurchasesViewModel.this.new C00781(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (PastPurchasesViewModel.this.getOrdersStatesLiveData().getValue() != null) {
                    return Unit.INSTANCE;
                }
                OrdersRepository ordersRepository = PastPurchasesViewModel.this.ordersRepository;
                this.label = 1;
                obj = ordersRepository.getAllUserOrders(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                ScanAndGoCopyProvider scanAndGoCopyProvider = PastPurchasesViewModel.this.copyProvider;
                PastPurchasesViewModel.this.ordersStatesMutableLiveData.setValue(new OrdersStates.OrdersEmpty(scanAndGoCopyProvider.getPurchaseHistoryHeader(), scanAndGoCopyProvider.getPurchaseHistoryEmptyTitle(), scanAndGoCopyProvider.getPurchaseHistoryEmptyMessage()));
                PastPurchasesViewModel.this.handleAnalytics(AnalyticsStatesAndActions.STATE_PURCHASE_HISTORY_EMPTY);
            } else {
                PastPurchasesViewModel.this.createAndUpdateOrders(list);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PastPurchasesViewModel(@NotNull OrdersRepository ordersRepository, @NotNull OrderListViewDelegateFactory orderListViewDelegateFactory, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(ordersRepository, "ordersRepository");
        Intrinsics.checkNotNullParameter(orderListViewDelegateFactory, "orderListViewDelegateFactory");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "scanAndGoAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mobileCheckoutPastOrdersEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.ordersRepository = ordersRepository;
        this.orderListViewDelegateFactory = orderListViewDelegateFactory;
        this.scanAndGoAnalyticsHelper = scanAndGoAnalyticsHelper;
        this.eventRecorder = mobileCheckoutPastOrdersEventRecorder;
        this.copyProvider = scanAndGoCopyProvider;
        this.ordersStatesMutableLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 createAndUpdateOrders(List<Order> orders) {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(orders, null), 3, (Object) null);
    }

    @NotNull
    public final m0<OrdersStates> getOrdersStatesLiveData() {
        return this.ordersStatesMutableLiveData;
    }

    public final void handleAnalytics(@NotNull AnalyticsStatesAndActions stateOrAction) {
        Intrinsics.checkNotNullParameter(stateOrAction, "stateOrAction");
        int i = WhenMappings.$EnumSwitchMapping$0[stateOrAction.ordinal()];
        if (i == 1) {
            this.scanAndGoAnalyticsHelper.trackStatePurchaseHistory(true);
        } else if (i == 2) {
            this.scanAndGoAnalyticsHelper.trackStatePurchaseHistory(false);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.scanAndGoAnalyticsHelper.trackActionViewOrderDetails();
        }
    }

    @NotNull
    public final f2 loadOrders() {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00781(null), 3, (Object) null);
    }

    public final void recordBackEvent() {
        this.eventRecorder.back(new MobileCheckoutPastOrdersEventRecorder.BackParams.Begin(null, null, null, 7, null));
    }

    public final void recordViewDetailsEvent(@NotNull ScanAndGoPastOrderDelegateAdapter.Model order) {
        Intrinsics.checkNotNullParameter(order, ScanAndGoApiPathConstants.PATH_ORDER);
        this.eventRecorder.viewDetails(new MobileCheckoutPastOrdersEventRecorder.ViewDetailsParams.Begin(null, null, y.e(order.getStoreId()), order.getId(), null, 19, null));
    }
}
