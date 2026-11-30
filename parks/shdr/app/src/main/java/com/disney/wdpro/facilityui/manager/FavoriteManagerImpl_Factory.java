package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.business.FavoriteFacetGroupDecoder;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FavoriteManagerImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<FavoriteFacetGroupDecoder> decoderProvider;
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public FavoriteManagerImpl_Factory(Provider<OAuthApiClient> provider, Provider<AuthenticationManager> provider2, Provider<FacilityEnvironment> provider3, Provider<FavoriteFacetGroupDecoder> provider4) {
        this.httpApiClientProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.environmentProvider = provider3;
        this.decoderProvider = provider4;
    }

    public static FavoriteManagerImpl_Factory create(Provider<OAuthApiClient> provider, Provider<AuthenticationManager> provider2, Provider<FacilityEnvironment> provider3, Provider<FavoriteFacetGroupDecoder> provider4) {
        return new FavoriteManagerImpl_Factory(provider, provider2, provider3, provider4);
    }

    public static FavoriteManagerImpl newFavoriteManagerImpl(OAuthApiClient oAuthApiClient, AuthenticationManager authenticationManager, FacilityEnvironment facilityEnvironment, FavoriteFacetGroupDecoder favoriteFacetGroupDecoder) {
        return new FavoriteManagerImpl(oAuthApiClient, authenticationManager, facilityEnvironment, favoriteFacetGroupDecoder);
    }

    public static FavoriteManagerImpl provideInstance(Provider<OAuthApiClient> provider, Provider<AuthenticationManager> provider2, Provider<FacilityEnvironment> provider3, Provider<FavoriteFacetGroupDecoder> provider4) {
        return new FavoriteManagerImpl(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public FavoriteManagerImpl get() {
        return provideInstance(this.httpApiClientProvider, this.authenticationManagerProvider, this.environmentProvider, this.decoderProvider);
    }
}
