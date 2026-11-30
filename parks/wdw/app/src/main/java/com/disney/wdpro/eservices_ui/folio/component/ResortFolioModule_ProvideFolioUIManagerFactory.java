package com.disney.wdpro.eservices_ui.folio.component;

import com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepository;
import com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepositoryImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortFolioModule_ProvideFolioUIManagerFactory implements e<FolioRepository> {
    private final j<FolioRepositoryImpl> folioRepositoryImplProvider;
    private final ResortFolioModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortFolioModule_ProvideFolioUIManagerFactory(ResortFolioModule resortFolioModule, j<ProxyFactory> jVar, j<FolioRepositoryImpl> jVar2) {
        this.module = resortFolioModule;
        this.proxyFactoryProvider = jVar;
        this.folioRepositoryImplProvider = jVar2;
    }

    public static ResortFolioModule_ProvideFolioUIManagerFactory create(ResortFolioModule resortFolioModule, j<ProxyFactory> jVar, j<FolioRepositoryImpl> jVar2) {
        return new ResortFolioModule_ProvideFolioUIManagerFactory(resortFolioModule, jVar, jVar2);
    }

    public static FolioRepository provideFolioUIManager(ResortFolioModule resortFolioModule, ProxyFactory proxyFactory, FolioRepositoryImpl folioRepositoryImpl) {
        return (FolioRepository) i.e(resortFolioModule.provideFolioUIManager(proxyFactory, folioRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioRepository m29get() {
        return provideFolioUIManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FolioRepositoryImpl) this.folioRepositoryImplProvider.get());
    }
}
