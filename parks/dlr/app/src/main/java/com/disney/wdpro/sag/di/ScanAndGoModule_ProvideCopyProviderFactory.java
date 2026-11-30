package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProviderImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoModule_ProvideCopyProviderFactory implements tk0.e<ScanAndGoCopyProvider> {
    private final j<ScanAndGoCopyProviderImpl> implProvider;
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvideCopyProviderFactory(ScanAndGoModule scanAndGoModule, j<ScanAndGoCopyProviderImpl> jVar) {
        this.module = scanAndGoModule;
        this.implProvider = jVar;
    }

    public static ScanAndGoModule_ProvideCopyProviderFactory create(ScanAndGoModule scanAndGoModule, j<ScanAndGoCopyProviderImpl> jVar) {
        return new ScanAndGoModule_ProvideCopyProviderFactory(scanAndGoModule, jVar);
    }

    public static ScanAndGoCopyProvider provideCopyProvider(ScanAndGoModule scanAndGoModule, ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return (ScanAndGoCopyProvider) i.e(scanAndGoModule.provideCopyProvider(scanAndGoCopyProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoCopyProvider m231get() {
        return provideCopyProvider(this.module, (ScanAndGoCopyProviderImpl) this.implProvider.get());
    }
}
