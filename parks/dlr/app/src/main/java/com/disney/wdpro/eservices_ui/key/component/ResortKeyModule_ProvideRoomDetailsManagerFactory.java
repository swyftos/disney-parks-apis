package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.impl.CommonsManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideRoomDetailsManagerFactory implements e<CommonsManager> {
    private final ResortKeyModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<CommonsManagerImpl> roomDetailsManagerProvider;

    private ResortKeyModule_ProvideRoomDetailsManagerFactory(ResortKeyModule resortKeyModule, j<ProxyFactory> jVar, j<CommonsManagerImpl> jVar2) {
        this.module = resortKeyModule;
        this.proxyFactoryProvider = jVar;
        this.roomDetailsManagerProvider = jVar2;
    }

    public static ResortKeyModule_ProvideRoomDetailsManagerFactory create(ResortKeyModule resortKeyModule, j<ProxyFactory> jVar, j<CommonsManagerImpl> jVar2) {
        return new ResortKeyModule_ProvideRoomDetailsManagerFactory(resortKeyModule, jVar, jVar2);
    }

    public static CommonsManager provideRoomDetailsManager(ResortKeyModule resortKeyModule, ProxyFactory proxyFactory, CommonsManagerImpl commonsManagerImpl) {
        return (CommonsManager) i.e(resortKeyModule.provideRoomDetailsManager(proxyFactory, commonsManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonsManager m63get() {
        return provideRoomDetailsManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CommonsManagerImpl) this.roomDetailsManagerProvider.get());
    }
}
