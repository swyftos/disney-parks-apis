package com.disney.commerce.hkdlcommercelib.models.database;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionGroup;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionList;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a5\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\u0010\f\u001a\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002\u001a\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000bH\u0002\u001a\"\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0002¨\u0006\u0019"}, d2 = {"sumOfOrNull", C4Constants.LogDomain.DEFAULT, "T", C4Constants.LogDomain.DEFAULT, "selector", "Lkotlin/Function1;", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Double;", "sumTotalPriceWithOptionItem", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "productList", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "(Ljava/util/List;Ljava/util/List;)Ljava/lang/Double;", "calculateOptionPrice", "basketProduct", "product", "findMatchingProductOption", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionList;", "basketOption", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;", "calculateTotalUnitPriceAdjustment", "basketItem", "option", "isFromNestItem", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBasketItemEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasketItemEntity.kt\ncom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntityKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1869#2:223\n1869#2:224\n1869#2,2:225\n1870#2:227\n1870#2:228\n1869#2:229\n1869#2:230\n295#2,2:231\n1870#2:233\n1870#2:234\n295#2,2:235\n1563#2:237\n1634#2,3:238\n1563#2:241\n1634#2,3:242\n1374#2:245\n1460#2,5:246\n1374#2:251\n1460#2,5:252\n1374#2:257\n1460#2,5:258\n1#3:263\n*S KotlinDebug\n*F\n+ 1 BasketItemEntity.kt\ncom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntityKt\n*L\n189#1:223\n190#1:224\n191#1:225,2\n190#1:227\n189#1:228\n213#1:229\n214#1:230\n216#1:231,2\n214#1:233\n213#1:234\n128#1:235,2\n137#1:237\n137#1:238,3\n139#1:241\n139#1:242,3\n144#1:245\n144#1:246,5\n145#1:251\n145#1:252,5\n146#1:257\n146#1:258,5\n*E\n"})
public final class BasketItemEntityKt {
    private static final double calculateOptionPrice(BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity, HKDLProductCatalog hKDLProductCatalog) {
        Iterator<T> it = basketItemWithItemOptionGroupEntity.getItemOptionGroups().iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            Iterator<T> it2 = ((ItemOptionGroupEntityWithItemOptionEntity) it.next()).getItemOptions().iterator();
            double dCalculateTotalUnitPriceAdjustment$default = 0.0d;
            while (it2.hasNext()) {
                ItemOptionList itemOptionListFindMatchingProductOption = findMatchingProductOption((ItemOptionEntity) it2.next(), hKDLProductCatalog);
                dCalculateTotalUnitPriceAdjustment$default += itemOptionListFindMatchingProductOption != null ? calculateTotalUnitPriceAdjustment$default(basketItemWithItemOptionGroupEntity, itemOptionListFindMatchingProductOption, false, 4, null) : 0.0d;
            }
            d += dCalculateTotalUnitPriceAdjustment$default;
        }
        return d;
    }

    private static final double calculateTotalUnitPriceAdjustment(BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity, ItemOptionList itemOptionList, boolean z) {
        Object obj;
        double unitPriceAdjustment = itemOptionList.getUnitPriceAdjustment();
        List<ItemOptionGroup> itemOptionGroups = itemOptionList.getItemOptionGroups();
        if (itemOptionGroups != null) {
            Iterator<T> it = itemOptionGroups.iterator();
            while (it.hasNext()) {
                for (ItemOptionList itemOptionList2 : ((ItemOptionGroup) it.next()).getItemOptions()) {
                    Iterator<T> it2 = basketItemWithItemOptionGroupEntity.getItemOptionGroups().iterator();
                    while (true) {
                        obj = null;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        for (Object obj2 : ((ItemOptionGroupEntityWithItemOptionEntity) next).getItemOptions()) {
                            if (Intrinsics.areEqual(((ItemOptionEntity) obj2).getItemOptionId(), itemOptionList2.getItemOptionId())) {
                                obj = obj2;
                                break;
                            }
                        }
                        if (obj != null) {
                            obj = next;
                            break;
                        }
                    }
                    if (obj != null && !z) {
                        unitPriceAdjustment += calculateTotalUnitPriceAdjustment(basketItemWithItemOptionGroupEntity, itemOptionList2, true);
                    }
                }
            }
        }
        return unitPriceAdjustment;
    }

    static /* synthetic */ double calculateTotalUnitPriceAdjustment$default(BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity, ItemOptionList itemOptionList, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return calculateTotalUnitPriceAdjustment(basketItemWithItemOptionGroupEntity, itemOptionList, z);
    }

    private static final ItemOptionList findMatchingProductOption(ItemOptionEntity itemOptionEntity, HKDLProductCatalog hKDLProductCatalog) {
        Iterator<T> it = hKDLProductCatalog.getItems().iterator();
        while (it.hasNext()) {
            List<ItemOptionGroup> itemOptionGroups = ((Item) it.next()).getItemOptionGroups();
            if (itemOptionGroups != null) {
                Iterator<T> it2 = itemOptionGroups.iterator();
                while (it2.hasNext()) {
                    for (ItemOptionList itemOptionList : ((ItemOptionGroup) it2.next()).getItemOptions()) {
                        if (Intrinsics.areEqual(itemOptionEntity.getItemOptionId(), itemOptionList.getItemOptionId())) {
                            return itemOptionList;
                        }
                    }
                }
            }
        }
        return null;
    }

    private static final <T> Double sumOfOrNull(Iterable<? extends T> iterable, Function1<? super T, Double> function1) {
        Iterator<? extends T> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            Double d = (Double) function1.invoke(it.next());
            if (d == null) {
                return null;
            }
            dDoubleValue += d.doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final Double sumTotalPriceWithOptionItem(List<BasketItemWithItemOptionGroupEntity> list, final List<HKDLProductCatalog> list2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(list2, "productList");
        return sumOfOrNull(list, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.models.database.a
            public final Object invoke(Object obj) {
                return BasketItemEntityKt.sumTotalPriceWithOptionItem$lambda$0(list2, (BasketItemWithItemOptionGroupEntity) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Double sumTotalPriceWithOptionItem$lambda$0(List list, BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity) {
        Object next;
        Object next2;
        List<ItemOptionList> listEmptyList;
        ItemOptionGroup itemOptionGroup;
        Intrinsics.checkNotNullParameter(basketItemWithItemOptionGroupEntity, "basketProduct");
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), basketItemWithItemOptionGroupEntity.getBasketItem().getProductId()));
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) next;
        if (hKDLProductCatalog == null) {
            return null;
        }
        double displayPrice = hKDLProductCatalog.getDisplayPrice();
        List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroups = basketItemWithItemOptionGroupEntity.getItemOptionGroups();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(itemOptionGroups, 10));
        Iterator<T> it2 = itemOptionGroups.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ItemOptionGroupEntityWithItemOptionEntity) it2.next()).getItemOptions());
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFlatten, 10));
        Iterator it3 = listFlatten.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((ItemOptionEntity) it3.next()).getItemOptionId());
        }
        double unitPriceAdjustment = 0.0d;
        for (String str : CollectionsKt.toList(arrayList2)) {
            List<Item> items = hKDLProductCatalog.getItems();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it4 = items.iterator();
            while (it4.hasNext()) {
                List<ItemOptionGroup> itemOptionGroups2 = ((Item) it4.next()).getItemOptionGroups();
                if (itemOptionGroups2 == null) {
                    itemOptionGroups2 = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList3, itemOptionGroups2);
            }
            ArrayList<ItemOptionList> arrayList4 = new ArrayList();
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                CollectionsKt.addAll(arrayList4, ((ItemOptionGroup) it5.next()).getItemOptions());
            }
            ArrayList arrayList5 = new ArrayList();
            for (ItemOptionList itemOptionList : arrayList4) {
                List listListOf = CollectionsKt.listOf(itemOptionList);
                List<ItemOptionGroup> itemOptionGroups3 = itemOptionList.getItemOptionGroups();
                if (itemOptionGroups3 == null || (itemOptionGroup = (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups3)) == null || (listEmptyList = itemOptionGroup.getItemOptions()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList5, CollectionsKt.plus(listListOf, listEmptyList));
            }
            Iterator it6 = arrayList5.iterator();
            do {
                if (!it6.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it6.next();
            } while (!Intrinsics.areEqual(((ItemOptionList) next2).getItemOptionId(), str));
            ItemOptionList itemOptionList2 = (ItemOptionList) next2;
            unitPriceAdjustment += itemOptionList2 != null ? itemOptionList2.getUnitPriceAdjustment() : 0.0d;
        }
        return Double.valueOf(displayPrice + unitPriceAdjustment);
    }
}
