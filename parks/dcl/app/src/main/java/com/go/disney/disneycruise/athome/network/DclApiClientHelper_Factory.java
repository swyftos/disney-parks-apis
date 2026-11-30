package com.go.disney.disneycruise.athome.network;

import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.repository.ItemStateroomsRepository;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class DclApiClientHelper_Factory implements Factory<DclApiClientHelper> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;
    private final Provider<HttpApiClient> httpApiClientProvider;
    private final Provider<ItemStateroomsRepository> itemStateroomsRepositoryProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    private DclApiClientHelper_Factory(Provider<OAuthApiClient> oAuthApiClientProvider, Provider<HttpApiClient> httpApiClientProvider, Provider<ItemStateroomsRepository> itemStateroomsRepositoryProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.oAuthApiClientProvider = oAuthApiClientProvider;
        this.httpApiClientProvider = httpApiClientProvider;
        this.itemStateroomsRepositoryProvider = itemStateroomsRepositoryProvider;
        this.defaultDispatcherProvider = defaultDispatcherProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    @Override // javax.inject.Provider
    public DclApiClientHelper get() {
        return newInstance(this.oAuthApiClientProvider.get(), this.httpApiClientProvider.get(), this.itemStateroomsRepositoryProvider.get(), this.defaultDispatcherProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.authenticationManagerProvider.get());
    }

    public static DclApiClientHelper_Factory create(Provider<OAuthApiClient> oAuthApiClientProvider, Provider<HttpApiClient> httpApiClientProvider, Provider<ItemStateroomsRepository> itemStateroomsRepositoryProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new DclApiClientHelper_Factory(oAuthApiClientProvider, httpApiClientProvider, itemStateroomsRepositoryProvider, defaultDispatcherProvider, atHomeConfigPreferenceProvider, authenticationManagerProvider);
    }

    public static DclApiClientHelper newInstance(OAuthApiClient oAuthApiClient, HttpApiClient httpApiClient, ItemStateroomsRepository itemStateroomsRepository, CoroutineDispatcher defaultDispatcher, AtHomeConfigPreference atHomeConfigPreference, AuthenticationManager authenticationManager) {
        return new DclApiClientHelper(oAuthApiClient, httpApiClient, itemStateroomsRepository, defaultDispatcher, atHomeConfigPreference, authenticationManager);
    }
}
