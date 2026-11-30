package com.disney.wdpro.sag.confirmation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.checkout.model.Discount;
import com.disney.wdpro.sag.checkout.model.Fee;
import com.disney.wdpro.sag.checkout.model.OrderTotal;
import com.disney.wdpro.sag.common.ext.BagItemsExtKt;
import com.disney.wdpro.sag.confirmation.model.OrderConfirmationCodeContentModel;
import com.disney.wdpro.sag.confirmation.model.PaymentSummaryModel;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderItemMapper;
import com.disney.wdpro.sag.data.datasource.database.orders.Order;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderDiscount;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderFee;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderPaymentMethod;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderStore;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBannerContent;
import com.disney.wdpro.sag.data.service.model.DvicBannerResponse;
import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorder;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 A2\u00020\u0001:\u0003BCABA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020 ¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020 2\u0006\u0010-\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020 ¢\u0006\u0004\b0\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00107R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020:0=8F¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006D"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "ordersRepository", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapper;", "orderItemMapper", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder;", "eventRecorder", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapper;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder;)V", "", "isPurchase", "", "getHeaderTitle", "(Z)Ljava/lang/String;", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "paymentMethods", "getCreditCardPaymentMethod", "(Ljava/util/List;)Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "getRewardsOrGiftCardCardPaymentMethods", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", ScanAndGoApiPathConstants.PATH_ORDER, "", "trackStateAnalytics", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;Z)V", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$AnalyticsStatesAndActions;", "analytic", "handleAnalytics", "(Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$AnalyticsStatesAndActions;Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;)V", "localOrderId", "Lkotlinx/coroutines/f2;", "loadOrderItems", "(Ljava/lang/String;Z)Lkotlinx/coroutines/f2;", "trackActionDoneShopping", "()V", "message", "trackActionDvicConfirmationBannerClick", "(Ljava/lang/String;Z)V", "checkForDvicBannerEligibility", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapper;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates;", "mutableOrderConfirmationStatesLiveData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getOrderConfirmationStatesLiveData", "()Landroidx/lifecycle/m0;", "orderConfirmationStatesLiveData", "Companion", "AnalyticsStatesAndActions", "OrderConfirmationStates", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderConfirmationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderConfirmationViewModel.kt\ncom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n827#2:260\n855#2,2:261\n774#2:263\n865#2,2:264\n*S KotlinDebug\n*F\n+ 1 OrderConfirmationViewModel.kt\ncom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel\n*L\n158#1:260\n158#1:261,2\n167#1:263\n167#1:264,2\n*E\n"})
public final class OrderConfirmationViewModel extends r1 {

    @NotNull
    private static final String CREDIT_CARD_MASK_SYMBOL = "*";
    private static final int MAX_HOURS_PASSED_TO_SHOW_ROLLING_CLOCK = 24;

    @NotNull
    public static final String TAG = "OrderConfirmationViewModel";

    @NotNull
    private final ScanAndGoAnalyticsHelper analyticsHelper;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final MobileCheckoutConfirmationEventRecorder eventRecorder;

    @NotNull
    private final r0<OrderConfirmationStates> mutableOrderConfirmationStatesLiveData;

    @Nullable
    private Order order;

    @NotNull
    private final OrderItemMapper orderItemMapper;

    @NotNull
    private final OrdersRepository ordersRepository;

    @NotNull
    private final ScanAndGoSession session;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$AnalyticsStatesAndActions;", "", "<init>", "(Ljava/lang/String;I)V", "CONFIRMATION_STATE", "ORDER_DETAILS_STATE", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum AnalyticsStatesAndActions {
        CONFIRMATION_STATE,
        ORDER_DETAILS_STATE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnalyticsStatesAndActions> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates;", "", "<init>", "()V", "ErrorState", "LoadedState", "DvicBanner", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$DvicBanner;", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$ErrorState;", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$LoadedState;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class OrderConfirmationStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$DvicBanner;", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates;", "model", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;)V", "getModel", "()Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DvicBanner extends OrderConfirmationStates {
            public static final int $stable = 8;

