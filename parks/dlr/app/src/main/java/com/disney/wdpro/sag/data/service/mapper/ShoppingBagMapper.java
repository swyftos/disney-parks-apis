package com.disney.wdpro.sag.data.service.mapper;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.ShoppingBag;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapper;", "", "getShoppingBagFromSignedShoppingBag", "Lcom/disney/wdpro/sag/checkout/model/ShoppingBag;", "signedCart", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ShoppingBagMapper {
    @NotNull
    ShoppingBag getShoppingBagFromSignedShoppingBag(@NotNull SignedCart signedCart);
}
