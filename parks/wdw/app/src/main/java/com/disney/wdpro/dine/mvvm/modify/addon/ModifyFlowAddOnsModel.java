package com.disney.wdpro.dine.mvvm.modify.addon;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.common.adapter.AddOnUiBuilder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnNotSoFastTitleViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityResources;
import com.disney.wdpro.dinecheckin.services.checkin.model.CurrencyExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ParcelExtKt;
import com.disney.wdpro.service.business.dining.DineAvailabilityOffer;
import com.disney.wdpro.service.business.dining.Warning;
import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.utils.Currency;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 G2\u00020\u0001:\u0001GB5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0010\u0007\u001a\u00060\u0005R\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J[\u0010\u001f\u001a\u00020\u001e2\u0010\u0010\u0012\u001a\f\u0018\u00010\u0011R\u00060\u0005R\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00022\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020)0\u00022\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u00101J-\u00105\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u000204030\u00022\u0006\u00102\u001a\u00020\u001c¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\b¢\u0006\u0004\b7\u00108R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010\u0007\u001a\u00060\u0005R\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010AR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "", "", "unavailableAddOns", "Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns;", "Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation;", "existingAddOns", "Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;", "diningItemAddOns", "Lcom/disney/wdpro/service/model/dining/DiningOrderItem;", "diningOrderItem", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns;Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;Lcom/disney/wdpro/service/model/dining/DiningOrderItem;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns$Product;", "existingAddOnProduct", "Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns$Product;", "diningItemAddOn", "Lcom/disney/wdpro/service/model/dining/AddOnGroup;", "diningAddOnGroup", "Lcom/disney/wdpro/service/model/dining/AddOnProduct;", "diningAddOnProduct", "", "Lcom/disney/wdpro/dine/mvvm/common/adapter/AddOnUiBuilder;", "modelMap", "", "showItemPrices", "", "addProductToModelMap", "(Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns$Product;Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns$Product;Lcom/disney/wdpro/service/model/dining/AddOnGroup;Lcom/disney/wdpro/service/model/dining/AddOnProduct;Ljava/util/Map;Z)V", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityResources;", "modifyReservationActivityResources", "Lcom/disney/wdpro/commons/adapter/g;", "toNotSoFastUiModels", "(Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityResources;)Ljava/util/List;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "resourceWrapper", "toModifyConfirmUiModels", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;)Ljava/util/List;", "isWarningTimeFrame", "()Z", "justAvailableAddOns", "Lkotlin/Triple;", "Lcom/disney/wdpro/service/utils/Currency;", "toAnalyticsProductList", "(Z)Ljava/util/List;", "toDiningItemAddOns", "()Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;", "Ljava/util/List;", "getUnavailableAddOns", "()Ljava/util/List;", "setUnavailableAddOns", "(Ljava/util/List;)V", "Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns;", "getExistingAddOns", "()Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns;", "Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;", "Lcom/disney/wdpro/service/model/dining/DiningOrderItem;", "getDiningOrderItem", "()Lcom/disney/wdpro/service/model/dining/DiningOrderItem;", "setDiningOrderItem", "(Lcom/disney/wdpro/service/model/dining/DiningOrderItem;)V", "CREATOR", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyFlowAddOnsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyFlowAddOnsModel.kt\ncom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,269:1\n1068#2:270\n1915#2:271\n1915#2:272\n1915#2,2:273\n1916#2:275\n1916#2:276\n1068#2:281\n1915#2:282\n1068#2:283\n1915#2,2:284\n1916#2:286\n1068#2:289\n1915#2:290\n1068#2:291\n1915#2,2:292\n1916#2:294\n1068#2:295\n1915#2:296\n777#2:297\n873#2,2:298\n1915#2:300\n1915#2,2:301\n1916#2:303\n1916#2:304\n1915#2:305\n1915#2,2:306\n1916#2:308\n221#3,2:277\n221#3,2:279\n221#3,2:287\n221#3,2:309\n*S KotlinDebug\n*F\n+ 1 ModifyFlowAddOnsModel.kt\ncom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel\n*L\n66#1:270\n66#1:271\n67#1:272\n68#1:273,2\n67#1:275\n66#1:276\n113#1:281\n113#1:282\n114#1:283\n114#1:284,2\n113#1:286\n203#1:289\n203#1:290\n204#1:291\n204#1:292,2\n203#1:294\n214#1:295\n214#1:296\n216#1:297\n216#1:298,2\n217#1:300\n218#1:301,2\n217#1:303\n214#1:304\n236#1:305\n237#1:306,2\n236#1:308\n91#1:277,2\n98#1:279,2\n128#1:287,2\n253#1:309,2\n*E\n"})
public final class ModifyFlowAddOnsModel implements KParcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final DiningItemAddOns diningItemAddOns;

    @Nullable
    private DiningOrderItem diningOrderItem;

    @NotNull
    private final DineAvailabilityOffer.ExistingDiningReservation.AddOns existingAddOns;

    @NotNull
    private List<String> unavailableAddOns;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ModifyFlowAddOnsModel> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ModifyFlowAddOnsModel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ModifyFlowAddOnsModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ModifyFlowAddOnsModel[] newArray(int size) {
            return new ModifyFlowAddOnsModel[size];
        }
    }

    public ModifyFlowAddOnsModel(@NotNull List<String> list, @NotNull DineAvailabilityOffer.ExistingDiningReservation.AddOns addOns, @Nullable DiningItemAddOns diningItemAddOns, @Nullable DiningOrderItem diningOrderItem) {
        Intrinsics.checkNotNullParameter(list, "unavailableAddOns");
        Intrinsics.checkNotNullParameter(addOns, "existingAddOns");
        this.unavailableAddOns = list;
        this.existingAddOns = addOns;
        this.diningItemAddOns = diningItemAddOns;
        this.diningOrderItem = diningOrderItem;
    }

    private final void addProductToModelMap(DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product existingAddOnProduct, DiningItemAddOns.Product diningItemAddOn, AddOnGroup diningAddOnGroup, AddOnProduct diningAddOnProduct, Map<String, AddOnUiBuilder> modelMap, boolean showItemPrices) {
        String name;
        int quantity;
        String name2;
        Currency currency = new Currency(0);
        if (existingAddOnProduct != null) {
            String groupName = existingAddOnProduct.getGroupName();
            Intrinsics.checkNotNullExpressionValue(groupName, "getGroupName(...)");
            name2 = existingAddOnProduct.getAddOnName();
            Intrinsics.checkNotNullExpressionValue(name2, "getAddOnName(...)");
            Integer unitPrice = existingAddOnProduct.getUnitPrice();
            Intrinsics.checkNotNullExpressionValue(unitPrice, "getUnitPrice(...)");
            Currency currency2 = new Currency(unitPrice.intValue());
            Integer quantity2 = existingAddOnProduct.getQuantity();
            Intrinsics.checkNotNullExpressionValue(quantity2, "getQuantity(...)");
            quantity = quantity2.intValue();
            name = groupName;
            currency = currency2;
        } else {
            name = "";
            quantity = 0;
            name2 = "";
        }
        if (diningItemAddOn != null) {
            currency = diningItemAddOn.getUnitPrice();
            Intrinsics.checkNotNullExpressionValue(currency, "getUnitPrice(...)");
            quantity = diningItemAddOn.getQuantity();
        }
        if (diningAddOnGroup != null) {
            name = diningAddOnGroup.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        }
        String str = name;
        if (diningAddOnProduct != null) {
            name2 = diningAddOnProduct.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            currency = new Currency(diningAddOnProduct.getPrice().getUnitPrice());
            quantity = diningAddOnProduct.getQuantity();
        }
        Currency currency3 = currency;
        String str2 = name2;
        int i = quantity;
        if (currency3.getCents() <= 0 || str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        if (Intrinsics.areEqual(str, str2)) {
            AddOnUiBuilder addOnUiBuilder = new AddOnUiBuilder();
            AddOnUiBuilder.addSingleOptionProductHeader$default(addOnUiBuilder, str, showItemPrices ? currency3.getTotalCurrencyFor(i) : null, null, i, currency3, null, null, null, 228, null);
            modelMap.put(str, addOnUiBuilder);
            return;
        }
        if (!modelMap.containsKey(str)) {
            AddOnUiBuilder addOnUiBuilder2 = new AddOnUiBuilder();
            AddOnUiBuilder.addProductHeader$default(addOnUiBuilder2, str, null, 2, null);
            modelMap.put(str, addOnUiBuilder2);
        }
        AddOnUiBuilder addOnUiBuilder3 = modelMap.get(str);
        if (addOnUiBuilder3 != null) {
            AddOnUiBuilder.addProductOption$default(addOnUiBuilder3, str2, showItemPrices ? currency3.getTotalCurrencyFor(i) : null, i, currency3, null, 16, null);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final DiningOrderItem getDiningOrderItem() {
        return this.diningOrderItem;
    }

    @NotNull
    public final DineAvailabilityOffer.ExistingDiningReservation.AddOns getExistingAddOns() {
        return this.existingAddOns;
    }

    @NotNull
    public final List<String> getUnavailableAddOns() {
        return this.unavailableAddOns;
    }

    public final boolean isWarningTimeFrame() {
        return this.existingAddOns.getWarning() == Warning.TIME_RULE;
    }

    public final void setDiningOrderItem(@Nullable DiningOrderItem diningOrderItem) {
        this.diningOrderItem = diningOrderItem;
    }

    public final void setUnavailableAddOns(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.unavailableAddOns = list;
    }

    @NotNull
    public final List<Triple<String, Integer, Currency>> toAnalyticsProductList(boolean justAvailableAddOns) {
        int iIntValue;
        List listSortedWith;
        List<AddOnProduct> listSortedWith2;
        ArrayList arrayList = new ArrayList();
        DiningOrderItem diningOrderItem = this.diningOrderItem;
        if (diningOrderItem != null) {
            Intrinsics.checkNotNull(diningOrderItem);
            List diningAddOnGroups = diningOrderItem.getDiningAddOnGroups();
            if (diningAddOnGroups != null && (listSortedWith = CollectionsKt.sortedWith(diningAddOnGroups, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel$toAnalyticsProductList$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((AddOnGroup) t).getName(), ((AddOnGroup) t2).getName());
                }
            })) != null) {
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    List diningAddOnProducts = ((AddOnGroup) it.next()).getDiningAddOnProducts();
                    if (diningAddOnProducts != null && (listSortedWith2 = CollectionsKt.sortedWith(diningAddOnProducts, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel$toAnalyticsProductList$lambda$1$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((AddOnProduct) t).getName(), ((AddOnProduct) t2).getName());
                        }
                    })) != null) {
                        for (AddOnProduct addOnProduct : listSortedWith2) {
                            if (addOnProduct.getQuantity() > 0 && (!justAvailableAddOns || !this.unavailableAddOns.contains(addOnProduct.getId()))) {
                                arrayList.add(new Triple(addOnProduct.getId(), Integer.valueOf(addOnProduct.getQuantity()), new Currency(addOnProduct.getPrice().getUnitPrice() * addOnProduct.getQuantity())));
                            }
                        }
                    }
                }
            }
        } else {
            List products = this.existingAddOns.getProducts();
            Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
            for (DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product product : CollectionsKt.sortedWith(products, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel$toAnalyticsProductList$$inlined$sortedBy$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product) t).getAddOnName(), ((DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product) t2).getAddOnName());
                }
            })) {
                DiningItemAddOns diningItemAddOns = this.diningItemAddOns;
                if (diningItemAddOns != null) {
                    List groups = diningItemAddOns.getGroups();
                    Intrinsics.checkNotNullExpressionValue(groups, "getGroups(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : groups) {
                        if (!justAvailableAddOns || !this.unavailableAddOns.contains(product.getId())) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        List<DiningItemAddOns.Product> items = ((DiningItemAddOns.Group) it2.next()).getItems();
                        if (items != null) {
                            for (DiningItemAddOns.Product product2 : items) {
                                if (Intrinsics.areEqual(product.getAddOnName(), product2.getDescription())) {
                                    Currency unitPrice = product2.getUnitPrice();
                                    if (unitPrice != null) {
                                        int cents = unitPrice.getCents();
                                        Integer quantity = product.getQuantity();
                                        Intrinsics.checkNotNullExpressionValue(quantity, "getQuantity(...)");
                                        iIntValue = cents * quantity.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    arrayList.add(new Triple(product.getId(), product.getQuantity(), new Currency(iIntValue)));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final DiningItemAddOns toDiningItemAddOns() {
        List<AddOnGroup> diningAddOnGroups;
        int quantity = 0;
        Currency currency = new Currency(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DiningOrderItem diningOrderItem = this.diningOrderItem;
        if (diningOrderItem != null && (diningAddOnGroups = diningOrderItem.getDiningAddOnGroups()) != null) {
            for (AddOnGroup addOnGroup : diningAddOnGroups) {
                List<AddOnProduct> diningAddOnProducts = addOnGroup.getDiningAddOnProducts();
                if (diningAddOnProducts != null) {
                    for (AddOnProduct addOnProduct : diningAddOnProducts) {
                        if (addOnProduct.getQuantity() > 0 && !this.unavailableAddOns.contains(addOnProduct.getId())) {
                            Currency currency2 = new Currency(addOnProduct.getPrice().getUnitPrice());
                            if (!linkedHashMap.containsKey(addOnGroup.getName())) {
                                linkedHashMap.put(addOnGroup.getName(), new ArrayList());
                            }
                            List list = (List) linkedHashMap.get(addOnGroup.getName());
                            if (list != null) {
                                list.add(new DiningItemAddOns.Product(addOnProduct.getQuantity(), currency2.getDollarAmount(), addOnProduct.getName()));
                            }
                            quantity += addOnProduct.getQuantity();
                            CurrencyExtensionsKt.plusAssign(currency, new Currency(currency2.getCents() * addOnProduct.getQuantity()));
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            arrayList.add(new DiningItemAddOns.Group(str, str, (List) entry.getValue()));
        }
        return new DiningItemAddOns(arrayList, new DiningItemAddOns.Total(currency.getDollarAmount(), quantity));
    }

    @NotNull
    public final List<g> toModifyConfirmUiModels(@NotNull AddOnSummaryResourceWrapper resourceWrapper) {
        List diningAddOnGroups;
        List<AddOnGroup> listSortedWith;
        List<AddOnProduct> listSortedWith2;
        Intrinsics.checkNotNullParameter(resourceWrapper, "resourceWrapper");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        Currency currency = new Currency(0);
        DiningOrderItem diningOrderItem = this.diningOrderItem;
        if (diningOrderItem != null && (diningAddOnGroups = diningOrderItem.getDiningAddOnGroups()) != null && (listSortedWith = CollectionsKt.sortedWith(diningAddOnGroups, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel$toModifyConfirmUiModels$lambda$0$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((AddOnGroup) t).getName(), ((AddOnGroup) t2).getName());
            }
        })) != null) {
            for (AddOnGroup addOnGroup : listSortedWith) {
                List diningAddOnProducts = addOnGroup.getDiningAddOnProducts();
                if (diningAddOnProducts != null && (listSortedWith2 = CollectionsKt.sortedWith(diningAddOnProducts, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel$toModifyConfirmUiModels$lambda$0$1$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((AddOnProduct) t).getName(), ((AddOnProduct) t2).getName());
                    }
                })) != null) {
                    int quantity = i;
                    for (AddOnProduct addOnProduct : listSortedWith2) {
                        if (addOnProduct.getQuantity() > 0 && !this.unavailableAddOns.contains(addOnProduct.getId())) {
                            Currency currency2 = new Currency(addOnProduct.getPrice().getUnitPrice() * addOnProduct.getQuantity());
                            addProductToModelMap(null, null, addOnGroup, addOnProduct, linkedHashMap, true);
                            quantity += addOnProduct.getQuantity();
                            CurrencyExtensionsKt.plusAssign(currency, currency2);
                        }
                    }
                    i = quantity;
                }
            }
        }
        if (!linkedHashMap.isEmpty()) {
            AddOnUiBuilder addOnUiBuilder = new AddOnUiBuilder();
            addOnUiBuilder.addHeader(resourceWrapper.getAddOnHeaderTitle(i), resourceWrapper.getConfirmAddOnHeaderSubtitle());
            Iterator<Map.Entry<String, AddOnUiBuilder>> it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                addOnUiBuilder.addModelsFromBuilder(it.next().getValue());
            }
            AddOnUiBuilder.addFooter$default(addOnUiBuilder, currency, null, 2, null);
            arrayList.addAll(addOnUiBuilder.build());
        }
        return arrayList;
    }

    @NotNull
    public final List<g> toNotSoFastUiModels(@NotNull ModifyReservationActivityResources modifyReservationActivityResources) {
        List groups;
        LinkedHashMap linkedHashMap;
        ModifyFlowAddOnsModel modifyFlowAddOnsModel = this;
        Intrinsics.checkNotNullParameter(modifyReservationActivityResources, "modifyReservationActivityResources");
        EmptyViewBinder.Model model = new EmptyViewBinder.Model(modifyReservationActivityResources.getEmptySpaceHeight());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        List products = modifyFlowAddOnsModel.existingAddOns.getProducts();
        Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
        int i = 0;
        int i2 = 0;
        for (DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product product : CollectionsKt.sortedWith(products, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel$toNotSoFastUiModels$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product) t).getAddOnName(), ((DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product) t2).getAddOnName());
            }
        })) {
            DiningItemAddOns diningItemAddOns = modifyFlowAddOnsModel.diningItemAddOns;
            if (diningItemAddOns != null && (groups = diningItemAddOns.getGroups()) != null) {
                Iterator it = groups.iterator();
                while (it.hasNext()) {
                    List<DiningItemAddOns.Product> items = ((DiningItemAddOns.Group) it.next()).getItems();
                    if (items != null) {
                        int quantity = i;
                        int quantity2 = i2;
                        for (DiningItemAddOns.Product product2 : items) {
                            if (Intrinsics.areEqual(product.getAddOnName(), product2.getDescription())) {
                                if (modifyFlowAddOnsModel.unavailableAddOns.contains(product.getId())) {
                                    DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product product3 = product;
                                    modifyFlowAddOnsModel.addProductToModelMap(product3, product2, null, null, linkedHashMap2, false);
                                    quantity += product2.getQuantity();
                                    modifyFlowAddOnsModel = this;
                                    product = product3;
                                } else {
                                    DineAvailabilityOffer.ExistingDiningReservation.AddOns.Product product4 = product;
                                    linkedHashMap2 = linkedHashMap2;
                                    modifyFlowAddOnsModel = this;
                                    linkedHashMap = linkedHashMap3;
                                    modifyFlowAddOnsModel.addProductToModelMap(product4, product2, null, null, linkedHashMap, false);
                                    product = product4;
                                    quantity2 += product2.getQuantity();
                                }
                                linkedHashMap3 = linkedHashMap;
                                linkedHashMap2 = linkedHashMap2;
                            }
                            linkedHashMap = linkedHashMap3;
                            linkedHashMap3 = linkedHashMap;
                            linkedHashMap2 = linkedHashMap2;
                        }
                        i = quantity;
                        i2 = quantity2;
                    }
                    linkedHashMap3 = linkedHashMap3;
                    linkedHashMap2 = linkedHashMap2;
                }
            }
            linkedHashMap3 = linkedHashMap3;
            linkedHashMap2 = linkedHashMap2;
        }
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        LinkedHashMap linkedHashMap5 = linkedHashMap3;
        AddOnUiBuilder addOnUiBuilder = new AddOnUiBuilder();
        addOnUiBuilder.addRecyclerViewType(new AddOnNotSoFastTitleViewBinder.Model(modifyFlowAddOnsModel.existingAddOns.getWarning() == Warning.INELIGIBLE ? modifyReservationActivityResources.getWarningMealPeriodRuleTitle() : modifyReservationActivityResources.getWarningSameDayRuleTitle(), modifyReservationActivityResources.getWarningPrefix()));
        if (!linkedHashMap4.isEmpty()) {
            AddOnUiBuilder.addHeader$default(addOnUiBuilder, modifyReservationActivityResources.getUnavailableAddOnsHeader(i), null, 2, null);
            Iterator<Map.Entry<String, AddOnUiBuilder>> it2 = linkedHashMap4.entrySet().iterator();
            while (it2.hasNext()) {
                addOnUiBuilder.addModelsFromBuilder(it2.next().getValue());
            }
            addOnUiBuilder.addRecyclerViewType(model);
        }
        if (!linkedHashMap5.isEmpty()) {
            AddOnUiBuilder.addHeader$default(addOnUiBuilder, modifyReservationActivityResources.getAvailableAddOnsHeader(i2), null, 2, null);
            Iterator<Map.Entry<String, AddOnUiBuilder>> it3 = linkedHashMap5.entrySet().iterator();
            while (it3.hasNext()) {
                addOnUiBuilder.addModelsFromBuilder(it3.next().getValue());
            }
            addOnUiBuilder.addRecyclerViewType(model);
        }
        return addOnUiBuilder.build();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeStringList(this.unavailableAddOns);
        parcel.writeSerializable(this.existingAddOns);
        parcel.writeSerializable(this.diningItemAddOns);
        parcel.writeSerializable(this.diningOrderItem);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ModifyFlowAddOnsModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        List<String> stringList = ParcelExtKt.readStringList(parcel);
        DineAvailabilityOffer.ExistingDiningReservation.AddOns serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.service.business.dining.DineAvailabilityOffer.ExistingDiningReservation.AddOns");
        DineAvailabilityOffer.ExistingDiningReservation.AddOns addOns = serializable;
        DiningItemAddOns serializable2 = parcel.readSerializable();
        DiningItemAddOns diningItemAddOns = serializable2 instanceof DiningItemAddOns ? serializable2 : null;
        Serializable serializable3 = parcel.readSerializable();
        this(stringList, addOns, diningItemAddOns, serializable3 instanceof DiningOrderItem ? (DiningOrderItem) serializable3 : null);
    }
}
