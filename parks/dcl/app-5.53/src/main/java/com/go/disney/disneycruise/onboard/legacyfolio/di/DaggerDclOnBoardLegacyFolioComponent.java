package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.legacyfolio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.remote.FolioApiClient;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardLegacyFolioComponent {
    private DaggerDclOnBoardLegacyFolioComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DclOnBoardFolioModule dclOnBoardFolioModule;

        private Builder() {
        }

        public Builder dclOnBoardFolioModule(DclOnBoardFolioModule dclOnBoardFolioModule) {
            this.dclOnBoardFolioModule = (DclOnBoardFolioModule) Preconditions.checkNotNull(dclOnBoardFolioModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardLegacyFolioComponent build() {
            if (this.dclOnBoardFolioModule == null) {
                this.dclOnBoardFolioModule = new DclOnBoardFolioModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardLegacyFolioComponentImpl(this.dclOnBoardFolioModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardLegacyFolioComponentImpl implements DclOnBoardLegacyFolioComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardFolioModule dclOnBoardFolioModule;
        private final DclOnBoardLegacyFolioComponentImpl dclOnBoardLegacyFolioComponentImpl = this;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<CacheControl> provideCacheControlProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<FolioAnalytics> provideFolioAnalyticsProvider;
        Provider<FolioApiClient> provideFolioApiClientProvider;
        Provider<FolioMetricsAnalytics> provideFolioMetricsAnalyticsProvider;
        Provider<FolioRepository> provideFolioRepositoryProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<RetrofitHelper> provideRetrofitHelperProvider;

        DclOnBoardLegacyFolioComponentImpl(DclOnBoardFolioModule dclOnBoardFolioModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            this.dclOnBoardFolioModule = dclOnBoardFolioModuleParam;
            initialize(dclOnBoardFolioModuleParam, dclOnBoardCommonsComponentParam);
        }

        FolioViewModelFactory folioViewModelFactory() {
            return DclOnBoardFolioModule_ProvideFolioViewModelFactoryFactory.provideFolioViewModelFactory(this.dclOnBoardFolioModule, (FolioRepository) this.provideFolioRepositoryProvider.get(), (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()), (FolioMetricsAnalytics) this.provideFolioMetricsAnalyticsProvider.get());
        }

        private void initialize(final DclOnBoardFolioModule dclOnBoardFolioModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideCacheControlProvider = new ProvideCacheControlProvider(dclOnBoardCommonsComponentParam);
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            ProvideRetrofitHelperProvider provideRetrofitHelperProvider = new ProvideRetrofitHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideRetrofitHelperProvider = provideRetrofitHelperProvider;
            this.provideFolioApiClientProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioApiClientFactory.create(dclOnBoardFolioModuleParam, this.provideRemoteConfigProvider, this.provideGuestDataProvider, provideRetrofitHelperProvider));
            ProvideAssemblyServiceApiClientProvider provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponentParam);
            this.provideAssemblyServiceApiClientProvider = provideAssemblyServiceApiClientProvider;
            this.provideFolioRepositoryProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioRepositoryFactory.create(dclOnBoardFolioModuleParam, this.provideRemoteConfigProvider, this.provideCacheControlProvider, this.provideFolioApiClientProvider, provideAssemblyServiceApiClientProvider));
            ProvideAppMetricsHelperProvider provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideAppMetricsHelperProvider = provideAppMetricsHelperProvider;
            this.provideFolioMetricsAnalyticsProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory.create(dclOnBoardFolioModuleParam, provideAppMetricsHelperProvider));
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            this.provideFolioAnalyticsProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioAnalyticsFactory.create(dclOnBoardFolioModuleParam, provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.legacyfolio.di.DclOnBoardLegacyFolioComponent
        public void inject(FolioFragment folioFragment) {
            injectFolioFragment(folioFragment);
        }

        private FolioFragment injectFolioFragment(FolioFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            FolioFragment_MembersInjector.injectFolioViewModelFactory(instance, folioViewModelFactory());
            FolioFragment_MembersInjector.injectFolioAdapter(instance, DclOnBoardFolioModule_ProvideFolioAdapterFactory.provideFolioAdapter(this.dclOnBoardFolioModule));
            FolioFragment_MembersInjector.injectFolioAnalytics(instance, (FolioAnalytics) this.provideFolioAnalyticsProvider.get());
            FolioFragment_MembersInjector.injectRemoteConfig(instance, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig()));
            return instance;
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1582get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideCacheControlProvider implements Provider<CacheControl> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideCacheControlProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public CacheControl m1579get() {
                return (CacheControl) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideCacheControl());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1581get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideRetrofitHelperProvider implements Provider<RetrofitHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRetrofitHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RetrofitHelper m1583get() {
                return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRetrofitHelper());
            }
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AssemblyServiceApiClient m1578get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAppMetricsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AppMetricsHelper m1577get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1580get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }
    }
}
