package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProvider;
import com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProviderImpl;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCommonModules_ProvideVirtualQueueDashboardProvider$virtual_queue_lib_releaseFactory implements dl0.e<VirtualQueueDashboardProvider> {
    private final VQCommonModules module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<VirtualQueueDashboardProviderImpl> virtualQueueDashboardProvider;

    private VQCommonModules_ProvideVirtualQueueDashboardProvider$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueDashboardProviderImpl> jVar2) {
        this.module = vQCommonModules;
        this.proxyFactoryProvider = jVar;
        this.virtualQueueDashboardProvider = jVar2;
    }

    public static VQCommonModules_ProvideVirtualQueueDashboardProvider$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueDashboardProviderImpl> jVar2) {
        return new VQCommonModules_ProvideVirtualQueueDashboardProvider$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2);
    }

    public static VirtualQueueDashboardProvider provideVirtualQueueDashboardProvider$virtual_queue_lib_release(VQCommonModules vQCommonModules, ProxyFactory proxyFactory, VirtualQueueDashboardProviderImpl virtualQueueDashboardProviderImpl) {
        return (VirtualQueueDashboardProvider) i.e(vQCommonModules.provideVirtualQueueDashboardProvider$virtual_queue_lib_release(proxyFactory, virtualQueueDashboardProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueDashboardProvider m121get() {
        return provideVirtualQueueDashboardProvider$virtual_queue_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VirtualQueueDashboardProviderImpl) this.virtualQueueDashboardProvider.get());
    }
}
