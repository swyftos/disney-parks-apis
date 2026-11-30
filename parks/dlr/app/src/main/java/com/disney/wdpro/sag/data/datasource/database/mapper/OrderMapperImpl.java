package com.disney.wdpro.sag.data.datasource.database.mapper;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.Discount;
import com.disney.wdpro.sag.checkout.model.Fee;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0016J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005H\u0016J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005H\u0016J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0005H\u0016¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapperImpl;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapper;", "<init>", "()V", "getOrderItemsFromCartWithDiscounts", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "orderId", "", "cartItems", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "getOrderItemDiscountsFromCartDiscounts", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItemDiscount;", "cartItemDiscounts", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "getOrderDiscountFromDiscounts", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderDiscount;", "discounts", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "getOrderPaymentMethodsFromPaymentMethods", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "paymentMethods", "Lcom/disney/wdpro/sag/data/model/PaymentMethod;", "getOrderStoreFromFinderItem", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/facility/model/Facility;", "getOrderFeesFromCart", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderFee;", "fees", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderMapper.kt\ncom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1563#2:102\n1634#2,3:103\n1563#2:106\n1634#2,3:107\n1563#2:110\n1634#2,3:111\n1563#2:114\n1634#2,3:115\n1563#2:118\n1634#2,3:119\n*S KotlinDebug\n*F\n+ 1 OrderMapper.kt\ncom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapperImpl\n*L\n30#1:102\n30#1:103,3\n51#1:106\n51#1:107,3\n61#1:110\n61#1:111,3\n71#1:114\n71#1:115,3\n93#1:118\n93#1:119,3\n*E\n"})
public final class OrderMapperImpl implements OrderMapper {
    public static final int $stable = 0;

    @Inject
    public OrderMapperImpl() {
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper
    @NotNull
    public List<OrderDiscount> getOrderDiscountFromDiscounts(@Nullable List<Discount> discounts) {
        if (discounts == null) {
            return CollectionsKt.emptyList();
        }
        List<Discount> list = discounts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Discount discount : list) {
            arrayList.add(new OrderDiscount(discount.getName(), discount.getDescription(), discount.getAmount()));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper
    @NotNull
    public List<OrderFee> getOrderFeesFromCart(@Nullable List<Fee> fees) {
        if (fees == null) {
            return CollectionsKt.emptyList();
        }
        List<Fee> list = fees;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Fee fee : list) {
            arrayList.add(new OrderFee(fee.getName(), fee.getAmount()));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper
    @NotNull
    public List<OrderItemDiscount> getOrderItemDiscountsFromCartDiscounts(@NotNull List<CartItemWithDiscounts.DiscountResponse> cartItemDiscounts) {
        Intrinsics.checkNotNullParameter(cartItemDiscounts, "cartItemDiscounts");
        List<CartItemWithDiscounts.DiscountResponse> list = cartItemDiscounts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CartItemWithDiscounts.DiscountResponse discountResponse : list) {
            arrayList.add(new OrderItemDiscount(discountResponse.getName(), discountResponse.getShortDescription(), discountResponse.getDiscountValue()));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper
    @NotNull
    public List<OrderItem> getOrderItemsFromCartWithDiscounts(@NotNull String orderId, @NotNull List<CartItemWithDiscounts> cartItems) {
        String str = orderId;
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        List<CartItemWithDiscounts> list = cartItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CartItemWithDiscounts cartItemWithDiscounts : list) {
            String id = cartItemWithDiscounts.getId();
            String name = cartItemWithDiscounts.getName();
            float cost = cartItemWithDiscounts.getCost();
            String sku = cartItemWithDiscounts.getSku();
            String image = cartItemWithDiscounts.getImage();
            Integer maxQuantity = cartItemWithDiscounts.getMaxQuantity();
            List<CartItemWithDiscounts.DiscountResponse> discounts = cartItemWithDiscounts.getDiscounts();
            if (discounts == null) {
                discounts = CollectionsKt.emptyList();
            }
            arrayList.add(new OrderItem(str, id, name, cost, sku, image, cartItemWithDiscounts.getQuantity(), maxQuantity, getOrderItemDiscountsFromCartDiscounts(discounts), cartItemWithDiscounts.getFriendlyName(), cartItemWithDiscounts.getOriginalTotal(), cartItemWithDiscounts.getOriginalUnitCost(), cartItemWithDiscounts.getUnitCost(), cartItemWithDiscounts.getTotal()));
            str = orderId;
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper
    @NotNull
    public List<OrderPaymentMethod> getOrderPaymentMethodsFromPaymentMethods(@NotNull List<PaymentMethod> paymentMethods) {
        Intrinsics.checkNotNullParameter(paymentMethods, "paymentMethods");
        List<PaymentMethod> list = paymentMethods;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PaymentMethod paymentMethod : list) {
            arrayList.add(new OrderPaymentMethod(paymentMethod.getCardHolderName(), paymentMethod.getCardNumber(), paymentMethod.getCardType(), paymentMethod.getIssuer(), (float) paymentMethod.getAmount(), Boolean.valueOf(paymentMethod.isStored())));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper
    @NotNull
    public OrderStore getOrderStoreFromFinderItem(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return new OrderStore(id, facility.getName(), FacilityExtensionsKt.getAncestorName(facility), facility.getAncestorLand());
    }
}
