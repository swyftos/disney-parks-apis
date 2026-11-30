package com.disney.wdpro.sag.data.datasource.database.mapper;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.model.CartItem;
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

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0016J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapperImpl;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "<init>", "()V", "getCartItemsFromBagItems", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "bagItems", "Lcom/disney/wdpro/sag/data/model/BagItem;", "getCartItemsFromCartItemWithDiscounts", "cartItemsWithDiscounts", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBagItemMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BagItemMapper.kt\ncom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1563#2:47\n1634#2,3:48\n1563#2:51\n1634#2,3:52\n*S KotlinDebug\n*F\n+ 1 BagItemMapper.kt\ncom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapperImpl\n*L\n17#1:47\n17#1:48,3\n33#1:51\n33#1:52,3\n*E\n"})
public final class BagItemMapperImpl implements BagItemMapper {
    public static final int $stable = 0;

    @Inject
    public BagItemMapperImpl() {
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper
    @NotNull
    public List<CartItem> getCartItemsFromBagItems(@NotNull List<BagItem> bagItems) {
        Intrinsics.checkNotNullParameter(bagItems, "bagItems");
        List<BagItem> list = bagItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BagItem bagItem : list) {
            arrayList.add(new CartItem(bagItem.getId(), bagItem.getCost(), bagItem.getName(), bagItem.getSku(), bagItem.getImage(), bagItem.getFriendlyName(), bagItem.getQuantity(), bagItem.getMaxQuantity(), Boolean.valueOf(bagItem.getAlcohol()), bagItem.getProp65Warnings(), null, ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE, null));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper
    @NotNull
    public List<CartItem> getCartItemsFromCartItemWithDiscounts(@NotNull List<CartItemWithDiscounts> cartItemsWithDiscounts) {
        Intrinsics.checkNotNullParameter(cartItemsWithDiscounts, "cartItemsWithDiscounts");
        List<CartItemWithDiscounts> list = cartItemsWithDiscounts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CartItemWithDiscounts cartItemWithDiscounts : list) {
            arrayList.add(new CartItem(cartItemWithDiscounts.getId(), cartItemWithDiscounts.getCost(), cartItemWithDiscounts.getName(), cartItemWithDiscounts.getSku(), cartItemWithDiscounts.getImage(), cartItemWithDiscounts.getFriendlyName(), 0, cartItemWithDiscounts.getMaxQuantity(), Boolean.valueOf(cartItemWithDiscounts.getAlcohol()), cartItemWithDiscounts.getProp65Warnings(), null, 1088, null));
        }
        return arrayList;
    }
}
