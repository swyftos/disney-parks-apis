package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager;
import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoDataModule_ProvideScanAndGoTrustDefenderManagerFactory implements e<ScanAndGoTrustDefenderManager> {
    private final ScanAndGoDataModule module;
    private final j<ScanAndGoTrustDefenderManagerImpl> trustDefenderManagerProvider;

    private ScanAndGoDataModule_ProvideScanAndGoTrustDefenderManagerFactory(ScanAndGoDataModule scanAndGoDataModule, j<ScanAndGoTrustDefenderManagerImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.trustDefenderManagerProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideScanAndGoTrustDefenderManagerFactory create(ScanAndGoDataModule scanAndGoDataModule, j<ScanAndGoTrustDefenderManagerImpl> jVar) {
        return new ScanAndGoDataModule_ProvideScanAndGoTrustDefenderManagerFactory(scanAndGoDataModule, jVar);
    }

    public static ScanAndGoTrustDefenderManager provideScanAndGoTrustDefenderManager(ScanAndGoDataModule scanAndGoDataModule, ScanAndGoTrustDefenderManagerImpl scanAndGoTrustDefenderManagerImpl) {
        return (ScanAndGoTrustDefenderManager) i.e(scanAndGoDataModule.provideScanAndGoTrustDefenderManager(scanAndGoTrustDefenderManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoTrustDefenderManager m78get() {
        return provideScanAndGoTrustDefenderManager(this.module, (ScanAndGoTrustDefenderManagerImpl) this.trustDefenderManagerProvider.get());
    }
}
