package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSession;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnSelectionDelta;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AvailableAddOnGroup;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AvailableAddOnGroupKt;
import com.disney.wdpro.dine.mvvm.common.adapter.AddOnUiBuilder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.utils.Currency;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0012*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001c\u001a\u00020\u001b*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "addOnSummaryResourceWrapper", "", "Lcom/disney/wdpro/commons/adapter/g;", "toReviewConfirmModels", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;)Ljava/util/List;", "toAddOnEditModels", "", "isEditable", "showHeader", "showFooter", "buildSummaryModels", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;ZZZ)Ljava/util/List;", "", "groupId", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;", "addOnSelectionDelta", "Lkotlin/Pair;", "", "toAddOnSelectionModels", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;Ljava/lang/String;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;)Lkotlin/Pair;", "", "alreadySelectedQuantity", "deltaQuantityAmount", "calculateQuantity", "(ILjava/lang/Integer;)I", "", "updateQuantitiesWith", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;)V", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfirmSessionExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmSessionExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ConfirmSessionExtKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,168:1\n221#2:169\n221#2,2:171\n221#2,2:181\n222#2:184\n221#2:196\n221#2,2:197\n222#2:199\n1068#3:170\n1915#3:173\n1916#3:183\n1068#3:185\n1696#3,8:186\n1915#3,2:194\n540#4:174\n525#4,6:175\n*S KotlinDebug\n*F\n+ 1 ConfirmSessionExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ConfirmSessionExtKt\n*L\n57#1:169\n67#1:171,2\n83#1:181,2\n57#1:184\n156#1:196\n157#1:197,2\n156#1:199\n64#1:170\n82#1:173\n82#1:183\n121#1:185\n129#1:186,8\n130#1:194,2\n83#1:174\n83#1:175,6\n*E\n"})
public final class ConfirmSessionExtKt {
    private static final List<g> buildSummaryModels(ConfirmSession confirmSession, AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, boolean z, boolean z2, boolean z3) {
        AddOnUiBuilder addOnUiBuilder = new AddOnUiBuilder();
        if (z2) {
            addOnUiBuilder.addHeader(addOnSummaryResourceWrapper.getAddOnHeaderTitle(confirmSession.getAddOnSelectionState().getTotalQuantity()), addOnSummaryResourceWrapper.getConfirmAddOnHeaderSubtitle());
        }
        for (Map.Entry<String, Map<String, Pair<Integer, Currency>>> entry : confirmSession.getAddOnSelectionState().getSelectedAddOnMap().entrySet()) {
            String key = entry.getKey();
            Map<String, Pair<Integer, Currency>> value = entry.getValue();
            if (z) {
                addOnUiBuilder.addItemDivider();
            }
            AvailableAddOnGroup availableAddOnGroup = confirmSession.getAvailableAddOns().get(key);
            if (availableAddOnGroup != null) {
                AddOnGroup addOnGroup = availableAddOnGroup.getAddOnGroup();
                List<AddOnProduct> listSortedWith = CollectionsKt.sortedWith(availableAddOnGroup.getProducts().values(), new Comparator() { // from class: com.disney.wdpro.dine.mvvm.common.ext.ConfirmSessionExtKt$buildSummaryModels$lambda$0$0$0$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((AddOnProduct) t).getName(), ((AddOnProduct) t2).getName());
                    }
                });
                String str = "getName(...)";
                if (listSortedWith.size() == 1) {
                    for (Map.Entry<String, Pair<Integer, Currency>> entry2 : value.entrySet()) {
                        String key2 = entry2.getKey();
                        int iIntValue = ((Number) entry2.getValue().getFirst()).intValue();
                        Currency currency = confirmSession.getProductPriceMap().get(key2);
                        if (currency == null) {
                            currency = new Currency(0);
                        }
                        Currency currency2 = currency;
                        String name = addOnGroup.getName();
                        Intrinsics.checkNotNullExpressionValue(name, str);
                        AddOnUiBuilder.addSingleOptionProductHeader$default(addOnUiBuilder, name, z ? currency2.getTotalCurrencyFor(iIntValue) : null, z ? new AddOnSummaryProductHeaderDA.Editable(key) : null, iIntValue, currency2, null, null, null, 224, null);
                        str = str;
                    }
                } else {
                    String name2 = addOnGroup.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    addOnUiBuilder.addProductHeader(name2, z ? new AddOnSummaryProductHeaderDA.Editable(key) : null);
                    for (AddOnProduct addOnProduct : listSortedWith) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, Pair<Integer, Currency>> entry3 : value.entrySet()) {
                            if (Intrinsics.areEqual(entry3.getKey(), addOnProduct.getId())) {
                                linkedHashMap.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                            String str2 = (String) entry4.getKey();
                            int iIntValue2 = ((Number) ((Pair) entry4.getValue()).getFirst()).intValue();
                            Currency currency3 = confirmSession.getProductPriceMap().get(str2);
                            if (currency3 == null) {
                                currency3 = new Currency(0);
                            }
                            Currency currency4 = currency3;
                            AddOnProduct addOnProduct2 = availableAddOnGroup.getProducts().get(str2);
                            if (addOnProduct2 != null) {
                                String name3 = addOnProduct2.getName();
                                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                                AddOnUiBuilder.addProductOption$default(addOnUiBuilder, name3, currency4.getTotalCurrencyFor(iIntValue2), iIntValue2, currency4, null, 16, null);
                            }
                        }
                    }
                }
            }
        }
        if (z3) {
            AddOnUiBuilder.addFooter$default(addOnUiBuilder, confirmSession.getAddOnSelectionState().getTotalPrice(), null, 2, null);
        }
        return addOnUiBuilder.build();
    }

    public static final int calculateQuantity(int i, @Nullable Integer num) {
        return num != null ? i + num.intValue() : i;
    }

    @NotNull
    public static final List<g> toAddOnEditModels(@NotNull ConfirmSession confirmSession, @NotNull AddOnSummaryResourceWrapper addOnSummaryResourceWrapper) {
        Intrinsics.checkNotNullParameter(confirmSession, "<this>");
        Intrinsics.checkNotNullParameter(addOnSummaryResourceWrapper, "addOnSummaryResourceWrapper");
        return buildSummaryModels(confirmSession, addOnSummaryResourceWrapper, true, false, false);
    }

    @NotNull
    public static final Pair<String, List<g>> toAddOnSelectionModels(@NotNull ConfirmSession confirmSession, @NotNull String str, @NotNull AddOnSelectionDelta addOnSelectionDelta) {
        String descriptionTextOrEmpty;
        AddOnGroup addOnGroup;
        List listSortedWith;
        Pair<Integer, Currency> pair;
        Pair<Integer, Currency> pair2;
        Pair<Integer, Currency> pair3;
        Pair<Integer, Currency> pair4;
        Intrinsics.checkNotNullParameter(confirmSession, "<this>");
        Intrinsics.checkNotNullParameter(str, "groupId");
        Intrinsics.checkNotNullParameter(addOnSelectionDelta, "addOnSelectionDelta");
        ArrayList arrayList = new ArrayList();
        Map<String, Pair<Integer, Currency>> map = addOnSelectionDelta.getAddOnDeltaMap().get(str);
        AvailableAddOnGroup availableAddOnGroup = confirmSession.getAvailableAddOns().get(str);
        if (availableAddOnGroup == null || (addOnGroup = availableAddOnGroup.getAddOnGroup()) == null) {
            descriptionTextOrEmpty = "";
        } else {
            descriptionTextOrEmpty = AvailableAddOnGroupKt.getDescriptionTextOrEmpty(addOnGroup);
            List diningAddOnProducts = addOnGroup.getDiningAddOnProducts();
            if (diningAddOnProducts != null && (listSortedWith = CollectionsKt.sortedWith(diningAddOnProducts, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.common.ext.ConfirmSessionExtKt$toAddOnSelectionModels$lambda$0$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((AddOnProduct) t).getName(), ((AddOnProduct) t2).getName());
                }
            })) != null) {
                Integer num = null;
                int iIntValue = 0;
                if (listSortedWith.size() == 1) {
                    AddOnProduct addOnProduct = (AddOnProduct) listSortedWith.get(0);
                    Map<String, Pair<Integer, Currency>> map2 = confirmSession.getAddOnSelectionState().getSelectedAddOnMap().get(str);
                    if (map2 != null && (pair4 = map2.get(addOnProduct.getId())) != null) {
                        iIntValue = ((Number) pair4.getFirst()).intValue();
                    }
                    if (map != null && (pair3 = map.get(addOnProduct.getId())) != null) {
                        num = (Integer) pair3.getFirst();
                    }
                    int iCalculateQuantity = calculateQuantity(iIntValue, num);
                    Intrinsics.checkNotNull(addOnProduct);
                    arrayList.add(AddOnProductExtKt.toAddOnSelectionSingleOptionViewBinderModel(addOnProduct, str, iCalculateQuantity));
                } else {
                    List<AddOnProduct> list = listSortedWith;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (hashSet.add(Integer.valueOf(((AddOnProduct) obj).getPrice().getUnitPrice()))) {
                            arrayList2.add(obj);
                        }
                    }
                    boolean z = arrayList2.size() == 1;
                    for (AddOnProduct addOnProduct2 : list) {
                        Map<String, Pair<Integer, Currency>> map3 = confirmSession.getAddOnSelectionState().getSelectedAddOnMap().get(str);
                        int iCalculateQuantity2 = calculateQuantity((map3 == null || (pair2 = map3.get(addOnProduct2.getId())) == null) ? 0 : ((Number) pair2.getFirst()).intValue(), (map == null || (pair = map.get(addOnProduct2.getId())) == null) ? null : (Integer) pair.getFirst());
                        Intrinsics.checkNotNull(addOnProduct2);
                        arrayList.add(AddOnProductExtKt.toAddOnSelectionMultiOptionViewBinderModel(addOnProduct2, str, iCalculateQuantity2, z));
                    }
                }
            }
        }
        return TuplesKt.to(descriptionTextOrEmpty, arrayList);
    }

    @NotNull
    public static final List<g> toReviewConfirmModels(@NotNull ConfirmSession confirmSession, @NotNull AddOnSummaryResourceWrapper addOnSummaryResourceWrapper) {
        Intrinsics.checkNotNullParameter(confirmSession, "<this>");
        Intrinsics.checkNotNullParameter(addOnSummaryResourceWrapper, "addOnSummaryResourceWrapper");
        return buildSummaryModels(confirmSession, addOnSummaryResourceWrapper, false, true, true);
    }

    public static final void updateQuantitiesWith(@NotNull ConfirmSession confirmSession, @NotNull AddOnSelectionDelta addOnSelectionDelta) {
        Intrinsics.checkNotNullParameter(confirmSession, "<this>");
        Intrinsics.checkNotNullParameter(addOnSelectionDelta, "addOnSelectionDelta");
        for (Map.Entry<String, Map<String, Pair<Integer, Currency>>> entry : addOnSelectionDelta.getAddOnDeltaMap().entrySet()) {
            String key = entry.getKey();
            for (Map.Entry<String, Pair<Integer, Currency>> entry2 : entry.getValue().entrySet()) {
                String key2 = entry2.getKey();
                int iIntValue = ((Number) entry2.getValue().getFirst()).intValue();
                Currency currency = confirmSession.getProductPriceMap().get(key2);
                if (currency != null) {
                    if (iIntValue < 0) {
                        confirmSession.getAddOnSelectionState().remove(key, key2, currency, iIntValue * (-1));
                    } else {
                        confirmSession.getAddOnSelectionState().add(key, key2, currency, iIntValue);
                    }
                }
            }
        }
    }
}
