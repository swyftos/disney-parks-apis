package com.disney.wdpro.sag.data.datasource.database.mapper;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.model.CartItem;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "", "getCartItemsFromBagItems", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "bagItems", "Lcom/disney/wdpro/sag/data/model/BagItem;", "getCartItemsFromCartItemWithDiscounts", "cartItemWithDiscounts", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface BagItemMapper {
    @NotNull
    List<CartItem> getCartItemsFromBagItems(@NotNull List<BagItem> bagItems);

    @NotNull
    List<CartItem> getCartItemsFromCartItemWithDiscounts(@NotNull List<CartItemWithDiscounts> cartItemWithDiscounts);
}
