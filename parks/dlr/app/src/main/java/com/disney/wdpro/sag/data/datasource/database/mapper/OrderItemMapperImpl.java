package com.disney.wdpro.sag.data.datasource.database.mapper;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItem;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItemDiscount;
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

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapperImpl;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapper;", "<init>", "()V", "getCheckoutItemsFromOrderItems", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "orderItems", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderItemMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderItemMapper.kt\ncom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1563#2:38\n1634#2,2:39\n1563#2:41\n1634#2,3:42\n1636#2:45\n*S KotlinDebug\n*F\n+ 1 OrderItemMapper.kt\ncom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapperImpl\n*L\n15#1:38\n15#1:39,2\n16#1:41\n16#1:42,3\n15#1:45\n*E\n"})
public final class OrderItemMapperImpl implements OrderItemMapper {
    public static final int $stable = 0;

    @Inject
    public OrderItemMapperImpl() {
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.OrderItemMapper
    @NotNull
    public List<CheckoutItem> getCheckoutItemsFromOrderItems(@NotNull List<OrderItem> orderItems) {
        Intrinsics.checkNotNullParameter(orderItems, "orderItems");
        List<OrderItem> list = orderItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrderItem orderItem : list) {
            List<OrderItemDiscount> discounts = orderItem.getDiscounts();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(discounts, 10));
            for (OrderItemDiscount orderItemDiscount : discounts) {
                arrayList2.add(new CartItemWithDiscounts.DiscountResponse(orderItemDiscount.getName(), orderItemDiscount.getShortDescription(), orderItemDiscount.getDiscountValue()));
            }
            String name = orderItem.getName();
            float cost = orderItem.getCost();
            String sku = orderItem.getSku();
            String image = orderItem.getImage();
            float unitCost = orderItem.getUnitCost();
            arrayList.add(new CheckoutItem(name, cost, sku, image, arrayList2, orderItem.getOriginalTotal(), orderItem.getOriginalUnitCost(), unitCost, orderItem.getTotal(), orderItem.getQuantity(), null, ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE, null));
        }
        return arrayList;
    }
}
