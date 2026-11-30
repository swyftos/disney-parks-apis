package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapperImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoModule_ProvideEventRecordersResourceWrapperFactory implements tk0.e<MobileCheckoutEventRecorderResourceWrapper> {
    private final j<MobileCheckoutEventRecorderResourceWrapperImpl> implProvider;
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvideEventRecordersResourceWrapperFactory(ScanAndGoModule scanAndGoModule, j<MobileCheckoutEventRecorderResourceWrapperImpl> jVar) {
        this.module = scanAndGoModule;
        this.implProvider = jVar;
    }

    public static ScanAndGoModule_ProvideEventRecordersResourceWrapperFactory create(ScanAndGoModule scanAndGoModule, j<MobileCheckoutEventRecorderResourceWrapperImpl> jVar) {
        return new ScanAndGoModule_ProvideEventRecordersResourceWrapperFactory(scanAndGoModule, jVar);
    }

    public static MobileCheckoutEventRecorderResourceWrapper provideEventRecordersResourceWrapper(ScanAndGoModule scanAndGoModule, MobileCheckoutEventRecorderResourceWrapperImpl mobileCheckoutEventRecorderResourceWrapperImpl) {
        return (MobileCheckoutEventRecorderResourceWrapper) i.e(scanAndGoModule.provideEventRecordersResourceWrapper(mobileCheckoutEventRecorderResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutEventRecorderResourceWrapper m235get() {
        return provideEventRecordersResourceWrapper(this.module, (MobileCheckoutEventRecorderResourceWrapperImpl) this.implProvider.get());
    }
}
