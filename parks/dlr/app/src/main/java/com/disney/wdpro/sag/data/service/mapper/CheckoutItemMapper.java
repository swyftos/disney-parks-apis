package com.disney.wdpro.sag.data.service.mapper;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.checkout.model.CheckoutOrder;
import com.disney.wdpro.sag.data.model.PaymentMethod;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.CheckoutResponse;
import com.disney.wdpro.sag.data.service.model.PaymentMethodResponse;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;", "", "getCheckoutItemsFromBagItemsRequest", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "cartItems", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "getCheckoutOrderFromCheckoutResponse", "Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;", "checkoutResponse", "Lcom/disney/wdpro/sag/data/service/model/CheckoutResponse;", "getPaymentMethodsFromPaymentMethodsResponse", "Lcom/disney/wdpro/sag/data/model/PaymentMethod;", "paymentMethodsResponse", "Lcom/disney/wdpro/sag/data/service/model/PaymentMethodResponse;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface CheckoutItemMapper {
    @NotNull
    List<CheckoutItem> getCheckoutItemsFromBagItemsRequest(@NotNull List<CartItemWithDiscounts> cartItems);

    @NotNull
    CheckoutOrder getCheckoutOrderFromCheckoutResponse(@NotNull CheckoutResponse checkoutResponse);

    @NotNull
    List<PaymentMethod> getPaymentMethodsFromPaymentMethodsResponse(@NotNull List<PaymentMethodResponse> paymentMethodsResponse);
}
