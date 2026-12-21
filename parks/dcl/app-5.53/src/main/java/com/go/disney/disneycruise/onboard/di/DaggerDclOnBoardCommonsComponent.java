package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import android.app.DownloadManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.disney.ix.asset.AssetManager;
import com.disney.ix.asset.di.AssetModule;
import com.disney.ix.asset.di.AssetModule_BindsActivePathProviderFactory;
import com.disney.ix.asset.di.AssetModule_ProvidesDownloadManagerFactory;
import com.disney.ix.asset.domain.provider.PathProvider;
import com.disney.ix.asset.domain.repository.GameAssetsRepository;
import com.disney.ix.asset.domain.repository.GameAssetsRepository_Factory;
import com.disney.ix.asset.domain.service.AssetDownloadService;
import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import com.disney.ix.asset.domain.usecase.AssetExistsUseCase_Factory;
import com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase_Factory;
import com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase;
import com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase_Factory;
import com.disney.ix.asset.domain.usecase.GetAssetProgressUseCase;
import com.disney.ix.asset.domain.usecase.GetAssetProgressUseCase_Factory;
import com.disney.ix.asset.domain.usecase.GetDataAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.GetDataAssetByNameUseCase_Factory;
import com.disney.ix.asset.domain.usecase.GetGameAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.GetGameAssetByNameUseCase_Factory;
import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase;
import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase_Factory;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase_Factory;
import com.disney.ix.asset.domain.usecase.fetch.AsyncFetchAssetUseCase;
import com.disney.ix.asset.domain.usecase.fetch.AsyncFetchAssetUseCase_Factory;
import com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase;
import com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase_Factory;
import com.disney.ix.asset.domain.usecase.fetch.AwaitFetchAssetUseCase;
import com.disney.ix.asset.domain.usecase.fetch.AwaitFetchAssetUseCase_Factory;
import com.disney.ix.asset.domain.usecase.fetch.AwaitFetchGameAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.fetch.AwaitFetchGameAssetByNameUseCase_Factory;
import com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsUseCase;
import com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsUseCase_Factory;
import com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsWithProgressUseCase;
import com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsWithProgressUseCase_Factory;
import com.disney.ix.asset.domain.usecase.fetch.GetAllMissingAssetVersionsUseCase;
import com.disney.ix.asset.domain.usecase.fetch.GetAllMissingAssetVersionsUseCase_Factory;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.braze.BrazeManager;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.fcm.FcmTokenMigrationEncrypt;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.network.interceptors.CacheControlInterceptor;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import com.go.disney.disneycruise.onboard.analytics.OnboardShipSelectionAnalytics;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateRepository;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxyImpl;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxyImpl_Factory;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient_Factory;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesPreferences;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesPreferences_Factory;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.globaleagle.local.GlobalEagleLocalDataSource;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleApiClient;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleRemoteDataSource;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardSettings;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics.PlayReportingEventsImpl;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics.PlayReportingEventsImpl_Factory;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager_Factory;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository_Factory;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.PlayRemoteConfigApiClient;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.PlayRemoteConfigApiClient_Factory;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiClient;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiService;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings_Factory;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.onboard.util.DateChangedLiveData;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import com.go.disney.disneycruise.util.NetworkConnectivityLiveData;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardCommonsComponent {
    private DaggerDclOnBoardCommonsComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private AssetModule assetModule;
        private DclCommonsComponent dclCommonsComponent;
        private DclOnBoardCommonsModule dclOnBoardCommonsModule;

        private Builder() {
        }

        public Builder dclOnBoardCommonsModule(DclOnBoardCommonsModule dclOnBoardCommonsModule) {
            this.dclOnBoardCommonsModule = (DclOnBoardCommonsModule) Preconditions.checkNotNull(dclOnBoardCommonsModule);
            return this;
        }

        public Builder assetModule(AssetModule assetModule) {
            this.assetModule = (AssetModule) Preconditions.checkNotNull(assetModule);
            return this;
        }

        public Builder dclCommonsComponent(DclCommonsComponent dclCommonsComponent) {
            this.dclCommonsComponent = (DclCommonsComponent) Preconditions.checkNotNull(dclCommonsComponent);
            return this;
        }

        public DclOnBoardCommonsComponent build() {
            if (this.dclOnBoardCommonsModule == null) {
                this.dclOnBoardCommonsModule = new DclOnBoardCommonsModule();
            }
            if (this.assetModule == null) {
                this.assetModule = new AssetModule();
            }
            Preconditions.checkBuilderRequirement(this.dclCommonsComponent, DclCommonsComponent.class);
            return new DclOnBoardCommonsComponentImpl(this.dclOnBoardCommonsModule, this.assetModule, this.dclCommonsComponent);
        }
    }

    private static final class DclOnBoardCommonsComponentImpl implements DclOnBoardCommonsComponent {
        Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
        Provider<AsyncFetchAssetUseCase> asyncFetchAssetUseCaseProvider;
        Provider<AsyncFetchGameAndDataAssetsUseCase> asyncFetchGameAndDataAssetsUseCaseProvider;
        Provider<AwaitFetchAssetUseCase> awaitFetchAssetUseCaseProvider;
        Provider<AwaitFetchGameAssetByNameUseCase> awaitFetchGameAssetByNameUseCaseProvider;
        Provider<PathProvider> bindsActivePathProvider;
        Provider<ConfigBaseProxyImpl> configBaseProxyImplProvider;
        private final DclCommonsComponent dclCommonsComponent;
        private final DclOnBoardCommonsComponentImpl dclOnBoardCommonsComponentImpl = this;
        private final DclOnBoardCommonsModule dclOnBoardCommonsModule;
        Provider<DisneyUnchartedAdventuresSettings> disneyUnchartedAdventuresSettingsProvider;
        Provider<FavoritesPreferences> favoritesPreferencesProvider;
        Provider<FetchAllRequiredAssetsUseCase> fetchAllRequiredAssetsUseCaseProvider;
        Provider<FetchAllRequiredAssetsWithProgressUseCase> fetchAllRequiredAssetsWithProgressUseCaseProvider;
        Provider<GameAssetsRepository> gameAssetsRepositoryProvider;
        Provider<GetAllAssetsProgressUseCase> getAllAssetsProgressUseCaseProvider;
        Provider<GetAllMissingAssetVersionsUseCase> getAllMissingAssetVersionsUseCaseProvider;
        Provider<GetAssetProgressUseCase> getAssetProgressUseCaseProvider;
        Provider<GetDataAssetByNameUseCase> getDataAssetByNameUseCaseProvider;
        Provider<GetGameAssetByNameUseCase> getGameAssetByNameUseCaseProvider;
        Provider<IsValidAssetUseCase> isValidAssetUseCaseProvider;
        Provider<OnboardPlayRemoteConfigManager> onboardPlayRemoteConfigManagerProvider;
        Provider<PlayRemoteConfigApiClient> playRemoteConfigApiClientProvider;
        Provider<PlayRemoteConfigRepository> playRemoteConfigRepositoryProvider;
        Provider<PlayReportingEventsImpl> playReportingEventsImplProvider;
        Provider<AcceptanceServiceManager> provideAcceptanceServiceManagerProvider;
        Provider<AdobeAnalyticsHelper> provideAdobeAnalyticsHelperProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<Application> provideApplicationProvider;
        Provider<AssetDownloadService> provideAssetDownloadServiceProvider;
        Provider<AssetManager> provideAssetManagerProvider;
        Provider<SharedPreferences> provideAtHomeToOnboardSettingsPreferencesProvider;
        Provider<ConfigApiClient> provideConfigApiClientProvider;
        Provider<ConfigBaseProxy> provideConfigProxyProvider;
        Provider<CoroutineDispatcherProvider> provideCoroutineDispatcherProvider;
        Provider<DclApplicationGlobalActionListener> provideDclApplicationGlobalActionListenerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<DclSettings> provideDclSettingsProvider;
        Provider<DownloadModelManager> provideDownloadModelManagerProvider;
        Provider<DuaAssetManager> provideDuaAssetManagerProvider;
        Provider<SharedPreferences> provideFavoritePreferencesProvider;
        Provider<FavoritesApiClient> provideFavoritesApiClientProvider;
        Provider<FavoritesRepository> provideFavoritesRepositoryProvider;
        Provider<GameAssetsRemoteService> provideGameAssetsRemoteServiceProvider;
        Provider<GlobalEagleApiClient> provideGlobalEagleApiClientProvider;
        Provider<GlobalEagleLocalDataSource> provideGlobalEagleLocalDataSourceProvider;
        Provider<GlobalEagleRemoteDataSource> provideGlobalEagleRemoteDataSourceProvider;
        Provider<GlobalEagleRepository> provideGlobalEagleRepositoryProvider;
        Provider<GlobalEagleViewModelFactory> provideGlobalEagleViewModelFactoryProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<GuestApiClient> provideGuestApiClientProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<GuestRepository> provideGuestRepositoryProvider;
        Provider<MusterDrillManager> provideMusterDrillManagerProvider;
        Provider<MusterDrillSettings> provideMusterDrillSettingsProvider;
        Provider<NetworkConnectionHelper> provideNetworkConnectionHelperProvider;
        Provider<NetworkPreferences> provideNetworkPreferencesProvider;
        Provider<NewRelicDeepLinkHandler> provideNewRelicDeepLinkHandlerProvider;
        Provider<NotificationsSettings> provideNotificationsSettingsProvider;
        Provider<OnBoardBookableSettings> provideOnBoardBookableSettingsProvider;
        Provider<OnBoardDclRouter> provideOnBoardDclRouterProvider;
        Provider<OnBoardMetricsAnalyticsHelper> provideOnBoardMetricsAnalyticsHelperProvider;
        Provider<OnBoardPNAnalyticsManager> provideOnBoardPNAnalyticsManagerProvider;
        Provider<PlayRemoteConfigManager> providePlayRemoteConfigManagerProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<RemoteGtmKeysRepeatingStore> provideRemoteGtmKeysRepeatingStoreProvider;
        Provider<PlayReportingEvents> provideReportingEventsProvider;
        Provider<RetrofitHelper> provideRetrofitHelperProvider;
        Provider<ShipImageUtils> provideShipImageUtilsProvider;
        Provider<VirtualGuestServicesChatSettings> provideVirtualGuestServicesChatSettingsProvider;
        Provider<VirtualGuestServicesManager> provideVirtualGuestServicesManagerProvider;
        Provider<VoyageShipData> provideVoyageShipDataProvider;
        Provider<VoyageStateCalculator> provideVoyageStateCalculatorProvider;
        Provider<VoyageStateLocalDataSource> provideVoyageStateLocalDataSourceProvider;
        Provider<VoyageStateManager> provideVoyageStateManagerProvider;
        Provider<VoyageStateRepository> provideVoyageStateRepositoryProvider;
        Provider<XControlRegisterApiClient> provideXControlRegisterApiClientProvider;
        Provider<XControlRegisterApiService> provideXControlRegisterApiServiceProvider;
        Provider<XControlRepository> provideXControlRepositoryProvider;
        Provider<DownloadManager> providesDownloadManagerProvider;
        Provider<ResolveActiveAssetPathUseCase> resolveActiveAssetPathUseCaseProvider;

        DclOnBoardCommonsComponentImpl(DclOnBoardCommonsModule dclOnBoardCommonsModuleParam, AssetModule assetModuleParam, DclCommonsComponent dclCommonsComponentParam) {
            this.dclCommonsComponent = dclCommonsComponentParam;
            this.dclOnBoardCommonsModule = dclOnBoardCommonsModuleParam;
            initialize(dclOnBoardCommonsModuleParam, assetModuleParam, dclCommonsComponentParam);
            initialize2(dclOnBoardCommonsModuleParam, assetModuleParam, dclCommonsComponentParam);
            initialize3(dclOnBoardCommonsModuleParam, assetModuleParam, dclCommonsComponentParam);
            initialize4(dclOnBoardCommonsModuleParam, assetModuleParam, dclCommonsComponentParam);
        }

        ConfigBaseProxyImpl configBaseProxyImpl() {
            return new ConfigBaseProxyImpl((GtmConfig) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGtmConfig()), (RemoteConfig) this.provideRemoteConfigProvider.get(), (Context) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationContext()), (RemoteGtmKeysRepeatingStore) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRemoteGtmKeysRepeatingStore()));
        }

        PlayRemoteConfigApiClient playRemoteConfigApiClient() {
            return new PlayRemoteConfigApiClient((RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRetrofitHelper()), (RemoteConfig) this.provideRemoteConfigProvider.get(), provideConfigProxy(), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationConfiguration()));
        }

        PlayReportingEventsImpl playReportingEventsImpl() {
            return new PlayReportingEventsImpl((AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper()));
        }

        private void initialize(final DclOnBoardCommonsModule dclOnBoardCommonsModuleParam, final AssetModule assetModuleParam, final DclCommonsComponent dclCommonsComponentParam) {
            this.provideAdobeAnalyticsHelperProvider = new ProvideAdobeAnalyticsHelperProvider(dclCommonsComponentParam);
            this.provideVoyageShipDataProvider = new ProvideVoyageShipDataProvider(dclCommonsComponentParam);
            ProvideGuestDataProvider provideGuestDataProvider = new ProvideGuestDataProvider(dclCommonsComponentParam);
            this.provideGuestDataProvider = provideGuestDataProvider;
            this.provideDclOnBoardAnalyticsHelperProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideDclOnBoardAnalyticsHelperFactory.create(dclOnBoardCommonsModuleParam, this.provideAdobeAnalyticsHelperProvider, this.provideVoyageShipDataProvider, provideGuestDataProvider));
            ProvideAppMetricsHelperProvider provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclCommonsComponentParam);
            this.provideAppMetricsHelperProvider = provideAppMetricsHelperProvider;
            this.provideOnBoardMetricsAnalyticsHelperProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideOnBoardMetricsAnalyticsHelperFactory.create(dclOnBoardCommonsModuleParam, provideAppMetricsHelperProvider));
            this.provideGtmConfigProvider = new ProvideGtmConfigProvider(dclCommonsComponentParam);
            ProvideRetrofitHelperProvider provideRetrofitHelperProvider = new ProvideRetrofitHelperProvider(dclCommonsComponentParam);
            this.provideRetrofitHelperProvider = provideRetrofitHelperProvider;
            this.provideConfigApiClientProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideConfigApiClientFactory.create(dclOnBoardCommonsModuleParam, this.provideGtmConfigProvider, provideRetrofitHelperProvider));
            this.provideDclSettingsProvider = new ProvideDclSettingsProvider(dclCommonsComponentParam);
            this.provideApplicationContextProvider = new ProvideApplicationContextProvider(dclCommonsComponentParam);
            this.provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclCommonsComponentParam);
            ProvideNetworkPreferencesProvider provideNetworkPreferencesProvider = new ProvideNetworkPreferencesProvider(dclCommonsComponentParam);
            this.provideNetworkPreferencesProvider = provideNetworkPreferencesProvider;
            this.provideRemoteConfigProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideRemoteConfigFactory.create(dclOnBoardCommonsModuleParam, this.provideConfigApiClientProvider, this.provideDclSettingsProvider, this.provideApplicationContextProvider, this.provideApplicationConfigurationProvider, this.provideAppMetricsHelperProvider, provideNetworkPreferencesProvider));
            ProvideRemoteGtmKeysRepeatingStoreProvider provideRemoteGtmKeysRepeatingStoreProvider = new ProvideRemoteGtmKeysRepeatingStoreProvider(dclCommonsComponentParam);
            this.provideRemoteGtmKeysRepeatingStoreProvider = provideRemoteGtmKeysRepeatingStoreProvider;
            ConfigBaseProxyImpl_Factory configBaseProxyImpl_FactoryCreate = ConfigBaseProxyImpl_Factory.create(this.provideGtmConfigProvider, this.provideRemoteConfigProvider, this.provideApplicationContextProvider, provideRemoteGtmKeysRepeatingStoreProvider);
            this.configBaseProxyImplProvider = configBaseProxyImpl_FactoryCreate;
            Provider<GuestApiClient> provider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGuestApiClientFactory.create(dclOnBoardCommonsModuleParam, this.provideRemoteConfigProvider, this.provideGuestDataProvider, this.provideRetrofitHelperProvider, this.provideApplicationConfigurationProvider, configBaseProxyImpl_FactoryCreate));
            this.provideGuestApiClientProvider = provider;
            this.provideGuestRepositoryProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGuestRepositoryFactory.create(dclOnBoardCommonsModuleParam, provider, this.provideVoyageShipDataProvider, this.provideGuestDataProvider));
            ProvideNetworkConnectionHelperProvider provideNetworkConnectionHelperProvider = new ProvideNetworkConnectionHelperProvider(dclCommonsComponentParam);
            this.provideNetworkConnectionHelperProvider = provideNetworkConnectionHelperProvider;
            this.provideVoyageStateCalculatorProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory.create(dclOnBoardCommonsModuleParam, this.provideVoyageShipDataProvider, provideNetworkConnectionHelperProvider));
            ProvideApplicationProvider provideApplicationProvider = new ProvideApplicationProvider(dclCommonsComponentParam);
            this.provideApplicationProvider = provideApplicationProvider;
            Provider<VoyageStateLocalDataSource> provider2 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideVoyageStateLocalDataSourceFactory.create(dclOnBoardCommonsModuleParam, provideApplicationProvider));
            this.provideVoyageStateLocalDataSourceProvider = provider2;
            Provider<VoyageStateRepository> provider3 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory.create(dclOnBoardCommonsModuleParam, provider2));
            this.provideVoyageStateRepositoryProvider = provider3;
            this.provideVoyageStateManagerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideVoyageStateManagerFactory.create(dclOnBoardCommonsModuleParam, this.provideOnBoardMetricsAnalyticsHelperProvider, this.provideDclOnBoardAnalyticsHelperProvider, provider3, this.provideVoyageStateCalculatorProvider));
            this.provideGlobalEagleApiClientProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGlobalEagleApiClientFactory.create(dclOnBoardCommonsModuleParam, this.provideRetrofitHelperProvider, this.provideGtmConfigProvider, this.provideRemoteConfigProvider));
        }

        private void initialize2(final DclOnBoardCommonsModule dclOnBoardCommonsModuleParam, final AssetModule assetModuleParam, final DclCommonsComponent dclCommonsComponentParam) {
            this.provideGlobalEagleRemoteDataSourceProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory.create(dclOnBoardCommonsModuleParam, this.provideGlobalEagleApiClientProvider));
            this.provideGlobalEagleLocalDataSourceProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGlobalEagleLocalDataSourceFactory.create(dclOnBoardCommonsModuleParam, this.provideApplicationProvider));
            Provider<NotificationsSettings> provider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideNotificationsSettingsFactory.create(dclOnBoardCommonsModuleParam, this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider));
            this.provideNotificationsSettingsProvider = provider;
            Provider<GlobalEagleRepository> provider2 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGlobalEagleRepositoryFactory.create(dclOnBoardCommonsModuleParam, this.provideGlobalEagleRemoteDataSourceProvider, this.provideGlobalEagleLocalDataSourceProvider, this.provideVoyageStateLocalDataSourceProvider, this.provideVoyageShipDataProvider, this.provideNetworkConnectionHelperProvider, this.provideGuestDataProvider, provider));
            this.provideGlobalEagleRepositoryProvider = provider2;
            this.provideGlobalEagleViewModelFactoryProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGlobalEagleViewModelFactoryFactory.create(dclOnBoardCommonsModuleParam, provider2, this.provideRemoteConfigProvider));
            this.provideShipImageUtilsProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideShipImageUtilsFactory.create(dclOnBoardCommonsModuleParam, this.provideVoyageShipDataProvider));
            this.provideOnBoardBookableSettingsProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideOnBoardBookableSettingsFactory.create(dclOnBoardCommonsModuleParam, this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider));
            this.provideDclApplicationGlobalActionListenerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideDclApplicationGlobalActionListenerFactory.create(dclOnBoardCommonsModuleParam, this.provideApplicationProvider));
            DclOnBoardCommonsModule_ProvideConfigProxyFactory dclOnBoardCommonsModule_ProvideConfigProxyFactoryCreate = DclOnBoardCommonsModule_ProvideConfigProxyFactory.create(dclOnBoardCommonsModuleParam, this.configBaseProxyImplProvider);
            this.provideConfigProxyProvider = dclOnBoardCommonsModule_ProvideConfigProxyFactoryCreate;
            this.provideFavoritesApiClientProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideFavoritesApiClientFactory.create(dclOnBoardCommonsModuleParam, this.provideRetrofitHelperProvider, this.provideRemoteConfigProvider, dclOnBoardCommonsModule_ProvideConfigProxyFactoryCreate));
            Provider<SharedPreferences> provider3 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideFavoritePreferencesFactory.create(dclOnBoardCommonsModuleParam, this.provideApplicationContextProvider));
            this.provideFavoritePreferencesProvider = provider3;
            FavoritesPreferences_Factory favoritesPreferences_FactoryCreate = FavoritesPreferences_Factory.create(provider3);
            this.favoritesPreferencesProvider = favoritesPreferences_FactoryCreate;
            this.provideFavoritesRepositoryProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory.create(dclOnBoardCommonsModuleParam, this.provideFavoritesApiClientProvider, favoritesPreferences_FactoryCreate));
            this.assemblyServiceApiClientProvider = DoubleCheck.provider(AssemblyServiceApiClient_Factory.create(this.provideRemoteConfigProvider, this.provideConfigProxyProvider, this.provideRetrofitHelperProvider, this.provideGuestDataProvider));
            Provider<VirtualGuestServicesChatSettings> provider4 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideVirtualGuestServicesChatSettingsFactory.create(dclOnBoardCommonsModuleParam, this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider));
            this.provideVirtualGuestServicesChatSettingsProvider = provider4;
            this.provideVirtualGuestServicesManagerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideVirtualGuestServicesManagerFactory.create(dclOnBoardCommonsModuleParam, this.provideGuestDataProvider, this.assemblyServiceApiClientProvider, provider4));
            ProvideNewRelicDeepLinkHandlerProvider provideNewRelicDeepLinkHandlerProvider = new ProvideNewRelicDeepLinkHandlerProvider(dclCommonsComponentParam);
            this.provideNewRelicDeepLinkHandlerProvider = provideNewRelicDeepLinkHandlerProvider;
            this.provideOnBoardDclRouterProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory.create(dclOnBoardCommonsModuleParam, this.provideGuestDataProvider, provideNewRelicDeepLinkHandlerProvider));
            Provider<MusterDrillSettings> provider5 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideMusterDrillSettingsFactory.create(dclOnBoardCommonsModuleParam, this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider));
            this.provideMusterDrillSettingsProvider = provider5;
            this.provideMusterDrillManagerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideMusterDrillManagerFactory.create(dclOnBoardCommonsModuleParam, this.provideGuestDataProvider, this.assemblyServiceApiClientProvider, provider5));
            this.provideDownloadModelManagerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory.create(dclOnBoardCommonsModuleParam, this.assemblyServiceApiClientProvider));
            this.provideOnBoardPNAnalyticsManagerProvider = SingleCheck.provider(DclOnBoardCommonsModule_ProvideOnBoardPNAnalyticsManagerFactory.create(dclOnBoardCommonsModuleParam, this.provideDclOnBoardAnalyticsHelperProvider));
            this.provideAcceptanceServiceManagerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory.create(dclOnBoardCommonsModuleParam, this.assemblyServiceApiClientProvider));
            this.playRemoteConfigApiClientProvider = PlayRemoteConfigApiClient_Factory.create(this.provideRetrofitHelperProvider, this.provideRemoteConfigProvider, this.provideConfigProxyProvider, this.provideApplicationConfigurationProvider);
            this.provideCoroutineDispatcherProvider = new ProvideCoroutineDispatcherProviderProvider(dclCommonsComponentParam);
        }

        private void initialize3(final DclOnBoardCommonsModule dclOnBoardCommonsModuleParam, final AssetModule assetModuleParam, final DclCommonsComponent dclCommonsComponentParam) {
            this.playRemoteConfigRepositoryProvider = PlayRemoteConfigRepository_Factory.create(this.playRemoteConfigApiClientProvider, this.provideCoroutineDispatcherProvider);
            this.disneyUnchartedAdventuresSettingsProvider = DisneyUnchartedAdventuresSettings_Factory.create(this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider);
            PlayReportingEventsImpl_Factory playReportingEventsImpl_FactoryCreate = PlayReportingEventsImpl_Factory.create(this.provideAppMetricsHelperProvider);
            this.playReportingEventsImplProvider = playReportingEventsImpl_FactoryCreate;
            DclOnBoardCommonsModule_ProvideReportingEventsFactory dclOnBoardCommonsModule_ProvideReportingEventsFactoryCreate = DclOnBoardCommonsModule_ProvideReportingEventsFactory.create(dclOnBoardCommonsModuleParam, playReportingEventsImpl_FactoryCreate);
            this.provideReportingEventsProvider = dclOnBoardCommonsModule_ProvideReportingEventsFactoryCreate;
            Provider<OnboardPlayRemoteConfigManager> provider = DoubleCheck.provider(OnboardPlayRemoteConfigManager_Factory.create(this.playRemoteConfigRepositoryProvider, this.disneyUnchartedAdventuresSettingsProvider, dclOnBoardCommonsModule_ProvideReportingEventsFactoryCreate));
            this.onboardPlayRemoteConfigManagerProvider = provider;
            Provider<PlayRemoteConfigManager> provider2 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvidePlayRemoteConfigManagerFactory.create(dclOnBoardCommonsModuleParam, provider));
            this.providePlayRemoteConfigManagerProvider = provider2;
            Provider<GameAssetsRemoteService> provider3 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideGameAssetsRemoteServiceFactory.create(dclOnBoardCommonsModuleParam, provider2));
            this.provideGameAssetsRemoteServiceProvider = provider3;
            this.gameAssetsRepositoryProvider = GameAssetsRepository_Factory.create(provider3);
            AssetModule_BindsActivePathProviderFactory assetModule_BindsActivePathProviderFactoryCreate = AssetModule_BindsActivePathProviderFactory.create(assetModuleParam, this.provideApplicationContextProvider);
            this.bindsActivePathProvider = assetModule_BindsActivePathProviderFactoryCreate;
            this.resolveActiveAssetPathUseCaseProvider = ResolveActiveAssetPathUseCase_Factory.create(assetModule_BindsActivePathProviderFactoryCreate);
            IsValidAssetUseCase_Factory isValidAssetUseCase_FactoryCreate = IsValidAssetUseCase_Factory.create(AssetExistsUseCase_Factory.create());
            this.isValidAssetUseCaseProvider = isValidAssetUseCase_FactoryCreate;
            this.getAllMissingAssetVersionsUseCaseProvider = GetAllMissingAssetVersionsUseCase_Factory.create(this.gameAssetsRepositoryProvider, this.resolveActiveAssetPathUseCaseProvider, isValidAssetUseCase_FactoryCreate);
            AssetModule_ProvidesDownloadManagerFactory assetModule_ProvidesDownloadManagerFactoryCreate = AssetModule_ProvidesDownloadManagerFactory.create(assetModuleParam, this.provideApplicationContextProvider);
            this.providesDownloadManagerProvider = assetModule_ProvidesDownloadManagerFactoryCreate;
            Provider<AssetDownloadService> provider4 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideAssetDownloadServiceFactory.create(dclOnBoardCommonsModuleParam, this.provideApplicationContextProvider, assetModule_ProvidesDownloadManagerFactoryCreate));
            this.provideAssetDownloadServiceProvider = provider4;
            AsyncFetchAssetUseCase_Factory asyncFetchAssetUseCase_FactoryCreate = AsyncFetchAssetUseCase_Factory.create(provider4);
            this.asyncFetchAssetUseCaseProvider = asyncFetchAssetUseCase_FactoryCreate;
            this.fetchAllRequiredAssetsUseCaseProvider = FetchAllRequiredAssetsUseCase_Factory.create(asyncFetchAssetUseCase_FactoryCreate, this.isValidAssetUseCaseProvider);
            this.asyncFetchGameAndDataAssetsUseCaseProvider = AsyncFetchGameAndDataAssetsUseCase_Factory.create(DeleteAssetsUseCase_Factory.create(), this.getAllMissingAssetVersionsUseCaseProvider, this.fetchAllRequiredAssetsUseCaseProvider, this.resolveActiveAssetPathUseCaseProvider, this.isValidAssetUseCaseProvider);
            GetAssetProgressUseCase_Factory getAssetProgressUseCase_FactoryCreate = GetAssetProgressUseCase_Factory.create(this.provideAssetDownloadServiceProvider);
            this.getAssetProgressUseCaseProvider = getAssetProgressUseCase_FactoryCreate;
            GetAllAssetsProgressUseCase_Factory getAllAssetsProgressUseCase_FactoryCreate = GetAllAssetsProgressUseCase_Factory.create(getAssetProgressUseCase_FactoryCreate);
            this.getAllAssetsProgressUseCaseProvider = getAllAssetsProgressUseCase_FactoryCreate;
            this.fetchAllRequiredAssetsWithProgressUseCaseProvider = FetchAllRequiredAssetsWithProgressUseCase_Factory.create(this.fetchAllRequiredAssetsUseCaseProvider, this.getAllMissingAssetVersionsUseCaseProvider, getAllAssetsProgressUseCase_FactoryCreate, this.resolveActiveAssetPathUseCaseProvider);
            AwaitFetchAssetUseCase_Factory awaitFetchAssetUseCase_FactoryCreate = AwaitFetchAssetUseCase_Factory.create(this.provideAssetDownloadServiceProvider);
            this.awaitFetchAssetUseCaseProvider = awaitFetchAssetUseCase_FactoryCreate;
            AwaitFetchGameAssetByNameUseCase_Factory awaitFetchGameAssetByNameUseCase_FactoryCreate = AwaitFetchGameAssetByNameUseCase_Factory.create(this.gameAssetsRepositoryProvider, this.resolveActiveAssetPathUseCaseProvider, awaitFetchAssetUseCase_FactoryCreate);
            this.awaitFetchGameAssetByNameUseCaseProvider = awaitFetchGameAssetByNameUseCase_FactoryCreate;
            this.getGameAssetByNameUseCaseProvider = GetGameAssetByNameUseCase_Factory.create(awaitFetchGameAssetByNameUseCase_FactoryCreate, AssetExistsUseCase_Factory.create(), this.resolveActiveAssetPathUseCaseProvider);
            GetDataAssetByNameUseCase_Factory getDataAssetByNameUseCase_FactoryCreate = GetDataAssetByNameUseCase_Factory.create(this.awaitFetchGameAssetByNameUseCaseProvider, AssetExistsUseCase_Factory.create(), this.resolveActiveAssetPathUseCaseProvider);
            this.getDataAssetByNameUseCaseProvider = getDataAssetByNameUseCase_FactoryCreate;
            this.provideAssetManagerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideAssetManagerFactory.create(dclOnBoardCommonsModuleParam, this.asyncFetchGameAndDataAssetsUseCaseProvider, this.fetchAllRequiredAssetsWithProgressUseCaseProvider, this.getGameAssetByNameUseCaseProvider, getDataAssetByNameUseCase_FactoryCreate, DeleteAssetsUseCase_Factory.create(), this.bindsActivePathProvider));
        }

        private void initialize4(final DclOnBoardCommonsModule dclOnBoardCommonsModuleParam, final AssetModule assetModuleParam, final DclCommonsComponent dclCommonsComponentParam) {
            this.provideDuaAssetManagerProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideDuaAssetManagerFactory.create(dclOnBoardCommonsModuleParam, this.provideAssetManagerProvider, this.disneyUnchartedAdventuresSettingsProvider, this.provideReportingEventsProvider));
            this.provideAtHomeToOnboardSettingsPreferencesProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory.create(dclOnBoardCommonsModuleParam, this.provideApplicationContextProvider));
            Provider<XControlRegisterApiService> provider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideXControlRegisterApiServiceFactory.create(dclOnBoardCommonsModuleParam, this.provideRetrofitHelperProvider, this.provideRemoteConfigProvider));
            this.provideXControlRegisterApiServiceProvider = provider;
            Provider<XControlRegisterApiClient> provider2 = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideXControlRegisterApiClientFactory.create(dclOnBoardCommonsModuleParam, provider, this.provideGuestDataProvider, this.provideRemoteConfigProvider));
            this.provideXControlRegisterApiClientProvider = provider2;
            this.provideXControlRepositoryProvider = DoubleCheck.provider(DclOnBoardCommonsModule_ProvideXControlRepositoryFactory.create(dclOnBoardCommonsModuleParam, provider2, this.provideNetworkConnectionHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public Application provideApplication() {
            return (Application) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplication());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public Context provideApplicationContext() {
            return (Context) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationContext());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ParkAppConfiguration provideApplicationConfiguration() {
            return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationConfiguration());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AppMetricsHelper provideAppMetricsHelper() {
            return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public DclSettings provideDclSettings() {
            return (DclSettings) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideDclSettings());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public UniversalNotificationWrapper provideUniversalNotificationsWrapper() {
            return (UniversalNotificationWrapper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideUniversalNotificationWrapper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AdobeAnalyticsHelper provideAdobeAnalyticsHelper() {
            return (AdobeAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAdobeAnalyticsHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GtmConfig provideGtmConfig() {
            return (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGtmConfig());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public EntryPointPreferences provideEntryPointPreferences() {
            return (EntryPointPreferences) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideEntryPointPreferences());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public BannerHelper provideBannerHelper() {
            return (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideBannerHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GpsConnectionHelper provideGpsConnectionHelper() {
            return (GpsConnectionHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGpsConnectionHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public NetworkConnectionHelper provideNetworkConnectionHelper() {
            return (NetworkConnectionHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNetworkConnectionHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public NotificationsPermissionHelper provideNotificationsPermissionHelper() {
            return (NotificationsPermissionHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNotificationsPermissionHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public CacheControlInterceptor provideCacheControlInterceptor() {
            return (CacheControlInterceptor) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideCacheControlInterceptor());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ProxyConfigurations provideProxyConfigurations() {
            return (ProxyConfigurations) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideProxyConfigurations());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public RetrofitHelper provideRetrofitHelper() {
            return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRetrofitHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public FcmTokenData provideFcmTokenData() {
            return (FcmTokenData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideFcmTokenData());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public FcmTokenMigrationEncrypt provideFcmTokenMigrationEncrypt() {
            return (FcmTokenMigrationEncrypt) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideFcmTokenMigrationEncrypt());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public NetworkConnectivityLiveData provideNetworkConnectivityLiveData() {
            return (NetworkConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNetworkConnectivityLiveData());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ShipConnectivityLiveData provideShipConnectivityLiveData() {
            return (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideShipConnectivityLiveData());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public RefreshSchedulerLiveData provideRefreshSchedulerLiveData() {
            return (RefreshSchedulerLiveData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRefreshSchedulerLiveData());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public DateChangedLiveData provideDateChangedLiveData() {
            return new DateChangedLiveData((Application) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplication()));
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public NotificationsPermissionStatusLiveData provideNotificationsPermissionStatusLiveData() {
            return (NotificationsPermissionStatusLiveData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNotificationsPermissionStatusLiveData());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public CacheControl provideCacheControl() {
            return (CacheControl) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideCacheControl());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper() {
            return (DclOnBoardAnalyticsHelper) this.provideDclOnBoardAnalyticsHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public OnboardShipSelectionAnalytics provideOnboardShipSelectionAnalytics() {
            return new OnboardShipSelectionAnalytics((DclOnBoardAnalyticsHelper) this.provideDclOnBoardAnalyticsHelperProvider.get());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public OnBoardMetricsAnalyticsHelper provideOnBoardMetricsAnalyticsHelper() {
            return (OnBoardMetricsAnalyticsHelper) this.provideOnBoardMetricsAnalyticsHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public RemoteConfig provideRemoteConfig() {
            return (RemoteConfig) this.provideRemoteConfigProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ConfigBaseProxy provideConfigProxy() {
            return DclOnBoardCommonsModule_ProvideConfigProxyFactory.provideConfigProxy(this.dclOnBoardCommonsModule, configBaseProxyImpl());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public RemoteGtmKeysRepeatingStore provideRemoteGtmKeysRepeatingStore() {
            return (RemoteGtmKeysRepeatingStore) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRemoteGtmKeysRepeatingStore());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public VoyageShipData provideVoyageShipData() {
            return (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideVoyageShipData());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GuestData provideGuestData() {
            return (GuestData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGuestData());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GuestRepository provideGuestRepository() {
            return (GuestRepository) this.provideGuestRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GuestApiClient provideGuestApiClient() {
            return (GuestApiClient) this.provideGuestApiClientProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public VoyageStateCalculator provideVoyageStateCalculator() {
            return (VoyageStateCalculator) this.provideVoyageStateCalculatorProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public VoyageStateRepository provideVoyageStateRepository() {
            return (VoyageStateRepository) this.provideVoyageStateRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public VoyageStateManager provideVoyageStateManager() {
            return (VoyageStateManager) this.provideVoyageStateManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GlobalEagleViewModelFactory provideGlobalEagleViewModelFactory() {
            return (GlobalEagleViewModelFactory) this.provideGlobalEagleViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GlobalEagleRepository provideGlobalEagleRepository() {
            return (GlobalEagleRepository) this.provideGlobalEagleRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ShipImageUtils provideShipImageUtils() {
            return (ShipImageUtils) this.provideShipImageUtilsProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public Executor provideExecutor() {
            return (Executor) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideExecutor());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public NotificationsSettings provideNotificationsSettings() {
            return (NotificationsSettings) this.provideNotificationsSettingsProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public OnBoardBookableSettings provideOnBoardBookableSettings() {
            return (OnBoardBookableSettings) this.provideOnBoardBookableSettingsProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public NetworkPreferences provideNetworkPreferences() {
            return (NetworkPreferences) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNetworkPreferences());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public void inject(DclOnBoardActivity dclOnBoardActivity) {
            injectDclOnBoardActivity(dclOnBoardActivity);
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public void inject(DclFragment dclFragment) {
            injectDclFragment(dclFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public FavoritesRepository provideFavoritesRepository() {
            return (FavoritesRepository) this.provideFavoritesRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public FavoritesApiClient provideFavoritesApiClient() {
            return (FavoritesApiClient) this.provideFavoritesApiClientProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AssemblyServiceApiClient provideAssemblyServiceApiClient() {
            return (AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public VirtualGuestServicesManager provideVirtualGuestServicesManager() {
            return (VirtualGuestServicesManager) this.provideVirtualGuestServicesManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ResourceProvider provideResourcesProvider() {
            return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideResourcesProvider());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public Navigator.NavigationListener provideNavigationListener() {
            return (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNavigationListener());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public OnBoardDclRouter provideOnBoardDclRouter() {
            return (OnBoardDclRouter) this.provideOnBoardDclRouterProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public DclDataStorage provideDclDataStorage() {
            return (DclDataStorage) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideDclDataStorage());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public MusterDrillManager provideMusterDrillManager() {
            return (MusterDrillManager) this.provideMusterDrillManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public MagicBandGuideApiRepository provideMagicBandGuideApiRepository() {
            return new MagicBandGuideApiRepository((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get(), (UnauthorizedHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideUnauthorizedHelper()));
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public DownloadModelManager provideDownloadModelManager() {
            return (DownloadModelManager) this.provideDownloadModelManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public MusterDrillSettings provideMusterDrillSettings() {
            return (MusterDrillSettings) this.provideMusterDrillSettingsProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public BrazeManager provideBrazeManager() {
            return (BrazeManager) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideBrazeManager());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AuthenticationListener provideNotificationAuthenticationListener() {
            return (AuthenticationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.notificationAuthenticationListener());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public DclApplicationGlobalActionListener provideDclApplicationGlobalActionListener() {
            return (DclApplicationGlobalActionListener) this.provideDclApplicationGlobalActionListenerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public OnBoardPNAnalyticsManager provideOnBoardPNAnalyticsManager() {
            return (OnBoardPNAnalyticsManager) this.provideOnBoardPNAnalyticsManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public MinorPermissionsSettings provideMinorPermissionsSettings() {
            return new MinorPermissionsSettings((RemoteConfig) this.provideRemoteConfigProvider.get(), (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGtmConfig()), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationConfiguration()));
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AcceptanceServiceManager provideAcceptanceServiceManager() {
            return (AcceptanceServiceManager) this.provideAcceptanceServiceManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ChildPermissionManager provideChildPermissionManager() {
            return new ChildPermissionManager((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public BadgeHelper provideBadgeHelper() {
            return (BadgeHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideBadgeHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public CryptoSecurityUtils provideCryptoSecurityUtils() {
            return (CryptoSecurityUtils) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideCryptoSecurityUtils());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AssetManager provideAssetManager() {
            return (AssetManager) this.provideAssetManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public GameAssetsRemoteService provideGameAssetsRemoteService() {
            return (GameAssetsRemoteService) this.provideGameAssetsRemoteServiceProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AssetDownloadService provideAssetDownloadService() {
            return (AssetDownloadService) this.provideAssetDownloadServiceProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public DuaAssetManager provideDuaAssetManager() {
            return (DuaAssetManager) this.provideDuaAssetManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public PlayRemoteConfigManager playRemoteConfigInterface() {
            return (PlayRemoteConfigManager) this.providePlayRemoteConfigManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public PlayRemoteConfigRepository provideConfigurationsRepository() {
            return new PlayRemoteConfigRepository(playRemoteConfigApiClient(), (CoroutineDispatcherProvider) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideCoroutineDispatcherProvider()));
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public PlayReportingEvents provideReportingEvents() {
            return DclOnBoardCommonsModule_ProvideReportingEventsFactory.provideReportingEvents(this.dclOnBoardCommonsModule, playReportingEventsImpl());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AtHomeToOnboardEmbarking provideAtHomeToOnboardEmbarking() {
            return new AtHomeToOnboardEmbarking((AtHomeToOnboardDataSource) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAtHomeToOnboardDataSource()), (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideVoyageShipData()), provideAtHomeToOnboardSettings());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public AtHomeToOnboardSettings provideAtHomeToOnboardSettings() {
            return new AtHomeToOnboardSettings((SharedPreferences) this.provideAtHomeToOnboardSettingsPreferencesProvider.get());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public FavoritesPreferences provideFavoritesPreferences() {
            return new FavoritesPreferences((SharedPreferences) this.provideFavoritePreferencesProvider.get());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public UnauthorizedHelper provideUnauthorizedHelper() {
            return (UnauthorizedHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideUnauthorizedHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public ShipTimeCache provideShipTimeCache() {
            return (ShipTimeCache) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideShipTimeCache());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public XControlRepository provideXControlRepository() {
            return (XControlRepository) this.provideXControlRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public CoroutineDispatcherProvider provideCoroutineDispatcherProvider() {
            return (CoroutineDispatcherProvider) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideCoroutineDispatcherProvider());
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent
        public OneTrustHelper provideOneTrustHelper() {
            return (OneTrustHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideOneTrustHelper());
        }

        private DclOnBoardActivity injectDclOnBoardActivity(DclOnBoardActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(instance, (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideShipConnectivityLiveData()));
            DclOnBoardActivity_MembersInjector.injectStateManager(instance, (VoyageStateManager) this.provideVoyageStateManagerProvider.get());
            DclOnBoardActivity_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGuestData()));
            DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(instance, (GlobalEagleViewModelFactory) this.provideGlobalEagleViewModelFactoryProvider.get());
            DclOnBoardActivity_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideVoyageShipData()));
            DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(instance, (DclApplicationGlobalActionListener) this.provideDclApplicationGlobalActionListenerProvider.get());
            return instance;
        }

        private DclFragment injectDclFragment(DclFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper()));
            return instance2;
        }

        private static final class ProvideAdobeAnalyticsHelperProvider implements Provider<AdobeAnalyticsHelper> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideAdobeAnalyticsHelperProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AdobeAnalyticsHelper m1355get() {
                return (AdobeAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAdobeAnalyticsHelper());
            }
        }

        private static final class ProvideVoyageShipDataProvider implements Provider<VoyageShipData> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideVoyageShipDataProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public VoyageShipData m1369get() {
                return (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideVoyageShipData());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideGuestDataProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1363get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideAppMetricsHelperProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AppMetricsHelper m1356get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideGtmConfigProvider implements Provider<GtmConfig> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideGtmConfigProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GtmConfig m1362get() {
                return (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGtmConfig());
            }
        }

        private static final class ProvideRetrofitHelperProvider implements Provider<RetrofitHelper> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideRetrofitHelperProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RetrofitHelper m1368get() {
                return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRetrofitHelper());
            }
        }

        private static final class ProvideDclSettingsProvider implements Provider<DclSettings> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideDclSettingsProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclSettings m1361get() {
                return (DclSettings) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideDclSettings());
            }
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideApplicationContextProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Context m1358get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideApplicationConfigurationProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m1357get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideNetworkPreferencesProvider implements Provider<NetworkPreferences> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideNetworkPreferencesProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public NetworkPreferences m1365get() {
                return (NetworkPreferences) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNetworkPreferences());
            }
        }

        private static final class ProvideRemoteGtmKeysRepeatingStoreProvider implements Provider<RemoteGtmKeysRepeatingStore> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideRemoteGtmKeysRepeatingStoreProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteGtmKeysRepeatingStore m1367get() {
                return (RemoteGtmKeysRepeatingStore) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRemoteGtmKeysRepeatingStore());
            }
        }

        private static final class ProvideNetworkConnectionHelperProvider implements Provider<NetworkConnectionHelper> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideNetworkConnectionHelperProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public NetworkConnectionHelper m1364get() {
                return (NetworkConnectionHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNetworkConnectionHelper());
            }
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideApplicationProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Application m1359get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplication());
            }
        }

        private static final class ProvideNewRelicDeepLinkHandlerProvider implements Provider<NewRelicDeepLinkHandler> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideNewRelicDeepLinkHandlerProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public NewRelicDeepLinkHandler m1366get() {
                return (NewRelicDeepLinkHandler) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNewRelicDeepLinkHandler());
            }
        }

        private static final class ProvideCoroutineDispatcherProviderProvider implements Provider<CoroutineDispatcherProvider> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideCoroutineDispatcherProviderProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public CoroutineDispatcherProvider m1360get() {
                return (CoroutineDispatcherProvider) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideCoroutineDispatcherProvider());
            }
        }
    }
}
