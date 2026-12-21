package com.disney.cruise.disneycruise.feature.more.di;

import android.content.Context;
import com.disney.cruise.disneycruise.analytics.MoreAnalytics;
import com.disney.cruise.disneycruise.analytics.MoreAnalytics_Factory;
import com.disney.cruise.disneycruise.feature.more.analytics.MoreScreenNewRelicHandler;
import com.disney.cruise.disneycruise.feature.more.analytics.MoreScreenNewRelicHandler_Factory;
import com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository;
import com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository_Factory;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDatabase;
import com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment;
import com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment_MembersInjector;
import com.disney.cruise.disneycruise.feature.more.viewmodel.MoreScreenViewModel;
import com.disney.cruise.disneycruise.feature.more.viewmodel.MoreScreenViewModel_Factory;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler_Factory;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerMoreScreenComponent {
    private DaggerMoreScreenComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private MoreScreenModule moreScreenModule;

        private Builder() {
        }

        public Builder moreScreenModule(MoreScreenModule moreScreenModule) {
            this.moreScreenModule = (MoreScreenModule) Preconditions.checkNotNull(moreScreenModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public MoreScreenComponent build() {
            if (this.moreScreenModule == null) {
                this.moreScreenModule = new MoreScreenModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new MoreScreenComponentImpl(this.moreScreenModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class MoreScreenComponentImpl implements MoreScreenComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        Provider<MoreAnalytics> moreAnalyticsProvider;
        private final MoreScreenComponentImpl moreScreenComponentImpl = this;
        Provider<MoreScreenNewRelicHandler> moreScreenNewRelicHandlerProvider;
        Provider<MoreScreenRepository> moreScreenRepositoryProvider;
        Provider<MoreScreenViewModel> moreScreenViewModelProvider;
        Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<CoroutineDispatcherProvider> provideCoroutineDispatcherProvider;
        Provider<DclApplicationGlobalActionListener> provideDclApplicationGlobalActionListenerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<DclRouter> provideDclRouterProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<GuestRepository> provideGuestRepositoryProvider;
        Provider<MoreScreenDao> provideMoreScreenDaoProvider;
        Provider<MoreScreenDatabase> provideMoreScreenDatabaseProvider;
        Provider<NetworkConnectionHelper> provideNetworkConnectionHelperProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<ResourceProvider> provideResourcesProvider;

        MoreScreenComponentImpl(MoreScreenModule moreScreenModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(moreScreenModuleParam, dclOnBoardCommonsComponentParam);
        }

        DclViewModelFactory<MoreScreenViewModel> dclViewModelFactoryOfMoreScreenViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.moreScreenViewModelProvider));
        }

        private void initialize(final MoreScreenModule moreScreenModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideGuestRepositoryProvider = new ProvideGuestRepositoryProvider(dclOnBoardCommonsComponentParam);
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponentParam);
            ProvideAppMetricsHelperProvider provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideAppMetricsHelperProvider = provideAppMetricsHelperProvider;
            this.newRelicDeepLinkHandlerProvider = NewRelicDeepLinkHandler_Factory.create(provideAppMetricsHelperProvider);
            ProvideRemoteConfigProvider provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideRemoteConfigProvider = provideRemoteConfigProvider;
            this.provideDclRouterProvider = DoubleCheck.provider((Provider) MoreScreenModule_ProvideDclRouterFactory.create(moreScreenModuleParam, this.provideApplicationContextProvider, this.provideGuestDataProvider, this.newRelicDeepLinkHandlerProvider, provideRemoteConfigProvider));
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            this.moreAnalyticsProvider = MoreAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider);
            this.provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponentParam);
            Provider<MoreScreenDatabase> provider = DoubleCheck.provider((Provider) MoreScreenModule_ProvideMoreScreenDatabaseFactory.create(moreScreenModuleParam, this.provideApplicationContextProvider));
            this.provideMoreScreenDatabaseProvider = provider;
            this.provideMoreScreenDaoProvider = DoubleCheck.provider((Provider) MoreScreenModule_ProvideMoreScreenDaoFactory.create(moreScreenModuleParam, provider));
            this.provideDclApplicationGlobalActionListenerProvider = new ProvideDclApplicationGlobalActionListenerProvider(dclOnBoardCommonsComponentParam);
            this.moreScreenNewRelicHandlerProvider = MoreScreenNewRelicHandler_Factory.create(this.provideAppMetricsHelperProvider, this.provideGuestDataProvider);
            this.provideCoroutineDispatcherProvider = new ProvideCoroutineDispatcherProviderProvider(dclOnBoardCommonsComponentParam);
            ProvideNetworkConnectionHelperProvider provideNetworkConnectionHelperProvider = new ProvideNetworkConnectionHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideNetworkConnectionHelperProvider = provideNetworkConnectionHelperProvider;
            this.moreScreenRepositoryProvider = MoreScreenRepository_Factory.create(this.provideAssemblyServiceApiClientProvider, this.provideMoreScreenDaoProvider, this.provideDclApplicationGlobalActionListenerProvider, this.moreScreenNewRelicHandlerProvider, this.provideCoroutineDispatcherProvider, provideNetworkConnectionHelperProvider);
            ProvideResourcesProviderProvider provideResourcesProviderProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
            this.provideResourcesProvider = provideResourcesProviderProvider;
            this.moreScreenViewModelProvider = MoreScreenViewModel_Factory.create(this.provideGuestRepositoryProvider, this.provideGuestDataProvider, this.provideDclRouterProvider, this.moreAnalyticsProvider, this.moreScreenRepositoryProvider, provideResourcesProviderProvider);
        }

        @Override // com.disney.cruise.disneycruise.feature.more.di.MoreScreenComponent
        public void inject(MoreScreenFragment moreFragment) {
            injectMoreScreenFragment(moreFragment);
        }

        @Override // com.disney.cruise.disneycruise.feature.more.di.MoreScreenComponent
        public MoreScreenDatabase provideMoreScreenDatabase() {
            return this.provideMoreScreenDatabaseProvider.get();
        }

        private MoreScreenFragment injectMoreScreenFragment(MoreScreenFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            MoreScreenFragment_MembersInjector.injectMoreViewModelFactory(instance, dclViewModelFactoryOfMoreScreenViewModel());
            return instance;
        }

        private static final class ProvideGuestRepositoryProvider implements Provider<GuestRepository> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestRepositoryProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public GuestRepository get() {
                return (GuestRepository) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestRepository());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public GuestData get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public Context get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAppMetricsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public AppMetricsHelper get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public RemoteConfig get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public DclOnBoardAnalyticsHelper get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public AssemblyServiceApiClient get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideDclApplicationGlobalActionListenerProvider implements Provider<DclApplicationGlobalActionListener> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclApplicationGlobalActionListenerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public DclApplicationGlobalActionListener get() {
                return (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener());
            }
        }

        private static final class ProvideCoroutineDispatcherProviderProvider implements Provider<CoroutineDispatcherProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideCoroutineDispatcherProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public CoroutineDispatcherProvider get() {
                return (CoroutineDispatcherProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideCoroutineDispatcherProvider());
            }
        }

        private static final class ProvideNetworkConnectionHelperProvider implements Provider<NetworkConnectionHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideNetworkConnectionHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public NetworkConnectionHelper get() {
                return (NetworkConnectionHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNetworkConnectionHelper());
            }
        }

        private static final class ProvideResourcesProviderProvider implements Provider<ResourceProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideResourcesProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public ResourceProvider get() {
                return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider());
            }
        }
    }
}
