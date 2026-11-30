package com.disney.wdpro.eservices_ui.folio.component;

import com.disney.wdpro.eservices_ui.folio.data.service.FolioApiClient;
import com.disney.wdpro.eservices_ui.folio.data.service.FolioApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortFolioModule_ProvideFolioApiClientFactory implements e<FolioApiClient> {
    private final j<FolioApiClientImpl> folioApiClientProvider;
    private final ResortFolioModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortFolioModule_ProvideFolioApiClientFactory(ResortFolioModule resortFolioModule, j<ProxyFactory> jVar, j<FolioApiClientImpl> jVar2) {
        this.module = resortFolioModule;
        this.proxyFactoryProvider = jVar;
        this.folioApiClientProvider = jVar2;
    }

    public static ResortFolioModule_ProvideFolioApiClientFactory create(ResortFolioModule resortFolioModule, j<ProxyFactory> jVar, j<FolioApiClientImpl> jVar2) {
        return new ResortFolioModule_ProvideFolioApiClientFactory(resortFolioModule, jVar, jVar2);
    }

    public static FolioApiClient provideFolioApiClient(ResortFolioModule resortFolioModule, ProxyFactory proxyFactory, FolioApiClientImpl folioApiClientImpl) {
        return (FolioApiClient) i.e(resortFolioModule.provideFolioApiClient(proxyFactory, folioApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioApiClient m27get() {
        return provideFolioApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FolioApiClientImpl) this.folioApiClientProvider.get());
    }
}
