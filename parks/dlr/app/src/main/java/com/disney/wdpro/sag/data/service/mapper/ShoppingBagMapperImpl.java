package com.disney.wdpro.sag.data.service.mapper;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.OrderTotal;
import com.disney.wdpro.sag.checkout.model.ShoppingBag;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapperImpl;", "Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapper;", "checkoutItemMapper", "Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;", "<init>", "(Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;)V", "getShoppingBagFromSignedShoppingBag", "Lcom/disney/wdpro/sag/checkout/model/ShoppingBag;", "signedCart", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ShoppingBagMapperImpl implements ShoppingBagMapper {
    public static final int $stable = 8;

    @NotNull
    private final CheckoutItemMapper checkoutItemMapper;

    @Inject
    public ShoppingBagMapperImpl(@NotNull CheckoutItemMapper checkoutItemMapper) {
        Intrinsics.checkNotNullParameter(checkoutItemMapper, "checkoutItemMapper");
        this.checkoutItemMapper = checkoutItemMapper;
    }

    @Override // com.disney.wdpro.sag.data.service.mapper.ShoppingBagMapper
    @NotNull
    public ShoppingBag getShoppingBagFromSignedShoppingBag(@NotNull SignedCart signedCart) {
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        return new ShoppingBag(signedCart.getOrderId(), new OrderTotal(signedCart.getSubtotal(), signedCart.getTaxes(), signedCart.getTotal(), signedCart.getOriginalPrice(), signedCart.getTotalDiscount()), this.checkoutItemMapper.getCheckoutItemsFromBagItemsRequest(signedCart.getCartItems()));
    }
}
