package com.disney.cruise.disneycruise.feature.more.data;

import com.disney.cruise.disneycruise.feature.more.analytics.MoreScreenNewRelicHandler;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MoreScreenRepository_Factory implements Factory<MoreScreenRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<CoroutineDispatcherProvider> dispatcherProvider;
    private final Provider<MoreScreenDao> moreScreenDaoProvider;
    private final Provider<MoreScreenNewRelicHandler> moreScreenNewRelicHandlerProvider;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;

    private MoreScreenRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<MoreScreenDao> moreScreenDaoProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<MoreScreenNewRelicHandler> moreScreenNewRelicHandlerProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.moreScreenDaoProvider = moreScreenDaoProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
        this.moreScreenNewRelicHandlerProvider = moreScreenNewRelicHandlerProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
    }

    @Override // javax.inject.Provider
    public MoreScreenRepository get() {
        return newInstance(this.assemblyServiceApiClientProvider.get(), this.moreScreenDaoProvider.get(), this.dclApplicationGlobalActionListenerProvider.get(), this.moreScreenNewRelicHandlerProvider.get(), this.dispatcherProvider.get(), this.networkConnectionHelperProvider.get());
    }

    public static MoreScreenRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<MoreScreenDao> moreScreenDaoProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<MoreScreenNewRelicHandler> moreScreenNewRelicHandlerProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        return new MoreScreenRepository_Factory(assemblyServiceApiClientProvider, moreScreenDaoProvider, dclApplicationGlobalActionListenerProvider, moreScreenNewRelicHandlerProvider, dispatcherProvider, networkConnectionHelperProvider);
    }

    public static MoreScreenRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, MoreScreenDao moreScreenDao, DclApplicationGlobalActionListener dclApplicationGlobalActionListener, MoreScreenNewRelicHandler moreScreenNewRelicHandler, CoroutineDispatcherProvider dispatcherProvider, NetworkConnectionHelper networkConnectionHelper) {
        return new MoreScreenRepository(assemblyServiceApiClient, moreScreenDao, dclApplicationGlobalActionListener, moreScreenNewRelicHandler, dispatcherProvider, networkConnectionHelper);
    }
}
