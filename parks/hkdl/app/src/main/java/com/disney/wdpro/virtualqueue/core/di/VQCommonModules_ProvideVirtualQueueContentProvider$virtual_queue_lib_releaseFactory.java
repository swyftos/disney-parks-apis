package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProviderImpl;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCommonModules_ProvideVirtualQueueContentProvider$virtual_queue_lib_releaseFactory implements dl0.e<VirtualQueueContentProvider> {
    private final VQCommonModules module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<VirtualQueueContentProviderImpl> virtualQueueContentProvider;

    private VQCommonModules_ProvideVirtualQueueContentProvider$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueContentProviderImpl> jVar2) {
        this.module = vQCommonModules;
        this.proxyFactoryProvider = jVar;
        this.virtualQueueContentProvider = jVar2;
    }

    public static VQCommonModules_ProvideVirtualQueueContentProvider$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<VirtualQueueContentProviderImpl> jVar2) {
        return new VQCommonModules_ProvideVirtualQueueContentProvider$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2);
    }

    public static VirtualQueueContentProvider provideVirtualQueueContentProvider$virtual_queue_lib_release(VQCommonModules vQCommonModules, ProxyFactory proxyFactory, VirtualQueueContentProviderImpl virtualQueueContentProviderImpl) {
        return (VirtualQueueContentProvider) i.e(vQCommonModules.provideVirtualQueueContentProvider$virtual_queue_lib_release(proxyFactory, virtualQueueContentProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueContentProvider m120get() {
        return provideVirtualQueueContentProvider$virtual_queue_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VirtualQueueContentProviderImpl) this.virtualQueueContentProvider.get());
    }
}
