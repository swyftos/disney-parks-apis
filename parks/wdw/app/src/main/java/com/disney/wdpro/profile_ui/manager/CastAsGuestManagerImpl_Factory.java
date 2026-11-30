package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.service.business.CastAsGuestApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class CastAsGuestManagerImpl_Factory implements jm0.e<CastAsGuestManagerImpl> {
    private final j<CastAsGuestApiClient> castAsGuestApiClientProvider;

    private CastAsGuestManagerImpl_Factory(j<CastAsGuestApiClient> jVar) {
        this.castAsGuestApiClientProvider = jVar;
    }

    public static CastAsGuestManagerImpl_Factory create(j<CastAsGuestApiClient> jVar) {
        return new CastAsGuestManagerImpl_Factory(jVar);
    }

    public static CastAsGuestManagerImpl newInstance(CastAsGuestApiClient castAsGuestApiClient) {
        return new CastAsGuestManagerImpl(castAsGuestApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CastAsGuestManagerImpl m532get() {
        return newInstance((CastAsGuestApiClient) this.castAsGuestApiClientProvider.get());
    }
}
