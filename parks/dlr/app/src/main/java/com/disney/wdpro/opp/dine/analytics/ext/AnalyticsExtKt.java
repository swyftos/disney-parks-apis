package com.disney.wdpro.opp.dine.analytics.ext;

import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\f\u001a\u00020\u0006*\u00020\t2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\u0004\b\u0007\u0010\u000e\u001a%\u0010\f\u001a\u00020\u0006*\u00020\u000f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0010\u001a/\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "", "quantity", "", "parentId", "", "Lkp/d;", "toAnalyticsProductList", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;ILjava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "Lkp/d$a;", ServicesConstants.TYPE, "toAnalyticsProduct", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;ILjava/lang/String;Lkp/d$a;)Lkp/d;", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;Ljava/lang/String;Lkp/d$a;)Lkp/d;", ServicesConstants.PRODUCT_MODIFIERS, "modifiersToAnalyticsProductList", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsExt.kt\ncom/disney/wdpro/opp/dine/analytics/ext/AnalyticsExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1869#2:125\n295#2,2:126\n1870#2:128\n1869#2,2:129\n*S KotlinDebug\n*F\n+ 1 AnalyticsExt.kt\ncom/disney/wdpro/opp/dine/analytics/ext/AnalyticsExtKt\n*L\n67#1:125\n69#1:126,2\n67#1:128\n107#1:129,2\n*E\n"})
public final class AnalyticsExtKt {
    @NotNull
    public static final List<d> modifiersToAnalyticsProductList(@Nullable String str, @Nullable List<CartEntryModifier> list) {
        ArrayList arrayList = new ArrayList();
        List<CartEntryModifier> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        for (CartEntryModifier cartEntryModifier : list) {
            arrayList.add(toAnalyticsProduct(cartEntryModifier, str, cartEntryModifier.getProduct().isUpsell() ? d.a.InlineUpsell : cartEntryModifier.isRequired() ? d.a.RequiredAddOn : d.a.CustomAddOn));
            String id = cartEntryModifier.getId();
            Collection<CartEntryModifier> modifiersCollection = cartEntryModifier.getModifiersCollection();
            Intrinsics.checkNotNullExpressionValue(modifiersCollection, "getModifiersCollection(...)");
            arrayList.addAll(modifiersToAnalyticsProductList(id, CollectionsKt.toMutableList(modifiersCollection)));
        }
        return arrayList;
    }

    public static /* synthetic */ List modifiersToAnalyticsProductList$default(String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return modifiersToAnalyticsProductList(str, list);
    }

    @NotNull
    public static final d toAnalyticsProduct(@NotNull MenuProduct menuProduct, int i, @Nullable String str, @NotNull d.a aVar) {
        Intrinsics.checkNotNullParameter(menuProduct, "<this>");
        Intrinsics.checkNotNullParameter(aVar, ServicesConstants.TYPE);
        String id = menuProduct.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return new d(id, str, i, new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(menuProduct.getPrice()), Boolean.valueOf(menuProduct.isAlcohol()), aVar);
    }

    public static /* synthetic */ d toAnalyticsProduct$default(MenuProduct menuProduct, int i, String str, d.a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return toAnalyticsProduct(menuProduct, i, str, aVar);
    }

    @NotNull
    public static final List<d> toAnalyticsProductList(@NotNull CartEntry cartEntry, int i, @Nullable String str) {
        d.a aVar;
        Intrinsics.checkNotNullParameter(cartEntry, "<this>");
        if (cartEntry.getLinkedParentCartEntryId() != null) {
            aVar = d.a.InlineUpsell;
        } else if (cartEntry.isFeaturedItem()) {
            aVar = d.a.Featured;
        } else {
            aVar = cartEntry.getProduct().isUpsell() ? d.a.CartUpsell : d.a.Regular;
        }
        d.a aVar2 = aVar;
        ArrayList arrayList = new ArrayList();
        String id = cartEntry.getProduct().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (aVar2 == d.a.InlineUpsell) {
            str = cartEntry.getLinkedParentCartEntryId();
        }
        arrayList.add(new d(id, str, i, new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(cartEntry.getProduct().getPrice()), Boolean.valueOf(cartEntry.getProduct().isAlcohol()), aVar2));
        String id2 = cartEntry.getProduct().getId();
        Collection<CartEntryModifier> modifiersCollection = cartEntry.getModifiersCollection();
        Intrinsics.checkNotNullExpressionValue(modifiersCollection, "getModifiersCollection(...)");
        arrayList.addAll(modifiersToAnalyticsProductList(id2, CollectionsKt.toList(modifiersCollection)));
        return arrayList;
    }

    public static /* synthetic */ List toAnalyticsProductList$default(CartEntry cartEntry, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return toAnalyticsProductList(cartEntry, i, str);
    }

    public static /* synthetic */ d toAnalyticsProduct$default(CartEntryModifier cartEntryModifier, String str, d.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return toAnalyticsProduct(cartEntryModifier, str, aVar);
    }

    @NotNull
    public static final d toAnalyticsProduct(@NotNull CartEntryModifier cartEntryModifier, @Nullable String str, @NotNull d.a aVar) {
        Intrinsics.checkNotNullParameter(cartEntryModifier, "<this>");
        Intrinsics.checkNotNullParameter(aVar, ServicesConstants.TYPE);
        String id = cartEntryModifier.getProduct().getId();
        if (id == null) {
            id = "";
        }
        return new d(id, str, 1, new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(cartEntryModifier.getProduct().getPrice()), Boolean.valueOf(cartEntryModifier.getProduct().isAlcohol()), aVar);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    @NotNull
    public static final List<d> toAnalyticsProductList(@NotNull List<CartEntry> list) {
        String id;
        Object next;
        MenuProduct product;
        CartEntry cartEntry;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        List<CartEntry> list2 = list;
        for (CartEntry cartEntry2 : list2) {
            if (cartEntry2.getLinkedParentCartEntryId() != null) {
                Iterator<T> it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    cartEntry = (CartEntry) next;
                } while (!Intrinsics.areEqual(cartEntry.getId(), cartEntry.getLinkedParentCartEntryId()));
                CartEntry cartEntry3 = (CartEntry) next;
                if (cartEntry3 == null || (product = cartEntry3.getProduct()) == null) {
                    id = null;
                } else {
                    id = product.getId();
                }
            } else {
                id = null;
            }
            arrayList.addAll(toAnalyticsProductList$default(cartEntry2, 0, id, 1, null));
        }
        return arrayList;
    }
}
