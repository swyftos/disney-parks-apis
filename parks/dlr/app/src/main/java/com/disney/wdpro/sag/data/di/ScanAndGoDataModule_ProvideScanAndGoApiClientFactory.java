package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideScanAndGoApiClientFactory implements e<ScanAndGoApiClient> {
    private final ScanAndGoDataModule module;
    private final j<ScanAndGoScanAndGoApiClientImpl> scanAndGoApiClientImplProvider;

    private ScanAndGoDataModule_ProvideScanAndGoApiClientFactory(ScanAndGoDataModule scanAndGoDataModule, j<ScanAndGoScanAndGoApiClientImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.scanAndGoApiClientImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideScanAndGoApiClientFactory create(ScanAndGoDataModule scanAndGoDataModule, j<ScanAndGoScanAndGoApiClientImpl> jVar) {
        return new ScanAndGoDataModule_ProvideScanAndGoApiClientFactory(scanAndGoDataModule, jVar);
    }

    public static ScanAndGoApiClient provideScanAndGoApiClient(ScanAndGoDataModule scanAndGoDataModule, ScanAndGoScanAndGoApiClientImpl scanAndGoScanAndGoApiClientImpl) {
        return (ScanAndGoApiClient) i.e(scanAndGoDataModule.provideScanAndGoApiClient(scanAndGoScanAndGoApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoApiClient m175get() {
        return provideScanAndGoApiClient(this.module, (ScanAndGoScanAndGoApiClientImpl) this.scanAndGoApiClientImplProvider.get());
    }
}
