package com.disney.wdpro.sag.bag.di;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.sag.bag.MyBagFragment;
import com.disney.wdpro.sag.bag.adapter.DisneyDiscountDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.DvicBannerDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.FeesDisclaimerDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.FooterBagDiscountsFaqDa;
import com.disney.wdpro.sag.bag.adapter.FooterCheckoutTotalWidgetDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.FooterProp65WarningDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.HeaderStoreImageWidgetDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent;
import com.disney.wdpro.sag.bag.factory.MyBagItemDelegateAdapterModelFactory;
import com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorderImpl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0001¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u001fH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b(\u0010)J\u0017\u00100\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b.\u0010/J\u0017\u00106\u001a\u0002032\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00102\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020<2\u0006\u00102\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/sag/bag/di/MyBagModule;", "", "Lcom/disney/wdpro/sag/bag/MyBagFragment;", "myBagFragment", "<init>", "(Lcom/disney/wdpro/sag/bag/MyBagFragment;)V", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter;", "myBagItemDelegateAdapter", "Lcom/disney/wdpro/commons/adapter/c;", "provideBagItemDelegateAdapter$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideBagItemDelegateAdapter", "provideFooterCheckoutTotalWidgetDelegateAdapter$scan_and_go_lib_release", "()Lcom/disney/wdpro/commons/adapter/c;", "provideFooterCheckoutTotalWidgetDelegateAdapter", "provideHeaderStoreImageDelegateAdapter$scan_and_go_lib_release", "provideHeaderStoreImageDelegateAdapter", "provideProp65WarningsDelegateAdapter$scan_and_go_lib_release", "provideProp65WarningsDelegateAdapter", "provideDisneyDiscountDelegateAdapter$scan_and_go_lib_release", "provideDisneyDiscountDelegateAdapter", "provideDiscountFaqLinkDelegateAdapter$scan_and_go_lib_release", "provideDiscountFaqLinkDelegateAdapter", "provideDvicBanner$scan_and_go_lib_release", "provideDvicBanner", "provideFeesDisclaimerDelegateAdapter$scan_and_go_lib_release", "provideFeesDisclaimerDelegateAdapter", "Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;", "provideOnBagAdapterEvent$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;", "provideOnBagAdapterEvent", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "provideAccessibilityItemFocusedEvent$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "provideAccessibilityItemFocusedEvent", "Landroidx/recyclerview/widget/LinearLayoutManager;", "provideLinearLayoutManager$scan_and_go_lib_release", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "provideLinearLayoutManager", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator", "Lcom/disney/wdpro/sag/bag/factory/MyBagItemDelegateAdapterModelFactory;", "bagViewTypeFactory", "Lcom/disney/wdpro/sag/bag/factory/MyBagViewModelFactory;", "provideBagViewTypeFactory$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/bag/factory/MyBagItemDelegateAdapterModelFactory;)Lcom/disney/wdpro/sag/bag/factory/MyBagViewModelFactory;", "provideBagViewTypeFactory", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl;", "impl", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "provideShoppingBagEventRecorder$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "provideShoppingBagEventRecorder", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "provideCheckoutEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "provideScannerEventRecorder", "(Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorderImpl;)Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "Lcom/disney/wdpro/sag/bag/MyBagFragment;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MyBagModule {

    @NotNull
    public static final String MY_BAG_ADAPTER_MAP = "MY_BAG_ADAPTER_MAP";

    @NotNull
    private final MyBagFragment myBagFragment;
    public static final int $stable = 8;

    public MyBagModule(@NotNull MyBagFragment myBagFragment) {
        Intrinsics.checkNotNullParameter(myBagFragment, "myBagFragment");
        this.myBagFragment = myBagFragment;
    }

    @NotNull
    public final OnAccessibilityItemFocusedEvent provideAccessibilityItemFocusedEvent$scan_and_go_lib_release() {
        return this.myBagFragment;
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideBagItemDelegateAdapter$scan_and_go_lib_release(@NotNull MyBagItemDelegateAdapter myBagItemDelegateAdapter) {
        Intrinsics.checkNotNullParameter(myBagItemDelegateAdapter, "myBagItemDelegateAdapter");
        return myBagItemDelegateAdapter;
    }

    @NotNull
    public final MyBagViewModelFactory provideBagViewTypeFactory$scan_and_go_lib_release(@NotNull MyBagItemDelegateAdapterModelFactory bagViewTypeFactory) {
        Intrinsics.checkNotNullParameter(bagViewTypeFactory, "bagViewTypeFactory");
        return bagViewTypeFactory;
    }

    @NotNull
    public final MobileCheckoutCheckoutEventRecorder provideCheckoutEventRecorder(@NotNull MobileCheckoutCheckoutEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDiscountFaqLinkDelegateAdapter$scan_and_go_lib_release() {
        return new FooterBagDiscountsFaqDa(this.myBagFragment);
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDisneyDiscountDelegateAdapter$scan_and_go_lib_release() {
        return new DisneyDiscountDelegateAdapter(this.myBagFragment);
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDvicBanner$scan_and_go_lib_release() {
        MyBagFragment myBagFragment = this.myBagFragment;
        return new DvicBannerDelegateAdapter(myBagFragment, myBagFragment);
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideFeesDisclaimerDelegateAdapter$scan_and_go_lib_release() {
        return new FeesDisclaimerDelegateAdapter();
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideFooterCheckoutTotalWidgetDelegateAdapter$scan_and_go_lib_release() {
        return new FooterCheckoutTotalWidgetDelegateAdapter(this.myBagFragment);
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideHeaderStoreImageDelegateAdapter$scan_and_go_lib_release() {
        return new HeaderStoreImageWidgetDelegateAdapter();
    }

    @NotNull
    public final LinearLayoutManager provideLinearLayoutManager$scan_and_go_lib_release() {
        return new LinearLayoutManager(this.myBagFragment.getContext());
    }

    @NotNull
    public final NavigationProvider provideNavigator$scan_and_go_lib_release() {
        NavigationProvider activity = this.myBagFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }

    @NotNull
    public final OnBagAdapterEvent provideOnBagAdapterEvent$scan_and_go_lib_release() {
        return this.myBagFragment;
    }

    @Named(MY_BAG_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideProp65WarningsDelegateAdapter$scan_and_go_lib_release() {
        return new FooterProp65WarningDelegateAdapter();
    }

    @NotNull
    public final MobileCheckoutScannerEventRecorder provideScannerEventRecorder(@NotNull MobileCheckoutScannerEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileCheckoutShoppingBagEventRecorder provideShoppingBagEventRecorder$scan_and_go_lib_release(@NotNull MobileCheckoutShoppingBagEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
