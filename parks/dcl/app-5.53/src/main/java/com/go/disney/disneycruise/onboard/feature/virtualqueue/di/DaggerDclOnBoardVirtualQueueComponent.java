package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.local.OnboardDatabase;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics_Factory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings_Factory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueLifecycleObserver;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobService;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper_Factory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobService_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache_Factory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository_Factory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueDebarkationTicketFragment;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueDebarkationTicketFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueDebarkationTicketViewModelFactory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueDebarkationTicketViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModelFactory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueViewModelFactory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardVirtualQueueComponent {
    private DaggerDclOnBoardVirtualQueueComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DclOnBoardVirtualQueueModule dclOnBoardVirtualQueueModule;

        private Builder() {
        }

        public Builder dclOnBoardVirtualQueueModule(DclOnBoardVirtualQueueModule dclOnBoardVirtualQueueModule) {
            this.dclOnBoardVirtualQueueModule = (DclOnBoardVirtualQueueModule) Preconditions.checkNotNull(dclOnBoardVirtualQueueModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardVirtualQueueComponent build() {
            if (this.dclOnBoardVirtualQueueModule == null) {
                this.dclOnBoardVirtualQueueModule = new DclOnBoardVirtualQueueModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardVirtualQueueComponentImpl(this.dclOnBoardVirtualQueueModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardVirtualQueueComponentImpl implements DclOnBoardVirtualQueueComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardVirtualQueueComponentImpl dclOnBoardVirtualQueueComponentImpl = this;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<Application> provideApplicationProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<DclApplicationGlobalActionListener> provideDclApplicationGlobalActionListenerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<DclRouter> provideDclRouterProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<OnboardDatabase> provideOnboardDatabaseProvider;
        Provider<RefreshSchedulerLiveData> provideRefreshSchedulerLiveDataProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<ResourceProvider> provideResourcesProvider;
        Provider<SharedPreferences> provideVirtualQueueCardIntroAnimationCacheSPProvider;
        Provider<VirtualQueueDao> provideVirtualQueueDaoProvider;
        Provider<VirtualQueueLifecycleObserver> provideVirtualQueueLifecycleObserverProvider;
        Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
        Provider<VirtualQueueCardIntroAnimationCache> virtualQueueCardIntroAnimationCacheProvider;
        Provider<VirtualQueueDebarkationTicketViewModelFactory> virtualQueueDebarkationTicketViewModelFactoryProvider;
        Provider<VirtualQueueFeatureSettings> virtualQueueFeatureSettingsProvider;
        Provider<VirtualQueueJobServiceHelper> virtualQueueJobServiceHelperProvider;
        Provider<VirtualQueueLearnMoreViewModelFactory> virtualQueueLearnMoreViewModelFactoryProvider;
        Provider<VirtualQueueRepository> virtualQueueRepositoryProvider;
        Provider<VirtualQueueViewModelFactory> virtualQueueViewModelFactoryProvider;

        DclOnBoardVirtualQueueComponentImpl(DclOnBoardVirtualQueueModule dclOnBoardVirtualQueueModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(dclOnBoardVirtualQueueModuleParam, dclOnBoardCommonsComponentParam);
        }

        private void initialize(final DclOnBoardVirtualQueueModule dclOnBoardVirtualQueueModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideGtmConfigProvider = new ProvideGtmConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            ProvideApplicationConfigurationProvider provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationConfigurationProvider = provideApplicationConfigurationProvider;
            this.virtualQueueFeatureSettingsProvider = DoubleCheck.provider(VirtualQueueFeatureSettings_Factory.create(this.provideGtmConfigProvider, this.provideRemoteConfigProvider, provideApplicationConfigurationProvider));
            this.provideResourcesProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
            this.provideRefreshSchedulerLiveDataProvider = new ProvideRefreshSchedulerLiveDataProvider(dclOnBoardCommonsComponentParam);
            this.provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponentParam);
            ProvideApplicationProvider provideApplicationProvider = new ProvideApplicationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationProvider = provideApplicationProvider;
            Provider<OnboardDatabase> provider = DoubleCheck.provider(DclOnBoardVirtualQueueModule_ProvideOnboardDatabaseFactory.create(dclOnBoardVirtualQueueModuleParam, provideApplicationProvider));
            this.provideOnboardDatabaseProvider = provider;
            this.provideVirtualQueueDaoProvider = DoubleCheck.provider(DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory.create(dclOnBoardVirtualQueueModuleParam, provider));
            this.virtualQueueJobServiceHelperProvider = VirtualQueueJobServiceHelper_Factory.create(this.provideApplicationProvider);
            ProvideApplicationContextProvider provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationContextProvider = provideApplicationContextProvider;
            Provider<SharedPreferences> provider2 = DoubleCheck.provider(DclOnBoardVirtualQueueModule_ProvideVirtualQueueCardIntroAnimationCacheSPFactory.create(dclOnBoardVirtualQueueModuleParam, provideApplicationContextProvider));
            this.provideVirtualQueueCardIntroAnimationCacheSPProvider = provider2;
            this.virtualQueueCardIntroAnimationCacheProvider = DoubleCheck.provider(VirtualQueueCardIntroAnimationCache_Factory.create(provider2));
            ProvideDclApplicationGlobalActionListenerProvider provideDclApplicationGlobalActionListenerProvider = new ProvideDclApplicationGlobalActionListenerProvider(dclOnBoardCommonsComponentParam);
            this.provideDclApplicationGlobalActionListenerProvider = provideDclApplicationGlobalActionListenerProvider;
            this.virtualQueueRepositoryProvider = DoubleCheck.provider(VirtualQueueRepository_Factory.create(this.provideAssemblyServiceApiClientProvider, this.provideVirtualQueueDaoProvider, this.virtualQueueJobServiceHelperProvider, this.virtualQueueFeatureSettingsProvider, this.virtualQueueCardIntroAnimationCacheProvider, provideDclApplicationGlobalActionListenerProvider));
            this.provideDclRouterProvider = DoubleCheck.provider(DclOnBoardVirtualQueueModule_ProvideDclRouterFactory.create(dclOnBoardVirtualQueueModuleParam, this.provideApplicationContextProvider));
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            Provider<VirtualQueueAnalytics> provider3 = DoubleCheck.provider(VirtualQueueAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider));
            this.virtualQueueAnalyticsProvider = provider3;
            this.virtualQueueViewModelFactoryProvider = DoubleCheck.provider(VirtualQueueViewModelFactory_Factory.create(this.provideResourcesProvider, this.virtualQueueFeatureSettingsProvider, this.provideRefreshSchedulerLiveDataProvider, this.virtualQueueRepositoryProvider, this.provideDclRouterProvider, provider3, this.virtualQueueCardIntroAnimationCacheProvider));
            this.virtualQueueLearnMoreViewModelFactoryProvider = DoubleCheck.provider(VirtualQueueLearnMoreViewModelFactory_Factory.create(this.virtualQueueRepositoryProvider, this.provideResourcesProvider, this.virtualQueueAnalyticsProvider));
            this.provideVirtualQueueLifecycleObserverProvider = DoubleCheck.provider(DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory.create(dclOnBoardVirtualQueueModuleParam, this.virtualQueueRepositoryProvider));
            this.virtualQueueDebarkationTicketViewModelFactoryProvider = DoubleCheck.provider(VirtualQueueDebarkationTicketViewModelFactory_Factory.create(this.virtualQueueRepositoryProvider, this.virtualQueueAnalyticsProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public VirtualQueueFeatureSettings provideVirtualQueueFeatureSettings() {
            return (VirtualQueueFeatureSettings) this.virtualQueueFeatureSettingsProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public RemoteConfig provideRemoteConfig() {
            return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public VirtualQueueViewModelFactory provideVirtualQueueViewModelFactory() {
            return (VirtualQueueViewModelFactory) this.virtualQueueViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public VirtualQueueLearnMoreViewModelFactory provideVirtualQueueLearnMoreViewModelFactory() {
            return (VirtualQueueLearnMoreViewModelFactory) this.virtualQueueLearnMoreViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public VirtualQueueRepository provideVirtualQueueRepository() {
            return (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public Navigator.NavigationListener provideNavigationListener() {
            return (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener());
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public DclRouter provideDclRouter() {
            return (DclRouter) this.provideDclRouterProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public void inject(VirtualQueueJobService virtualQueueJobService) {
            injectVirtualQueueJobService(virtualQueueJobService);
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public void inject(VirtualQueueDebarkationTicketFragment virtualQueueDebarkationTicketFragment) {
            injectVirtualQueueDebarkationTicketFragment(virtualQueueDebarkationTicketFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent
        public void inject(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment) {
            injectVirtualQueueLearnMoreFragment(virtualQueueLearnMoreFragment);
        }

        private VirtualQueueJobService injectVirtualQueueJobService(VirtualQueueJobService instance) {
            VirtualQueueJobService_MembersInjector.injectRepository(instance, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
            VirtualQueueJobService_MembersInjector.injectLifecycleObserver(instance, (VirtualQueueLifecycleObserver) this.provideVirtualQueueLifecycleObserverProvider.get());
            return instance;
        }

        private VirtualQueueDebarkationTicketFragment injectVirtualQueueDebarkationTicketFragment(VirtualQueueDebarkationTicketFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            VirtualQueueDebarkationTicketFragment_MembersInjector.injectFactory(instance2, (VirtualQueueDebarkationTicketViewModelFactory) this.virtualQueueDebarkationTicketViewModelFactoryProvider.get());
            return instance2;
        }

        private VirtualQueueLearnMoreFragment injectVirtualQueueLearnMoreFragment(VirtualQueueLearnMoreFragment instance3) {
            DclFragment_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance3, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance3, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            VirtualQueueLearnMoreFragment_MembersInjector.injectVirtualQueueLearnMoreViewModelFactory(instance3, (VirtualQueueLearnMoreViewModelFactory) this.virtualQueueLearnMoreViewModelFactoryProvider.get());
            return instance3;
        }

        private static final class ProvideGtmConfigProvider implements Provider<GtmConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGtmConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GtmConfig m1485get() {
                return (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGtmConfig());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1487get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m1479get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideResourcesProviderProvider implements Provider<ResourceProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideResourcesProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ResourceProvider m1488get() {
                return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider());
            }
        }

        private static final class ProvideRefreshSchedulerLiveDataProvider implements Provider<RefreshSchedulerLiveData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRefreshSchedulerLiveDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RefreshSchedulerLiveData m1486get() {
                return (RefreshSchedulerLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData());
            }
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AssemblyServiceApiClient m1482get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Application m1481get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication());
            }
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Context m1480get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideDclApplicationGlobalActionListenerProvider implements Provider<DclApplicationGlobalActionListener> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclApplicationGlobalActionListenerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclApplicationGlobalActionListener m1483get() {
                return (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1484get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }
    }
}
