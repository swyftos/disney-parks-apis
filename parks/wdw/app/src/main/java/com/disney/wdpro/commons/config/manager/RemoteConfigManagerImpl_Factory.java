package com.disney.wdpro.commons.config.manager;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigApiClientImpl;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class RemoteConfigManagerImpl_Factory implements e<RemoteConfigManagerImpl> {
    private final j<RemoteConfigApiClientImpl> apiClientProvider;
    private final j<RemoteConfigProvider> remoteConfigProvider;
    private final j<Vendomatic> vendomaticProvider;

    private RemoteConfigManagerImpl_Factory(j<RemoteConfigApiClientImpl> jVar, j<RemoteConfigProvider> jVar2, j<Vendomatic> jVar3) {
        this.apiClientProvider = jVar;
        this.remoteConfigProvider = jVar2;
        this.vendomaticProvider = jVar3;
    }

    public static RemoteConfigManagerImpl_Factory create(j<RemoteConfigApiClientImpl> jVar, j<RemoteConfigProvider> jVar2, j<Vendomatic> jVar3) {
        return new RemoteConfigManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RemoteConfigManagerImpl newInstance(RemoteConfigApiClientImpl remoteConfigApiClientImpl, RemoteConfigProvider remoteConfigProvider, Vendomatic vendomatic) {
        return new RemoteConfigManagerImpl(remoteConfigApiClientImpl, remoteConfigProvider, vendomatic);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManagerImpl m105get() {
        return newInstance((RemoteConfigApiClientImpl) this.apiClientProvider.get(), (RemoteConfigProvider) this.remoteConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get());
    }
}
