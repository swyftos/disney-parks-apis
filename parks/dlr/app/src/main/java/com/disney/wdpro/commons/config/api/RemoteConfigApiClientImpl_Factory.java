package com.disney.wdpro.commons.config.api;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class RemoteConfigApiClientImpl_Factory implements e<RemoteConfigApiClientImpl> {
    private final j<y> oAuthApiClientProvider;
    private final j<RemoteConfigEnvironment> vendomaticEnvironmentProvider;

    private RemoteConfigApiClientImpl_Factory(j<RemoteConfigEnvironment> jVar, j<y> jVar2) {
        this.vendomaticEnvironmentProvider = jVar;
        this.oAuthApiClientProvider = jVar2;
    }

    public static RemoteConfigApiClientImpl_Factory create(j<RemoteConfigEnvironment> jVar, j<y> jVar2) {
        return new RemoteConfigApiClientImpl_Factory(jVar, jVar2);
    }

    public static RemoteConfigApiClientImpl newInstance(RemoteConfigEnvironment remoteConfigEnvironment, y yVar) {
        return new RemoteConfigApiClientImpl(remoteConfigEnvironment, yVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigApiClientImpl m66get() {
        return newInstance((RemoteConfigEnvironment) this.vendomaticEnvironmentProvider.get(), (y) this.oAuthApiClientProvider.get());
    }
}
