package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.friendsservices.business.ResetPinApiClient;
import com.disney.wdpro.friendsservices.business.ResetPinApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendsUIModule_ProvideResetPinApiClientFactory implements tk0.e<ResetPinApiClient> {
    private final FriendsUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResetPinApiClientImpl> resetPinApiClientProvider;

    private FriendsUIModule_ProvideResetPinApiClientFactory(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<ResetPinApiClientImpl> jVar2) {
        this.module = friendsUIModule;
        this.proxyFactoryProvider = jVar;
        this.resetPinApiClientProvider = jVar2;
    }

    public static FriendsUIModule_ProvideResetPinApiClientFactory create(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<ResetPinApiClientImpl> jVar2) {
        return new FriendsUIModule_ProvideResetPinApiClientFactory(friendsUIModule, jVar, jVar2);
    }

    public static ResetPinApiClient provideResetPinApiClient(FriendsUIModule friendsUIModule, ProxyFactory proxyFactory, ResetPinApiClientImpl resetPinApiClientImpl) {
        return (ResetPinApiClient) i.e(friendsUIModule.provideResetPinApiClient(proxyFactory, resetPinApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResetPinApiClient m107get() {
        return provideResetPinApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResetPinApiClientImpl) this.resetPinApiClientProvider.get());
    }
}
