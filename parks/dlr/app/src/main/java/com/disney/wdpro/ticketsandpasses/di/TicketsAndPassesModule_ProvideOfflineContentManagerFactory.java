package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManagerImpl;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideOfflineContentManagerFactory implements tk0.e<OfflineContentManager> {
    private final TicketsAndPassesModule module;
    private final j<OfflineContentManagerImpl> offlineContentManagerProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketsAndPassesModule_ProvideOfflineContentManagerFactory(TicketsAndPassesModule ticketsAndPassesModule, j<ProxyFactory> jVar, j<OfflineContentManagerImpl> jVar2) {
        this.module = ticketsAndPassesModule;
        this.proxyFactoryProvider = jVar;
        this.offlineContentManagerProvider = jVar2;
    }

    public static TicketsAndPassesModule_ProvideOfflineContentManagerFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<ProxyFactory> jVar, j<OfflineContentManagerImpl> jVar2) {
        return new TicketsAndPassesModule_ProvideOfflineContentManagerFactory(ticketsAndPassesModule, jVar, jVar2);
    }

    public static OfflineContentManager provideOfflineContentManager(TicketsAndPassesModule ticketsAndPassesModule, ProxyFactory proxyFactory, OfflineContentManagerImpl offlineContentManagerImpl) {
        return (OfflineContentManager) tk0.i.e(ticketsAndPassesModule.provideOfflineContentManager(proxyFactory, offlineContentManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OfflineContentManager m26get() {
        return provideOfflineContentManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OfflineContentManagerImpl) this.offlineContentManagerProvider.get());
    }
}
