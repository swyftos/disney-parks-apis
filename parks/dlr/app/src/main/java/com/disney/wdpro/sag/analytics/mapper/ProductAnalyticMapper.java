package com.disney.wdpro.sag.analytics.mapper;

import com.disney.wdpro.sag.analytics.model.ProductAnalytic;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItem;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;", "", "createProductAnalyticFromBagItem", "Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;", "bagItem", "Lcom/disney/wdpro/sag/data/model/BagItem;", "event", "", "createProductAnalyticFromOrderItem", ScanAndGoApiPathConstants.PATH_ORDER, "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "createProductAnalyticFromCartItemWithDiscount", "cartItem", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ProductAnalyticMapper {
    static /* synthetic */ ProductAnalytic createProductAnalyticFromBagItem$default(ProductAnalyticMapper productAnalyticMapper, BagItem bagItem, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createProductAnalyticFromBagItem");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return productAnalyticMapper.createProductAnalyticFromBagItem(bagItem, str);
    }

    static /* synthetic */ ProductAnalytic createProductAnalyticFromCartItemWithDiscount$default(ProductAnalyticMapper productAnalyticMapper, CartItemWithDiscounts cartItemWithDiscounts, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createProductAnalyticFromCartItemWithDiscount");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return productAnalyticMapper.createProductAnalyticFromCartItemWithDiscount(cartItemWithDiscounts, str);
    }

    static /* synthetic */ ProductAnalytic createProductAnalyticFromOrderItem$default(ProductAnalyticMapper productAnalyticMapper, OrderItem orderItem, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createProductAnalyticFromOrderItem");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return productAnalyticMapper.createProductAnalyticFromOrderItem(orderItem, str);
    }

    @NotNull
    ProductAnalytic createProductAnalyticFromBagItem(@NotNull BagItem bagItem, @Nullable String event);

    @NotNull
    ProductAnalytic createProductAnalyticFromCartItemWithDiscount(@NotNull CartItemWithDiscounts cartItem, @Nullable String event);

    @NotNull
    ProductAnalytic createProductAnalyticFromOrderItem(@NotNull OrderItem order, @Nullable String event);
}
