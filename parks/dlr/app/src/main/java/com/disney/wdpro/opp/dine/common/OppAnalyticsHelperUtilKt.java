package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.data.services.order.model.OrderProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProductModifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u001a*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007*\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\b\u001a\u00020\u0001H\u0002\u001a\u001e\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002\u001a\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002\u001a\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000bH\u0002\u001a\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u0018"}, d2 = {"getProductsStringforProductList", OppStringUtils.EMPTY_STRING, "oppOrderList", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderProduct;", "Lkotlin/collections/ArrayList;", "getProductsById", OppStringUtils.EMPTY_STRING, "id", "splitBySameModifiers", OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, "compareSameModifiers", OppStringUtils.EMPTY_STRING, "orderProduct1", "orderProduct2", "getProductStringBuilderForProductsWithSameModifiers", "Lcom/disney/wdpro/opp/dine/util/ProductAnalyticsStringBuilder;", "product", "quantity", "getProductStringBuilder", "parent", "modifier", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderProductModifier;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOppAnalyticsHelperUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OppAnalyticsHelperUtil.kt\ncom/disney/wdpro/opp/dine/util/OppAnalyticsHelperUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,106:1\n1550#2:107\n774#2:112\n865#2,2:113\n216#3:108\n216#3,2:109\n217#3:111\n*S KotlinDebug\n*F\n+ 1 OppAnalyticsHelperUtil.kt\ncom/disney/wdpro/opp/dine/util/OppAnalyticsHelperUtilKt\n*L\n17#1:107\n33#1:112\n33#1:113,2\n19#1:108\n22#1:109,2\n19#1:111\n*E\n"})
public final class OppAnalyticsHelperUtilKt {
    private static final boolean compareSameModifiers(OrderProduct orderProduct, OrderProduct orderProduct2) {
        if (orderProduct.getOrderProductModifierList().size() != orderProduct2.getOrderProductModifierList().size()) {
            return false;
        }
        int size = orderProduct.getOrderProductModifierList().size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(((OrderProductModifier) orderProduct.getOrderProductModifierList().get(i)).getId(), ((OrderProductModifier) orderProduct2.getOrderProductModifierList().get(i)).getId())) {
                return false;
            }
        }
        return true;
    }

    private static final ProductAnalyticsStringBuilder getProductStringBuilder(OrderProduct orderProduct, OrderProductModifier orderProductModifier) {
        ProductAnalyticsStringBuilder productAnalyticsStringBuilder = new ProductAnalyticsStringBuilder();
        productAnalyticsStringBuilder.start().append(orderProductModifier.getMenuItemId()).append(orderProductModifier.getQuantity()).end(OppDineUtils.getFormattedPrice(orderProductModifier.getPrice())).appendParentId(orderProduct.getMenuProductId());
        if (!orderProductModifier.isRequired()) {
            List subOrderProductModifierList = orderProductModifier.getSubOrderProductModifierList();
            List list = subOrderProductModifierList;
            if (list != null && !list.isEmpty()) {
                productAnalyticsStringBuilder.appendSelectedModifierId(((OrderProductModifier) subOrderProductModifierList.get(0)).getMenuItemId());
            }
        }
        return productAnalyticsStringBuilder;
    }

    private static final ProductAnalyticsStringBuilder getProductStringBuilderForProductsWithSameModifiers(OrderProduct orderProduct, int i) {
        ProductAnalyticsStringBuilder productAnalyticsStringBuilder = new ProductAnalyticsStringBuilder();
        productAnalyticsStringBuilder.start().append(orderProduct.getMenuProductId()).append(i).end(OppDineUtils.getFormattedPrice(orderProduct.getProductBasePrice() * i));
        List orderProductModifierList = orderProduct.getOrderProductModifierList();
        Intrinsics.checkNotNullExpressionValue(orderProductModifierList, "getOrderProductModifierList(...)");
        productAnalyticsStringBuilder.appendAlcoholItem(orderProduct.isAlcohol());
        productAnalyticsStringBuilder.appendEvar67("Regular");
        List list = orderProductModifierList;
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                productAnalyticsStringBuilder.append(getProductStringBuilder(orderProduct, (OrderProductModifier) orderProductModifierList.get(i2)));
            }
        }
        return productAnalyticsStringBuilder;
    }

    private static final List<OrderProduct> getProductsById(ArrayList<OrderProduct> arrayList, String str) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.areEqual(((OrderProduct) obj).getId(), str)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @NotNull
    public static final String getProductsStringforProductList(@NotNull final ArrayList<OrderProduct> arrayList) {
        String strBuild;
        Intrinsics.checkNotNullParameter(arrayList, "oppOrderList");
        ProductAnalyticsStringBuilder productStringBuilderForProductsWithSameModifiers = null;
        for (Map.Entry entry : GroupingKt.eachCount(new Grouping<OrderProduct, String>() { // from class: com.disney.wdpro.opp.dine.util.OppAnalyticsHelperUtilKt$getProductsStringforProductList$$inlined$groupingBy$1
            public String keyOf(OrderProduct element) {
                return element.getId();
            }

            public Iterator<OrderProduct> sourceIterator() {
                return arrayList.iterator();
            }
        }).entrySet()) {
            String str = (String) entry.getKey();
            ((Number) entry.getValue()).intValue();
            Intrinsics.checkNotNull(str);
            for (Map.Entry<OrderProduct, Integer> entry2 : splitBySameModifiers(getProductsById(arrayList, str)).entrySet()) {
                OrderProduct key = entry2.getKey();
                int iIntValue = entry2.getValue().intValue();
                if (productStringBuilderForProductsWithSameModifiers == null) {
                    productStringBuilderForProductsWithSameModifiers = getProductStringBuilderForProductsWithSameModifiers(key, iIntValue);
                } else {
                    productStringBuilderForProductsWithSameModifiers.append(getProductStringBuilderForProductsWithSameModifiers(key, iIntValue));
                }
            }
        }
        return (productStringBuilderForProductsWithSameModifiers == null || (strBuild = productStringBuilderForProductsWithSameModifiers.build()) == null) ? OppStringUtils.EMPTY_STRING : strBuild;
    }

    private static final Map<OrderProduct, Integer> splitBySameModifiers(List<OrderProduct> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = list.size();
        Boolean[] boolArr = new Boolean[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            boolArr[i2] = Boolean.FALSE;
        }
        for (OrderProduct orderProduct : list) {
            int i3 = i + 1;
            if (!boolArr[i].booleanValue()) {
                int size2 = list.size();
                int i4 = 1;
                for (int i5 = i3; i5 < size2; i5++) {
                    if (compareSameModifiers(orderProduct, list.get(i5))) {
                        i4++;
                        boolArr[i5] = Boolean.TRUE;
                    }
                }
                linkedHashMap.put(orderProduct, Integer.valueOf(i4));
                boolArr[i] = Boolean.TRUE;
            }
            i = i3;
        }
        return linkedHashMap;
    }
}
