package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import android.app.DownloadManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.disney.ix.asset.AssetManager;
import com.disney.ix.asset.domain.provider.PathProvider;
import com.disney.ix.asset.domain.service.AssetDownloadService;
import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase;
import com.disney.ix.asset.domain.usecase.GetDataAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.GetGameAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase;
import com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsWithProgressUseCase;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.app.about.AboutAppFragment;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateRepository;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxyImpl;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesPreferences;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.globaleagle.local.GlobalEagleLocalDataSource;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleApiClient;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleRemoteDataSource;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardSettings;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics.PlayReportingEventsImpl;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.OnBoardGameAssetsRemoteService;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiClient;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiService;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepositoryImp;
import com.go.disney.disneycruise.onboard.settings.DisneyUnchartedAdventuresSettings;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import java.util.HashMap;
import javax.inject.Named;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardCommonsModule {
    @Provides
    ConfigBaseProxy provideConfigProxy(ConfigBaseProxyImpl configProxyImpl) {
        return configProxyImpl;
    }

    @Provides
    @DclOnBoardCommonsScope
    @Named(OnboardPlayRemoteConfigManager.NAME)
    PlayRemoteConfigManager providePlayRemoteConfigManager(OnboardPlayRemoteConfigManager playRemoteConfigManager) {
        return playRemoteConfigManager;
    }

    @Provides
    PlayReportingEvents provideReportingEvents(PlayReportingEventsImpl playReportingEventsImpl) {
        return playReportingEventsImpl;
    }

    @Provides
    @DclOnBoardCommonsScope
    OnBoardMetricsAnalyticsHelper provideOnBoardMetricsAnalyticsHelper(AppMetricsHelper appMetricsHelper) {
        return new OnBoardMetricsAnalyticsHelper(appMetricsHelper);
    }

    @Provides
    @DclOnBoardCommonsScope
    ConfigApiClient provideConfigApiClient(GtmConfig gtmConfig, RetrofitHelper retrofitHelper) {
        return new ConfigApiClient(gtmConfig, retrofitHelper);
    }

    @Provides
    @DclOnBoardCommonsScope
    RemoteConfig provideRemoteConfig(ConfigApiClient configApiClient, DclSettings dclSettings, Context context, ParkAppConfiguration parkAppConfiguration, AppMetricsHelper appMetricsHelper, NetworkPreferences networkPreferences) {
        return new RemoteConfig(configApiClient, dclSettings, context, parkAppConfiguration, appMetricsHelper, networkPreferences);
    }

    @Provides
    @DclOnBoardCommonsScope
    GuestRepository provideGuestRepository(GuestApiClient guestApiClient, VoyageShipData voyageShipData, GuestData guestData) {
        return new GuestRepository(guestApiClient, voyageShipData, guestData);
    }

    @Provides
    @DclOnBoardCommonsScope
    GuestApiClient provideGuestApiClient(RemoteConfig remoteConfig, GuestData guestData, RetrofitHelper retrofitHelper, ParkAppConfiguration parkAppConfiguration, ConfigBaseProxyImpl configProxy) {
        return new GuestApiClient(remoteConfig, guestData, retrofitHelper, parkAppConfiguration, configProxy);
    }

    @Provides
    @DclOnBoardCommonsScope
    VoyageStateCalculator provideVoyageStateCalculator(VoyageShipData voyageShipData, NetworkConnectionHelper networkConnectionHelper) {
        return new VoyageStateCalculator(voyageShipData, networkConnectionHelper);
    }

    @Provides
    @DclOnBoardCommonsScope
    VoyageStateLocalDataSource provideVoyageStateLocalDataSource(Application application) {
        return new VoyageStateLocalDataSource(application.getSharedPreferences(VoyageStateLocalDataSource.PREFS_FILE_NAME, 0));
    }

    @Provides
    @DclOnBoardCommonsScope
    VoyageStateRepository provideVoyageStateRepository(VoyageStateLocalDataSource voyageStateLocalDataSource) {
        return new VoyageStateRepository(voyageStateLocalDataSource);
    }

    @Provides
    @DclOnBoardCommonsScope
    VoyageStateManager provideVoyageStateManager(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, VoyageStateRepository voyageStateRepository, VoyageStateCalculator voyageStateCalculator) {
        return new VoyageStateManager(onBoardMetricsAnalyticsHelper, dclOnBoardAnalyticsHelper, voyageStateRepository, voyageStateCalculator);
    }

    @Provides
    @DclOnBoardCommonsScope
    GlobalEagleApiClient provideGlobalEagleApiClient(RetrofitHelper retrofitHelper, GtmConfig gtmConfig, RemoteConfig remoteConfig) {
        return new GlobalEagleApiClient(retrofitHelper, gtmConfig, remoteConfig);
    }

    @Provides
    @DclOnBoardCommonsScope
    GlobalEagleRemoteDataSource provideGlobalEagleRemoteDataSource(GlobalEagleApiClient globalEagleApiClient) {
        return new GlobalEagleRemoteDataSource(globalEagleApiClient);
    }

    @Provides
    @DclOnBoardCommonsScope
    GlobalEagleLocalDataSource provideGlobalEagleLocalDataSource(Application application) {
        return new GlobalEagleLocalDataSource(application.getSharedPreferences(GlobalEagleLocalDataSource.PREFS_FILE_NAME, 0));
    }

    @Provides
    @DclOnBoardCommonsScope
    GlobalEagleRepository provideGlobalEagleRepository(GlobalEagleRemoteDataSource globalEagleRemoteDataSource, GlobalEagleLocalDataSource globalEagleLocalDataSource, VoyageStateLocalDataSource voyageStateLocalDataSource, VoyageShipData voyageShipData, NetworkConnectionHelper networkConnectionHelper, GuestData guestData, NotificationsSettings notificationsSettings) {
        return new GlobalEagleRepository(globalEagleRemoteDataSource, globalEagleLocalDataSource, voyageStateLocalDataSource, voyageShipData, networkConnectionHelper, guestData, notificationsSettings);
    }

    @Provides
    @DclOnBoardCommonsScope
    GlobalEagleViewModelFactory provideGlobalEagleViewModelFactory(GlobalEagleRepository globalEagleRepository, RemoteConfig remoteConfig) {
        return new GlobalEagleViewModelFactory(globalEagleRepository, remoteConfig);
    }

    @Provides
    @DclOnBoardCommonsScope
    DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper(AdobeAnalyticsHelper adobeAnalyticsHelper, VoyageShipData voyageShipData, GuestData guestData) {
        return new DclOnBoardAnalyticsHelper(adobeAnalyticsHelper, voyageShipData, guestData);
    }

    @Provides
    @DclOnBoardCommonsScope
    ShipImageUtils provideShipImageUtils(VoyageShipData voyageShipData) {
        return new ShipImageUtils(voyageShipData);
    }

    @Provides
    @DclOnBoardCommonsScope
    NotificationsSettings provideNotificationsSettings(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new NotificationsSettings(remoteConfig, parkAppConfiguration);
    }

    @Provides
    @DclOnBoardCommonsScope
    FavoritesRepository provideFavoritesRepository(FavoritesApiClient favoritesApiClient, FavoritesPreferences favoritesPreferences) {
        return new FavoritesRepository(favoritesApiClient, favoritesPreferences);
    }

    @Provides
    @DclOnBoardCommonsScope
    FavoritesApiClient provideFavoritesApiClient(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy) {
        return new FavoritesApiClient(retrofitHelper, remoteConfig, configBaseProxy);
    }

    @Provides
    @DclOnBoardCommonsScope
    VirtualGuestServicesChatSettings provideVirtualGuestServicesChatSettings(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new VirtualGuestServicesChatSettings(remoteConfig, parkAppConfiguration);
    }

    @Provides
    @DclOnBoardCommonsScope
    OnBoardBookableSettings provideOnBoardBookableSettings(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new OnBoardBookableSettings(remoteConfig, parkAppConfiguration);
    }

    @Provides
    @DclOnBoardCommonsScope
    VirtualGuestServicesManager provideVirtualGuestServicesManager(GuestData guestData, AssemblyServiceApiClient client, VirtualGuestServicesChatSettings virtualGuestServicesChatSettings) {
        return new VirtualGuestServicesManager(guestData, client, virtualGuestServicesChatSettings);
    }

    @Provides
    @DclOnBoardCommonsScope
    MusterDrillManager provideMusterDrillManager(GuestData guestData, AssemblyServiceApiClient client, MusterDrillSettings musterDrillSettings) {
        return new MusterDrillManager(client, guestData, musterDrillSettings);
    }

    @Provides
    @DclOnBoardCommonsScope
    DownloadModelManager provideDownloadModelManager(AssemblyServiceApiClient client) {
        return new DownloadModelManager(client);
    }

    @Provides
    @DclOnBoardCommonsScope
    MusterDrillSettings provideMusterDrillSettings(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new MusterDrillSettings(remoteConfig, parkAppConfiguration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Provides
    @DclOnBoardCommonsScope
    DclApplicationGlobalActionListener provideDclApplicationGlobalActionListener(Application application) {
        return (DclApplicationGlobalActionListener) application;
    }

    @Provides
    @Reusable
    OnBoardPNAnalyticsManager provideOnBoardPNAnalyticsManager(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new OnBoardPNAnalyticsManager(dclOnBoardAnalyticsHelper);
    }

    @Provides
    @DclOnBoardCommonsScope
    OnBoardDclRouter provideOnBoardDclRouter(GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        return new OnBoardDclRouter(new HashMap(), Long.valueOf(guestData.getStateroom()), newRelicDeepLinkHandler);
    }

    @Provides
    @DclOnBoardCommonsScope
    @Named("ONBOARD_ROUTER_MAP")
    Function1<Uri, NavigationEntry<?>> provideNavigationEntryTest() {
        return new Function1<Uri, NavigationEntry<?>>() { // from class: com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsModule.1
            public NavigationEntry<?> invoke(Uri input) {
                return new FragmentNavigationEntry.Builder(AboutAppFragment.newInstance(input.getQueryParameter("appstate"), false)).build();
            }
        };
    }

    @Provides
    @DclOnBoardCommonsScope
    AcceptanceServiceManager provideAcceptanceServiceManager(AssemblyServiceApiClient client) {
        return new AcceptanceServiceManager(client);
    }

    @Provides
    @DclOnBoardCommonsScope
    @Named("RemoteGtmKeysRepeatingStore")
    SharedPreferences provideGtmConfigSharedPreferences(Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        return cryptoSecurityUtils.getEncryptedSharedPreferences(context, "RemoteGtmKeysRepeatingStore");
    }

    @Provides
    @DclOnBoardCommonsScope
    AssetManager provideAssetManager(AsyncFetchGameAndDataAssetsUseCase fetchGameAssetsUseCase, FetchAllRequiredAssetsWithProgressUseCase fetchAllRequiredAssetsWithProgressUseCase, GetGameAssetByNameUseCase getGameAssetByNameUseCase, GetDataAssetByNameUseCase getDataAssetByNameUseCase, DeleteAssetsUseCase deleteAssetUseCase, PathProvider provider) {
        return new AssetManager(fetchGameAssetsUseCase, fetchAllRequiredAssetsWithProgressUseCase, getGameAssetByNameUseCase, getDataAssetByNameUseCase, deleteAssetUseCase, provider);
    }

    @Provides
    @DclOnBoardCommonsScope
    @Named(OnboardDuaAssetManager.NAME)
    DuaAssetManager provideDuaAssetManager(AssetManager assetManager, DisneyUnchartedAdventuresSettings settings, PlayReportingEvents playReportingEvents) {
        return new OnboardDuaAssetManager(assetManager, settings, playReportingEvents);
    }

    @Provides
    @DclOnBoardCommonsScope
    AssetDownloadService provideAssetDownloadService(Context context, DownloadManager downloadManager) {
        return new AssetDownloadService(context, downloadManager);
    }

    @Provides
    @DclOnBoardCommonsScope
    GameAssetsRemoteService provideGameAssetsRemoteService(@Named(OnboardPlayRemoteConfigManager.NAME) PlayRemoteConfigManager playRemoteConfigManager) {
        return new OnBoardGameAssetsRemoteService(playRemoteConfigManager);
    }

    @Provides
    @DclOnBoardCommonsScope
    @Named(AtHomeToOnboardSettings.PREFS_NAME)
    SharedPreferences provideAtHomeToOnboardSettingsPreferences(Context context) {
        return context.getSharedPreferences(AtHomeToOnboardSettings.PREFS_NAME, 0);
    }

    @Provides
    @DclOnBoardCommonsScope
    @Named(FavoritesPreferences.PREFS_NAME)
    SharedPreferences provideFavoritePreferences(Context context) {
        return context.getSharedPreferences(FavoritesPreferences.PREFS_NAME, 0);
    }

    @Provides
    @DclOnBoardCommonsScope
    @Named("shipTimeSettings")
    SharedPreferences provideShipTimeCache(Context context) {
        return context.getSharedPreferences("shipTimeSettings", 0);
    }

    @Provides
    @DclOnBoardCommonsScope
    XControlRepository provideXControlRepository(XControlRegisterApiClient apiClient, NetworkConnectionHelper networkConnectionHelper) {
        return new XControlRepositoryImp(apiClient, networkConnectionHelper);
    }

    @Provides
    @DclOnBoardCommonsScope
    XControlRegisterApiClient provideXControlRegisterApiClient(XControlRegisterApiService apiService, GuestData guestData, RemoteConfig remoteConfig) {
        return new XControlRegisterApiClient(apiService, guestData, remoteConfig);
    }

    @Provides
    @DclOnBoardCommonsScope
    XControlRegisterApiService provideXControlRegisterApiService(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig) {
        return (XControlRegisterApiService) retrofitHelper.createService(remoteConfig.getAssemblyServiceBaseUrl(), XControlRegisterApiService.class, false);
    }
}
