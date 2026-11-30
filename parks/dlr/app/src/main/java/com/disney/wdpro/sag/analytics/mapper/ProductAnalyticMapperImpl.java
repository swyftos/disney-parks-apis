package com.disney.wdpro.sag.analytics.mapper;

import com.disney.wdpro.sag.analytics.model.ProductAnalytic;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItem;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItemDiscount;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapperImpl;", "Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;", "<init>", "()V", "createProductAnalyticFromBagItem", "Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/sag/data/model/BagItem;", "event", "", "createProductAnalyticFromOrderItem", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "createProductAnalyticFromCartItemWithDiscount", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductAnalyticMapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductAnalyticMapperImpl.kt\ncom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1563#2:55\n1634#2,3:56\n1563#2:59\n1634#2,3:60\n*S KotlinDebug\n*F\n+ 1 ProductAnalyticMapperImpl.kt\ncom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapperImpl\n*L\n38#1:55\n38#1:56,3\n50#1:59\n50#1:60,3\n*E\n"})
public final class ProductAnalyticMapperImpl implements ProductAnalyticMapper {
    public static final int $stable = 0;

    @Inject
    public ProductAnalyticMapperImpl() {
    }

    @Override // com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper
    @NotNull
    public ProductAnalytic createProductAnalyticFromBagItem(@NotNull BagItem item, @Nullable String event) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        return new ProductAnalytic(item.getSku(), item.getCost(), item.getFriendlyName(), item.getQuantity(), item.getImage(), event, null, 64, null);
    }

    @Override // com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper
    @NotNull
    public ProductAnalytic createProductAnalyticFromCartItemWithDiscount(@NotNull CartItemWithDiscounts item, @Nullable String event) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        String sku = item.getSku();
        float total = item.getTotal();
        boolean friendlyName = item.getFriendlyName();
        int quantity = item.getQuantity();
        String image = item.getImage();
        List<CartItemWithDiscounts.DiscountResponse> discounts = item.getDiscounts();
        if (discounts != null) {
            List<CartItemWithDiscounts.DiscountResponse> list = discounts;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (CartItemWithDiscounts.DiscountResponse discountResponse : list) {
                arrayList.add(new ProductAnalytic.DiscountAnalytic(discountResponse.getName(), discountResponse.getShortDescription(), discountResponse.getDiscountValue()));
            }
        } else {
            arrayList = null;
        }
        return new ProductAnalytic(sku, total, friendlyName, quantity, image, event, arrayList);
    }

    @Override // com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper
    @NotNull
    public ProductAnalytic createProductAnalyticFromOrderItem(@NotNull OrderItem item, @Nullable String event) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        String sku = item.getSku();
        float total = item.getTotal();
        boolean friendlyName = item.getFriendlyName();
        int quantity = item.getQuantity();
        String image = item.getImage();
        List<OrderItemDiscount> discounts = item.getDiscounts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(discounts, 10));
        for (OrderItemDiscount orderItemDiscount : discounts) {
            arrayList.add(new ProductAnalytic.DiscountAnalytic(orderItemDiscount.getName(), orderItemDiscount.getShortDescription(), orderItemDiscount.getDiscountValue()));
        }
        return new ProductAnalytic(sku, total, friendlyName, quantity, image, event, arrayList);
    }
}
