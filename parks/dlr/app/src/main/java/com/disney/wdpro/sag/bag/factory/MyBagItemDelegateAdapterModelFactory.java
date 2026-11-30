package com.disney.wdpro.sag.bag.factory;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.DisneyDiscountDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.FooterCheckoutTotalWidgetDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.HeaderStoreImageWidgetDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/bag/factory/MyBagItemDelegateAdapterModelFactory;", "Lcom/disney/wdpro/sag/bag/factory/MyBagViewModelFactory;", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "<init>", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "createRecyclerViewModels", "", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "store", "Lcom/disney/wdpro/facility/model/Facility;", "items", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "subtotal", "", "enableDiscountsInCart", "", "createNewBagItemViewModel", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", ScanAndGoApiPathConstants.PATH_ITEM, "createBagItemViewModels", "createHeaderStoreModel", "Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$Model;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyBagItemDelegateAdapterModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagItemDelegateAdapterModelFactory.kt\ncom/disney/wdpro/sag/bag/factory/MyBagItemDelegateAdapterModelFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1#2:98\n1563#3:99\n1634#3,3:100\n1563#3:103\n1634#3,3:104\n*S KotlinDebug\n*F\n+ 1 MyBagItemDelegateAdapterModelFactory.kt\ncom/disney/wdpro/sag/bag/factory/MyBagItemDelegateAdapterModelFactory\n*L\n28#1:99\n28#1:100,3\n59#1:103\n59#1:104,3\n*E\n"})
public final class MyBagItemDelegateAdapterModelFactory implements MyBagViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @Inject
    public MyBagItemDelegateAdapterModelFactory(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.copyProvider = scanAndGoCopyProvider;
    }

    @Override // com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory
    @NotNull
    public List<MyBagItemDelegateAdapter.Model> createBagItemViewModels(@NotNull List<CartItemWithDiscounts> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<CartItemWithDiscounts> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CartItemWithDiscounts cartItemWithDiscounts : list) {
            String id = cartItemWithDiscounts.getId();
            String sku = cartItemWithDiscounts.getSku();
            String name = cartItemWithDiscounts.getName();
            float cost = cartItemWithDiscounts.getCost();
            float total = cartItemWithDiscounts.getTotal();
            int quantity = cartItemWithDiscounts.getQuantity();
            Integer maxQuantity = cartItemWithDiscounts.getMaxQuantity();
            String uuid = cartItemWithDiscounts.getUuid();
            String image = cartItemWithDiscounts.getImage();
            List<Prop65Warning> prop65Warnings = cartItemWithDiscounts.getProp65Warnings();
            if (prop65Warnings == null) {
                prop65Warnings = CollectionsKt.emptyList();
            }
            arrayList.add(new MyBagItemDelegateAdapter.Model(id, sku, name, cost, total, quantity, maxQuantity, uuid, image, prop65Warnings, null, cartItemWithDiscounts.getDiscounts(), ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE, null));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory
    @NotNull
    public HeaderStoreImageWidgetDelegateAdapter.Model createHeaderStoreModel(@NotNull Facility store) {
        Intrinsics.checkNotNullParameter(store, "store");
        String ancestorName = FacilityExtensionsKt.getAncestorName(store);
        String name = store.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String ancestorLand = store.getAncestorLand();
        if (ancestorLand == null) {
            ancestorLand = "";
        }
        return new HeaderStoreImageWidgetDelegateAdapter.Model(name, ancestorLand, ancestorName);
    }

    @Override // com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory
    @NotNull
    public MyBagItemDelegateAdapter.Model createNewBagItemViewModel(@NotNull CartItemWithDiscounts item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        String id = item.getId();
        String sku = item.getSku();
        String name = item.getName();
        float cost = item.getCost();
        float total = item.getTotal();
        int quantity = item.getQuantity();
        Integer maxQuantity = item.getMaxQuantity();
        String uuid = item.getUuid();
        String image = item.getImage();
        List<Prop65Warning> prop65Warnings = item.getProp65Warnings();
        if (prop65Warnings == null) {
            prop65Warnings = CollectionsKt.emptyList();
        }
        return new MyBagItemDelegateAdapter.Model(id, sku, name, cost, total, quantity, maxQuantity, uuid, image, prop65Warnings, null, item.getDiscounts(), ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE, null);
    }

    @Override // com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory
    @NotNull
    public List<ScanAndGoParcelableViewType> createRecyclerViewModels(@Nullable Facility store, @Nullable List<CartItemWithDiscounts> items, float subtotal, boolean enableDiscountsInCart) {
        ArrayList arrayList = new ArrayList();
        if (store != null) {
            arrayList.add(createHeaderStoreModel(store));
        }
        List<CartItemWithDiscounts> list = items;
        if (list != null && !list.isEmpty()) {
            List<CartItemWithDiscounts> list2 = items;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(createNewBagItemViewModel((CartItemWithDiscounts) it.next()));
            }
            arrayList.addAll(arrayList2);
        }
        if (!enableDiscountsInCart) {
            arrayList.add(new DisneyDiscountDelegateAdapter.Model(null, this.copyProvider.getBagDiscountsWillBeShownAtCheckout(), 1, null));
        }
        arrayList.add(new FooterCheckoutTotalWidgetDelegateAdapter.Model(subtotal, subtotal > 0.0f, this.copyProvider.getBagSubtotal(), this.copyProvider.getBagScanCTA(), this.copyProvider.getBagCheckout()));
        return CollectionsKt.toList(arrayList);
    }
}
