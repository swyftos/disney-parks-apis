package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvideMbleDataManagerImplFactory implements e<MbleDataManager> {
    private final j<MbleDataManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvideMbleDataManagerImplFactory(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<MbleDataManagerImpl> jVar2) {
        this.module = mbleCoreModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static MbleCoreModule_ProvideMbleDataManagerImplFactory create(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<MbleDataManagerImpl> jVar2) {
        return new MbleCoreModule_ProvideMbleDataManagerImplFactory(mbleCoreModule, jVar, jVar2);
    }

    public static MbleDataManager provideMbleDataManagerImpl(MbleCoreModule mbleCoreModule, ProxyFactory proxyFactory, MbleDataManagerImpl mbleDataManagerImpl) {
        return (MbleDataManager) i.e(mbleCoreModule.provideMbleDataManagerImpl(proxyFactory, mbleDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleDataManager m50get() {
        return provideMbleDataManagerImpl(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MbleDataManagerImpl) this.implProvider.get());
    }
}
