package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class CastAsGuestApiClientImpl_Factory implements dl0.e<CastAsGuestApiClientImpl> {
    private final j<y> httpApiClientProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private CastAsGuestApiClientImpl_Factory(j<y> jVar, j<ProfileEnvironment> jVar2) {
        this.httpApiClientProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
    }

    public static CastAsGuestApiClientImpl_Factory create(j<y> jVar, j<ProfileEnvironment> jVar2) {
        return new CastAsGuestApiClientImpl_Factory(jVar, jVar2);
    }

    public static CastAsGuestApiClientImpl newInstance(y yVar, ProfileEnvironment profileEnvironment) {
        return new CastAsGuestApiClientImpl(yVar, profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CastAsGuestApiClientImpl m80get() {
        return newInstance((y) this.httpApiClientProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
