package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi;
import com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApiImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQCommonModules_ProvideVirtualQueueApi$virtual_queue_lib_releaseFactory implements tk0.e<VirtualQueueServiceApi> {
    private final VQCommonModules module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<VirtualQueueServiceApiImpl> virtualQueueApiProvider;

    private VQCommonModules_ProvideVirtualQueueApi$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueServiceApiImpl> jVar2) {
        this.module = vQCommonModules;
        this.proxyFactoryProvider = jVar;
        this.virtualQueueApiProvider = jVar2;
    }

    public static VQCommonModules_ProvideVirtualQueueApi$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueServiceApiImpl> jVar2) {
        return new VQCommonModules_ProvideVirtualQueueApi$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2);
    }

    public static VirtualQueueServiceApi provideVirtualQueueApi$virtual_queue_lib_release(VQCommonModules vQCommonModules, ProxyFactory proxyFactory, VirtualQueueServiceApiImpl virtualQueueServiceApiImpl) {
        return (VirtualQueueServiceApi) i.e(vQCommonModules.provideVirtualQueueApi$virtual_queue_lib_release(proxyFactory, virtualQueueServiceApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueServiceApi m102get() {
        return provideVirtualQueueApi$virtual_queue_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VirtualQueueServiceApiImpl) this.virtualQueueApiProvider.get());
    }
}
