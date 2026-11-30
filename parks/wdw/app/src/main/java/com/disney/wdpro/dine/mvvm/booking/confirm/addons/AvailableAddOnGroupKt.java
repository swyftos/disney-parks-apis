package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.dine.mvvm.common.adapter.AddOnConstants;
import com.disney.wdpro.dinecheckin.services.checkin.model.AddOnProductExtKt;
import com.disney.wdpro.service.model.dining.AddOnDescription;
import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.utils.Currency;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\u0000\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00070\u0006\u001a\n\u0010\b\u001a\u00020\u0003*\u00020\u0007\u001a\n\u0010\t\u001a\u00020\u0005*\u00020\u0007¨\u0006\n"}, d2 = {"initAvailableAddOnMapAndProductPriceMap", "Lkotlin/Pair;", "", "", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AvailableAddOnGroup;", "Lcom/disney/wdpro/service/utils/Currency;", "", "Lcom/disney/wdpro/service/model/dining/AddOnGroup;", "getDescriptionTextOrEmpty", "getPriceOrZero", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvailableAddOnGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvailableAddOnGroup.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AvailableAddOnGroupKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1068#2:51\n1915#2:52\n1068#2:53\n1915#2,2:54\n1916#2:56\n*S KotlinDebug\n*F\n+ 1 AvailableAddOnGroup.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AvailableAddOnGroupKt\n*L\n30#1:51\n30#1:52\n32#1:53\n32#1:54,2\n30#1:56\n*E\n"})
public final class AvailableAddOnGroupKt {
    @NotNull
    public static final String getDescriptionTextOrEmpty(@NotNull AddOnGroup addOnGroup) {
        Intrinsics.checkNotNullParameter(addOnGroup, "<this>");
        AddOnDescription addOnDescription = (AddOnDescription) addOnGroup.getDescriptions().get(AddOnConstants.GROUP_DESCRIPTION_KEY);
        String text = addOnDescription != null ? addOnDescription.getText() : null;
        return text == null ? "" : text;
    }

    @NotNull
    public static final Currency getPriceOrZero(@NotNull AddOnGroup addOnGroup) {
        Intrinsics.checkNotNullParameter(addOnGroup, "<this>");
        Object obj = addOnGroup.getPriceMap().get(AddOnConstants.GROUP_PRICE_KEY);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        return new Currency(num != null ? num.intValue() : 0);
    }

    @NotNull
    public static final Pair<Map<String, AvailableAddOnGroup>, Map<String, Currency>> initAvailableAddOnMapAndProductPriceMap(@NotNull List<? extends AddOnGroup> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (AddOnGroup addOnGroup : CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AvailableAddOnGroupKt$initAvailableAddOnMapAndProductPriceMap$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((AddOnGroup) t).getName(), ((AddOnGroup) t2).getName());
            }
        })) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            List diningAddOnProducts = addOnGroup.getDiningAddOnProducts();
            Intrinsics.checkNotNullExpressionValue(diningAddOnProducts, "getDiningAddOnProducts(...)");
            for (AddOnProduct addOnProduct : CollectionsKt.sortedWith(diningAddOnProducts, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AvailableAddOnGroupKt$initAvailableAddOnMapAndProductPriceMap$lambda$1$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((AddOnProduct) t).getName(), ((AddOnProduct) t2).getName());
                }
            })) {
                linkedHashMap3.put(addOnProduct.getId(), addOnProduct);
                String id = addOnProduct.getId();
                Intrinsics.checkNotNull(addOnProduct);
                linkedHashMap2.put(id, AddOnProductExtKt.getPriceAsCurrency(addOnProduct));
            }
            linkedHashMap.put(addOnGroup.getId(), new AvailableAddOnGroup(addOnGroup, linkedHashMap3));
        }
        return TuplesKt.to(linkedHashMap, linkedHashMap2);
    }
}
