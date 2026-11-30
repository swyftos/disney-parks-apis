package com.disney.wdpro.sag.data.datasource.database.mapper;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.Discount;
import com.disney.wdpro.sag.checkout.model.Fee;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderDiscount;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderFee;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItem;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItemDiscount;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderPaymentMethod;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderStore;
import com.disney.wdpro.sag.data.model.PaymentMethod;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H&J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H&J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003H&J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapper;", "", "getOrderItemsFromCartWithDiscounts", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "orderId", "", "cartItems", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "getOrderItemDiscountsFromCartDiscounts", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItemDiscount;", "cartItemDiscounts", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "getOrderDiscountFromDiscounts", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderDiscount;", "discounts", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "getOrderPaymentMethodsFromPaymentMethods", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "paymentMethods", "Lcom/disney/wdpro/sag/data/model/PaymentMethod;", "getOrderStoreFromFinderItem", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/facility/model/Facility;", "getOrderFeesFromCart", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderFee;", "fees", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface OrderMapper {
    @NotNull
    List<OrderDiscount> getOrderDiscountFromDiscounts(@Nullable List<Discount> discounts);

    @NotNull
    List<OrderFee> getOrderFeesFromCart(@Nullable List<Fee> fees);

    @NotNull
    List<OrderItemDiscount> getOrderItemDiscountsFromCartDiscounts(@NotNull List<CartItemWithDiscounts.DiscountResponse> cartItemDiscounts);

    @NotNull
    List<OrderItem> getOrderItemsFromCartWithDiscounts(@NotNull String orderId, @NotNull List<CartItemWithDiscounts> cartItems);

    @NotNull
    List<OrderPaymentMethod> getOrderPaymentMethodsFromPaymentMethods(@NotNull List<PaymentMethod> paymentMethods);

    @NotNull
    OrderStore getOrderStoreFromFinderItem(@NotNull Facility facility);
}
