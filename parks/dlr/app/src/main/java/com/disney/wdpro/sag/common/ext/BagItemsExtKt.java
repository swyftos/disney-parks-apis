package com.disney.wdpro.sag.common.ext;

import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerProduct;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0003\u001a\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a\u0012\u0010\u0007\u001a\u00020\b*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0001\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\n¨\u0006\u000b"}, d2 = {"getProp65Warnings", "", "", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "toBagItem", "Lcom/disney/wdpro/sag/data/model/BagItem;", "toBagItems", "getTotalQuantity", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct;", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBagItemsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BagItemsExt.kt\ncom/disney/wdpro/sag/common/ext/BagItemsExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n774#2:62\n865#2,2:63\n1869#2:65\n1870#2:67\n1563#2:68\n1634#2,3:69\n1#3:66\n*S KotlinDebug\n*F\n+ 1 BagItemsExt.kt\ncom/disney/wdpro/sag/common/ext/BagItemsExtKt\n*L\n14#1:62\n14#1:63,2\n15#1:65\n15#1:67\n35#1:68\n35#1:69,3\n*E\n"})
public final class BagItemsExtKt {
    @NotNull
    public static final List<String> getProp65Warnings(@NotNull CartItemWithDiscounts cartItemWithDiscounts) {
        Intrinsics.checkNotNullParameter(cartItemWithDiscounts, "<this>");
        ArrayList arrayList = new ArrayList();
        List<Prop65Warning> prop65Warnings = cartItemWithDiscounts.getProp65Warnings();
        if (prop65Warnings != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : prop65Warnings) {
                String text = ((Prop65Warning) obj).getText();
                if (!(text == null || text.length() == 0)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String text2 = ((Prop65Warning) it.next()).getText();
                if (text2 != null) {
                    arrayList.add(text2);
                }
            }
        }
        return arrayList;
    }

    public static final int getTotalQuantity(@Nullable List<CheckoutItem> list) {
        int quantity = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                quantity += ((CheckoutItem) it.next()).getQuantity();
            }
        }
        return quantity;
    }

    @NotNull
    public static final BagItem toBagItem(@NotNull CartItemWithDiscounts cartItemWithDiscounts) {
        Intrinsics.checkNotNullParameter(cartItemWithDiscounts, "<this>");
        String id = cartItemWithDiscounts.getId();
        String name = cartItemWithDiscounts.getName();
        float cost = cartItemWithDiscounts.getCost();
        String sku = cartItemWithDiscounts.getSku();
        String image = cartItemWithDiscounts.getImage();
        int quantity = cartItemWithDiscounts.getQuantity();
        Integer maxQuantity = cartItemWithDiscounts.getMaxQuantity();
        boolean friendlyName = cartItemWithDiscounts.getFriendlyName();
        boolean alcohol = cartItemWithDiscounts.getAlcohol();
        String uuid = cartItemWithDiscounts.getUuid();
        List<Prop65Warning> prop65Warnings = cartItemWithDiscounts.getProp65Warnings();
        if (prop65Warnings == null) {
            prop65Warnings = CollectionsKt.emptyList();
        }
        return new BagItem(id, name, cost, sku, image, quantity, maxQuantity, friendlyName, alcohol, uuid, prop65Warnings);
    }

    @NotNull
    public static final List<BagItem> toBagItems(@NotNull List<CartItemWithDiscounts> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<CartItemWithDiscounts> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toBagItem((CartItemWithDiscounts) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final BagItem toBagItem(@NotNull PriceCheckerProduct priceCheckerProduct) {
        Intrinsics.checkNotNullParameter(priceCheckerProduct, "<this>");
        String id = priceCheckerProduct.getId();
        String name = priceCheckerProduct.getName();
        float cost = priceCheckerProduct.getCost();
        String sku = priceCheckerProduct.getSku();
        String image = priceCheckerProduct.getImage();
        boolean friendlyName = priceCheckerProduct.getFriendlyName();
        boolean zIsAlcoholOrTobacco = priceCheckerProduct.isAlcoholOrTobacco();
        List<Prop65Warning> prop65Warnings = priceCheckerProduct.getProp65Warnings();
        if (prop65Warnings == null) {
            prop65Warnings = CollectionsKt.emptyList();
        }
        return new BagItem(id, name, cost, sku, image, 1, 1, friendlyName, zIsAlcoholOrTobacco, null, prop65Warnings, 512, null);
    }
}
