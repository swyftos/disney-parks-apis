package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di;

import android.app.Application;
import com.disney.cruise.disneycruise.analytics.DisneyUnchartedAdventureAnalytics;
import com.disney.cruise.disneycruise.analytics.DisneyUnchartedAdventureAnalytics_Factory;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository_Factory;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDatabase;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment_MembersInjector;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel.DisneyUnchartedLearnMoreViewModel;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel.DisneyUnchartedLearnMoreViewModel_Factory;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerDisneyUnchartedAdventureLearnMoreComponent {
    private DaggerDisneyUnchartedAdventureLearnMoreComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DisneyUnchartedAdventureLearnMoreModule disneyUnchartedAdventureLearnMoreModule;

        private Builder() {
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DisneyUnchartedAdventureLearnMoreComponent build() {
            if (this.disneyUnchartedAdventureLearnMoreModule == null) {
                this.disneyUnchartedAdventureLearnMoreModule = new DisneyUnchartedAdventureLearnMoreModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DisneyUnchartedAdventureLearnMoreComponentImpl(this.disneyUnchartedAdventureLearnMoreModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DisneyUnchartedAdventureLearnMoreComponentImpl implements DisneyUnchartedAdventureLearnMoreComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        Provider<DisneyUnchartedAdventureAnalytics> disneyUnchartedAdventureAnalyticsProvider;
        private final DisneyUnchartedAdventureLearnMoreComponentImpl disneyUnchartedAdventureLearnMoreComponentImpl = this;
        Provider<DisneyUnchartedAdventureLearnMoreRepository> disneyUnchartedAdventureLearnMoreRepositoryProvider;
        Provider<DisneyUnchartedLearnMoreViewModel> disneyUnchartedLearnMoreViewModelProvider;
        Provider<Application> provideApplicationProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<DclApplicationGlobalActionListener> provideDclApplicationGlobalActionListenerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<DisneyUnchartedAdventureLearnMoreDao> provideDisneyUnchartedAdventureLearnMoreDaoProvider;
        Provider<DisneyUnchartedAdventureLearnMoreDatabase> provideDisneyUnchartedAdventureLearnMoreDatabaseProvider;
        Provider<CoroutineDispatcher> provideIoDispatcherProvider;
        Provider<NetworkConnectionHelper> provideNetworkConnectionHelperProvider;
        Provider<OnBoardDclRouter> provideOnBoardDclRouterProvider;
        Provider<ResourceProvider> provideResourcesProvider;

        DisneyUnchartedAdventureLearnMoreComponentImpl(DisneyUnchartedAdventureLearnMoreModule disneyUnchartedAdventureLearnMoreModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(disneyUnchartedAdventureLearnMoreModuleParam, dclOnBoardCommonsComponentParam);
        }

        DclViewModelFactory<DisneyUnchartedLearnMoreViewModel> dclViewModelFactoryOfDisneyUnchartedLearnMoreViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.disneyUnchartedLearnMoreViewModelProvider));
        }

        private void initialize(final DisneyUnchartedAdventureLearnMoreModule disneyUnchartedAdventureLearnMoreModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideOnBoardDclRouterProvider = new ProvideOnBoardDclRouterProvider(dclOnBoardCommonsComponentParam);
            this.provideResourcesProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
            this.provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponentParam);
            ProvideApplicationProvider provideApplicationProvider = new ProvideApplicationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationProvider = provideApplicationProvider;
            Provider<DisneyUnchartedAdventureLearnMoreDatabase> provider = DoubleCheck.provider((Provider) DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDatabaseFactory.create(disneyUnchartedAdventureLearnMoreModuleParam, provideApplicationProvider));
            this.provideDisneyUnchartedAdventureLearnMoreDatabaseProvider = provider;
            this.provideDisneyUnchartedAdventureLearnMoreDaoProvider = DoubleCheck.provider((Provider) DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDaoFactory.create(disneyUnchartedAdventureLearnMoreModuleParam, provider));
            this.provideDclApplicationGlobalActionListenerProvider = new ProvideDclApplicationGlobalActionListenerProvider(dclOnBoardCommonsComponentParam);
            this.provideNetworkConnectionHelperProvider = new ProvideNetworkConnectionHelperProvider(dclOnBoardCommonsComponentParam);
            Provider<CoroutineDispatcher> provider2 = DoubleCheck.provider((Provider) DisneyUnchartedAdventureLearnMoreModule_ProvideIoDispatcherFactory.create(disneyUnchartedAdventureLearnMoreModuleParam));
            this.provideIoDispatcherProvider = provider2;
            this.disneyUnchartedAdventureLearnMoreRepositoryProvider = DisneyUnchartedAdventureLearnMoreRepository_Factory.create(this.provideAssemblyServiceApiClientProvider, this.provideDisneyUnchartedAdventureLearnMoreDaoProvider, this.provideDclApplicationGlobalActionListenerProvider, this.provideNetworkConnectionHelperProvider, provider2);
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            DisneyUnchartedAdventureAnalytics_Factory disneyUnchartedAdventureAnalytics_FactoryCreate = DisneyUnchartedAdventureAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider);
            this.disneyUnchartedAdventureAnalyticsProvider = disneyUnchartedAdventureAnalytics_FactoryCreate;
            this.disneyUnchartedLearnMoreViewModelProvider = DisneyUnchartedLearnMoreViewModel_Factory.create(this.provideOnBoardDclRouterProvider, this.provideResourcesProvider, this.disneyUnchartedAdventureLearnMoreRepositoryProvider, disneyUnchartedAdventureAnalytics_FactoryCreate);
        }

        @Override // com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di.DisneyUnchartedAdventureLearnMoreComponent
        public void inject(DisneyUnchartedAdventureLearnMoreFragment disneyUnchartedAdventureLearnMoreFragment) {
            injectDisneyUnchartedAdventureLearnMoreFragment(disneyUnchartedAdventureLearnMoreFragment);
        }

        private DisneyUnchartedAdventureLearnMoreFragment injectDisneyUnchartedAdventureLearnMoreFragment(DisneyUnchartedAdventureLearnMoreFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DisneyUnchartedAdventureLearnMoreFragment_MembersInjector.injectMoreViewModelFactory(instance2, dclViewModelFactoryOfDisneyUnchartedLearnMoreViewModel());
            return instance2;
        }

        private static final class ProvideOnBoardDclRouterProvider implements Provider<OnBoardDclRouter> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideOnBoardDclRouterProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public OnBoardDclRouter get() {
                return (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter());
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

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public Application get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication());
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
    }
}
