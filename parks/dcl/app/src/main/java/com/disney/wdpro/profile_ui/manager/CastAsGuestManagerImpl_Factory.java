package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.service.business.CastAsGuestApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class CastAsGuestManagerImpl_Factory implements Factory<CastAsGuestManagerImpl> {
    private final Provider<CastAsGuestApiClient> castAsGuestApiClientProvider;

    public CastAsGuestManagerImpl_Factory(Provider<CastAsGuestApiClient> provider) {
        this.castAsGuestApiClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public CastAsGuestManagerImpl get() {
        return newInstance(this.castAsGuestApiClientProvider.get());
    }

    public static CastAsGuestManagerImpl_Factory create(Provider<CastAsGuestApiClient> provider) {
        return new CastAsGuestManagerImpl_Factory(provider);
    }

    public static CastAsGuestManagerImpl newInstance(CastAsGuestApiClient castAsGuestApiClient) {
        return new CastAsGuestManagerImpl(castAsGuestApiClient);
    }
}
