package com.disney.wdpro.park.manager;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.settings.Settings;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyFavoriteManagerImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;
    private final Provider<Settings<?>> settingsProvider;

    public MyFavoriteManagerImpl_Factory(Provider<Settings<?>> provider, Provider<AuthenticationManager> provider2, Provider<OAuthApiClient> provider3) {
        this.settingsProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.oAuthApiClientProvider = provider3;
    }

    public static MyFavoriteManagerImpl_Factory create(Provider<Settings<?>> provider, Provider<AuthenticationManager> provider2, Provider<OAuthApiClient> provider3) {
        return new MyFavoriteManagerImpl_Factory(provider, provider2, provider3);
    }

    public static MyFavoriteManagerImpl newMyFavoriteManagerImpl(Settings<?> settings, AuthenticationManager authenticationManager, OAuthApiClient oAuthApiClient) {
        return new MyFavoriteManagerImpl(settings, authenticationManager, oAuthApiClient);
    }

    public static MyFavoriteManagerImpl provideInstance(Provider<Settings<?>> provider, Provider<AuthenticationManager> provider2, Provider<OAuthApiClient> provider3) {
        return new MyFavoriteManagerImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public MyFavoriteManagerImpl get() {
        return provideInstance(this.settingsProvider, this.authenticationManagerProvider, this.oAuthApiClientProvider);
    }
}
