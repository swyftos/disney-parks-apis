package com.disney.wdpro.commons.config.api;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class RemoteConfigApiClientImpl_Factory implements e<RemoteConfigApiClientImpl> {
    private final j<x> oAuthApiClientProvider;
    private final j<RemoteConfigEnvironment> vendomaticEnvironmentProvider;

    private RemoteConfigApiClientImpl_Factory(j<RemoteConfigEnvironment> jVar, j<x> jVar2) {
        this.vendomaticEnvironmentProvider = jVar;
        this.oAuthApiClientProvider = jVar2;
    }

    public static RemoteConfigApiClientImpl_Factory create(j<RemoteConfigEnvironment> jVar, j<x> jVar2) {
        return new RemoteConfigApiClientImpl_Factory(jVar, jVar2);
    }

    public static RemoteConfigApiClientImpl newInstance(RemoteConfigEnvironment remoteConfigEnvironment, x xVar) {
        return new RemoteConfigApiClientImpl(remoteConfigEnvironment, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigApiClientImpl m102get() {
        return newInstance((RemoteConfigEnvironment) this.vendomaticEnvironmentProvider.get(), (x) this.oAuthApiClientProvider.get());
    }
}
