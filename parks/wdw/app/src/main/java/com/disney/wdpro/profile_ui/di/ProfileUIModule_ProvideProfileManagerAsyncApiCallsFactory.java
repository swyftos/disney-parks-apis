package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCallsImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory implements e<ProfileManagerAsyncApiCalls> {
    private final ProfileUIModule module;
    private final j<ProfileManagerAsyncApiCallsImpl> profileManagerAsyncApiCallsProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<ProfileManagerAsyncApiCallsImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.profileManagerAsyncApiCallsProvider = jVar2;
    }

    public static ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<ProfileManagerAsyncApiCallsImpl> jVar2) {
        return new ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory(profileUIModule, jVar, jVar2);
    }

    public static ProfileManagerAsyncApiCalls provideProfileManagerAsyncApiCalls(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl) {
        return (ProfileManagerAsyncApiCalls) i.e(profileUIModule.provideProfileManagerAsyncApiCalls(proxyFactory, profileManagerAsyncApiCallsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManagerAsyncApiCalls m515get() {
        return provideProfileManagerAsyncApiCalls(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ProfileManagerAsyncApiCallsImpl) this.profileManagerAsyncApiCallsProvider.get());
    }
}
