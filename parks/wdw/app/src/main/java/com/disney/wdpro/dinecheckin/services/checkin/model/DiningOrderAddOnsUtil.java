package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.model.dining.DiningOrderAddOns;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.utils.Currency;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toDiningItemAddOns", "Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;", "Lcom/disney/wdpro/service/model/dining/DiningOrderAddOns;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "DiningOrderAddOnsUtil")
@SourceDebugExtension({"SMAP\nDiningOrderAddOnsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningOrderAddOnsExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DiningOrderAddOnsUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1586#2:46\n1661#2,3:47\n*S KotlinDebug\n*F\n+ 1 DiningOrderAddOnsExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DiningOrderAddOnsUtil\n*L\n25#1:46\n25#1:47,3\n*E\n"})
public final class DiningOrderAddOnsUtil {
    @Nullable
    public static final DiningItemAddOns toDiningItemAddOns(@Nullable DiningOrderAddOns diningOrderAddOns) {
        if (diningOrderAddOns == null) {
            return null;
        }
        final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        List diningAddOnGroups = diningOrderAddOns.getDiningAddOnGroups();
        Intrinsics.checkNotNullExpressionValue(diningAddOnGroups, "getDiningAddOnGroups(...)");
        List<AddOnGroup> list = diningAddOnGroups;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AddOnGroup addOnGroup : list) {
            List diningAddOnProducts = addOnGroup.getDiningAddOnProducts();
            Intrinsics.checkNotNullExpressionValue(diningAddOnProducts, "getDiningAddOnProducts(...)");
            arrayList.add(new DiningItemAddOns.Group(addOnGroup.getId(), addOnGroup.getName(), SequencesKt.toList(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(diningAddOnProducts), new Function1() { // from class: com.disney.wdpro.dine.mvvm.common.ext.b
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DiningOrderAddOnsUtil.toDiningItemAddOns$lambda$0$0((AddOnProduct) obj));
                }
            }), new Function1() { // from class: com.disney.wdpro.dine.mvvm.common.ext.c
                public final Object invoke(Object obj) {
                    return DiningOrderAddOnsUtil.toDiningItemAddOns$lambda$0$1(intRef, doubleRef, (AddOnProduct) obj);
                }
            }))));
        }
        return new DiningItemAddOns(arrayList, new DiningItemAddOns.Total(doubleRef.element, intRef.element));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toDiningItemAddOns$lambda$0$0(AddOnProduct addOnProduct) {
        return addOnProduct.getQuantity() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiningItemAddOns.Product toDiningItemAddOns$lambda$0$1(Ref.IntRef intRef, Ref.DoubleRef doubleRef, AddOnProduct addOnProduct) {
        int unitPrice = addOnProduct.getPrice().getUnitPrice();
        int quantity = addOnProduct.getQuantity();
        intRef.element += addOnProduct.getQuantity();
        doubleRef.element += new Currency(unitPrice).getTotalFor(quantity);
        return new DiningItemAddOns.Product(quantity, new Currency(unitPrice).getDollarAmount(), addOnProduct.getName());
    }
}
