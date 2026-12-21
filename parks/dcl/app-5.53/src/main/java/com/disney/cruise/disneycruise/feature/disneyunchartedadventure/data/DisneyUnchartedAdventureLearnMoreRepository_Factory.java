package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data;

import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DisneyUnchartedAdventureLearnMoreRepository_Factory implements Factory<DisneyUnchartedAdventureLearnMoreRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;
    private final Provider<DisneyUnchartedAdventureLearnMoreDao> disneyUnchartedAdventureLearnMoreDaoProvider;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;

    private DisneyUnchartedAdventureLearnMoreRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<DisneyUnchartedAdventureLearnMoreDao> disneyUnchartedAdventureLearnMoreDaoProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.disneyUnchartedAdventureLearnMoreDaoProvider = disneyUnchartedAdventureLearnMoreDaoProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
        this.defaultDispatcherProvider = defaultDispatcherProvider;
    }

    @Override // javax.inject.Provider
    public DisneyUnchartedAdventureLearnMoreRepository get() {
        return newInstance(this.assemblyServiceApiClientProvider.get(), this.disneyUnchartedAdventureLearnMoreDaoProvider.get(), this.dclApplicationGlobalActionListenerProvider.get(), this.networkConnectionHelperProvider.get(), this.defaultDispatcherProvider.get());
    }

    public static DisneyUnchartedAdventureLearnMoreRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<DisneyUnchartedAdventureLearnMoreDao> disneyUnchartedAdventureLearnMoreDaoProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider) {
        return new DisneyUnchartedAdventureLearnMoreRepository_Factory(assemblyServiceApiClientProvider, disneyUnchartedAdventureLearnMoreDaoProvider, dclApplicationGlobalActionListenerProvider, networkConnectionHelperProvider, defaultDispatcherProvider);
    }

    public static DisneyUnchartedAdventureLearnMoreRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, DisneyUnchartedAdventureLearnMoreDao disneyUnchartedAdventureLearnMoreDao, DclApplicationGlobalActionListener dclApplicationGlobalActionListener, NetworkConnectionHelper networkConnectionHelper, CoroutineDispatcher defaultDispatcher) {
        return new DisneyUnchartedAdventureLearnMoreRepository(assemblyServiceApiClient, disneyUnchartedAdventureLearnMoreDao, dclApplicationGlobalActionListener, networkConnectionHelper, defaultDispatcher);
    }
}
