package com.disney.wdpro.sag.manual_enter_barcode.di;

import com.disney.wdpro.sag.monitoring.manual_enter_code.MobileCheckoutManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.manual_enter_code.MobileCheckoutManualEnterCodeEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeModule_ProvideManualEnterCodeEventRecorderFactory implements e<MobileCheckoutManualEnterCodeEventRecorder> {
    private final j<MobileCheckoutManualEnterCodeEventRecorderImpl> implProvider;
    private final ManualEnterCodeModule module;

    private ManualEnterCodeModule_ProvideManualEnterCodeEventRecorderFactory(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutManualEnterCodeEventRecorderImpl> jVar) {
        this.module = manualEnterCodeModule;
        this.implProvider = jVar;
    }

    public static ManualEnterCodeModule_ProvideManualEnterCodeEventRecorderFactory create(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutManualEnterCodeEventRecorderImpl> jVar) {
        return new ManualEnterCodeModule_ProvideManualEnterCodeEventRecorderFactory(manualEnterCodeModule, jVar);
    }

    public static MobileCheckoutManualEnterCodeEventRecorder provideManualEnterCodeEventRecorder(ManualEnterCodeModule manualEnterCodeModule, MobileCheckoutManualEnterCodeEventRecorderImpl mobileCheckoutManualEnterCodeEventRecorderImpl) {
        return (MobileCheckoutManualEnterCodeEventRecorder) i.e(manualEnterCodeModule.provideManualEnterCodeEventRecorder(mobileCheckoutManualEnterCodeEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutManualEnterCodeEventRecorder m246get() {
        return provideManualEnterCodeEventRecorder(this.module, (MobileCheckoutManualEnterCodeEventRecorderImpl) this.implProvider.get());
    }
}
