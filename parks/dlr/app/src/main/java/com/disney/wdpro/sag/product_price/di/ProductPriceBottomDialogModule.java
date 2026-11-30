package com.disney.wdpro.sag.product_price.di;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/product_price/di/ProductPriceBottomDialogModule;", "", "productPriceBottomDialogFragment", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment;", "<init>", "(Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment;)V", "provideNavigator", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator$scan_and_go_lib_release", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ProductPriceBottomDialogModule {
    public static final int $stable = 8;

    @NotNull
    private final ProductPriceBottomDialogFragment productPriceBottomDialogFragment;

    public ProductPriceBottomDialogModule(@NotNull ProductPriceBottomDialogFragment productPriceBottomDialogFragment) {
        Intrinsics.checkNotNullParameter(productPriceBottomDialogFragment, "productPriceBottomDialogFragment");
        this.productPriceBottomDialogFragment = productPriceBottomDialogFragment;
    }

    @NotNull
    public final NavigationProvider provideNavigator$scan_and_go_lib_release() {
        NavigationProvider activity = this.productPriceBottomDialogFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }
}
