package com.disney.cruise.disneycruise.onboard.authentication.di;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.activities.ContactCrewMemberActivity;
import com.disney.cruise.disneycruise.activities.ContactCrewMemberActivity_MembersInjector;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity_MembersInjector;
import com.disney.cruise.disneycruise.activities.LandingPageActivity;
import com.disney.cruise.disneycruise.activities.LandingPageActivity_MembersInjector;
import com.disney.cruise.disneycruise.activities.OnboardBookablesActivity;
import com.disney.cruise.disneycruise.activities.OnboardBookablesActivity_MembersInjector;
import com.disney.cruise.disneycruise.activities.ShipConnectActivity;
import com.disney.cruise.disneycruise.activities.ShipConnectActivity_MembersInjector;
import com.disney.cruise.disneycruise.analytics.BottomNavigationAnalytics;
import com.disney.cruise.disneycruise.analytics.BottomNavigationAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.ConfirmationScreenAnalytics;
import com.disney.cruise.disneycruise.analytics.ConfirmationScreenAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.ContactCrewMemberAnalytics;
import com.disney.cruise.disneycruise.analytics.ContactCrewMemberAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import com.disney.cruise.disneycruise.analytics.DashboardAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.HowToConnectAnalytics;
import com.disney.cruise.disneycruise.analytics.HowToConnectAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.LandingPageAnalytics;
import com.disney.cruise.disneycruise.analytics.LandingPageAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.analytics.OBBookableWebViewAnalytics;
import com.disney.cruise.disneycruise.analytics.PrePopulationAnalytics;
import com.disney.cruise.disneycruise.analytics.PrePopulationAnalytics_Factory;
import com.disney.cruise.disneycruise.analytics.Template415Analytics;
import com.disney.cruise.disneycruise.analytics.Template415Analytics_Factory;
import com.disney.cruise.disneycruise.analytics.ThanksForSailingWithUsAnalytics;
import com.disney.cruise.disneycruise.analytics.ThanksForSailingWithUsAnalytics_Factory;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.cache.AppOfflineCachePreferences;
import com.disney.cruise.disneycruise.di.ContactCrewMemberActivitySubComponent;
import com.disney.cruise.disneycruise.di.ContactCrewMemberModule;
import com.disney.cruise.disneycruise.di.ContactCrewMemberModule_ProvideNavigationExecutorFactory;
import com.disney.cruise.disneycruise.di.ContactCrewMemberModule_ProvideOnBoardDclRouterFactory;
import com.disney.cruise.disneycruise.di.OnboardBookablesActivitySubComponent;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment_MembersInjector;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingNewRelicHandler_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingViewModel;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingViewModel_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.VideoActivity;
import com.disney.cruise.disneycruise.feature.dmuster.VideoActivity_MembersInjector;
import com.disney.cruise.disneycruise.feature.dmuster.VideoAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.VideoAnalytics_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.VideoViewModel;
import com.disney.cruise.disneycruise.feature.dmuster.VideoViewModel_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.checkin.MusterCheckInAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.checkin.MusterCheckInAnalytics_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.checkin.MusterCheckInViewModel;
import com.disney.cruise.disneycruise.feature.dmuster.checkin.MusterCheckInViewModel_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule_ProvideAppFlowControlPreferencesFactory;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule_ProvideMusterDrillManagerFactory;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule_ProvideMusterDrillRepositoryFactory;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule_ProvideOnBoardDclRouterFactory;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule_ProvideResourceProviderFactory;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillSubComponent;
import com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreFragment;
import com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreFragment_MembersInjector;
import com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreViewModel;
import com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreViewModel_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment_MembersInjector;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapNewRelicHandler_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapViewModel;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapViewModel_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.disney.cruise.disneycruise.feature.dmuster.scansign.ScanSignNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.scansign.ScanSignNewRelicHandler_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.scansign.ScanSignViewModel;
import com.disney.cruise.disneycruise.feature.dmuster.scansign.ScanSignViewModel_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.walkingdirections.WalkingDirectionsNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.walkingdirections.WalkingDirectionsNewRelicHandler_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.walkingdirections.WalkingDirectionsViewModel;
import com.disney.cruise.disneycruise.feature.dmuster.walkingdirections.WalkingDirectionsViewModel_Factory;
import com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment;
import com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragmentViewModel;
import com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragmentViewModel_Factory;
import com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment_MembersInjector;
import com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment;
import com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment_MembersInjector;
import com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel;
import com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel_Factory;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideModule;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideModule_ProvideIoDispatcherFactory;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideModule_ProvideMagicBandGuideManagerFactory;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideModule_ProvideMagicBandGuideRepositoryFactory;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideModule_ProvideResourceProviderFactory;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideSubComponent;
import com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment_MembersInjector;
import com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment;
import com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment_MembersInjector;
import com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment;
import com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment_MembersInjector;
import com.disney.cruise.disneycruise.fragments.FinderTabFragment;
import com.disney.cruise.disneycruise.fragments.FinderTabFragment_MembersInjector;
import com.disney.cruise.disneycruise.fragments.HowToConnectFragment;
import com.disney.cruise.disneycruise.fragments.HowToConnectFragment_MembersInjector;
import com.disney.cruise.disneycruise.fragments.ShipSelectionFragment;
import com.disney.cruise.disneycruise.fragments.ShipSelectionFragment_MembersInjector;
import com.disney.cruise.disneycruise.fragments.ThanksForSailingWithUsFragment;
import com.disney.cruise.disneycruise.manager.BookableDataProvider_Factory;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity_MembersInjector;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment_MembersInjector;
import com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment;
import com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment_MembersInjector;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationMainViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationMainViewModelFactory_Factory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModelFactory_Factory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModelFactory_Factory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModelFactory_Factory;
import com.disney.cruise.disneycruise.onboard.portmap.ui.PortMapActivity;
import com.disney.cruise.disneycruise.onboard.portmap.ui.PortMapActivity_MembersInjector;
import com.disney.cruise.disneycruise.repositories.AuthenticationRepository;
import com.disney.cruise.disneycruise.repositories.AuthenticationRepository_Factory;
import com.disney.cruise.disneycruise.repositories.DiningMenuListRepository;
import com.disney.cruise.disneycruise.repositories.DiningMenuListRepository_Factory;
import com.disney.cruise.disneycruise.repositories.sources.AuthenticationRemoteDataSource;
import com.disney.cruise.disneycruise.repositories.sources.AuthenticationRemoteDataSource_Factory;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory_Factory;
import com.disney.cruise.disneycruise.viewmodels.ConfirmationScreenViewModel;
import com.disney.cruise.disneycruise.viewmodels.ConfirmationScreenViewModel_Factory;
import com.disney.cruise.disneycruise.viewmodels.ContactCrewMemberViewModel;
import com.disney.cruise.disneycruise.viewmodels.ContactCrewMemberViewModel_Factory;
import com.disney.cruise.disneycruise.viewmodels.HowToConnectViewModel;
import com.disney.cruise.disneycruise.viewmodels.HowToConnectViewModel_Factory;
import com.disney.cruise.disneycruise.viewmodels.LandingPageViewModel;
import com.disney.cruise.disneycruise.viewmodels.LandingPageViewModel_Factory;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory_Factory;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesActivityViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.ShipSelectionViewModel;
import com.disney.cruise.disneycruise.viewmodels.ShipSelectionViewModel_Factory;
import com.disney.cruise.disneycruise.viewmodels.ThanksForSailingWithUsViewModel;
import com.disney.cruise.disneycruise.viewmodels.ThanksForSailingWithUsViewModel_Factory;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.biometrics.CryptographyManager;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper_Factory;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics_Factory;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.google.common.collect.ImmutableMap;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerDclOnBoardAuthenticationComponent {
    private DaggerDclOnBoardAuthenticationComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ChatComponent chatComponent;
        private DclAtHomeModule dclAtHomeModule;
        private DclOnBoardAuthenticationModule dclOnBoardAuthenticationModule;

        private Builder() {
        }

        public Builder dclOnBoardAuthenticationModule(DclOnBoardAuthenticationModule dclOnBoardAuthenticationModule) {
            this.dclOnBoardAuthenticationModule = (DclOnBoardAuthenticationModule) Preconditions.checkNotNull(dclOnBoardAuthenticationModule);
            return this;
        }

        public Builder dclAtHomeModule(DclAtHomeModule dclAtHomeModule) {
            this.dclAtHomeModule = (DclAtHomeModule) Preconditions.checkNotNull(dclAtHomeModule);
            return this;
        }

        public Builder chatComponent(ChatComponent chatComponent) {
            this.chatComponent = (ChatComponent) Preconditions.checkNotNull(chatComponent);
            return this;
        }

        public DclOnBoardAuthenticationComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardAuthenticationModule, DclOnBoardAuthenticationModule.class);
            Preconditions.checkBuilderRequirement(this.dclAtHomeModule, DclAtHomeModule.class);
            Preconditions.checkBuilderRequirement(this.chatComponent, ChatComponent.class);
            return new DclOnBoardAuthenticationComponentImpl(this.dclOnBoardAuthenticationModule, this.dclAtHomeModule, this.chatComponent);
        }
    }

    private static final class ContactCrewMemberActivitySubComponentImpl implements ContactCrewMemberActivitySubComponent {
        private final ContactCrewMemberActivitySubComponentImpl contactCrewMemberActivitySubComponentImpl = this;
        Provider<ContactCrewMemberAnalytics> contactCrewMemberAnalyticsProvider;
        Provider<ContactCrewMemberViewModel> contactCrewMemberViewModelProvider;
        private final DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl;
        Provider<NavigationExecutor> provideNavigationExecutorProvider;
        Provider<OnBoardDclRouter> provideOnBoardDclRouterProvider;

        ContactCrewMemberActivitySubComponentImpl(DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl, ContactCrewMemberModule contactCrewMemberModuleParam) {
            this.dclOnBoardAuthenticationComponentImpl = dclOnBoardAuthenticationComponentImpl;
            initialize(contactCrewMemberModuleParam);
        }

        DclViewModelFactory<ContactCrewMemberViewModel> dclViewModelFactoryOfContactCrewMemberViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.contactCrewMemberViewModelProvider));
        }

        private void initialize(final ContactCrewMemberModule contactCrewMemberModuleParam) {
            this.provideNavigationExecutorProvider = DoubleCheck.provider((Provider) ContactCrewMemberModule_ProvideNavigationExecutorFactory.create(contactCrewMemberModuleParam));
            this.provideOnBoardDclRouterProvider = DoubleCheck.provider((Provider) ContactCrewMemberModule_ProvideOnBoardDclRouterFactory.create(contactCrewMemberModuleParam));
            ContactCrewMemberAnalytics_Factory contactCrewMemberAnalytics_FactoryCreate = ContactCrewMemberAnalytics_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideDclOnBoardAnalyticsHelperProvider);
            this.contactCrewMemberAnalyticsProvider = contactCrewMemberAnalytics_FactoryCreate;
            this.contactCrewMemberViewModelProvider = ContactCrewMemberViewModel_Factory.create(this.provideNavigationExecutorProvider, this.provideOnBoardDclRouterProvider, contactCrewMemberAnalytics_FactoryCreate);
        }

        @Override // com.disney.cruise.disneycruise.di.ContactCrewMemberActivitySubComponent
        public void inject(ContactCrewMemberActivity contactCrewMemberActivity) {
            injectContactCrewMemberActivity(contactCrewMemberActivity);
        }

        private ContactCrewMemberActivity injectContactCrewMemberActivity(ContactCrewMemberActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideBannerHelper()));
            ContactCrewMemberActivity_MembersInjector.injectViewModelFactory(instance, dclViewModelFactoryOfContactCrewMemberViewModel());
            return instance;
        }
    }

    private static final class MusterDrillSubComponentImpl implements MusterDrillSubComponent {
        private final DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl;
        Provider<MusterCheckInAnalytics> musterCheckInAnalyticsProvider;
        Provider<MusterCheckInViewModel> musterCheckInViewModelProvider;
        Provider<MusterDrillAnalytics> musterDrillAnalyticsProvider;
        private final MusterDrillSubComponentImpl musterDrillSubComponentImpl = this;
        Provider<MusterLandingNewRelicHandler> musterLandingNewRelicHandlerProvider;
        Provider<MusterLandingViewModel> musterLandingViewModelProvider;
        Provider<MusterLearnMoreViewModel> musterLearnMoreViewModelProvider;
        Provider<MusterMapNewRelicHandler> musterMapNewRelicHandlerProvider;
        Provider<MusterMapViewModel> musterMapViewModelProvider;
        Provider<AppFlowControlPreferences> provideAppFlowControlPreferencesProvider;
        Provider<MusterDrillManager> provideMusterDrillManagerProvider;
        Provider<MusterDrillRepository> provideMusterDrillRepositoryProvider;
        Provider<OnBoardDclRouter> provideOnBoardDclRouterProvider;
        Provider<ResourceProvider> provideResourceProvider;
        Provider<ScanSignNewRelicHandler> scanSignNewRelicHandlerProvider;
        Provider<ScanSignViewModel> scanSignViewModelProvider;
        Provider<WalkingDirectionsNewRelicHandler> walkingDirectionsNewRelicHandlerProvider;
        Provider<WalkingDirectionsViewModel> walkingDirectionsViewModelProvider;

        MusterDrillSubComponentImpl(DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl, MusterDrillModule musterDrillModuleParam) {
            this.dclOnBoardAuthenticationComponentImpl = dclOnBoardAuthenticationComponentImpl;
            initialize(musterDrillModuleParam);
        }

        DclViewModelFactory<MusterLandingViewModel> dclViewModelFactoryOfMusterLandingViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.musterLandingViewModelProvider));
        }

        DclViewModelFactory<MusterLearnMoreViewModel> dclViewModelFactoryOfMusterLearnMoreViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.musterLearnMoreViewModelProvider));
        }

        DclViewModelFactory<MusterMapViewModel> dclViewModelFactoryOfMusterMapViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.musterMapViewModelProvider));
        }

        private void initialize(final MusterDrillModule musterDrillModuleParam) {
            this.musterDrillAnalyticsProvider = MusterDrillAnalytics_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideDclOnBoardAnalyticsHelperProvider);
            MusterDrillModule_ProvideOnBoardDclRouterFactory musterDrillModule_ProvideOnBoardDclRouterFactoryCreate = MusterDrillModule_ProvideOnBoardDclRouterFactory.create(musterDrillModuleParam);
            this.provideOnBoardDclRouterProvider = musterDrillModule_ProvideOnBoardDclRouterFactoryCreate;
            this.musterLandingNewRelicHandlerProvider = MusterLandingNewRelicHandler_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideAppMetricsHelperProvider, musterDrillModule_ProvideOnBoardDclRouterFactoryCreate);
            this.provideResourceProvider = MusterDrillModule_ProvideResourceProviderFactory.create(musterDrillModuleParam);
            MusterDrillModule_ProvideMusterDrillManagerFactory musterDrillModule_ProvideMusterDrillManagerFactoryCreate = MusterDrillModule_ProvideMusterDrillManagerFactory.create(musterDrillModuleParam);
            this.provideMusterDrillManagerProvider = musterDrillModule_ProvideMusterDrillManagerFactoryCreate;
            MusterDrillModule_ProvideMusterDrillRepositoryFactory musterDrillModule_ProvideMusterDrillRepositoryFactoryCreate = MusterDrillModule_ProvideMusterDrillRepositoryFactory.create(musterDrillModuleParam, musterDrillModule_ProvideMusterDrillManagerFactoryCreate);
            this.provideMusterDrillRepositoryProvider = musterDrillModule_ProvideMusterDrillRepositoryFactoryCreate;
            this.musterLandingViewModelProvider = MusterLandingViewModel_Factory.create(this.musterDrillAnalyticsProvider, this.musterLandingNewRelicHandlerProvider, this.provideResourceProvider, musterDrillModule_ProvideMusterDrillRepositoryFactoryCreate);
            this.musterLearnMoreViewModelProvider = MusterLearnMoreViewModel_Factory.create(this.musterDrillAnalyticsProvider);
            MusterMapNewRelicHandler_Factory musterMapNewRelicHandler_FactoryCreate = MusterMapNewRelicHandler_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideAppMetricsHelperProvider);
            this.musterMapNewRelicHandlerProvider = musterMapNewRelicHandler_FactoryCreate;
            this.musterMapViewModelProvider = MusterMapViewModel_Factory.create(this.musterDrillAnalyticsProvider, musterMapNewRelicHandler_FactoryCreate, this.provideMusterDrillRepositoryProvider);
            WalkingDirectionsNewRelicHandler_Factory walkingDirectionsNewRelicHandler_FactoryCreate = WalkingDirectionsNewRelicHandler_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideAppMetricsHelperProvider);
            this.walkingDirectionsNewRelicHandlerProvider = walkingDirectionsNewRelicHandler_FactoryCreate;
            this.walkingDirectionsViewModelProvider = WalkingDirectionsViewModel_Factory.create(this.musterDrillAnalyticsProvider, walkingDirectionsNewRelicHandler_FactoryCreate);
            this.musterCheckInAnalyticsProvider = MusterCheckInAnalytics_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideDclOnBoardAnalyticsHelperProvider);
            MusterDrillModule_ProvideAppFlowControlPreferencesFactory musterDrillModule_ProvideAppFlowControlPreferencesFactoryCreate = MusterDrillModule_ProvideAppFlowControlPreferencesFactory.create(musterDrillModuleParam);
            this.provideAppFlowControlPreferencesProvider = musterDrillModule_ProvideAppFlowControlPreferencesFactoryCreate;
            this.musterCheckInViewModelProvider = MusterCheckInViewModel_Factory.create(this.musterCheckInAnalyticsProvider, this.dclOnBoardAuthenticationComponentImpl.provideAppMetricsHelperProvider, this.provideMusterDrillRepositoryProvider, musterDrillModule_ProvideAppFlowControlPreferencesFactoryCreate);
            ScanSignNewRelicHandler_Factory scanSignNewRelicHandler_FactoryCreate = ScanSignNewRelicHandler_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideAppMetricsHelperProvider);
            this.scanSignNewRelicHandlerProvider = scanSignNewRelicHandler_FactoryCreate;
            this.scanSignViewModelProvider = ScanSignViewModel_Factory.create(this.musterDrillAnalyticsProvider, this.provideMusterDrillRepositoryProvider, scanSignNewRelicHandler_FactoryCreate, this.provideAppFlowControlPreferencesProvider);
        }

        @Override // com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillSubComponent
        public void inject(MusterLandingFragment musterLandingFragment) {
            injectMusterLandingFragment(musterLandingFragment);
        }

        @Override // com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillSubComponent
        public void inject(MusterLearnMoreFragment musterLearnMoreFragment) {
            injectMusterLearnMoreFragment(musterLearnMoreFragment);
        }

        @Override // com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillSubComponent
        public void inject(MusterMapFragment musterMapFragment) {
            injectMusterMapFragment(musterMapFragment);
        }

        private MusterLandingFragment injectMusterLandingFragment(MusterLandingFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, this.dclOnBoardAuthenticationComponentImpl.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideAppMetricsHelper()));
            MusterLandingFragment_MembersInjector.injectMusterLandingViewModelFactory(instance, dclViewModelFactoryOfMusterLandingViewModel());
            return instance;
        }

        private MusterLearnMoreFragment injectMusterLearnMoreFragment(MusterLearnMoreFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, this.dclOnBoardAuthenticationComponentImpl.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideAppMetricsHelper()));
            MusterLearnMoreFragment_MembersInjector.injectViewModelFactory(instance2, dclViewModelFactoryOfMusterLearnMoreViewModel());
            return instance2;
        }

        private MusterMapFragment injectMusterMapFragment(MusterMapFragment instance3) {
            DclFragment_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance3, this.dclOnBoardAuthenticationComponentImpl.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance3, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideAppMetricsHelper()));
            MusterMapFragment_MembersInjector.injectViewModelFactory(instance3, dclViewModelFactoryOfMusterMapViewModel());
            return instance3;
        }
    }

    private static final class MagicBandGuideSubComponentImpl implements MagicBandGuideSubComponent {
        private final DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl;
        private final MagicBandGuideSubComponentImpl magicBandGuideSubComponentImpl = this;
        Provider<MagicBandGuideViewModel> magicBandGuideViewModelProvider;
        Provider<CoroutineDispatcher> provideIoDispatcherProvider;
        Provider<MagicBandGuideApiRepository> provideMagicBandGuideManagerProvider;
        Provider<MagicBandGuideRepository> provideMagicBandGuideRepositoryProvider;
        Provider<ResourceProvider> provideResourceProvider;
        Provider<Template415Analytics> template415AnalyticsProvider;

        MagicBandGuideSubComponentImpl(DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl, MagicBandGuideModule magicBandGuideModuleParam) {
            this.dclOnBoardAuthenticationComponentImpl = dclOnBoardAuthenticationComponentImpl;
            initialize(magicBandGuideModuleParam);
        }

        DclViewModelFactory<MagicBandGuideViewModel> dclViewModelFactoryOfMagicBandGuideViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.magicBandGuideViewModelProvider));
        }

        private void initialize(final MagicBandGuideModule magicBandGuideModuleParam) {
            this.template415AnalyticsProvider = Template415Analytics_Factory.create(this.dclOnBoardAuthenticationComponentImpl.provideDclOnBoardAnalyticsHelperProvider);
            this.provideResourceProvider = MagicBandGuideModule_ProvideResourceProviderFactory.create(magicBandGuideModuleParam);
            MagicBandGuideModule_ProvideMagicBandGuideManagerFactory magicBandGuideModule_ProvideMagicBandGuideManagerFactoryCreate = MagicBandGuideModule_ProvideMagicBandGuideManagerFactory.create(magicBandGuideModuleParam);
            this.provideMagicBandGuideManagerProvider = magicBandGuideModule_ProvideMagicBandGuideManagerFactoryCreate;
            this.provideMagicBandGuideRepositoryProvider = MagicBandGuideModule_ProvideMagicBandGuideRepositoryFactory.create(magicBandGuideModuleParam, magicBandGuideModule_ProvideMagicBandGuideManagerFactoryCreate);
            MagicBandGuideModule_ProvideIoDispatcherFactory magicBandGuideModule_ProvideIoDispatcherFactoryCreate = MagicBandGuideModule_ProvideIoDispatcherFactory.create(magicBandGuideModuleParam);
            this.provideIoDispatcherProvider = magicBandGuideModule_ProvideIoDispatcherFactoryCreate;
            this.magicBandGuideViewModelProvider = MagicBandGuideViewModel_Factory.create(this.template415AnalyticsProvider, this.provideResourceProvider, this.provideMagicBandGuideRepositoryProvider, this.dclOnBoardAuthenticationComponentImpl.provideAppMetricsHelperProvider, magicBandGuideModule_ProvideIoDispatcherFactoryCreate);
        }

        @Override // com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideSubComponent
        public void inject(MagicBandGuideFragment magicBandGuideFragment) {
            injectMagicBandGuideFragment(magicBandGuideFragment);
        }

        private MagicBandGuideFragment injectMagicBandGuideFragment(MagicBandGuideFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, this.dclOnBoardAuthenticationComponentImpl.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideAppMetricsHelper()));
            MagicBandGuideFragment_MembersInjector.injectMagicbandGuideViewModelFactory(instance, dclViewModelFactoryOfMagicBandGuideViewModel());
            return instance;
        }
    }

    private static final class OnboardBookablesActivitySubComponentImpl implements OnboardBookablesActivitySubComponent {
        private final DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl;
        private final OnboardBookablesActivitySubComponentImpl onboardBookablesActivitySubComponentImpl = this;

        OnboardBookablesActivitySubComponentImpl(DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl) {
            this.dclOnBoardAuthenticationComponentImpl = dclOnBoardAuthenticationComponentImpl;
        }

        OBBookableWebViewAnalytics oBBookableWebViewAnalytics() {
            return new OBBookableWebViewAnalytics((DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideDclOnBoardAnalyticsHelper()));
        }

        OnboardBookablesActivityViewModelFactory onboardBookablesActivityViewModelFactory() {
            return new OnboardBookablesActivityViewModelFactory((AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideAppMetricsHelper()), (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideShipConnectivityLiveData()), this.dclOnBoardAuthenticationComponentImpl.provideAppOfflineCachePreferences(), oBBookableWebViewAnalytics(), (UnauthorizedHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideUnauthorizedHelper()));
        }

        @Override // com.disney.cruise.disneycruise.di.OnboardBookablesActivitySubComponent
        public void inject(OnboardBookablesActivity onboardBookablesActivity) {
            injectOnboardBookablesActivity(onboardBookablesActivity);
        }

        private OnboardBookablesActivity injectOnboardBookablesActivity(OnboardBookablesActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardAuthenticationComponentImpl.chatComponent.provideBannerHelper()));
            OnboardBookablesActivity_MembersInjector.injectOnboardBookablesActivityViewModelFactory(instance, onboardBookablesActivityViewModelFactory());
            return instance;
        }
    }

    private static final class DclOnBoardAuthenticationComponentImpl implements DclOnBoardAuthenticationComponent {
        Provider<AuthenticationMainViewModelFactory> authenticationMainViewModelFactoryProvider;
        Provider<AuthenticationRemoteDataSource> authenticationRemoteDataSourceProvider;
        Provider<AuthenticationRepository> authenticationRepositoryProvider;
        Provider<AuthenticationStatusViewModelFactory> authenticationStatusViewModelFactoryProvider;
        Provider<AuthenticationViewModelFactory> authenticationViewModelFactoryProvider;
        Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider;
        private final ChatComponent chatComponent;
        Provider<ConfirmationScreenAnalytics> confirmationScreenAnalyticsProvider;
        Provider<ConfirmationScreenViewModel> confirmationScreenViewModelProvider;
        Provider<DashboardAnalytics> dashboardAnalyticsProvider;
        private final DclAtHomeModule dclAtHomeModule;
        private final DclOnBoardAuthenticationComponentImpl dclOnBoardAuthenticationComponentImpl = this;
        Provider<DiningMenuListRepository> diningMenuListRepositoryProvider;
        Provider<HowToConnectAnalytics> howToConnectAnalyticsProvider;
        Provider<HowToConnectViewModel> howToConnectViewModelProvider;
        Provider<LandingPageAnalytics> landingPageAnalyticsProvider;
        Provider<LandingPageViewModel> landingPageViewModelProvider;
        Provider<LinkStateroomViewModelFactory> linkStateroomViewModelFactoryProvider;
        Provider<LinkYourReservationFragmentViewModel> linkYourReservationFragmentViewModelProvider;
        Provider<LoadAtHomeDataViewModelFactory> loadAtHomeDataViewModelFactoryProvider;
        Provider<MyAccountAnalytics> myAccountAnalyticsProvider;
        Provider<MyAccountMetricsAnalytics> myAccountMetricsAnalyticsProvider;
        Provider<OnBoardFoundationActivityViewModelFactory> onBoardFoundationActivityViewModelFactoryProvider;
        Provider<PinAnalytics> pinAnalyticsProvider;
        Provider<PrePopulationAnalytics> prePopulationAnalyticsProvider;
        Provider<AdobeAnalyticsHelper> provideAdobeAnalyticsHelperProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<Application> provideApplicationProvider;
        Provider<AtHomeAnalytics> provideAtHomeAnalyticsProvider;
        Provider<AtHomeConfigPreference> provideAtHomeConfigPreferenteProvider;
        Provider<AtHomeToOnboardEmbarking> provideAtHomeToOnboardEmbarkingProvider;
        Provider<SharedPreferences> provideAtHomeToOnboardPrefsProvider;
        Provider<AuthenticationManager> provideAuthenticationManagerProvider;
        Provider<BiometricsManager> provideBiometricManagerProvider;
        Provider<ChildPermissionManager> provideChildPermissionManagerProvider;
        Provider<ContactRepository> provideContactRepositoryProvider;
        Provider<CryptographyManager> provideCryptographyManagerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<DuaAssetManager> provideDuaAssetManagerProvider;
        Provider<FcmTokenData> provideFcmTokenDataProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<GuestApiClient> provideGuestApiClientProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<GuestRepository> provideGuestRepositoryProvider;
        Provider<Navigator.NavigationListener> provideNavigationListenerProvider;
        Provider<AuthenticationListener> provideNotificationAuthenticationListenerProvider;
        Provider<NotificationsSettings> provideNotificationsSettingsProvider;
        Provider<OnBoardBookableSettings> provideOnBoardBookableSettingsProvider;
        Provider<OnBoardMetricsAnalyticsHelper> provideOnBoardMetricsAnalyticsHelperProvider;
        Provider<OneTrustHelper> provideOneTrustHelperProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<ShipMessagesManager> provideShipMessagesManagerProvider;
        Provider<SmackConfigValues> provideSmackConfigValuesProvider;
        Provider<VoyageShipData> provideVoyageShipDataProvider;
        Provider<VoyageStateManager> provideVoyageStateManagerProvider;
        Provider<WorkManager> provideWorkManagerProvider;
        Provider<XControlRepository> provideXControlRepositoryProvider;
        Provider<ThanksForSailingWithUsAnalytics> thanksForSailingWithUsAnalyticsProvider;
        Provider<ThanksForSailingWithUsViewModel> thanksForSailingWithUsViewModelProvider;
        Provider<VideoAnalytics> videoAnalyticsProvider;
        Provider<VideoViewModel> videoViewModelProvider;

        DclOnBoardAuthenticationComponentImpl(DclOnBoardAuthenticationModule dclOnBoardAuthenticationModuleParam, DclAtHomeModule dclAtHomeModuleParam, ChatComponent chatComponentParam) {
            this.chatComponent = chatComponentParam;
            this.dclAtHomeModule = dclAtHomeModuleParam;
            initialize(dclOnBoardAuthenticationModuleParam, dclAtHomeModuleParam, chatComponentParam);
            initialize2(dclOnBoardAuthenticationModuleParam, dclAtHomeModuleParam, chatComponentParam);
            initialize3(dclOnBoardAuthenticationModuleParam, dclAtHomeModuleParam, chatComponentParam);
        }

        HowToConnectAnalytics howToConnectAnalytics() {
            return new HowToConnectAnalytics(DclAtHomeModule_ProvideAtHomeAnalyticsFactory.provideAtHomeAnalytics(this.dclAtHomeModule));
        }

        HowToConnectViewModel howToConnectViewModel() {
            return new HowToConnectViewModel(howToConnectAnalytics());
        }

        LandingPageAnalytics landingPageAnalytics() {
            return new LandingPageAnalytics(DclAtHomeModule_ProvideAtHomeAnalyticsFactory.provideAtHomeAnalytics(this.dclAtHomeModule));
        }

        LandingPageViewModel landingPageViewModel() {
            return new LandingPageViewModel(landingPageAnalytics(), DclAtHomeModule_ProvideAuthenticationManagerFactory.provideAuthenticationManager(this.dclAtHomeModule), (GtmConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGtmConfig()), DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory.provideAtHomeConfigPreferente(this.dclAtHomeModule), new AdobeIdentityHelper());
        }

        DclViewModelFactory<LinkYourReservationFragmentViewModel> dclViewModelFactoryOfLinkYourReservationFragmentViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.linkYourReservationFragmentViewModelProvider));
        }

        MyPlansAnalytics myPlansAnalytics() {
            return new MyPlansAnalytics((DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideDclOnBoardAnalyticsHelper()));
        }

        DclViewModelFactory<VideoViewModel> dclViewModelFactoryOfVideoViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.videoViewModelProvider));
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.of(ConfirmationScreenViewModel.class, this.confirmationScreenViewModelProvider, HowToConnectViewModel.class, this.howToConnectViewModelProvider, LandingPageViewModel.class, this.landingPageViewModelProvider, ThanksForSailingWithUsViewModel.class, this.thanksForSailingWithUsViewModelProvider, ShipSelectionViewModel.class, ShipSelectionViewModel_Factory.create());
        }

        DclAuthenticationViewModelFactory dclAuthenticationViewModelFactory() {
            return new DclAuthenticationViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        private void initialize(final DclOnBoardAuthenticationModule dclOnBoardAuthenticationModuleParam, final DclAtHomeModule dclAtHomeModuleParam, final ChatComponent chatComponentParam) {
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(chatComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            this.pinAnalyticsProvider = DoubleCheck.provider((Provider) PinAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider));
            this.provideGuestDataProvider = new ProvideGuestDataProvider(chatComponentParam);
            this.provideShipMessagesManagerProvider = new ProvideShipMessagesManagerProvider(chatComponentParam);
            this.myAccountAnalyticsProvider = MyAccountAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            ProvideAtHomeToOnboardEmbarkingProvider provideAtHomeToOnboardEmbarkingProvider = new ProvideAtHomeToOnboardEmbarkingProvider(chatComponentParam);
            this.provideAtHomeToOnboardEmbarkingProvider = provideAtHomeToOnboardEmbarkingProvider;
            this.authenticationMainViewModelFactoryProvider = DoubleCheck.provider((Provider) AuthenticationMainViewModelFactory_Factory.create(this.pinAnalyticsProvider, this.provideGuestDataProvider, this.provideShipMessagesManagerProvider, this.myAccountAnalyticsProvider, provideAtHomeToOnboardEmbarkingProvider));
            this.provideNavigationListenerProvider = DoubleCheck.provider((Provider) DclOnBoardAuthenticationModule_ProvideNavigationListenerFactory.create(dclOnBoardAuthenticationModuleParam));
            this.provideApplicationProvider = new ProvideApplicationProvider(chatComponentParam);
            this.provideSmackConfigValuesProvider = new ProvideSmackConfigValuesProvider(chatComponentParam);
            this.provideFcmTokenDataProvider = new ProvideFcmTokenDataProvider(chatComponentParam);
            ProvideGuestApiClientProvider provideGuestApiClientProvider = new ProvideGuestApiClientProvider(chatComponentParam);
            this.provideGuestApiClientProvider = provideGuestApiClientProvider;
            this.authenticationRemoteDataSourceProvider = DoubleCheck.provider((Provider) AuthenticationRemoteDataSource_Factory.create(provideGuestApiClientProvider));
            ProvideOnBoardMetricsAnalyticsHelperProvider provideOnBoardMetricsAnalyticsHelperProvider = new ProvideOnBoardMetricsAnalyticsHelperProvider(chatComponentParam);
            this.provideOnBoardMetricsAnalyticsHelperProvider = provideOnBoardMetricsAnalyticsHelperProvider;
            this.authenticationRepositoryProvider = DoubleCheck.provider((Provider) AuthenticationRepository_Factory.create(this.provideGuestDataProvider, this.authenticationRemoteDataSourceProvider, this.provideDclOnBoardAnalyticsHelperProvider, provideOnBoardMetricsAnalyticsHelperProvider));
            this.provideContactRepositoryProvider = new ProvideContactRepositoryProvider(chatComponentParam);
            this.provideNotificationsSettingsProvider = new ProvideNotificationsSettingsProvider(chatComponentParam);
            this.myAccountMetricsAnalyticsProvider = DoubleCheck.provider((Provider) MyAccountMetricsAnalytics_Factory.create(this.provideOnBoardMetricsAnalyticsHelperProvider));
            this.provideNotificationAuthenticationListenerProvider = new ProvideNotificationAuthenticationListenerProvider(chatComponentParam);
            this.provideWorkManagerProvider = DclOnBoardAuthenticationModule_ProvideWorkManagerFactory.create(dclOnBoardAuthenticationModuleParam, this.provideApplicationProvider);
            ProvideDuaAssetManagerProvider provideDuaAssetManagerProvider = new ProvideDuaAssetManagerProvider(chatComponentParam);
            this.provideDuaAssetManagerProvider = provideDuaAssetManagerProvider;
            this.authenticationViewModelFactoryProvider = DoubleCheck.provider((Provider) AuthenticationViewModelFactory_Factory.create(this.provideApplicationProvider, this.provideGuestDataProvider, this.provideSmackConfigValuesProvider, this.provideFcmTokenDataProvider, this.authenticationRepositoryProvider, this.provideContactRepositoryProvider, this.provideNotificationsSettingsProvider, this.myAccountMetricsAnalyticsProvider, this.provideNotificationAuthenticationListenerProvider, this.provideWorkManagerProvider, provideDuaAssetManagerProvider, this.myAccountAnalyticsProvider, AdobeIdentityHelper_Factory.create()));
            DclOnBoardAuthenticationModule_ProvideCryptographyManagerFactory dclOnBoardAuthenticationModule_ProvideCryptographyManagerFactoryCreate = DclOnBoardAuthenticationModule_ProvideCryptographyManagerFactory.create(dclOnBoardAuthenticationModuleParam);
            this.provideCryptographyManagerProvider = dclOnBoardAuthenticationModule_ProvideCryptographyManagerFactoryCreate;
            this.provideBiometricManagerProvider = DclOnBoardAuthenticationModule_ProvideBiometricManagerFactory.create(dclOnBoardAuthenticationModuleParam, dclOnBoardAuthenticationModule_ProvideCryptographyManagerFactoryCreate);
            this.provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(chatComponentParam);
        }

        private void initialize2(final DclOnBoardAuthenticationModule dclOnBoardAuthenticationModuleParam, final DclAtHomeModule dclAtHomeModuleParam, final ChatComponent chatComponentParam) {
            PrePopulationAnalytics_Factory prePopulationAnalytics_FactoryCreate = PrePopulationAnalytics_Factory.create(this.provideAppMetricsHelperProvider);
            this.prePopulationAnalyticsProvider = prePopulationAnalytics_FactoryCreate;
            this.loadAtHomeDataViewModelFactoryProvider = DoubleCheck.provider((Provider) LoadAtHomeDataViewModelFactory_Factory.create(this.provideAtHomeToOnboardEmbarkingProvider, this.provideBiometricManagerProvider, prePopulationAnalytics_FactoryCreate));
            ProvideChildPermissionManagerProvider provideChildPermissionManagerProvider = new ProvideChildPermissionManagerProvider(chatComponentParam);
            this.provideChildPermissionManagerProvider = provideChildPermissionManagerProvider;
            this.linkStateroomViewModelFactoryProvider = DoubleCheck.provider((Provider) LinkStateroomViewModelFactory_Factory.create(this.provideApplicationProvider, this.provideGuestDataProvider, this.provideSmackConfigValuesProvider, this.provideFcmTokenDataProvider, this.authenticationRepositoryProvider, this.provideContactRepositoryProvider, this.provideNotificationsSettingsProvider, this.myAccountAnalyticsProvider, this.myAccountMetricsAnalyticsProvider, this.provideNotificationAuthenticationListenerProvider, provideChildPermissionManagerProvider, this.provideWorkManagerProvider, this.provideDclOnBoardAnalyticsHelperProvider, this.provideDuaAssetManagerProvider, AdobeIdentityHelper_Factory.create()));
            DashboardAnalytics_Factory dashboardAnalytics_FactoryCreate = DashboardAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.dashboardAnalyticsProvider = dashboardAnalytics_FactoryCreate;
            this.linkYourReservationFragmentViewModelProvider = LinkYourReservationFragmentViewModel_Factory.create(dashboardAnalytics_FactoryCreate);
            this.bottomNavigationAnalyticsProvider = BottomNavigationAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.provideOnBoardBookableSettingsProvider = DclOnBoardAuthenticationModule_ProvideOnBoardBookableSettingsFactory.create(dclOnBoardAuthenticationModuleParam);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(chatComponentParam);
            this.provideXControlRepositoryProvider = new ProvideXControlRepositoryProvider(chatComponentParam);
            this.provideOneTrustHelperProvider = new ProvideOneTrustHelperProvider(chatComponentParam);
            this.onBoardFoundationActivityViewModelFactoryProvider = DoubleCheck.provider((Provider) OnBoardFoundationActivityViewModelFactory_Factory.create(this.provideGuestDataProvider, this.bottomNavigationAnalyticsProvider, BookableDataProvider_Factory.create(), this.provideOnBoardBookableSettingsProvider, this.provideAtHomeToOnboardEmbarkingProvider, this.provideBiometricManagerProvider, this.provideRemoteConfigProvider, this.provideXControlRepositoryProvider, this.provideOneTrustHelperProvider));
            ProvideGuestRepositoryProvider provideGuestRepositoryProvider = new ProvideGuestRepositoryProvider(chatComponentParam);
            this.provideGuestRepositoryProvider = provideGuestRepositoryProvider;
            this.authenticationStatusViewModelFactoryProvider = DoubleCheck.provider((Provider) AuthenticationStatusViewModelFactory_Factory.create(provideGuestRepositoryProvider, this.provideGuestDataProvider));
            this.diningMenuListRepositoryProvider = DoubleCheck.provider((Provider) DiningMenuListRepository_Factory.create());
            VideoAnalytics_Factory videoAnalytics_FactoryCreate = VideoAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.videoAnalyticsProvider = videoAnalytics_FactoryCreate;
            this.videoViewModelProvider = VideoViewModel_Factory.create(videoAnalytics_FactoryCreate);
            this.provideVoyageStateManagerProvider = new ProvideVoyageStateManagerProvider(chatComponentParam);
            this.provideVoyageShipDataProvider = new ProvideVoyageShipDataProvider(chatComponentParam);
            DclAtHomeModule_ProvideAtHomeAnalyticsFactory dclAtHomeModule_ProvideAtHomeAnalyticsFactoryCreate = DclAtHomeModule_ProvideAtHomeAnalyticsFactory.create(dclAtHomeModuleParam);
            this.provideAtHomeAnalyticsProvider = dclAtHomeModule_ProvideAtHomeAnalyticsFactoryCreate;
            this.confirmationScreenAnalyticsProvider = ConfirmationScreenAnalytics_Factory.create(dclAtHomeModule_ProvideAtHomeAnalyticsFactoryCreate);
            DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory dclAtHomeModule_ProvideAtHomeToOnboardPrefsFactoryCreate = DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory.create(dclAtHomeModuleParam);
            this.provideAtHomeToOnboardPrefsProvider = dclAtHomeModule_ProvideAtHomeToOnboardPrefsFactoryCreate;
            this.confirmationScreenViewModelProvider = ConfirmationScreenViewModel_Factory.create(this.provideWorkManagerProvider, this.provideVoyageStateManagerProvider, this.provideVoyageShipDataProvider, this.confirmationScreenAnalyticsProvider, this.provideAppMetricsHelperProvider, dclAtHomeModule_ProvideAtHomeToOnboardPrefsFactoryCreate);
            HowToConnectAnalytics_Factory howToConnectAnalytics_FactoryCreate = HowToConnectAnalytics_Factory.create(this.provideAtHomeAnalyticsProvider);
            this.howToConnectAnalyticsProvider = howToConnectAnalytics_FactoryCreate;
            this.howToConnectViewModelProvider = HowToConnectViewModel_Factory.create(howToConnectAnalytics_FactoryCreate);
        }

        private void initialize3(final DclOnBoardAuthenticationModule dclOnBoardAuthenticationModuleParam, final DclAtHomeModule dclAtHomeModuleParam, final ChatComponent chatComponentParam) {
            this.landingPageAnalyticsProvider = LandingPageAnalytics_Factory.create(this.provideAtHomeAnalyticsProvider);
            this.provideAuthenticationManagerProvider = DclAtHomeModule_ProvideAuthenticationManagerFactory.create(dclAtHomeModuleParam);
            this.provideGtmConfigProvider = new ProvideGtmConfigProvider(chatComponentParam);
            DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory dclAtHomeModule_ProvideAtHomeConfigPreferenteFactoryCreate = DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory.create(dclAtHomeModuleParam);
            this.provideAtHomeConfigPreferenteProvider = dclAtHomeModule_ProvideAtHomeConfigPreferenteFactoryCreate;
            this.landingPageViewModelProvider = LandingPageViewModel_Factory.create(this.landingPageAnalyticsProvider, this.provideAuthenticationManagerProvider, this.provideGtmConfigProvider, dclAtHomeModule_ProvideAtHomeConfigPreferenteFactoryCreate, AdobeIdentityHelper_Factory.create());
            ProvideAdobeAnalyticsHelperProvider provideAdobeAnalyticsHelperProvider = new ProvideAdobeAnalyticsHelperProvider(chatComponentParam);
            this.provideAdobeAnalyticsHelperProvider = provideAdobeAnalyticsHelperProvider;
            ThanksForSailingWithUsAnalytics_Factory thanksForSailingWithUsAnalytics_FactoryCreate = ThanksForSailingWithUsAnalytics_Factory.create(provideAdobeAnalyticsHelperProvider);
            this.thanksForSailingWithUsAnalyticsProvider = thanksForSailingWithUsAnalytics_FactoryCreate;
            this.thanksForSailingWithUsViewModelProvider = ThanksForSailingWithUsViewModel_Factory.create(thanksForSailingWithUsAnalytics_FactoryCreate);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(AuthenticationActivity authenticationActivity) {
            injectAuthenticationActivity(authenticationActivity);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(AuthenticationFragment authenticationFragment) {
            injectAuthenticationFragment(authenticationFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(LinkStateroomFragment linkStateroomFragment) {
            injectLinkStateroomFragment(linkStateroomFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(ConfirmationScreenFragment confirmationScreenFragment) {
            injectConfirmationScreenFragment(confirmationScreenFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(ShipConnectActivity shipConnectActivity) {
            injectShipConnectActivity(shipConnectActivity);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(HowToConnectFragment howToConnectFragment) {
            injectHowToConnectFragment(howToConnectFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(ShipSelectionFragment shipSelectionFragment) {
            injectShipSelectionFragment(shipSelectionFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(ThanksForSailingWithUsFragment thanksForSailingWithUsFragment) {
            injectThanksForSailingWithUsFragment(thanksForSailingWithUsFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(LandingPageActivity landingPageActivity) {
            injectLandingPageActivity(landingPageActivity);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(LinkYourReservationFragment linkYourReservationFragment) {
            injectLinkYourReservationFragment(linkYourReservationFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(FinderTabFragment finderTabFragment) {
            injectFinderTabFragment(finderTabFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(FinderDetailsScheduleFragment finderDetailsScheduleFragment) {
            injectFinderDetailsScheduleFragment(finderDetailsScheduleFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(DclFoundationParentActivity dclFoundationParentActivity) {
            injectDclFoundationParentActivity(dclFoundationParentActivity);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(DiningMenuListFragment diningMenuListFragment) {
            injectDiningMenuListFragment(diningMenuListFragment);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(VideoActivity videoActivity) {
            injectVideoActivity(videoActivity);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public void inject(PortMapActivity portMapActivity) {
            injectPortMapActivity(portMapActivity);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public AuthenticationStatusViewModelFactory provideMinorStatusViewModelFactory() {
            return this.authenticationStatusViewModelFactoryProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public AppOfflineCachePreferences provideAppOfflineCachePreferences() {
            return new AppOfflineCachePreferences((Application) Preconditions.checkNotNullFromComponent(this.chatComponent.provideApplication()), (CryptoSecurityUtils) Preconditions.checkNotNullFromComponent(this.chatComponent.provideCryptoSecurityUtils()), (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public DuaAssetManager provideDuaAssetManager() {
            return (DuaAssetManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideDuaAssetManager());
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public AuthenticationListener provideNotificationAuthenticationListener() {
            return (AuthenticationListener) Preconditions.checkNotNullFromComponent(this.chatComponent.provideNotificationAuthenticationListener());
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public ViewModelProvider.Factory provideViewModelFactory() {
            return dclAuthenticationViewModelFactory();
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public ContactCrewMemberActivitySubComponent plus(ContactCrewMemberModule contactCrewMemberModule) {
            Preconditions.checkNotNull(contactCrewMemberModule);
            return new ContactCrewMemberActivitySubComponentImpl(this.dclOnBoardAuthenticationComponentImpl, contactCrewMemberModule);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public MusterDrillSubComponent plus(MusterDrillModule musterDrillModule) {
            Preconditions.checkNotNull(musterDrillModule);
            return new MusterDrillSubComponentImpl(this.dclOnBoardAuthenticationComponentImpl, musterDrillModule);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public MagicBandGuideSubComponent plus(MagicBandGuideModule magicBandGuideModule) {
            Preconditions.checkNotNull(magicBandGuideModule);
            return new MagicBandGuideSubComponentImpl(this.dclOnBoardAuthenticationComponentImpl, magicBandGuideModule);
        }

        @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent
        public OnboardBookablesActivitySubComponent plus() {
            return new OnboardBookablesActivitySubComponentImpl(this.dclOnBoardAuthenticationComponentImpl);
        }

        private AuthenticationActivity injectAuthenticationActivity(AuthenticationActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            AuthenticationActivity_MembersInjector.injectViewModelFactory(instance, this.authenticationMainViewModelFactoryProvider.get());
            return instance;
        }

        private AuthenticationFragment injectAuthenticationFragment(AuthenticationFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            AuthenticationFragment_MembersInjector.injectRemoteConfig(instance2, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideRemoteConfig()));
            AuthenticationFragment_MembersInjector.injectAuthenticationViewModelFactory(instance2, this.authenticationViewModelFactoryProvider.get());
            AuthenticationFragment_MembersInjector.injectLoadAtHomeDataViewModelFactory(instance2, this.loadAtHomeDataViewModelFactoryProvider.get());
            return instance2;
        }

        private LinkStateroomFragment injectLinkStateroomFragment(LinkStateroomFragment instance3) {
            DclFragment_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance3, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance3, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            LinkStateroomFragment_MembersInjector.injectRemoteConfig(instance3, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideRemoteConfig()));
            LinkStateroomFragment_MembersInjector.injectLinkStateroomViewModelFactory(instance3, this.linkStateroomViewModelFactoryProvider.get());
            LinkStateroomFragment_MembersInjector.injectLoadAtHomeDataViewModelFactory(instance3, this.loadAtHomeDataViewModelFactoryProvider.get());
            return instance3;
        }

        private ConfirmationScreenFragment injectConfirmationScreenFragment(ConfirmationScreenFragment instance4) {
            DclFragment_MembersInjector.injectBannerHelper(instance4, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance4, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance4, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance4, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance4, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            ConfirmationScreenFragment_MembersInjector.injectAtHomeConfigPreference(instance4, DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory.provideAtHomeConfigPreferente(this.dclAtHomeModule));
            ConfirmationScreenFragment_MembersInjector.injectSharedPrefs(instance4, DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory.provideAtHomeToOnboardPrefs(this.dclAtHomeModule));
            return instance4;
        }

        private ShipConnectActivity injectShipConnectActivity(ShipConnectActivity instance5) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance5, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            ShipConnectActivity_MembersInjector.injectHowToConnectViewModel(instance5, howToConnectViewModel());
            ShipConnectActivity_MembersInjector.injectAtHomeConfigPreference(instance5, DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory.provideAtHomeConfigPreferente(this.dclAtHomeModule));
            return instance5;
        }

        private HowToConnectFragment injectHowToConnectFragment(HowToConnectFragment instance6) {
            DclFragment_MembersInjector.injectBannerHelper(instance6, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance6, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance6, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance6, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance6, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            HowToConnectFragment_MembersInjector.injectHowToConnectViewModel(instance6, howToConnectViewModel());
            return instance6;
        }

        private ShipSelectionFragment injectShipSelectionFragment(ShipSelectionFragment instance7) {
            DclFragment_MembersInjector.injectBannerHelper(instance7, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance7, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance7, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance7, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance7, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            ShipSelectionFragment_MembersInjector.injectViewModel(instance7, new ShipSelectionViewModel());
            ShipSelectionFragment_MembersInjector.injectAthomeConfigPreference(instance7, DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory.provideAtHomeConfigPreferente(this.dclAtHomeModule));
            ShipSelectionFragment_MembersInjector.injectSharedPrefs(instance7, DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory.provideAtHomeToOnboardPrefs(this.dclAtHomeModule));
            ShipSelectionFragment_MembersInjector.injectAnalytics(instance7, DclAtHomeModule_ProvideShipSelectionAnalyticsFactory.provideShipSelectionAnalytics(this.dclAtHomeModule));
            return instance7;
        }

        private ThanksForSailingWithUsFragment injectThanksForSailingWithUsFragment(ThanksForSailingWithUsFragment instance9) {
            DclFragment_MembersInjector.injectBannerHelper(instance9, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance9, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance9, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance9, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance9, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            return instance9;
        }

        private LandingPageActivity injectLandingPageActivity(LandingPageActivity instance10) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance10, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            LandingPageActivity_MembersInjector.injectLandingPageViewModel(instance10, landingPageViewModel());
            LandingPageActivity_MembersInjector.injectProfileConfiguration(instance10, DclAtHomeModule_ProvideProfileConfigurationFactory.provideProfileConfiguration(this.dclAtHomeModule));
            LandingPageActivity_MembersInjector.injectAtHomeAnalytics(instance10, DclAtHomeModule_ProvideAtHomeAnalyticsFactory.provideAtHomeAnalytics(this.dclAtHomeModule));
            LandingPageActivity_MembersInjector.injectAtHomeToOnboardDataSource(instance10, DclAtHomeModule_ProvideAtHomeToOnboardDataSourceFactory.provideAtHomeToOnboardDataSource(this.dclAtHomeModule));
            return instance10;
        }

        private LinkYourReservationFragment injectLinkYourReservationFragment(LinkYourReservationFragment instance11) {
            DclFragment_MembersInjector.injectBannerHelper(instance11, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance11, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance11, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance11, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance11, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            LinkYourReservationFragment_MembersInjector.injectLinkYourReservationFragmentViewModelFactory(instance11, dclViewModelFactoryOfLinkYourReservationFragmentViewModel());
            LinkYourReservationFragment_MembersInjector.injectActivityViewModelFactory(instance11, this.onBoardFoundationActivityViewModelFactoryProvider.get());
            LinkYourReservationFragment_MembersInjector.injectAuthenticationStatusViewModelFactory(instance11, this.authenticationStatusViewModelFactoryProvider.get());
            return instance11;
        }

        private FinderTabFragment injectFinderTabFragment(FinderTabFragment instance12) {
            DclFragment_MembersInjector.injectBannerHelper(instance12, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance12, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance12, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance12, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance12, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            FinderTabFragment_MembersInjector.injectAuthenticationStatusViewModelFactory(instance12, this.authenticationStatusViewModelFactoryProvider.get());
            return instance12;
        }

        private FinderDetailsScheduleFragment injectFinderDetailsScheduleFragment(FinderDetailsScheduleFragment instance13) {
            DclFragment_MembersInjector.injectBannerHelper(instance13, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance13, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance13, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance13, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance13, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            FinderDetailsScheduleFragment_MembersInjector.injectAuthenticationStatusViewModelFactory(instance13, this.authenticationStatusViewModelFactoryProvider.get());
            FinderDetailsScheduleFragment_MembersInjector.injectGuestData(instance13, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            return instance13;
        }

        private DclFoundationParentActivity injectDclFoundationParentActivity(DclFoundationParentActivity instance15) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance15, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFoundationParentActivity_MembersInjector.injectViewModelFactory(instance15, this.onBoardFoundationActivityViewModelFactoryProvider.get());
            return instance15;
        }

        private DiningMenuListFragment injectDiningMenuListFragment(DiningMenuListFragment instance16) {
            DclFragment_MembersInjector.injectBannerHelper(instance16, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance16, this.provideNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance16, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance16, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance16, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            DiningMenuListFragment_MembersInjector.injectRemoteConfig(instance16, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideRemoteConfig()));
            DiningMenuListFragment_MembersInjector.injectMyPlansAnalytics(instance16, myPlansAnalytics());
            DiningMenuListFragment_MembersInjector.injectRepository(instance16, this.diningMenuListRepositoryProvider.get());
            return instance16;
        }

        private VideoActivity injectVideoActivity(VideoActivity instance17) {
            VideoActivity_MembersInjector.injectVideoViewModelFactory(instance17, dclViewModelFactoryOfVideoViewModel());
            return instance17;
        }

        private PortMapActivity injectPortMapActivity(PortMapActivity instance18) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance18, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            PortMapActivity_MembersInjector.injectViewModelFactory(instance18, this.onBoardFoundationActivityViewModelFactoryProvider.get());
            return instance18;
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final ChatComponent chatComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public DclOnBoardAnalyticsHelper get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final ChatComponent chatComponent;

            ProvideGuestDataProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public GuestData get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData());
            }
        }

        private static final class ProvideShipMessagesManagerProvider implements Provider<ShipMessagesManager> {
            private final ChatComponent chatComponent;

            ProvideShipMessagesManagerProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public ShipMessagesManager get() {
                return (ShipMessagesManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideShipMessagesManager());
            }
        }

        private static final class ProvideAtHomeToOnboardEmbarkingProvider implements Provider<AtHomeToOnboardEmbarking> {
            private final ChatComponent chatComponent;

            ProvideAtHomeToOnboardEmbarkingProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public AtHomeToOnboardEmbarking get() {
                return (AtHomeToOnboardEmbarking) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAtHomeToOnboardEmbarking());
            }
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final ChatComponent chatComponent;

            ProvideApplicationProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public Application get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.chatComponent.provideApplication());
            }
        }

        private static final class ProvideSmackConfigValuesProvider implements Provider<SmackConfigValues> {
            private final ChatComponent chatComponent;

            ProvideSmackConfigValuesProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public SmackConfigValues get() {
                return (SmackConfigValues) Preconditions.checkNotNullFromComponent(this.chatComponent.provideSmackConfigValues());
            }
        }

        private static final class ProvideFcmTokenDataProvider implements Provider<FcmTokenData> {
            private final ChatComponent chatComponent;

            ProvideFcmTokenDataProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public FcmTokenData get() {
                return (FcmTokenData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideFcmTokenData());
            }
        }

        private static final class ProvideGuestApiClientProvider implements Provider<GuestApiClient> {
            private final ChatComponent chatComponent;

            ProvideGuestApiClientProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public GuestApiClient get() {
                return (GuestApiClient) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestApiClient());
            }
        }

        private static final class ProvideOnBoardMetricsAnalyticsHelperProvider implements Provider<OnBoardMetricsAnalyticsHelper> {
            private final ChatComponent chatComponent;

            ProvideOnBoardMetricsAnalyticsHelperProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public OnBoardMetricsAnalyticsHelper get() {
                return (OnBoardMetricsAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideOnBoardMetricsAnalyticsHelper());
            }
        }

        private static final class ProvideContactRepositoryProvider implements Provider<ContactRepository> {
            private final ChatComponent chatComponent;

            ProvideContactRepositoryProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public ContactRepository get() {
                return (ContactRepository) Preconditions.checkNotNullFromComponent(this.chatComponent.provideContactRepository());
            }
        }

        private static final class ProvideNotificationsSettingsProvider implements Provider<NotificationsSettings> {
            private final ChatComponent chatComponent;

            ProvideNotificationsSettingsProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public NotificationsSettings get() {
                return (NotificationsSettings) Preconditions.checkNotNullFromComponent(this.chatComponent.provideNotificationsSettings());
            }
        }

        private static final class ProvideNotificationAuthenticationListenerProvider implements Provider<AuthenticationListener> {
            private final ChatComponent chatComponent;

            ProvideNotificationAuthenticationListenerProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public AuthenticationListener get() {
                return (AuthenticationListener) Preconditions.checkNotNullFromComponent(this.chatComponent.provideNotificationAuthenticationListener());
            }
        }

        private static final class ProvideDuaAssetManagerProvider implements Provider<DuaAssetManager> {
            private final ChatComponent chatComponent;

            ProvideDuaAssetManagerProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public DuaAssetManager get() {
                return (DuaAssetManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideDuaAssetManager());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final ChatComponent chatComponent;

            ProvideAppMetricsHelperProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public AppMetricsHelper get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideChildPermissionManagerProvider implements Provider<ChildPermissionManager> {
            private final ChatComponent chatComponent;

            ProvideChildPermissionManagerProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public ChildPermissionManager get() {
                return (ChildPermissionManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideChildPermissionManager());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final ChatComponent chatComponent;

            ProvideRemoteConfigProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public RemoteConfig get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideXControlRepositoryProvider implements Provider<XControlRepository> {
            private final ChatComponent chatComponent;

            ProvideXControlRepositoryProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public XControlRepository get() {
                return (XControlRepository) Preconditions.checkNotNullFromComponent(this.chatComponent.provideXControlRepository());
            }
        }

        private static final class ProvideOneTrustHelperProvider implements Provider<OneTrustHelper> {
            private final ChatComponent chatComponent;

            ProvideOneTrustHelperProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public OneTrustHelper get() {
                return (OneTrustHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideOneTrustHelper());
            }
        }

        private static final class ProvideGuestRepositoryProvider implements Provider<GuestRepository> {
            private final ChatComponent chatComponent;

            ProvideGuestRepositoryProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public GuestRepository get() {
                return (GuestRepository) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestRepository());
            }
        }

        private static final class ProvideVoyageStateManagerProvider implements Provider<VoyageStateManager> {
            private final ChatComponent chatComponent;

            ProvideVoyageStateManagerProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public VoyageStateManager get() {
                return (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageStateManager());
            }
        }

        private static final class ProvideVoyageShipDataProvider implements Provider<VoyageShipData> {
            private final ChatComponent chatComponent;

            ProvideVoyageShipDataProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public VoyageShipData get() {
                return (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData());
            }
        }

        private static final class ProvideGtmConfigProvider implements Provider<GtmConfig> {
            private final ChatComponent chatComponent;

            ProvideGtmConfigProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public GtmConfig get() {
                return (GtmConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGtmConfig());
            }
        }

        private static final class ProvideAdobeAnalyticsHelperProvider implements Provider<AdobeAnalyticsHelper> {
            private final ChatComponent chatComponent;

            ProvideAdobeAnalyticsHelperProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public AdobeAnalyticsHelper get() {
                return (AdobeAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAdobeAnalyticsHelper());
            }
        }
    }
}
