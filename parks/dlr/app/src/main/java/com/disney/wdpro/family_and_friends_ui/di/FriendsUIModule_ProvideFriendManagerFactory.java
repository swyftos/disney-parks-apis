package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendsUIModule_ProvideFriendManagerFactory implements tk0.e<FriendManager> {
    private final j<FriendManagerImpl> friendManagerProvider;
    private final FriendsUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private FriendsUIModule_ProvideFriendManagerFactory(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<FriendManagerImpl> jVar2) {
        this.module = friendsUIModule;
        this.proxyFactoryProvider = jVar;
        this.friendManagerProvider = jVar2;
    }

    public static FriendsUIModule_ProvideFriendManagerFactory create(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<FriendManagerImpl> jVar2) {
        return new FriendsUIModule_ProvideFriendManagerFactory(friendsUIModule, jVar, jVar2);
    }

    public static FriendManager provideFriendManager(FriendsUIModule friendsUIModule, ProxyFactory proxyFactory, FriendManagerImpl friendManagerImpl) {
        return (FriendManager) i.e(friendsUIModule.provideFriendManager(proxyFactory, friendManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendManager m105get() {
        return provideFriendManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FriendManagerImpl) this.friendManagerProvider.get());
    }
}
