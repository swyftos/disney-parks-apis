package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCommonModules_ProvideVirtualQueueManager$virtual_queue_lib_releaseFactory implements dl0.e<VirtualQueueManager> {
    private final VQCommonModules module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<VirtualQueueManagerImpl> virtualQueueManagerProvider;

    private VQCommonModules_ProvideVirtualQueueManager$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueManagerImpl> jVar2) {
        this.module = vQCommonModules;
        this.proxyFactoryProvider = jVar;
        this.virtualQueueManagerProvider = jVar2;
    }

    public static VQCommonModules_ProvideVirtualQueueManager$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueManagerImpl> jVar2) {
        return new VQCommonModules_ProvideVirtualQueueManager$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2);
    }

    public static VirtualQueueManager provideVirtualQueueManager$virtual_queue_lib_release(VQCommonModules vQCommonModules, ProxyFactory proxyFactory, VirtualQueueManagerImpl virtualQueueManagerImpl) {
        return (VirtualQueueManager) i.e(vQCommonModules.provideVirtualQueueManager$virtual_queue_lib_release(proxyFactory, virtualQueueManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueManager m124get() {
        return provideVirtualQueueManager$virtual_queue_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VirtualQueueManagerImpl) this.virtualQueueManagerProvider.get());
    }
}
