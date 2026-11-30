package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideOlciStaticManagerManagerFactory implements e<OlciStaticContentManager> {
    private final ResortDetailModule module;
    private final j<OlciStaticContentManagerImpl> olciStaticContentManagerProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDetailModule_ProvideOlciStaticManagerManagerFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<OlciStaticContentManagerImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.olciStaticContentManagerProvider = jVar2;
    }

    public static ResortDetailModule_ProvideOlciStaticManagerManagerFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<OlciStaticContentManagerImpl> jVar2) {
        return new ResortDetailModule_ProvideOlciStaticManagerManagerFactory(resortDetailModule, jVar, jVar2);
    }

    public static OlciStaticContentManager provideOlciStaticManagerManager(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, OlciStaticContentManagerImpl olciStaticContentManagerImpl) {
        return (OlciStaticContentManager) i.e(resortDetailModule.provideOlciStaticManagerManager(proxyFactory, olciStaticContentManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciStaticContentManager m295get() {
        return provideOlciStaticManagerManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OlciStaticContentManagerImpl) this.olciStaticContentManagerProvider.get());
    }
}
