package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoFinderStoresWrapperRepository;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideScanAndGoStoresRepositoryFactory implements e<ScanAndGoStoresRepository> {
    private final ScanAndGoDataModule module;
    private final j<ScanAndGoFinderStoresWrapperRepository> scanAndGoStoresRepositoryProvider;

    private ScanAndGoDataModule_ProvideScanAndGoStoresRepositoryFactory(ScanAndGoDataModule scanAndGoDataModule, j<ScanAndGoFinderStoresWrapperRepository> jVar) {
        this.module = scanAndGoDataModule;
        this.scanAndGoStoresRepositoryProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideScanAndGoStoresRepositoryFactory create(ScanAndGoDataModule scanAndGoDataModule, j<ScanAndGoFinderStoresWrapperRepository> jVar) {
        return new ScanAndGoDataModule_ProvideScanAndGoStoresRepositoryFactory(scanAndGoDataModule, jVar);
    }

    public static ScanAndGoStoresRepository provideScanAndGoStoresRepository(ScanAndGoDataModule scanAndGoDataModule, ScanAndGoFinderStoresWrapperRepository scanAndGoFinderStoresWrapperRepository) {
        return (ScanAndGoStoresRepository) i.e(scanAndGoDataModule.provideScanAndGoStoresRepository(scanAndGoFinderStoresWrapperRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoStoresRepository m176get() {
        return provideScanAndGoStoresRepository(this.module, (ScanAndGoFinderStoresWrapperRepository) this.scanAndGoStoresRepositoryProvider.get());
    }
}
