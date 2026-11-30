package com.disney.wdpro.sag.manual_enter_barcode.di;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeFragment;
import com.disney.wdpro.sag.monitoring.manual_enter_code.MobileCheckoutManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.manual_enter_code.MobileCheckoutManualEnterCodeEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorderImpl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0019H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/di/ManualEnterCodeModule;", "", "manualEnterCodeFragment", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeFragment;", "<init>", "(Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeFragment;)V", "provideNavigator", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator$scan_and_go_lib_release", "provideShoppingBagEventRecorder", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "impl", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl;", "provideShoppingBagEventRecorder$scan_and_go_lib_release", "providePriceCheckEventRecorder", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorderImpl;", "provideManualEnterCodeEventRecorder", "Lcom/disney/wdpro/sag/monitoring/manual_enter_code/MobileCheckoutManualEnterCodeEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/manual_enter_code/MobileCheckoutManualEnterCodeEventRecorderImpl;", "providePriceCheckManualEnterCodeEventRecorder", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl;", "provideScannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorderImpl;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ManualEnterCodeModule {
    public static final int $stable = 8;

    @NotNull
    private final ManualEnterCodeFragment manualEnterCodeFragment;

    public ManualEnterCodeModule(@NotNull ManualEnterCodeFragment manualEnterCodeFragment) {
        Intrinsics.checkNotNullParameter(manualEnterCodeFragment, "manualEnterCodeFragment");
        this.manualEnterCodeFragment = manualEnterCodeFragment;
    }

    @NotNull
    public final MobileCheckoutManualEnterCodeEventRecorder provideManualEnterCodeEventRecorder(@NotNull MobileCheckoutManualEnterCodeEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NavigationProvider provideNavigator$scan_and_go_lib_release() {
        NavigationProvider activity = this.manualEnterCodeFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }

    @NotNull
    public final MobileCheckoutPriceCheckScannerEventRecorder providePriceCheckEventRecorder(@NotNull MobileCheckoutPriceCheckScannerEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileCheckoutPriceCheckManualEnterCodeEventRecorder providePriceCheckManualEnterCodeEventRecorder(@NotNull MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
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
