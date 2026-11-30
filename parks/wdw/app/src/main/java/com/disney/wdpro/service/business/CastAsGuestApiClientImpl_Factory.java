package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class CastAsGuestApiClientImpl_Factory implements jm0.e<CastAsGuestApiClientImpl> {
    private final j<x> httpApiClientProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private CastAsGuestApiClientImpl_Factory(j<x> jVar, j<ProfileEnvironment> jVar2) {
        this.httpApiClientProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
    }

    public static CastAsGuestApiClientImpl_Factory create(j<x> jVar, j<ProfileEnvironment> jVar2) {
        return new CastAsGuestApiClientImpl_Factory(jVar, jVar2);
    }

    public static CastAsGuestApiClientImpl newInstance(x xVar, ProfileEnvironment profileEnvironment) {
        return new CastAsGuestApiClientImpl(xVar, profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CastAsGuestApiClientImpl m283get() {
        return newInstance((x) this.httpApiClientProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
