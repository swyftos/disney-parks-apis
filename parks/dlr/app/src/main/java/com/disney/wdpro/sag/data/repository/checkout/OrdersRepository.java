package com.disney.wdpro.sag.data.repository.checkout;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.AppSession;
import com.disney.wdpro.sag.checkout.model.CalculatedCartResponse;
import com.disney.wdpro.sag.checkout.model.CheckoutOrder;
import com.disney.wdpro.sag.checkout.model.SubmitOrderModel;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.data.datasource.database.orders.Order;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBannerResponse;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0011JB\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H¦@¢\u0006\u0002\u0010\"J\u001a\u0010#\u001a\u0004\u0018\u00010\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H¦@¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+H¦@¢\u0006\u0002\u0010,ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "", "cancelOrder", "", "orderId", "", "appSession", "Lcom/disney/wdpro/sag/checkout/model/AppSession;", "(Ljava/lang/String;Lcom/disney/wdpro/sag/checkout/model/AppSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllOrders", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllUserOrders", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", "getOrderById", "oderId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrderTotal", "Lcom/disney/wdpro/sag/checkout/model/CalculatedCartResponse;", "currentOrderId", "bagItems", "Lcom/disney/wdpro/sag/data/model/BagItem;", "paymentTypes", "paymentMethodsCoverFullBalance", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrder", "", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/facility/model/Facility;", "checkoutOrder", "Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;", OrderConfirmationFragment.PURCHASE_DATE, "", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitOrder", "submitOrderModel", "Lcom/disney/wdpro/sag/checkout/model/SubmitOrderModel;", "(Lcom/disney/wdpro/sag/checkout/model/SubmitOrderModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDvicBannerContent", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerResponse;", "storeId", "bannerPage", "Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;", "(Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface OrdersRepository {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getOrderTotal$default(OrdersRepository ordersRepository, String str, List list, List list2, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrderTotal");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            list2 = null;
        }
        return ordersRepository.getOrderTotal(str, list, list2, z, continuation);
    }

    @Nullable
    Object cancelOrder(@NotNull String str, @NotNull AppSession appSession, @NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object deleteAllOrders(@NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object getAllUserOrders(@NotNull Continuation<? super List<Order>> continuation);

    @Nullable
    Object getDvicBannerContent(@NotNull String str, @NotNull DviBannerPage dviBannerPage, @NotNull Continuation<? super DvicBannerResponse> continuation);

    @Nullable
    Object getOrderById(@NotNull String str, @NotNull Continuation<? super Order> continuation);

    @Nullable
    Object getOrderTotal(@Nullable String str, @NotNull List<BagItem> list, @Nullable List<String> list2, boolean z, @NotNull Continuation<? super CalculatedCartResponse> continuation);

    @Nullable
    Object saveOrder(@NotNull Facility facility, @NotNull CheckoutOrder checkoutOrder, long j, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object submitOrder(@Nullable SubmitOrderModel submitOrderModel, @NotNull Continuation<? super CheckoutOrder> continuation);
}
