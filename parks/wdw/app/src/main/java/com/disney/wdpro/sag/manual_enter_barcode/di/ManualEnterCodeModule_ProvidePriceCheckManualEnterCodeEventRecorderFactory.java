package com.disney.wdpro.sag.manual_enter_barcode.di;

import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ManualEnterCodeModule_ProvidePriceCheckManualEnterCodeEventRecorderFactory implements e<MobileCheckoutPriceCheckManualEnterCodeEventRecorder> {
    private final j<MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl> implProvider;
    private final ManualEnterCodeModule module;

    private ManualEnterCodeModule_ProvidePriceCheckManualEnterCodeEventRecorderFactory(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl> jVar) {
        this.module = manualEnterCodeModule;
        this.implProvider = jVar;
    }

    public static ManualEnterCodeModule_ProvidePriceCheckManualEnterCodeEventRecorderFactory create(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl> jVar) {
        return new ManualEnterCodeModule_ProvidePriceCheckManualEnterCodeEventRecorderFactory(manualEnterCodeModule, jVar);
    }

    public static MobileCheckoutPriceCheckManualEnterCodeEventRecorder providePriceCheckManualEnterCodeEventRecorder(ManualEnterCodeModule manualEnterCodeModule, MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl mobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl) {
        return (MobileCheckoutPriceCheckManualEnterCodeEventRecorder) i.e(manualEnterCodeModule.providePriceCheckManualEnterCodeEventRecorder(mobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPriceCheckManualEnterCodeEventRecorder m150get() {
        return providePriceCheckManualEnterCodeEventRecorder(this.module, (MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl) this.implProvider.get());
    }
}
