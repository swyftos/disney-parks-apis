package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.checkout.PaymentWidgetHandler;
import jm0.i;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoModule_ProvidePaymentWidgetHandler$scan_and_go_lib_releaseFactory implements jm0.e<PaymentWidgetHandler> {
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvidePaymentWidgetHandler$scan_and_go_lib_releaseFactory(ScanAndGoModule scanAndGoModule) {
        this.module = scanAndGoModule;
    }

    public static ScanAndGoModule_ProvidePaymentWidgetHandler$scan_and_go_lib_releaseFactory create(ScanAndGoModule scanAndGoModule) {
        return new ScanAndGoModule_ProvidePaymentWidgetHandler$scan_and_go_lib_releaseFactory(scanAndGoModule);
    }

    public static PaymentWidgetHandler providePaymentWidgetHandler$scan_and_go_lib_release(ScanAndGoModule scanAndGoModule) {
        return (PaymentWidgetHandler) i.e(scanAndGoModule.providePaymentWidgetHandler$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentWidgetHandler m138get() {
        return providePaymentWidgetHandler$scan_and_go_lib_release(this.module);
    }
}
