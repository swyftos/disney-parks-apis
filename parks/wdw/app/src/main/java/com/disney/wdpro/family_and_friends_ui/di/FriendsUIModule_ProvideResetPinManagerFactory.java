package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendsUIModule_ProvideResetPinManagerFactory implements jm0.e<ResetPinManager> {
    private final FriendsUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResetPinManagerImpl> resetPinManagerProvider;

    private FriendsUIModule_ProvideResetPinManagerFactory(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<ResetPinManagerImpl> jVar2) {
        this.module = friendsUIModule;
        this.proxyFactoryProvider = jVar;
        this.resetPinManagerProvider = jVar2;
    }

    public static FriendsUIModule_ProvideResetPinManagerFactory create(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<ResetPinManagerImpl> jVar2) {
        return new FriendsUIModule_ProvideResetPinManagerFactory(friendsUIModule, jVar, jVar2);
    }

    public static ResetPinManager provideResetPinManager(FriendsUIModule friendsUIModule, ProxyFactory proxyFactory, ResetPinManagerImpl resetPinManagerImpl) {
        return (ResetPinManager) i.e(friendsUIModule.provideResetPinManager(proxyFactory, resetPinManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResetPinManager m107get() {
        return provideResetPinManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResetPinManagerImpl) this.resetPinManagerProvider.get());
    }
}
