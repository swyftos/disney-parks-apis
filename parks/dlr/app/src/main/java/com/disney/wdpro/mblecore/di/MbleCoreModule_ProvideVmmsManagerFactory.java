package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.api.VmmsManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvideVmmsManagerFactory implements e<VmmsManager> {
    private final j<VmmsManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvideVmmsManagerFactory(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<VmmsManagerImpl> jVar2) {
        this.module = mbleCoreModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static MbleCoreModule_ProvideVmmsManagerFactory create(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<VmmsManagerImpl> jVar2) {
        return new MbleCoreModule_ProvideVmmsManagerFactory(mbleCoreModule, jVar, jVar2);
    }

    public static VmmsManager provideVmmsManager(MbleCoreModule mbleCoreModule, ProxyFactory proxyFactory, VmmsManagerImpl vmmsManagerImpl) {
        return (VmmsManager) i.e(mbleCoreModule.provideVmmsManager(proxyFactory, vmmsManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsManager m55get() {
        return provideVmmsManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VmmsManagerImpl) this.implProvider.get());
    }
}
