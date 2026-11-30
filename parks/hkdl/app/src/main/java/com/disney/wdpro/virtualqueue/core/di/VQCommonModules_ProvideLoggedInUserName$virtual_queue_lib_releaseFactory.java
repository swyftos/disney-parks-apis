package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUser;
import com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUserImpl;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCommonModules_ProvideLoggedInUserName$virtual_queue_lib_releaseFactory implements dl0.e<LoggedInUser> {
    private final j<LoggedInUserImpl> loggedInUserImplProvider;
    private final VQCommonModules module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private VQCommonModules_ProvideLoggedInUserName$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<LoggedInUserImpl> jVar2) {
        this.module = vQCommonModules;
        this.proxyFactoryProvider = jVar;
        this.loggedInUserImplProvider = jVar2;
    }

    public static VQCommonModules_ProvideLoggedInUserName$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<ProxyFactory> jVar, j<LoggedInUserImpl> jVar2) {
        return new VQCommonModules_ProvideLoggedInUserName$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2);
    }

    public static LoggedInUser provideLoggedInUserName$virtual_queue_lib_release(VQCommonModules vQCommonModules, ProxyFactory proxyFactory, LoggedInUserImpl loggedInUserImpl) {
        return (LoggedInUser) i.e(vQCommonModules.provideLoggedInUserName$virtual_queue_lib_release(proxyFactory, loggedInUserImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoggedInUser m115get() {
        return provideLoggedInUserName$virtual_queue_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (LoggedInUserImpl) this.loggedInUserImplProvider.get());
    }
}
