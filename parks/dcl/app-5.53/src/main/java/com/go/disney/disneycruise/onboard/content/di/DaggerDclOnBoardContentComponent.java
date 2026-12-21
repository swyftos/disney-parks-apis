package com.go.disney.disneycruise.onboard.content.di;

import android.app.Application;
import android.content.Intent;
import com.bumptech.glide.RequestManager;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.content.data.ContentRepository;
import com.go.disney.disneycruise.onboard.content.data.ContentRepository_Factory;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper_Factory;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource_Factory;
import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource_Factory;
import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper_Factory;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper_Factory;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseLandingMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseLandingMapper_Factory;
import com.go.disney.disneycruise.onboard.content.data.mapper.HowDoesItWorkMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.HowDoesItWorkMapper_Factory;
import com.go.disney.disneycruise.onboard.content.data.remote.ContentApiClient;
import com.go.disney.disneycruise.onboard.content.data.remote.ContentApiClient_Factory;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseBookingRepository;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseBookingRepository_Factory;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseDashboardRepository;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseDashboardRepository_Factory;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseRepository;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseRepository_Factory;
import com.go.disney.disneycruise.onboard.content.data.repository.HowDoesItWorkRepository;
import com.go.disney.disneycruise.onboard.content.data.repository.HowDoesItWorkRepository_Factory;
import com.go.disney.disneycruise.onboard.content.domain.DashboardUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.domain.DashboardUseCasesImpl_Factory;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl_Factory;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCasesImpl_Factory;
import com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl_Factory;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.analytics.ConnectAtSeaAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.analytics.ConnectAtSeaAnalytics_Factory;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.di.DclOnBoardConnectAtSeaComponent;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.ui.ConnectAtSeaFragment;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.ui.ConnectAtSeaFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository_Factory;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDatabaseSource;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDatabaseSource_Factory;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.di.DclOnBoardDaySelectorComponent;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.DaySelectorFragment;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.DaySelectorFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter.DaySelectorAdapter;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.analytics.DebarkationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.analytics.DebarkationInfoAnalytics_Factory;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.DebarkationInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.DebarkationInfoRepository_Factory;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.di.DclOnBoardDebarkationInfoComponent;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.DebarkationInfoArticleDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.DebarkationInfoArticleDetailsFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.DebarkationInfoFragment;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.DebarkationInfoFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel.DebarkationInfoViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel.DebarkationInfoViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics.DeckPlansAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics.DeckPlansAnalytics_Factory;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.DeckPlansRepository;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.DeckPlansRepository_Factory;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansComponent;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckImageFragment;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckImageFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel.DeckPlansViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel.DeckPlansViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.analytics.DestinationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.analytics.DestinationInfoAnalytics_Factory;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository_Factory;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.di.DclOnBoardDestinationInfoComponent;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel.DestinationInfoViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel.DestinationInfoViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.analytics.DisneyPortMapAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.analytics.DisneyPortMapAnalytics_Factory;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository_Factory;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di.DclOnBoardDisneyPortMapComponent;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di.DclOnBoardDisneyPortMapModule;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di.DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.analytics.GoingAshoreInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoComponent;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoModule;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreArticleDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreArticleDetailsFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreFragment;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.analytics.HelpCenterAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.HelpCenterRepository;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterComponent;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterModule;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterModule_ProvideHelpCenterRepositoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterArticleDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterArticleDetailsFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterFragment;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.viewmodel.HelpCenterViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.analytics.PrivacyLegalAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.di.DclOnBoardPrivacyLegalComponent;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.di.DclOnBoardPrivacyLegalModule;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.di.DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalAnalyticsFactory;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.di.DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.di.DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.PrivacyLegalFragment;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.PrivacyLegalFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.analytics.ShipTipsAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsComponent;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsModule;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipDetailsFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipsFragment;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipsFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.viewmodel.ShipTipsViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.analytics.SpotlightAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.di.DclOnBoardSpotlightComponent;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.di.DclOnBoardSpotlightModule;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.di.DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.SpotlightDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.SpotlightDetailsFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardContentComponent {
    private DaggerDclOnBoardContentComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DclOnBoardContentModule dclOnBoardContentModule;

        private Builder() {
        }

        public Builder dclOnBoardContentModule(DclOnBoardContentModule dclOnBoardContentModule) {
            this.dclOnBoardContentModule = (DclOnBoardContentModule) Preconditions.checkNotNull(dclOnBoardContentModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardContentComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardContentModule, DclOnBoardContentModule.class);
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardContentComponentImpl(this.dclOnBoardContentModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardDaySelectorComponentImpl implements DclOnBoardDaySelectorComponent {
        Provider<DaySelectorDatabaseSource> daySelectorDatabaseSourceProvider;
        Provider<DaySelectorRepository> daySelectorRepositoryProvider;
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardDaySelectorComponentImpl dclOnBoardDaySelectorComponentImpl = this;

        DclOnBoardDaySelectorComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        DaySelectorViewModelFactory daySelectorViewModelFactory() {
            return new DaySelectorViewModelFactory((Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideApplication()), (DaySelectorRepository) this.daySelectorRepositoryProvider.get(), (RefreshSchedulerLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData()));
        }

        private void initialize() {
            Provider<DaySelectorDatabaseSource> provider = DoubleCheck.provider(DaySelectorDatabaseSource_Factory.create(this.dclOnBoardContentComponentImpl.provideContentDatabaseProvider));
            this.daySelectorDatabaseSourceProvider = provider;
            this.daySelectorRepositoryProvider = DoubleCheck.provider(DaySelectorRepository_Factory.create(provider, this.dclOnBoardContentComponentImpl.selectedVoyageDayDataSourceProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.di.DclOnBoardDaySelectorComponent
        public void inject(DaySelectorFragment daySelectorFragment) {
            injectDaySelectorFragment(daySelectorFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.di.DclOnBoardDaySelectorComponent
        public DaySelectorRepository provideDaySelectorRepository() {
            return (DaySelectorRepository) this.daySelectorRepositoryProvider.get();
        }

        private DaySelectorFragment injectDaySelectorFragment(DaySelectorFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DaySelectorFragment_MembersInjector.injectViewModelFactory(instance, daySelectorViewModelFactory());
            DaySelectorFragment_MembersInjector.injectAdapter(instance, new DaySelectorAdapter());
            return instance;
        }
    }

    private static final class DclOnBoardDeckPlansComponentImpl implements DclOnBoardDeckPlansComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardDeckPlansComponentImpl dclOnBoardDeckPlansComponentImpl = this;
        Provider<DeckPlansAnalytics> deckPlansAnalyticsProvider;
        Provider<DeckPlansRepository> deckPlansRepositoryProvider;
        Provider<DeckPlansViewModelFactory> deckPlansViewModelFactoryProvider;

        DclOnBoardDeckPlansComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        private void initialize() {
            this.deckPlansAnalyticsProvider = DoubleCheck.provider(DeckPlansAnalytics_Factory.create(this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
            Provider<DeckPlansRepository> provider = DoubleCheck.provider(DeckPlansRepository_Factory.create(this.dclOnBoardContentComponentImpl.provideContentDatabaseProvider));
            this.deckPlansRepositoryProvider = provider;
            this.deckPlansViewModelFactoryProvider = DoubleCheck.provider(DeckPlansViewModelFactory_Factory.create(provider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansComponent
        public DeckPlansAnalytics provideDeckPlansAnalytics() {
            return (DeckPlansAnalytics) this.deckPlansAnalyticsProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansComponent
        public void inject(DeckPlansFragment deckPlansFragment) {
            injectDeckPlansFragment(deckPlansFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansComponent
        public void inject(DeckImageFragment deckImageFragment) {
            injectDeckImageFragment(deckImageFragment);
        }

        private DeckPlansFragment injectDeckPlansFragment(DeckPlansFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DeckPlansFragment_MembersInjector.injectDeckPlansViewModelFactory(instance, (DeckPlansViewModelFactory) this.deckPlansViewModelFactoryProvider.get());
            DeckPlansFragment_MembersInjector.injectDeckPlansAnalytics(instance, (DeckPlansAnalytics) this.deckPlansAnalyticsProvider.get());
            DeckPlansFragment_MembersInjector.injectRemoteConfig(instance, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideRemoteConfig()));
            return instance;
        }

        private DeckImageFragment injectDeckImageFragment(DeckImageFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DeckImageFragment_MembersInjector.injectRemoteConfig(instance2, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideRemoteConfig()));
            return instance2;
        }
    }

    private static final class DclOnBoardDestinationInfoComponentImpl implements DclOnBoardDestinationInfoComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardDestinationInfoComponentImpl dclOnBoardDestinationInfoComponentImpl = this;
        Provider<DestinationInfoAnalytics> destinationInfoAnalyticsProvider;
        Provider<DestinationInfoRepository> destinationInfoRepositoryProvider;
        Provider<DestinationInfoViewModelFactory> destinationInfoViewModelFactoryProvider;

        DclOnBoardDestinationInfoComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        private void initialize() {
            this.destinationInfoRepositoryProvider = DoubleCheck.provider(DestinationInfoRepository_Factory.create(this.dclOnBoardContentComponentImpl.provideContentDatabaseProvider));
            Provider<DestinationInfoAnalytics> provider = DoubleCheck.provider(DestinationInfoAnalytics_Factory.create(this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
            this.destinationInfoAnalyticsProvider = provider;
            this.destinationInfoViewModelFactoryProvider = DoubleCheck.provider(DestinationInfoViewModelFactory_Factory.create(this.destinationInfoRepositoryProvider, provider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.destinationinfo.di.DclOnBoardDestinationInfoComponent
        public void inject(DestinationInfoFragment destinationInfoFragment) {
            injectDestinationInfoFragment(destinationInfoFragment);
        }

        private DestinationInfoFragment injectDestinationInfoFragment(DestinationInfoFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DestinationInfoFragment_MembersInjector.injectViewModelFactory(instance, (DestinationInfoViewModelFactory) this.destinationInfoViewModelFactoryProvider.get());
            DestinationInfoFragment_MembersInjector.injectShipImageUtils(instance, (ShipImageUtils) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideShipImageUtils()));
            return instance;
        }
    }

    private static final class DclOnBoardGoingAshoreInfoComponentImpl implements DclOnBoardGoingAshoreInfoComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardGoingAshoreInfoComponentImpl dclOnBoardGoingAshoreInfoComponentImpl = this;
        private final DclOnBoardGoingAshoreInfoModule dclOnBoardGoingAshoreInfoModule = new DclOnBoardGoingAshoreInfoModule();
        Provider<GoingAshoreInfoAnalytics> provideGoingAshoreInfoAnalyticsProvider;
        Provider<GoingAshoreInfoRepository> provideGoingAshoreInfoRepositoryProvider;

        DclOnBoardGoingAshoreInfoComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        GoingAshoreInfoViewModelFactory goingAshoreInfoViewModelFactory() {
            return DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory.provideGoingAshoreInfoViewModelFactory(this.dclOnBoardGoingAshoreInfoModule, (GoingAshoreInfoRepository) this.provideGoingAshoreInfoRepositoryProvider.get());
        }

        private void initialize() {
            this.provideGoingAshoreInfoRepositoryProvider = DoubleCheck.provider(DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory.create(this.dclOnBoardGoingAshoreInfoModule, this.dclOnBoardContentComponentImpl.provideContentDatabaseProvider));
            this.provideGoingAshoreInfoAnalyticsProvider = DoubleCheck.provider(DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory.create(this.dclOnBoardGoingAshoreInfoModule, this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoComponent
        public void inject(GoingAshoreFragment goingAshoreFragment) {
            injectGoingAshoreFragment(goingAshoreFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoComponent
        public void inject(GoingAshoreArticleDetailsFragment goingAshoreArticleDetailsFragment) {
            injectGoingAshoreArticleDetailsFragment(goingAshoreArticleDetailsFragment);
        }

        private GoingAshoreFragment injectGoingAshoreFragment(GoingAshoreFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            GoingAshoreFragment_MembersInjector.injectViewModelFactory(instance, goingAshoreInfoViewModelFactory());
            GoingAshoreFragment_MembersInjector.injectAnalytics(instance, (GoingAshoreInfoAnalytics) this.provideGoingAshoreInfoAnalyticsProvider.get());
            return instance;
        }

        private GoingAshoreArticleDetailsFragment injectGoingAshoreArticleDetailsFragment(GoingAshoreArticleDetailsFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            GoingAshoreArticleDetailsFragment_MembersInjector.injectAnalytics(instance2, (GoingAshoreInfoAnalytics) this.provideGoingAshoreInfoAnalyticsProvider.get());
            return instance2;
        }
    }

    private static final class DclOnBoardDisneyPortMapComponentImpl implements DclOnBoardDisneyPortMapComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardDisneyPortMapComponentImpl dclOnBoardDisneyPortMapComponentImpl = this;
        private final DclOnBoardDisneyPortMapModule dclOnBoardDisneyPortMapModule = new DclOnBoardDisneyPortMapModule();
        Provider<DisneyPortMapAnalytics> disneyPortMapAnalyticsProvider;
        Provider<DisneyPortMapRepository> disneyPortMapRepositoryProvider;
        Provider<RequestManager> provideGlideRequestManagerProvider;

        DclOnBoardDisneyPortMapComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        DisneyPortMapViewModelFactory disneyPortMapViewModelFactory() {
            return new DisneyPortMapViewModelFactory((DisneyPortMapRepository) this.disneyPortMapRepositoryProvider.get(), (RefreshSchedulerLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData()), (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
        }

        private void initialize() {
            DclOnBoardDisneyPortMapModule dclOnBoardDisneyPortMapModule = this.dclOnBoardDisneyPortMapModule;
            DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl = this.dclOnBoardContentComponentImpl;
            Provider<RequestManager> provider = DoubleCheck.provider(DclOnBoardDisneyPortMapModule_ProvideGlideRequestManagerFactory.create(dclOnBoardDisneyPortMapModule, dclOnBoardContentComponentImpl.provideApplicationProvider, dclOnBoardContentComponentImpl.provideGtmConfigProvider));
            this.provideGlideRequestManagerProvider = provider;
            DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl2 = this.dclOnBoardContentComponentImpl;
            this.disneyPortMapRepositoryProvider = DoubleCheck.provider(DisneyPortMapRepository_Factory.create(dclOnBoardContentComponentImpl2.provideContentDatabaseProvider, provider, dclOnBoardContentComponentImpl2.providePortImageDownloaderProvider));
            this.disneyPortMapAnalyticsProvider = DoubleCheck.provider(DisneyPortMapAnalytics_Factory.create(this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di.DclOnBoardDisneyPortMapComponent
        public void inject(DisneyPortMapFragment disneyPortMapFragment) {
            injectDisneyPortMapFragment(disneyPortMapFragment);
        }

        private DisneyPortMapFragment injectDisneyPortMapFragment(DisneyPortMapFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DisneyPortMapFragment_MembersInjector.injectViewModelFactory(instance, disneyPortMapViewModelFactory());
            DisneyPortMapFragment_MembersInjector.injectAnalytics(instance, (DisneyPortMapAnalytics) this.disneyPortMapAnalyticsProvider.get());
            return instance;
        }
    }

    private static final class DclOnBoardShipTipsComponentImpl implements DclOnBoardShipTipsComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardShipTipsComponentImpl dclOnBoardShipTipsComponentImpl = this;
        private final DclOnBoardShipTipsModule dclOnBoardShipTipsModule = new DclOnBoardShipTipsModule();
        Provider<ShipTipsAnalytics> provideShipTipsAnalyticsProvider;
        Provider<ShipTipsRepository> provideShipTipsRepositoryProvider;

        DclOnBoardShipTipsComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        ShipTipsViewModelFactory shipTipsViewModelFactory() {
            return DclOnBoardShipTipsModule_ProvideShipTipsViewModelFactoryFactory.provideShipTipsViewModelFactory(this.dclOnBoardShipTipsModule, (ShipTipsRepository) this.provideShipTipsRepositoryProvider.get());
        }

        private void initialize() {
            this.provideShipTipsRepositoryProvider = DoubleCheck.provider(DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory.create(this.dclOnBoardShipTipsModule, this.dclOnBoardContentComponentImpl.provideContentDatabaseProvider));
            this.provideShipTipsAnalyticsProvider = DoubleCheck.provider(DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory.create(this.dclOnBoardShipTipsModule, this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsComponent
        public void inject(ShipTipsFragment shipTipsFragment) {
            injectShipTipsFragment(shipTipsFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsComponent
        public void inject(ShipTipDetailsFragment shipTipDetailsFragment) {
            injectShipTipDetailsFragment(shipTipDetailsFragment);
        }

        private ShipTipsFragment injectShipTipsFragment(ShipTipsFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            ShipTipsFragment_MembersInjector.injectViewModelFactory(instance, shipTipsViewModelFactory());
            ShipTipsFragment_MembersInjector.injectAnalytics(instance, (ShipTipsAnalytics) this.provideShipTipsAnalyticsProvider.get());
            return instance;
        }

        private ShipTipDetailsFragment injectShipTipDetailsFragment(ShipTipDetailsFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            ShipTipDetailsFragment_MembersInjector.injectAnalytics(instance2, (ShipTipsAnalytics) this.provideShipTipsAnalyticsProvider.get());
            return instance2;
        }
    }

    private static final class DclOnBoardConnectAtSeaComponentImpl implements DclOnBoardConnectAtSeaComponent {
        Provider<ConnectAtSeaAnalytics> connectAtSeaAnalyticsProvider;
        private final DclOnBoardConnectAtSeaComponentImpl dclOnBoardConnectAtSeaComponentImpl = this;
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;

        DclOnBoardConnectAtSeaComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        private void initialize() {
            this.connectAtSeaAnalyticsProvider = DoubleCheck.provider(ConnectAtSeaAnalytics_Factory.create(this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.connectatsea.di.DclOnBoardConnectAtSeaComponent
        public void inject(ConnectAtSeaFragment connectAtSeaFragment) {
            injectConnectAtSeaFragment(connectAtSeaFragment);
        }

        private ConnectAtSeaFragment injectConnectAtSeaFragment(ConnectAtSeaFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            ConnectAtSeaFragment_MembersInjector.injectAnalytics(instance, (ConnectAtSeaAnalytics) this.connectAtSeaAnalyticsProvider.get());
            ConnectAtSeaFragment_MembersInjector.injectRemoteConfig(instance, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideRemoteConfig()));
            return instance;
        }
    }

    private static final class DclOnBoardDebarkationInfoComponentImpl implements DclOnBoardDebarkationInfoComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardDebarkationInfoComponentImpl dclOnBoardDebarkationInfoComponentImpl = this;
        Provider<DebarkationInfoAnalytics> debarkationInfoAnalyticsProvider;
        Provider<DebarkationInfoRepository> debarkationInfoRepositoryProvider;
        Provider<DebarkationInfoViewModelFactory> debarkationInfoViewModelFactoryProvider;

        DclOnBoardDebarkationInfoComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        private void initialize() {
            Provider<DebarkationInfoRepository> provider = DoubleCheck.provider(DebarkationInfoRepository_Factory.create(this.dclOnBoardContentComponentImpl.provideContentDatabaseProvider));
            this.debarkationInfoRepositoryProvider = provider;
            this.debarkationInfoViewModelFactoryProvider = DoubleCheck.provider(DebarkationInfoViewModelFactory_Factory.create(provider));
            this.debarkationInfoAnalyticsProvider = DoubleCheck.provider(DebarkationInfoAnalytics_Factory.create(this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.di.DclOnBoardDebarkationInfoComponent
        public void inject(DebarkationInfoFragment debarkationInfoFragment) {
            injectDebarkationInfoFragment(debarkationInfoFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.di.DclOnBoardDebarkationInfoComponent
        public void inject(DebarkationInfoArticleDetailsFragment debarkationInfoArticleDetailsFragment) {
            injectDebarkationInfoArticleDetailsFragment(debarkationInfoArticleDetailsFragment);
        }

        private DebarkationInfoFragment injectDebarkationInfoFragment(DebarkationInfoFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DebarkationInfoFragment_MembersInjector.injectViewModelFactory(instance, (DebarkationInfoViewModelFactory) this.debarkationInfoViewModelFactoryProvider.get());
            DebarkationInfoFragment_MembersInjector.injectAnalytics(instance, (DebarkationInfoAnalytics) this.debarkationInfoAnalyticsProvider.get());
            return instance;
        }

        private DebarkationInfoArticleDetailsFragment injectDebarkationInfoArticleDetailsFragment(DebarkationInfoArticleDetailsFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DebarkationInfoArticleDetailsFragment_MembersInjector.injectAnalytics(instance2, (DebarkationInfoAnalytics) this.debarkationInfoAnalyticsProvider.get());
            return instance2;
        }
    }

    private static final class DclOnBoardSpotlightComponentImpl implements DclOnBoardSpotlightComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardSpotlightComponentImpl dclOnBoardSpotlightComponentImpl = this;
        private final DclOnBoardSpotlightModule dclOnBoardSpotlightModule = new DclOnBoardSpotlightModule();
        Provider<SpotlightAnalytics> provideSpotlightAnalyticsProvider;

        DclOnBoardSpotlightComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        private void initialize() {
            this.provideSpotlightAnalyticsProvider = DoubleCheck.provider(DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory.create(this.dclOnBoardSpotlightModule, this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.spotlight.di.DclOnBoardSpotlightComponent
        public void inject(SpotlightDetailsFragment spotlightDetailsFragment) {
            injectSpotlightDetailsFragment(spotlightDetailsFragment);
        }

        private SpotlightDetailsFragment injectSpotlightDetailsFragment(SpotlightDetailsFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            SpotlightDetailsFragment_MembersInjector.injectShipImageUtils(instance, (ShipImageUtils) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideShipImageUtils()));
            SpotlightDetailsFragment_MembersInjector.injectAnalytics(instance, (SpotlightAnalytics) this.provideSpotlightAnalyticsProvider.get());
            return instance;
        }
    }

    private static final class DclOnBoardHelpCenterComponentImpl implements DclOnBoardHelpCenterComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardHelpCenterComponentImpl dclOnBoardHelpCenterComponentImpl = this;
        private final DclOnBoardHelpCenterModule dclOnBoardHelpCenterModule = new DclOnBoardHelpCenterModule();
        Provider<HelpCenterAnalytics> provideHelpCenterAnalyticsProvider;
        Provider<HelpCenterRepository> provideHelpCenterRepositoryProvider;

        DclOnBoardHelpCenterComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        HelpCenterViewModelFactory helpCenterViewModelFactory() {
            return DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory.provideHelpCenterViewModelFactory(this.dclOnBoardHelpCenterModule, (HelpCenterRepository) this.provideHelpCenterRepositoryProvider.get());
        }

        private void initialize() {
            DclOnBoardHelpCenterModule dclOnBoardHelpCenterModule = this.dclOnBoardHelpCenterModule;
            DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl = this.dclOnBoardContentComponentImpl;
            this.provideHelpCenterRepositoryProvider = DoubleCheck.provider(DclOnBoardHelpCenterModule_ProvideHelpCenterRepositoryFactory.create(dclOnBoardHelpCenterModule, dclOnBoardContentComponentImpl.provideContentDatabaseProvider, dclOnBoardContentComponentImpl.provideResourcesProvider, dclOnBoardContentComponentImpl.provideRemoteConfigProvider));
            this.provideHelpCenterAnalyticsProvider = DoubleCheck.provider(DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory.create(this.dclOnBoardHelpCenterModule, this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterComponent
        public void inject(HelpCenterFragment helpCenterFragment) {
            injectHelpCenterFragment(helpCenterFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterComponent
        public void inject(HelpCenterArticleDetailsFragment helpCenterArticleDetailsFragment) {
            injectHelpCenterArticleDetailsFragment(helpCenterArticleDetailsFragment);
        }

        private HelpCenterFragment injectHelpCenterFragment(HelpCenterFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            HelpCenterFragment_MembersInjector.injectViewModelFactory(instance, helpCenterViewModelFactory());
            HelpCenterFragment_MembersInjector.injectAnalytics(instance, (HelpCenterAnalytics) this.provideHelpCenterAnalyticsProvider.get());
            HelpCenterFragment_MembersInjector.injectRemoteConfig(instance, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideRemoteConfig()));
            return instance;
        }

        private HelpCenterArticleDetailsFragment injectHelpCenterArticleDetailsFragment(HelpCenterArticleDetailsFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            HelpCenterArticleDetailsFragment_MembersInjector.injectAnalytics(instance2, (HelpCenterAnalytics) this.provideHelpCenterAnalyticsProvider.get());
            return instance2;
        }
    }

    private static final class DclOnBoardPrivacyLegalComponentImpl implements DclOnBoardPrivacyLegalComponent {
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl;
        private final DclOnBoardPrivacyLegalComponentImpl dclOnBoardPrivacyLegalComponentImpl = this;
        private final DclOnBoardPrivacyLegalModule dclOnBoardPrivacyLegalModule = new DclOnBoardPrivacyLegalModule();
        Provider<PrivacyLegalAnalytics> providePrivacyLegalAnalyticsProvider;
        Provider<PrivacyLegalRepository> providePrivacyLegalRepositoryProvider;

        DclOnBoardPrivacyLegalComponentImpl(DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl) {
            this.dclOnBoardContentComponentImpl = dclOnBoardContentComponentImpl;
            initialize();
        }

        PrivacyLegalViewModelFactory privacyLegalViewModelFactory() {
            return DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory.providePrivacyLegalViewModelFactory(this.dclOnBoardPrivacyLegalModule, (PrivacyLegalRepository) this.providePrivacyLegalRepositoryProvider.get());
        }

        private void initialize() {
            this.providePrivacyLegalRepositoryProvider = DoubleCheck.provider(DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalRepositoryFactory.create(this.dclOnBoardPrivacyLegalModule, this.dclOnBoardContentComponentImpl.provideRemoteConfigProvider));
            this.providePrivacyLegalAnalyticsProvider = DoubleCheck.provider(DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalAnalyticsFactory.create(this.dclOnBoardPrivacyLegalModule, this.dclOnBoardContentComponentImpl.provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.content.feature.privacylegal.di.DclOnBoardPrivacyLegalComponent
        public void inject(PrivacyLegalFragment privacyLegalFragment) {
            injectPrivacyLegalFragment(privacyLegalFragment);
        }

        private PrivacyLegalFragment injectPrivacyLegalFragment(PrivacyLegalFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardContentComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PrivacyLegalFragment_MembersInjector.injectViewModelFactory(instance, privacyLegalViewModelFactory());
            PrivacyLegalFragment_MembersInjector.injectAnalytics(instance, (PrivacyLegalAnalytics) this.providePrivacyLegalAnalyticsProvider.get());
            return instance;
        }
    }

    private static final class DclOnBoardContentComponentImpl implements DclOnBoardContentComponent {
        Provider<ContentApiClient> contentApiClientProvider;
        Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;
        Provider<ContentRepository> contentRepositoryProvider;
        Provider<DashboardMapper> dashboardMapperProvider;
        Provider<DashboardUseCasesImpl> dashboardUseCasesImplProvider;
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardContentComponentImpl dclOnBoardContentComponentImpl = this;
        private final DclOnBoardContentModule dclOnBoardContentModule;
        Provider<FutureCruiseBookingMapper> futureCruiseBookingMapperProvider;
        Provider<FutureCruiseBookingRepository> futureCruiseBookingRepositoryProvider;
        Provider<FutureCruiseBookingUseCasesImpl> futureCruiseBookingUseCasesImplProvider;
        Provider<FutureCruiseDashboardRepository> futureCruiseDashboardRepositoryProvider;
        Provider<FutureCruiseLandingMapper> futureCruiseLandingMapperProvider;
        Provider<FutureCruiseLandingUseCasesImpl> futureCruiseLandingUseCasesImplProvider;
        Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider;
        Provider<FutureCruiseRepository> futureCruiseRepositoryProvider;
        Provider<HowDoesItWorkMapper> howDoesItWorkMapperProvider;
        Provider<HowDoesItWorkRepository> howDoesItWorkRepositoryProvider;
        Provider<HowDoesItWorkUseCasesImpl> howDoesItWorkUseCasesImplProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Application> provideApplicationProvider;
        Provider<ConfigBaseProxy> provideConfigProxyProvider;
        Provider<ContentDatabase> provideContentDatabaseProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<FutureCruiseContentDatabase> provideFutureCruiseContentDatabaseProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<NetworkPreferences> provideNetworkPreferencesProvider;
        Provider<OnBoardMetricsAnalyticsHelper> provideOnBoardMetricsAnalyticsHelperProvider;
        Provider<PortImageDownloader> providePortImageDownloaderProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<ResourceProvider> provideResourcesProvider;
        Provider<RetrofitHelper> provideRetrofitHelperProvider;
        Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider;

        DclOnBoardContentComponentImpl(DclOnBoardContentModule dclOnBoardContentModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardContentModule = dclOnBoardContentModuleParam;
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(dclOnBoardContentModuleParam, dclOnBoardCommonsComponentParam);
            initialize2(dclOnBoardContentModuleParam, dclOnBoardCommonsComponentParam);
        }

        private void initialize(final DclOnBoardContentModule dclOnBoardContentModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            ProvideApplicationProvider provideApplicationProvider = new ProvideApplicationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationProvider = provideApplicationProvider;
            this.provideContentDatabaseProvider = DoubleCheck.provider(DclOnBoardContentModule_ProvideContentDatabaseFactory.create(dclOnBoardContentModuleParam, provideApplicationProvider));
            this.provideFutureCruiseContentDatabaseProvider = DoubleCheck.provider(DclOnBoardContentModule_ProvideFutureCruiseContentDatabaseFactory.create(dclOnBoardContentModuleParam, this.provideApplicationProvider));
            this.providePortImageDownloaderProvider = DoubleCheck.provider(DclOnBoardContentModule_ProvidePortImageDownloaderFactory.create(dclOnBoardContentModuleParam, this.provideApplicationProvider));
            this.provideGtmConfigProvider = new ProvideGtmConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideConfigProxyProvider = new ProvideConfigProxyProvider(dclOnBoardCommonsComponentParam);
            this.provideRetrofitHelperProvider = new ProvideRetrofitHelperProvider(dclOnBoardCommonsComponentParam);
            ProvideNetworkPreferencesProvider provideNetworkPreferencesProvider = new ProvideNetworkPreferencesProvider(dclOnBoardCommonsComponentParam);
            this.provideNetworkPreferencesProvider = provideNetworkPreferencesProvider;
            Provider<ContentApiClient> provider = DoubleCheck.provider(ContentApiClient_Factory.create(this.provideGtmConfigProvider, this.provideRemoteConfigProvider, this.provideConfigProxyProvider, this.provideRetrofitHelperProvider, provideNetworkPreferencesProvider));
            this.contentApiClientProvider = provider;
            this.contentRepositoryProvider = DoubleCheck.provider(ContentRepository_Factory.create(provider, this.provideContentDatabaseProvider, this.provideNetworkPreferencesProvider));
            ProvideOnBoardMetricsAnalyticsHelperProvider provideOnBoardMetricsAnalyticsHelperProvider = new ProvideOnBoardMetricsAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideOnBoardMetricsAnalyticsHelperProvider = provideOnBoardMetricsAnalyticsHelperProvider;
            Provider<ContentMetricsAnalyticsHelper> provider2 = DoubleCheck.provider(ContentMetricsAnalyticsHelper_Factory.create(provideOnBoardMetricsAnalyticsHelperProvider));
            this.contentMetricsAnalyticsHelperProvider = provider2;
            this.futureCruiseLocalDataSourceProvider = DoubleCheck.provider(FutureCruiseLocalDataSource_Factory.create(this.provideFutureCruiseContentDatabaseProvider, provider2));
            Provider<DashboardMapper> provider3 = DoubleCheck.provider(DashboardMapper_Factory.create(this.contentMetricsAnalyticsHelperProvider));
            this.dashboardMapperProvider = provider3;
            this.futureCruiseRepositoryProvider = DoubleCheck.provider(FutureCruiseRepository_Factory.create(this.futureCruiseLocalDataSourceProvider, this.contentApiClientProvider, provider3));
            ProvideApplicationConfigurationProvider provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationConfigurationProvider = provideApplicationConfigurationProvider;
            this.futureCruiseLandingMapperProvider = DoubleCheck.provider(FutureCruiseLandingMapper_Factory.create(this.provideRemoteConfigProvider, provideApplicationConfigurationProvider, this.contentMetricsAnalyticsHelperProvider));
            Provider<SelectedVoyageDayDataSource> provider4 = DoubleCheck.provider(SelectedVoyageDayDataSource_Factory.create());
            this.selectedVoyageDayDataSourceProvider = provider4;
            this.futureCruiseLandingUseCasesImplProvider = DoubleCheck.provider(FutureCruiseLandingUseCasesImpl_Factory.create(this.futureCruiseRepositoryProvider, provider4, this.futureCruiseLandingMapperProvider, this.contentMetricsAnalyticsHelperProvider));
            this.howDoesItWorkRepositoryProvider = DoubleCheck.provider(HowDoesItWorkRepository_Factory.create(this.futureCruiseLocalDataSourceProvider));
            Provider<HowDoesItWorkMapper> provider5 = DoubleCheck.provider(HowDoesItWorkMapper_Factory.create(this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider, this.contentMetricsAnalyticsHelperProvider));
            this.howDoesItWorkMapperProvider = provider5;
            this.howDoesItWorkUseCasesImplProvider = DoubleCheck.provider(HowDoesItWorkUseCasesImpl_Factory.create(this.howDoesItWorkRepositoryProvider, provider5, this.contentMetricsAnalyticsHelperProvider));
            this.futureCruiseBookingRepositoryProvider = DoubleCheck.provider(FutureCruiseBookingRepository_Factory.create(this.futureCruiseLocalDataSourceProvider));
            this.futureCruiseBookingMapperProvider = DoubleCheck.provider(FutureCruiseBookingMapper_Factory.create(this.contentMetricsAnalyticsHelperProvider));
        }

        private void initialize2(final DclOnBoardContentModule dclOnBoardContentModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.futureCruiseBookingUseCasesImplProvider = DoubleCheck.provider(FutureCruiseBookingUseCasesImpl_Factory.create(this.futureCruiseBookingRepositoryProvider, this.futureCruiseBookingMapperProvider));
            Provider<FutureCruiseDashboardRepository> provider = DoubleCheck.provider(FutureCruiseDashboardRepository_Factory.create(this.futureCruiseLocalDataSourceProvider));
            this.futureCruiseDashboardRepositoryProvider = provider;
            this.dashboardUseCasesImplProvider = DoubleCheck.provider(DashboardUseCasesImpl_Factory.create(provider, this.dashboardMapperProvider));
            this.provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideResourcesProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public ContentDatabase provideContentDatabase() {
            return (ContentDatabase) this.provideContentDatabaseProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseContentDatabase provideFutureCruiseContentDatabase() {
            return (FutureCruiseContentDatabase) this.provideFutureCruiseContentDatabaseProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public PortImageDownloader providePortImageDownloader() {
            return (PortImageDownloader) this.providePortImageDownloaderProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public ContentRepository provideContentRepository() {
            return (ContentRepository) this.contentRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseRepository provideFutureCruiseRepository() {
            return (FutureCruiseRepository) this.futureCruiseRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseLandingMapper provideFutureCruiseLandingMapper() {
            return (FutureCruiseLandingMapper) this.futureCruiseLandingMapperProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseLandingUseCasesImpl provideFutureCruiseLandingUseCases() {
            return (FutureCruiseLandingUseCasesImpl) this.futureCruiseLandingUseCasesImplProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public HowDoesItWorkRepository provideHowDoesIrWorkRepository() {
            return (HowDoesItWorkRepository) this.howDoesItWorkRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public HowDoesItWorkMapper provideHowDoesItWorkMapper() {
            return (HowDoesItWorkMapper) this.howDoesItWorkMapperProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public HowDoesItWorkUseCasesImpl provideHowDoesItWorkUseCases() {
            return (HowDoesItWorkUseCasesImpl) this.howDoesItWorkUseCasesImplProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseBookingRepository provideBookingRepository() {
            return (FutureCruiseBookingRepository) this.futureCruiseBookingRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseBookingUseCasesImpl provideBookingUseCases() {
            return (FutureCruiseBookingUseCasesImpl) this.futureCruiseBookingUseCasesImplProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseDashboardRepository provideDashboardRepository() {
            return (FutureCruiseDashboardRepository) this.futureCruiseDashboardRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseBookingMapper provideFutureCruiseBookingMapper() {
            return (FutureCruiseBookingMapper) this.futureCruiseBookingMapperProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DashboardUseCasesImpl provideDashboardUseCases() {
            return (DashboardUseCasesImpl) this.dashboardUseCasesImplProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public FutureCruiseLocalDataSource provideFutureCruiseLocalDataSource() {
            return (FutureCruiseLocalDataSource) this.futureCruiseLocalDataSourceProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public ContentMetricsAnalyticsHelper provideContentMetricsAnalyticsHelper() {
            return (ContentMetricsAnalyticsHelper) this.contentMetricsAnalyticsHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DashboardMapper provideDashBoardMapper() {
            return (DashboardMapper) this.dashboardMapperProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public SelectedVoyageDayDataSource provideSelectedVoyageDayDataSource() {
            return (SelectedVoyageDayDataSource) this.selectedVoyageDayDataSourceProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public Intent provideAboutThisAppIntent() {
            return DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory.provideAboutThisAppFragment(this.dclOnBoardContentModule);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardDaySelectorComponent newDclOnBoardDaySelectorComponent() {
            return new DclOnBoardDaySelectorComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardDeckPlansComponent newDclOnBoardDeckPlansComponent() {
            return new DclOnBoardDeckPlansComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardDestinationInfoComponent newDclOnBoardDestinationInfoComponent() {
            return new DclOnBoardDestinationInfoComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardGoingAshoreInfoComponent newDclOnBoardGoingAshoreInfoComponent() {
            return new DclOnBoardGoingAshoreInfoComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardDisneyPortMapComponent newDclOnBoardDisneyPortMapComponent() {
            return new DclOnBoardDisneyPortMapComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardShipTipsComponent newDclOnBoardShipTipsComponent() {
            return new DclOnBoardShipTipsComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardConnectAtSeaComponent newDclOnBoardConnectAtSeaComponent() {
            return new DclOnBoardConnectAtSeaComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardDebarkationInfoComponent newDclOnBoardDebarkationInfoComponent() {
            return new DclOnBoardDebarkationInfoComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardSpotlightComponent newDclOnBoardSpotlightComponent() {
            return new DclOnBoardSpotlightComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardHelpCenterComponent newDclOnBoardHelpCenterComponent() {
            return new DclOnBoardHelpCenterComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        @Override // com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent
        public DclOnBoardPrivacyLegalComponent newDclOnBoardPrivacyLegalComponent() {
            return new DclOnBoardPrivacyLegalComponentImpl(this.dclOnBoardContentComponentImpl);
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Application m1220get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication());
            }
        }

        private static final class ProvideGtmConfigProvider implements Provider<GtmConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGtmConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GtmConfig m1223get() {
                return (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGtmConfig());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1226get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideConfigProxyProvider implements Provider<ConfigBaseProxy> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideConfigProxyProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ConfigBaseProxy m1221get() {
                return (ConfigBaseProxy) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideConfigProxy());
            }
        }

        private static final class ProvideRetrofitHelperProvider implements Provider<RetrofitHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRetrofitHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RetrofitHelper m1228get() {
                return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRetrofitHelper());
            }
        }

        private static final class ProvideNetworkPreferencesProvider implements Provider<NetworkPreferences> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideNetworkPreferencesProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public NetworkPreferences m1224get() {
                return (NetworkPreferences) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNetworkPreferences());
            }
        }

        private static final class ProvideOnBoardMetricsAnalyticsHelperProvider implements Provider<OnBoardMetricsAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideOnBoardMetricsAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public OnBoardMetricsAnalyticsHelper m1225get() {
                return (OnBoardMetricsAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m1219get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1222get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideResourcesProviderProvider implements Provider<ResourceProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideResourcesProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ResourceProvider m1227get() {
                return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider());
            }
        }
    }
}
