package com.disney.wdpro.sag.scanner.di;

import android.content.Context;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorderImpl;
import com.disney.wdpro.sag.scanner.camera.CameraManager;
import com.disney.wdpro.sag.scanner.decoder.DecoderActivityHandler;
import com.disney.wdpro.sag.scanner.view.ScannerFragment;
import com.disney.wdpro.sag.scanner.view.ScannerListener;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\r\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\b\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0007J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/scanner/di/ScannerModule;", "", "scannerFragment", "Lcom/disney/wdpro/sag/scanner/view/ScannerFragment;", "<init>", "(Lcom/disney/wdpro/sag/scanner/view/ScannerFragment;)V", "provideCameraManager", "Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "provideCameraManager$scan_and_go_lib_release", "provideDecoderHandler", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivityHandler;", "cameraManager", "provideNavigator", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "provideNavigator$scan_and_go_lib_release", "provideScanListener", "Lcom/disney/wdpro/sag/scanner/view/ScannerListener;", "provideShoppingBagEventRecorder", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "impl", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorderImpl;", "provideShoppingBagEventRecorder$scan_and_go_lib_release", "provideScannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorderImpl;", "providePriceCheckEventRecorder", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorderImpl;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScannerModule {
    public static final int $stable = 8;

    @NotNull
    private final ScannerFragment scannerFragment;

    public ScannerModule(@NotNull ScannerFragment scannerFragment) {
        Intrinsics.checkNotNullParameter(scannerFragment, "scannerFragment");
        this.scannerFragment = scannerFragment;
    }

    @NotNull
    public final CameraManager provideCameraManager$scan_and_go_lib_release() {
        Context contextRequireContext = this.scannerFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new CameraManager(contextRequireContext);
    }

    @NotNull
    public final DecoderActivityHandler provideDecoderHandler(@NotNull CameraManager cameraManager) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        return new DecoderActivityHandler(this.scannerFragment, null, cameraManager);
    }

    @NotNull
    public final NavigationProvider provideNavigator$scan_and_go_lib_release() {
        NavigationProvider activity = this.scannerFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.common.NavigationProvider");
        return activity;
    }

    @NotNull
    public final MobileCheckoutPriceCheckScannerEventRecorder providePriceCheckEventRecorder(@NotNull MobileCheckoutPriceCheckScannerEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ScannerListener provideScanListener() {
        try {
            return this.scannerFragment;
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("The activity where this fragment is attached must implement: " + ScannerListener.class.getSimpleName());
        }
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
