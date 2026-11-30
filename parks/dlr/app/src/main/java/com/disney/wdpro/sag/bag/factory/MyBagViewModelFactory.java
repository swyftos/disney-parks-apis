package com.disney.wdpro.sag.bag.factory;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.HeaderStoreImageWidgetDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH&J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/bag/factory/MyBagViewModelFactory;", "", "createRecyclerViewModels", "", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "store", "Lcom/disney/wdpro/facility/model/Facility;", "items", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "subtotal", "", "enableDiscountsInCart", "", "createNewBagItemViewModel", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", ScanAndGoApiPathConstants.PATH_ITEM, "createBagItemViewModels", "createHeaderStoreModel", "Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$Model;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface MyBagViewModelFactory {
    @NotNull
    List<MyBagItemDelegateAdapter.Model> createBagItemViewModels(@NotNull List<CartItemWithDiscounts> items);

    @NotNull
    HeaderStoreImageWidgetDelegateAdapter.Model createHeaderStoreModel(@NotNull Facility store);

    @NotNull
    MyBagItemDelegateAdapter.Model createNewBagItemViewModel(@NotNull CartItemWithDiscounts item);

    @NotNull
    List<ScanAndGoParcelableViewType> createRecyclerViewModels(@Nullable Facility store, @Nullable List<CartItemWithDiscounts> items, float subtotal, boolean enableDiscountsInCart);
}