            @Nullable
            private final DvicBannerContent model;

            public DvicBanner(@Nullable DvicBannerContent dvicBannerContent) {
                super(null);
                this.model = dvicBannerContent;
            }

            @Nullable
            public final DvicBannerContent getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$ErrorState;", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates;", "errorTitle", "", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorState extends OrderConfirmationStates {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String errorTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorState(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorTitle");
                Intrinsics.checkNotNullParameter(str2, "errorMessage");
                this.errorTitle = str;
                this.errorMessage = str2;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }
        }

        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001b¨\u0006)"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates$LoadedState;", "Lcom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$OrderConfirmationStates;", "orderStore", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", "checkoutItems", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "orderTotal", "Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "creditCardPaymentMethod", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "giftOrRewardsCardPaymentMethods", "confirmationId", "", "discounts", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "showRollingTime", "", "contentModel", "Lcom/disney/wdpro/sag/confirmation/model/OrderConfirmationCodeContentModel;", "miscFees", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "<init>", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;Ljava/util/List;Lcom/disney/wdpro/sag/checkout/model/OrderTotal;Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZLcom/disney/wdpro/sag/confirmation/model/OrderConfirmationCodeContentModel;Ljava/util/List;)V", "getOrderStore", "()Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", "getCheckoutItems", "()Ljava/util/List;", "getOrderTotal", "()Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "getCreditCardPaymentMethod", "()Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "getGiftOrRewardsCardPaymentMethods", "getConfirmationId", "()Ljava/lang/String;", "getDiscounts", "getShowRollingTime", "()Z", "getContentModel", "()Lcom/disney/wdpro/sag/confirmation/model/OrderConfirmationCodeContentModel;", "getMiscFees", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LoadedState extends OrderConfirmationStates {
            public static final int $stable = 8;

            @NotNull
            private final List<CheckoutItem> checkoutItems;

            @NotNull
            private final String confirmationId;

            @NotNull
            private final OrderConfirmationCodeContentModel contentModel;

            @Nullable
            private final OrderPaymentMethod creditCardPaymentMethod;

            @Nullable
            private final List<Discount> discounts;

            @Nullable
            private final List<OrderPaymentMethod> giftOrRewardsCardPaymentMethods;

            @Nullable
            private final List<Fee> miscFees;

            @NotNull
            private final OrderStore orderStore;

            @NotNull
            private final OrderTotal orderTotal;
            private final boolean showRollingTime;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadedState(@NotNull OrderStore orderStore, @NotNull List<CheckoutItem> list, @NotNull OrderTotal orderTotal, @Nullable OrderPaymentMethod orderPaymentMethod, @Nullable List<OrderPaymentMethod> list2, @NotNull String str, @Nullable List<Discount> list3, boolean z, @NotNull OrderConfirmationCodeContentModel orderConfirmationCodeContentModel, @Nullable List<Fee> list4) {
                super(null);
                Intrinsics.checkNotNullParameter(orderStore, "orderStore");
                Intrinsics.checkNotNullParameter(list, "checkoutItems");
                Intrinsics.checkNotNullParameter(orderTotal, "orderTotal");
                Intrinsics.checkNotNullParameter(str, "confirmationId");
                Intrinsics.checkNotNullParameter(orderConfirmationCodeContentModel, "contentModel");
                this.orderStore = orderStore;
                this.checkoutItems = list;
                this.orderTotal = orderTotal;
                this.creditCardPaymentMethod = orderPaymentMethod;
                this.giftOrRewardsCardPaymentMethods = list2;
                this.confirmationId = str;
                this.discounts = list3;
                this.showRollingTime = z;
                this.contentModel = orderConfirmationCodeContentModel;
                this.miscFees = list4;
            }

            @NotNull
            public final List<CheckoutItem> getCheckoutItems() {
                return this.checkoutItems;
            }

            @NotNull
            public final String getConfirmationId() {
                return this.confirmationId;
            }

            @NotNull
            public final OrderConfirmationCodeContentModel getContentModel() {
                return this.contentModel;
            }

            @Nullable
            public final OrderPaymentMethod getCreditCardPaymentMethod() {
                return this.creditCardPaymentMethod;
            }

            @Nullable
            public final List<Discount> getDiscounts() {
                return this.discounts;
            }

            @Nullable
            public final List<OrderPaymentMethod> getGiftOrRewardsCardPaymentMethods() {
                return this.giftOrRewardsCardPaymentMethods;
            }

            @Nullable
            public final List<Fee> getMiscFees() {
                return this.miscFees;
            }

            @NotNull
            public final OrderStore getOrderStore() {
                return this.orderStore;
            }

            @NotNull
            public final OrderTotal getOrderTotal() {
                return this.orderTotal;
            }

            public final boolean getShowRollingTime() {
                return this.showRollingTime;
            }
        }

        public /* synthetic */ OrderConfirmationStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrderConfirmationStates() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnalyticsStatesAndActions.values().length];
            try {
                iArr[AnalyticsStatesAndActions.CONFIRMATION_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnalyticsStatesAndActions.ORDER_DETAILS_STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.confirmation.OrderConfirmationViewModel$checkForDvicBannerEligibility$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.confirmation.OrderConfirmationViewModel$checkForDvicBannerEligibility$1", f = "OrderConfirmationViewModel.kt", i = {}, l = {RecommenderServiceConstants.STATUS_CODE_202}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrderConfirmationViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            OrderStore orderStore;
            OrderStore orderStore2;
            OrderStore orderStore3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String facilityId = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrdersRepository ordersRepository = OrderConfirmationViewModel.this.ordersRepository;
                Order order = OrderConfirmationViewModel.this.order;
                String strE = y.e((order == null || (orderStore = order.getOrderStore()) == null) ? null : orderStore.getFacilityId());
                DviBannerPage dviBannerPage = DviBannerPage.Confirmation;
                this.label = 1;
                obj = ordersRepository.getDvicBannerContent(strE, dviBannerPage, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DvicBannerResponse dvicBannerResponse = (DvicBannerResponse) obj;
            if (dvicBannerResponse.getError() != null) {
                MobileCheckoutConfirmationEventRecorder mobileCheckoutConfirmationEventRecorder = OrderConfirmationViewModel.this.eventRecorder;
                Order order2 = OrderConfirmationViewModel.this.order;
                String confirmationId = order2 != null ? order2.getConfirmationId() : null;
                Order order3 = OrderConfirmationViewModel.this.order;
                if (order3 != null && (orderStore3 = order3.getOrderStore()) != null) {
                    facilityId = orderStore3.getFacilityId();
                }
                mobileCheckoutConfirmationEventRecorder.dvicBanner(new MobileCheckoutConfirmationEventRecorder.DvicBanner.Failure(null, null, confirmationId, facilityId, z.a(dvicBannerResponse.getError()), 3, null));
            } else {
                MobileCheckoutConfirmationEventRecorder mobileCheckoutConfirmationEventRecorder2 = OrderConfirmationViewModel.this.eventRecorder;
                Order order4 = OrderConfirmationViewModel.this.order;
                String confirmationId2 = order4 != null ? order4.getConfirmationId() : null;
                Order order5 = OrderConfirmationViewModel.this.order;
                if (order5 != null && (orderStore2 = order5.getOrderStore()) != null) {
                    facilityId = orderStore2.getFacilityId();
                }
                mobileCheckoutConfirmationEventRecorder2.dvicBanner(new MobileCheckoutConfirmationEventRecorder.DvicBanner.Success(null, null, confirmationId2, facilityId, 3, null));
                OrderConfirmationViewModel.this.mutableOrderConfirmationStatesLiveData.postValue(new OrderConfirmationStates.DvicBanner(dvicBannerResponse.getDvicContent()));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.confirmation.OrderConfirmationViewModel$loadOrderItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.confirmation.OrderConfirmationViewModel$loadOrderItems$1", f = "OrderConfirmationViewModel.kt", i = {0}, l = {63}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nOrderConfirmationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderConfirmationViewModel.kt\ncom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$loadOrderItems$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n1563#2:260\n1634#2,3:261\n1563#2:264\n1634#2,3:265\n*S KotlinDebug\n*F\n+ 1 OrderConfirmationViewModel.kt\ncom/disney/wdpro/sag/confirmation/OrderConfirmationViewModel$loadOrderItems$1\n*L\n70#1:260\n70#1:261,3\n130#1:264\n130#1:265,3\n*E\n"})
    static final class C00581 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isPurchase;
        final /* synthetic */ String $localOrderId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00581(String str, boolean z, Continuation<? super C00581> continuation) {
            super(2, continuation);
            this.$localOrderId = str;
            this.$isPurchase = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0$1(CheckoutItem checkoutItem) {
            return checkoutItem.getSku() + ScanAndGoConstantsKt.COLON_CHARACTER + checkoutItem.getQuantity();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0$2(OrderFee orderFee) {
            return orderFee.getName() + ScanAndGoConstantsKt.COLON_CHARACTER + orderFee.getValue();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00581 c00581 = OrderConfirmationViewModel.this.new C00581(this.$localOrderId, this.$isPurchase, continuation);
            c00581.L$0 = obj;
            return c00581;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrderConfirmationViewModel orderConfirmationViewModel;
            Object orderById;
            ArrayList arrayList;
            List listEmptyList;
            List<OrderFee> fees;
            String cardNumber;
            String strReplace$default;
            String strJoinToString$default;
            OrderStore orderStore;
            String facilityId;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderConfirmationViewModel.this.eventRecorder.initialization(new MobileCheckoutConfirmationEventRecorder.Initialization.Begin(null, null, this.$localOrderId, this.$isPurchase, 3, null));
                if (this.$isPurchase) {
                    OrderConfirmationViewModel.this.session.finish();
                }
                orderConfirmationViewModel = OrderConfirmationViewModel.this;
                OrdersRepository ordersRepository = orderConfirmationViewModel.ordersRepository;
                String str = this.$localOrderId;
                this.L$0 = p0Var;
                this.L$1 = orderConfirmationViewModel;
                this.label = 1;
                orderById = ordersRepository.getOrderById(str, this);
                if (orderById == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                OrderConfirmationViewModel orderConfirmationViewModel2 = (OrderConfirmationViewModel) this.L$1;
                ResultKt.throwOnFailure(obj);
                orderConfirmationViewModel = orderConfirmationViewModel2;
                orderById = obj;
            }
            orderConfirmationViewModel.order = (Order) orderById;
            Order order = OrderConfirmationViewModel.this.order;
            if (order != null) {
                OrderConfirmationViewModel orderConfirmationViewModel3 = OrderConfirmationViewModel.this;
                boolean z = this.$isPurchase;
                List<CheckoutItem> checkoutItemsFromOrderItems = orderConfirmationViewModel3.orderItemMapper.getCheckoutItemsFromOrderItems(order.getItems());
                OrderTotal orderTotal = new OrderTotal(order.getSubTotal(), order.getTaxes(), order.getTotal(), order.getOriginalPrice(), order.getTotalDiscount());
                OrderPaymentMethod creditCardPaymentMethod = orderConfirmationViewModel3.getCreditCardPaymentMethod(order.getPaymentMethods());
                List rewardsOrGiftCardCardPaymentMethods = orderConfirmationViewModel3.getRewardsOrGiftCardCardPaymentMethods(order.getPaymentMethods());
                List<OrderDiscount> discounts = order.getDiscounts();
                String strE = null;
                if (discounts != null) {
                    List<OrderDiscount> list = discounts;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (OrderDiscount orderDiscount : list) {
                        arrayList2.add(new Discount(orderDiscount.getId(), orderDiscount.getName(), orderDiscount.getValue()));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                long hours = TimeUnit.MILLISECONDS.toHours(orderConfirmationViewModel3.time.i().getTime().getTime() - order.getPurchaseDate());
                MobileCheckoutConfirmationEventRecorder mobileCheckoutConfirmationEventRecorder = orderConfirmationViewModel3.eventRecorder;
                Order order2 = orderConfirmationViewModel3.order;
                String confirmationId = order2 != null ? order2.getConfirmationId() : null;
                Order order3 = orderConfirmationViewModel3.order;
                if (order3 != null && (orderStore = order3.getOrderStore()) != null && (facilityId = orderStore.getFacilityId()) != null) {
                    strE = y.e(facilityId);
                }
                String str2 = strE == null ? "" : strE;
                String strJoinToString$default2 = CollectionsKt.joinToString$default(checkoutItemsFromOrderItems, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.sag.confirmation.d
                    public final Object invoke(Object obj2) {
                        return OrderConfirmationViewModel.C00581.invokeSuspend$lambda$0$1((CheckoutItem) obj2);
                    }
                }, 31, (Object) null);
                List<OrderFee> fees2 = order.getFees();
                mobileCheckoutConfirmationEventRecorder.initialization(new MobileCheckoutConfirmationEventRecorder.Initialization.Success(null, null, confirmationId, str2, strJoinToString$default2, (fees2 == null || (strJoinToString$default = CollectionsKt.joinToString$default(fees2, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.sag.confirmation.e
                    public final Object invoke(Object obj2) {
                        return OrderConfirmationViewModel.C00581.invokeSuspend$lambda$0$2((OrderFee) obj2);
                    }
                }, 30, (Object) null)) == null) ? "" : strJoinToString$default, 3, null));
                r0 r0Var = orderConfirmationViewModel3.mutableOrderConfirmationStatesLiveData;
                OrderStore orderStore2 = order.getOrderStore();
                String str3 = "";
                String confirmationId2 = order.getConfirmationId();
                boolean z2 = hours < 24;
                String confirmationHeaderDisclaimer = orderConfirmationViewModel3.copyProvider.getConfirmationHeaderDisclaimer();
                String headerTitle = orderConfirmationViewModel3.getHeaderTitle(z);
                String confirmationImDoneButton = orderConfirmationViewModel3.copyProvider.getConfirmationImDoneButton();
                String confirmationHeaderThankYou = orderConfirmationViewModel3.copyProvider.getConfirmationHeaderThankYou();
                String confirmationHeaderShowCode = orderConfirmationViewModel3.copyProvider.getConfirmationHeaderShowCode();
                String confirmationCurrentTimeDescription = orderConfirmationViewModel3.copyProvider.getConfirmationCurrentTimeDescription();
                String confirmationPurchasedDescription = orderConfirmationViewModel3.copyProvider.getConfirmationPurchasedDescription();
                String confirmationOrderIdDescription = orderConfirmationViewModel3.copyProvider.getConfirmationOrderIdDescription();
                String confirmationTotalItemsDescription = orderConfirmationViewModel3.copyProvider.getConfirmationTotalItemsDescription();
                String confirmationTotalPriceDescription = orderConfirmationViewModel3.copyProvider.getConfirmationTotalPriceDescription();
                PaymentSummaryModel paymentSummaryModel = new PaymentSummaryModel(orderConfirmationViewModel3.copyProvider.getConfirmationPaymentTitle(), orderConfirmationViewModel3.copyProvider.getConfirmationPaymentOriginalPrice(), orderConfirmationViewModel3.copyProvider.getConfirmationPaymentTotalDiscount(), orderConfirmationViewModel3.copyProvider.getConfirmationPaymentSubTotal(), orderConfirmationViewModel3.copyProvider.getConfirmationPaymentTax(), orderConfirmationViewModel3.copyProvider.getConfirmationPaymentTotalPaymentDue(), orderConfirmationViewModel3.copyProvider.getConfirmationPaymentPrices(), orderConfirmationViewModel3.copyProvider.confirmationPaymentItemCount(BagItemsExtKt.getTotalQuantity(checkoutItemsFromOrderItems)), orderConfirmationViewModel3.copyProvider.getCheckoutFeesSectionTitle());
                String confirmationPaymentGift = orderConfirmationViewModel3.copyProvider.getConfirmationPaymentGift();
                String confirmationPaymentReward = orderConfirmationViewModel3.copyProvider.getConfirmationPaymentReward();
                ScanAndGoCopyProvider scanAndGoCopyProvider = orderConfirmationViewModel3.copyProvider;
                if (creditCardPaymentMethod != null && (cardNumber = creditCardPaymentMethod.getCardNumber()) != null && (strReplace$default = StringsKt.replace$default(cardNumber, OrderConfirmationViewModel.CREDIT_CARD_MASK_SYMBOL, "", false, 4, (Object) null)) != null) {
                    str3 = strReplace$default;
                }
                OrderConfirmationCodeContentModel orderConfirmationCodeContentModel = new OrderConfirmationCodeContentModel(confirmationHeaderDisclaimer, headerTitle, confirmationImDoneButton, confirmationHeaderThankYou, confirmationHeaderShowCode, confirmationCurrentTimeDescription, confirmationPurchasedDescription, confirmationOrderIdDescription, confirmationTotalItemsDescription, confirmationTotalPriceDescription, paymentSummaryModel, confirmationPaymentGift, confirmationPaymentReward, scanAndGoCopyProvider.confirmationPaymentCardFormat(str3), orderConfirmationViewModel3.copyProvider.confirmationPaymentPlacedOn(order.getPurchaseDate(), orderConfirmationViewModel3.time), orderConfirmationViewModel3.copyProvider.getConfirmationErrorBannerTitle(), orderConfirmationViewModel3.copyProvider.getConfirmationErrorBannerMessage());
                Order order4 = orderConfirmationViewModel3.order;
                if (order4 == null || (fees = order4.getFees()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    List<OrderFee> list2 = fees;
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                        OrderFee orderFee = (OrderFee) it.next();
                        listEmptyList.add(new Fee(orderFee.getName(), orderFee.getValue()));
                    }
                }
                r0Var.postValue(new OrderConfirmationStates.LoadedState(orderStore2, checkoutItemsFromOrderItems, orderTotal, creditCardPaymentMethod, rewardsOrGiftCardCardPaymentMethods, confirmationId2, arrayList, z2, orderConfirmationCodeContentModel, listEmptyList));
                orderConfirmationViewModel3.trackStateAnalytics(orderConfirmationViewModel3.order, z);
            } else {
                OrderConfirmationViewModel orderConfirmationViewModel4 = OrderConfirmationViewModel.this;
                orderConfirmationViewModel4.eventRecorder.initialization(new MobileCheckoutConfirmationEventRecorder.Initialization.Failure(null, null, this.$localOrderId, 3, null));
                orderConfirmationViewModel4.mutableOrderConfirmationStatesLiveData.postValue(new OrderConfirmationStates.ErrorState(orderConfirmationViewModel4.copyProvider.getConfirmationErrorBannerTitle(), orderConfirmationViewModel4.copyProvider.getConfirmationErrorBannerMessage()));
            }
            OrderConfirmationViewModel.this.checkForDvicBannerEligibility();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrderConfirmationViewModel(@NotNull ScanAndGoSession scanAndGoSession, @NotNull OrdersRepository ordersRepository, @NotNull OrderItemMapper orderItemMapper, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull x xVar, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull MobileCheckoutConfirmationEventRecorder mobileCheckoutConfirmationEventRecorder) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(ordersRepository, "ordersRepository");
        Intrinsics.checkNotNullParameter(orderItemMapper, "orderItemMapper");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileCheckoutConfirmationEventRecorder, "eventRecorder");
        this.session = scanAndGoSession;
        this.ordersRepository = ordersRepository;
        this.orderItemMapper = orderItemMapper;
        this.analyticsHelper = scanAndGoAnalyticsHelper;
        this.time = xVar;
        this.copyProvider = scanAndGoCopyProvider;
        this.eventRecorder = mobileCheckoutConfirmationEventRecorder;
        this.mutableOrderConfirmationStatesLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrderPaymentMethod getCreditCardPaymentMethod(List<OrderPaymentMethod> paymentMethods) {
        String cardNumber;
        ArrayList arrayList = new ArrayList();
        for (Object obj : paymentMethods) {
            OrderPaymentMethod orderPaymentMethod = (OrderPaymentMethod) obj;
            if (!Intrinsics.areEqual(orderPaymentMethod.getCardType(), CardTypeEnum.GIFT_CARD.toString()) && !Intrinsics.areEqual(orderPaymentMethod.getCardType(), CardTypeEnum.REWARDS_CARD.toString())) {
                arrayList.add(obj);
            }
        }
        OrderPaymentMethod orderPaymentMethod2 = (OrderPaymentMethod) CollectionsKt.firstOrNull(arrayList);
        if (orderPaymentMethod2 != null && (cardNumber = orderPaymentMethod2.getCardNumber()) != null) {
            StringsKt.replace$default(cardNumber, CREDIT_CARD_MASK_SYMBOL, "", false, 4, (Object) null);
        }
        return orderPaymentMethod2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getHeaderTitle(boolean isPurchase) {
        return isPurchase ? this.copyProvider.getConfirmationHeaderTitle() : this.copyProvider.getConfirmationExistingPurchaseHeaderTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<OrderPaymentMethod> getRewardsOrGiftCardCardPaymentMethods(List<OrderPaymentMethod> paymentMethods) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : paymentMethods) {
            OrderPaymentMethod orderPaymentMethod = (OrderPaymentMethod) obj;
            if (Intrinsics.areEqual(orderPaymentMethod.getCardType(), CardTypeEnum.GIFT_CARD.toString()) || Intrinsics.areEqual(orderPaymentMethod.getCardType(), CardTypeEnum.REWARDS_CARD.toString())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleAnalytics(AnalyticsStatesAndActions analytic, Order order) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[analytic.ordinal()];
        if (i == 1) {
            this.analyticsHelper.trackStateOrderConfirmation(order);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.analyticsHelper.trackStatePurchaseHistoryOrderDetails();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void handleAnalytics$default(OrderConfirmationViewModel orderConfirmationViewModel, AnalyticsStatesAndActions analyticsStatesAndActions, Order order, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            order = null;
        }
        orderConfirmationViewModel.handleAnalytics(analyticsStatesAndActions, order);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackStateAnalytics(Order order, boolean isPurchase) throws NoWhenBranchMatchedException {
        if (isPurchase) {
            handleAnalytics(AnalyticsStatesAndActions.CONFIRMATION_STATE, order);
        } else {
            handleAnalytics$default(this, AnalyticsStatesAndActions.ORDER_DETAILS_STATE, null, 2, null);
        }
    }

    public final void checkForDvicBannerEligibility() {
        OrderStore orderStore;
        MobileCheckoutConfirmationEventRecorder mobileCheckoutConfirmationEventRecorder = this.eventRecorder;
        Order order = this.order;
        String facilityId = (order == null || (orderStore = order.getOrderStore()) == null) ? null : orderStore.getFacilityId();
        Order order2 = this.order;
        mobileCheckoutConfirmationEventRecorder.dvicBanner(new MobileCheckoutConfirmationEventRecorder.DvicBanner.Begin(null, null, order2 != null ? order2.getConfirmationId() : null, facilityId, 3, null));
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final m0<OrderConfirmationStates> getOrderConfirmationStatesLiveData() {
        return this.mutableOrderConfirmationStatesLiveData;
    }

    @NotNull
    public final f2 loadOrderItems(@NotNull String localOrderId, boolean isPurchase) {
        Intrinsics.checkNotNullParameter(localOrderId, "localOrderId");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00581(localOrderId, isPurchase, null), 3, (Object) null);
    }

    public final void trackActionDoneShopping() {
        this.analyticsHelper.trackActionDoneShopping(this.order);
    }

    public final void trackActionDvicConfirmationBannerClick(@NotNull String message, boolean isPurchase) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.analyticsHelper.trackActionDvicConfirmationBannerClick(this.order, message, isPurchase);
    }
}
