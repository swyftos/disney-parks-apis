package com.disney.wdpro.sag.data.service.mapper;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.data.service.model.AddToCartResponse;
import com.disney.wdpro.sag.data.service.model.SignedCartResponse;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "", "getSignedShoppingBag", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "signedCartResponse", "Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "getCartSessionFromAddToCartResponse", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "addToCartResponse", "Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface SignedShoppingBagMapper {
    @NotNull
    CartSession getCartSessionFromAddToCartResponse(@NotNull AddToCartResponse addToCartResponse);

    @NotNull
    SignedCart getSignedShoppingBag(@NotNull SignedCartResponse signedCartResponse);
}
