package com.disney.cruise.disneycruise;

import android.app.ActivityManager;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.security.KeyChainException;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.work.Configuration;
import androidx.work.DelegatingWorkerFactory;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.UjetRequestListener;
import co.ujet.android.UjetTokenCallback;
import com.braze.Braze;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.braze.Constants;
import com.braze.configuration.BrazeConfig;
import com.braze.models.FeatureFlag;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.push.BrazeNotificationFactory;
import com.disney.common.crypto.SecureRandomFix;
import com.disney.cruise.disneycruise.activities.AboutThisAppActivity;
import com.disney.cruise.disneycruise.activities.ConfirmationScreenActivity;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.activities.EditNicknameActivity;
import com.disney.cruise.disneycruise.activities.FinderDetailsActivity;
import com.disney.cruise.disneycruise.activities.LandingPageActivity;
import com.disney.cruise.disneycruise.activities.MenuActivity;
import com.disney.cruise.disneycruise.activities.OnboardBookablesActivity;
import com.disney.cruise.disneycruise.activities.ShipConnectActivity;
import com.disney.cruise.disneycruise.activities.TroubleshootingQrActivity;
import com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalyticsBuilderOnAppLaunch;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.cache.ContentCache;
import com.disney.cruise.disneycruise.cache.ContentETagCache;
import com.disney.cruise.disneycruise.cache.DeactivatedMinorDialogShownCache;
import com.disney.cruise.disneycruise.cache.MyPlansCacheInfo;
import com.disney.cruise.disneycruise.cache.SignaturesValidatorCache;
import com.disney.cruise.disneycruise.cache.StateDBPreferenceCache;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.db.helper.DclDatabaseHelper;
import com.disney.cruise.disneycruise.di.DCLDeepLinksModule;
import com.disney.cruise.disneycruise.di.DaggerDclAppComponent;
import com.disney.cruise.disneycruise.di.DaggerDclRoutingComponent;
import com.disney.cruise.disneycruise.di.DaggerMyAccountComponent;
import com.disney.cruise.disneycruise.di.DclAppComponent;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.di.DclRoutingComponent;
import com.disney.cruise.disneycruise.di.DclRoutingModule;
import com.disney.cruise.disneycruise.di.MyAccountComponent;
import com.disney.cruise.disneycruise.di.MyAccountComponentProvider;
import com.disney.cruise.disneycruise.di.mble.MBleAnalyticsModule;
import com.disney.cruise.disneycruise.di.mble.MBleNASApiClientModule;
import com.disney.cruise.disneycruise.di.mble.MBleNASRepositoryModule;
import com.disney.cruise.disneycruise.di.mble.MBleUsecaseModule;
import com.disney.cruise.disneycruise.di.mble.component.DaggerMbleUiComponent;
import com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di.DaggerDisneyUnchartedAdventureLearnMoreComponent;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di.DisneyUnchartedAdventureLearnMoreComponent;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreActivity;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment;
import com.disney.cruise.disneycruise.feature.dmuster.VideoActivity;
import com.disney.cruise.disneycruise.feature.dmuster.di.DaggerDownloadModelComponent;
import com.disney.cruise.disneycruise.feature.dmuster.di.DownloadModelComponent;
import com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreFragment;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapActivity;
import com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment;
import com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDatabase;
import com.disney.cruise.disneycruise.feature.more.di.DaggerMoreScreenComponent;
import com.disney.cruise.disneycruise.feature.more.di.MoreScreenComponent;
import com.disney.cruise.disneycruise.feature.more.di.MoreScreenComponentProvider;
import com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule;
import com.disney.cruise.disneycruise.fragments.DiningRotationFragment;
import com.disney.cruise.disneycruise.fragments.FinderDetailsFragment;
import com.disney.cruise.disneycruise.fragments.FinderFragment;
import com.disney.cruise.disneycruise.fragments.MyAccountFragment;
import com.disney.cruise.disneycruise.log.Logger;
import com.disney.cruise.disneycruise.menu.di.DaggerMenuComponent;
import com.disney.cruise.disneycruise.menu.di.MenuComponent;
import com.disney.cruise.disneycruise.menu.di.MenuComponentProvider;
import com.disney.cruise.disneycruise.menu.di.MenuModule;
import com.disney.cruise.disneycruise.network.DclUnauthorizedHelper;
import com.disney.cruise.disneycruise.network.mble.MBleNASApiClientImpl;
import com.disney.cruise.disneycruise.network.mble.MBleRemoteResource;
import com.disney.cruise.disneycruise.network.mble.MBleRemoteResourceImpl;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import com.disney.cruise.disneycruise.onboard.authentication.di.DaggerDclOnBoardAuthenticationComponent;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclAtHomeModule;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationModule;
import com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansFragment;
import com.disney.cruise.disneycruise.onboard.explore.ExploreNavigation;
import com.disney.cruise.disneycruise.onboard.explore.ExploreNavigationFactory;
import com.disney.cruise.disneycruise.onboard.explore.ExploreType;
import com.disney.cruise.disneycruise.onetrust.OneTrustInitializer;
import com.disney.cruise.disneycruise.repositories.mble.MBleNASRepositoryImpl;
import com.disney.cruise.disneycruise.settings.EmoFinishUnzipIntentHelper;
import com.disney.cruise.disneycruise.utils.AdobeExperiencePlatformHelperImpl;
import com.disney.cruise.disneycruise.utils.AtHomeUrlsProviderImpl;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.cruise.disneycruise.views.AppLifecycleHandler;
import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import com.disney.ix.asset.di.AssetModule;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.AppBuildConfig;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.ParkAppIdentifier;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.mblecore.di.MbleCoreComponent;
import com.disney.wdpro.mblecore.di.MbleCoreComponentProvider;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.disney.wdpro.mblecore.services.MbleAdvertiserService;
import com.disney.wdpro.paymentsui.di.PaymentsComponent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.photopassdownloads.di.PhotoPassComponent;
import com.disney.wdpro.photopassdownloads.di.PhotoPassComponentProvider;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.app.ShipNetworkErrorAnalytics;
import com.go.disney.disneycruise.app.ShipNetworkErrorAnalyticsProvider;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.athome.AtHomeComponent;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.DaggerAtHomeComponent;
import com.go.disney.disneycruise.athome.analytics.DclVideoAnalyticsImpl;
import com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.braze.BrazeEnvironment;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.DaggerChatComponent;
import com.go.disney.disneycruise.chat.di.modules.ChatModule;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DaggerDclOnBoardGuestMessagingComponent;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingModule;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector.DaggerManageSelectorPagerComponent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector.ManageSelectorPagerComponent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector.ManageSelectorPagerModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector.SelectorPagerComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.DaggerManagementOptionsComponent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsComponent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment;
import com.go.disney.disneycruise.dcl_vga.di.DaggerVirtualAssistantComponent;
import com.go.disney.disneycruise.dcl_vga.di.VirtualAssistantComponent;
import com.go.disney.disneycruise.dcl_vga.di.VirtualAssistantModule;
import com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager;
import com.go.disney.disneycruise.di.ApplicationModule;
import com.go.disney.disneycruise.di.DaggerDclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsModule;
import com.go.disney.disneycruise.di.DclNetworkModule;
import com.go.disney.disneycruise.di.components.DaggerDclNavigationComponent;
import com.go.disney.disneycruise.di.components.DaggerDclVideoPlayerComponent;
import com.go.disney.disneycruise.di.components.DclNavigationComponent;
import com.go.disney.disneycruise.di.components.DclVideoPlayerComponent;
import com.go.disney.disneycruise.di.components.DclVideoPlayerComponentProvider;
import com.go.disney.disneycruise.di.modules.AnalyticsModule;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.mble.di.component.DaggerMbleComponent;
import com.go.disney.disneycruise.mble.di.component.MbleComponent;
import com.go.disney.disneycruise.mble.model.ConfigValues;
import com.go.disney.disneycruise.mble.scenariohandler.MBleScenarioHandlerInstance;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.notification.AdobeNotificationHelper;
import com.go.disney.disneycruise.notification.NotificationUtilsKt;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponent;
import com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider;
import com.go.disney.disneycruise.onboard.childpermission.di.DaggerChildPermissionsComponent;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.di.DaggerDclOnBoardContentComponent;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentModule;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.ui.ConnectAtSeaFragment;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.DebarkationInfoFragment;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipsFragment;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.SpotlightDetailsFragment;
import com.go.disney.disneycruise.onboard.data.local.MenuDatabase;
import com.go.disney.disneycruise.onboard.di.DaggerDclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsModule;
import com.go.disney.disneycruise.onboard.eservices.di.DaggerDclOnboardEServicesComponent;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponent;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesModule;
import com.go.disney.disneycruise.onboard.feature.dashboard.di.DaggerDclOnBoardDashboardComponent;
import com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponent;
import com.go.disney.disneycruise.onboard.feature.di.DaggerDclOnBoardComponent;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponent;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardModule;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DaggerDclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DaggerDclOnBoardVirtualQueueComponent;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueModule;
import com.go.disney.disneycruise.onboard.folio.di.DaggerDclOnBoardFolioComponent;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioModule;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.legacyfolio.di.DaggerDclOnBoardLegacyFolioComponent;
import com.go.disney.disneycruise.onboard.legacyfolio.di.DclOnBoardLegacyFolioComponent;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.pin.di.DaggerDclOnBoardPinComponent;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinModule;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.unity.di.DaggerUnityComponent;
import com.go.disney.disneycruise.unity.di.UnityComponent;
import com.go.disney.disneycruise.unity.di.UnityComponentProvider;
import com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity;
import com.go.disney.disneycruise.util.AtHomeUrlsProvider;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.DbCipherUtils;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializer;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializerProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.SqlCipherLibrary;
import com.go.disney.disneycruise.vendomatic.VendomaticGuestJourney;
import com.go.disney.flutter.di.DaggerDclFlutterComponent;
import com.go.disney.flutter.di.DclFlutterComponent;
import com.go.disney.flutter.di.DclFlutterComponentProvider;
import com.go.disney.flutter.di.FlutterDCLDeepLinksModule;
import com.go.disney.flutter.di.FlutterModule;
import com.go.disney.flutter.view.DclFlutterFinderSearchFragment;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.okhttp.ResponseBody;
import com.squareup.otto.Subscribe;
import disney.com.stickies.lib.EmoMain;
import java.util.Calendar;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class DclBaseApplication extends Application implements DclOnBoardComponentProvider, DclOnBoardAuthenticationComponentProvider, AtHomeComponentProvider, DclVideoPlayerComponentProvider, MenuComponentProvider, MoreScreenComponentProvider, DclAppComponentProvider, DclApplicationGlobalActionListener, LifecycleObserver, DclPaymentMethodComponentProvider, PaymentsComponentProvider, MyAccountComponentProvider, ChildPermissionsComponentProvider, Configuration.Provider, UnityComponentProvider, SelectorPagerComponentProvider, ManagementOptionComponentProvider, DclFlutterComponentProvider, MbleCoreComponentProvider, UjetRequestListener, ShipNetworkErrorAnalyticsProvider, PhotoPassComponentProvider, OneTrustEmbarkInitializerProvider {
    private static final SecureRandomFix secureRandomFix = new SecureRandomFix();
    private AdobeAnalyticsHelper adobeAnalyticsHelper;
    private AdobeNotificationHelper adobeNotificationHelper;
    private AnalyticsModule analyticsModule;
    private AppLifecycleHandler appLifecycleHandler;
    private AtHomeComponent atHomeComponent;
    private Calendar authenticationBirthDate;
    public ChatComponent chatComponent;
    private ChildPermissionsComponent childPermissionsComponent;
    private DclAppComponent dclAppComponent;
    private DclCommonsComponent dclCommonsComponent;
    private DclFlutterComponent dclFlutterComponent;
    private DclNetworkModule dclNetworkModule;
    private DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent;
    private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
    private DclOnBoardComponent dclOnBoardComponent;
    private DclOnBoardContentComponent dclOnBoardContentComponent;
    private DclOnBoardDashboardComponent dclOnBoardDashboardComponent;
    private DclOnBoardFolioComponent dclOnBoardFolioComponent;
    private DclOnBoardGuestMessagingComponent dclOnBoardGuestMessagingComponent;
    private DclOnBoardLegacyFolioComponent dclOnBoardLegacyFolioComponent;
    private DclOnBoardPinComponent dclOnBoardPinComponent;
    private DclOnBoardVirtualQueueComponent dclOnBoardVirtualQueueComponent;
    private DclOnboardEServicesComponent dclOnboardEServicesComponent;
    private DclRoutingComponent dclRoutingComponent;
    private DisneyUnchartedAdventureLearnMoreComponent disneyUnchartedAdventureLearnMoreComponent;
    private DownloadModelComponent downloadModelComponent;
    private DuaAssetManager duaAssetManager;
    private FlutterModule flutterModule;
    private ManagementOptionsComponent managementOptionsComponent;
    private MbleComponent mbleComponent;
    private MbleUiComponent mbleUiComponent;
    private MenuComponent menuComponent;
    private MoreScreenComponent moreScreenComponent;
    private MyAccountComponent myAccountComponent;
    private NetworkConnectionHelper networkConnectionHelper;
    private OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private OneTrustInitializer oneTrustInitializer;
    private DclPaymentMethodComponent paymentMethodComponent;
    private PhotoPassComponent photoPassComponent;
    private MBleRemoteResource remoteResource;
    public ManageSelectorPagerComponent selectorPagerComponent;
    private ShipConnectivityLiveData shipConnectivityLiveData;
    private UnityComponent unityComponent;
    private UniversalNotificationWrapper universalNotificationWrapper;
    private DclVideoPlayerComponent videoPlayerComponent;
    private VirtualAssistantComponent virtualAssistantComponent;
    private VirtualAssistantManager virtualAssistantManager;
    private final AtomicBoolean oneTrustColdStartInitDone = new AtomicBoolean(false);
    private final DclCommonsModule dclCommonsModule = new DclCommonsModule();
    private Boolean isMBleAnalyticsActionsTracked = Boolean.FALSE;
    private int turnOnCounter = 1;

    abstract void clearData();

    protected abstract Intent createSettingsIntent();

    public String onRequestPushToken() {
        return null;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        AppCompatDelegate.setDefaultNightMode(1);
        SqlCipherLibrary.INSTANCE.ensureLoaded();
        ApplicationModule applicationModule = new ApplicationModule(this, buildAppConfiguration(), createSettingsIntent(), createAtHomeUrlsProvider(), createAppTroubleshootingQrIntent(), createPrivacyFragment(), createHelpFragment(), createLandingPageIntent(), createOnBoardFlowIntent(), createHowToConnectShipNetworkIntent());
        this.analyticsModule = new AnalyticsModule(applicationModule.provideApplication(), applicationModule.provideApplicationConfiguration(), applicationModule.provideAdobeNewRelicAnalytics(), AdobeExperiencePlatformHelperImpl.INSTANCE.isAssuranceEnabled(this));
        this.flutterModule = new FlutterModule(new DclDatabaseHelper(), this);
        this.dclNetworkModule = new DclNetworkModule(new DclUnauthorizedHelper());
        this.dclRoutingComponent = DaggerDclRoutingComponent.builder().dclRoutingModule(new DclRoutingModule(this)).build();
        DclNavigationComponent dclNavigationComponentBuild = DaggerDclNavigationComponent.builder().application(this).navigationListener(this.dclRoutingComponent.provideNavigationListener()).build();
        this.dclCommonsComponent = DaggerDclCommonsComponent.builder().applicationModule(applicationModule).dclNavigationComponent(dclNavigationComponentBuild).dclCommonsModule(this.dclCommonsModule).analyticsModule(this.analyticsModule).assetModule(new AssetModule()).dclNetworkModule(this.dclNetworkModule).build();
        this.dclOnBoardCommonsComponent = DaggerDclOnBoardCommonsComponent.builder().dclCommonsComponent(this.dclCommonsComponent).dclOnBoardCommonsModule(new DclOnBoardCommonsModule()).build();
        DclAppComponent dclAppComponentBuild = DaggerDclAppComponent.builder().deepLinksModule(DCLDeepLinksModule.INSTANCE).dclRoutingModule(new DclRoutingModule(this)).photopassDclModule(new DclPhotoPassDownloadsModule(this.dclOnBoardCommonsComponent.provideRemoteConfig())).applicationModule(applicationModule).build();
        this.dclAppComponent = dclAppComponentBuild;
        FlutterDCLDeepLinksModule flutterDCLDeepLinksModule = new FlutterDCLDeepLinksModule(dclAppComponentBuild.getDeepLinkNavigationProvider(), this.dclAppComponent.getDeepLinkConfig(), this.dclAppComponent.getDeepLinkManager());
        this.dclOnBoardContentComponent = DaggerDclOnBoardContentComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).dclOnBoardContentModule(new DclOnBoardContentModule(new Intent(getApplicationContext(), (Class<?>) AboutThisAppActivity.class))).build();
        this.dclOnBoardFolioComponent = DaggerDclOnBoardFolioComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).dclOnBoardFolioModule(new DclOnBoardFolioModule()).build();
        this.dclOnBoardLegacyFolioComponent = DaggerDclOnBoardLegacyFolioComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).dclOnBoardFolioModule(new com.go.disney.disneycruise.onboard.legacyfolio.di.DclOnBoardFolioModule()).build();
        this.dclOnBoardPinComponent = DaggerDclOnBoardPinComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).dclOnBoardPinModule(new DclOnBoardPinModule()).build();
        this.dclOnboardEServicesComponent = DaggerDclOnboardEServicesComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).dclOnboardEServicesModule(new DclOnboardEServicesModule()).build();
        this.dclOnBoardDashboardComponent = DaggerDclOnBoardDashboardComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).build();
        this.dclOnBoardVirtualQueueComponent = DaggerDclOnBoardVirtualQueueComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).dclOnBoardVirtualQueueModule(new DclOnBoardVirtualQueueModule()).build();
        this.chatComponent = DaggerChatComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).chatModule(new ChatModule(createEditNickNameIntent(), getOnBoardEntryPointIntent())).build();
        this.unityComponent = DaggerUnityComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).build();
        this.selectorPagerComponent = DaggerManageSelectorPagerComponent.builder().manageSelectorPagerModule(new ManageSelectorPagerModule()).build();
        this.managementOptionsComponent = DaggerManagementOptionsComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).managementOptionsModule(new ManagementOptionsModule()).build();
        this.dclOnBoardGuestMessagingComponent = DaggerDclOnBoardGuestMessagingComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).dclOnBoardGuestMessagingModule(new DclOnBoardGuestMessagingModule()).build();
        this.menuComponent = DaggerMenuComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).menuModule(new MenuModule()).build();
        this.moreScreenComponent = DaggerMoreScreenComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).moreScreenModule(new MoreScreenModule()).build();
        this.paymentMethodComponent = DaggerDclPaymentMethodComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).build();
        this.myAccountComponent = DaggerMyAccountComponent.builder().chatComponent(this.chatComponent).dclNavigationComponent(dclNavigationComponentBuild).build();
        this.dclOnBoardComponent = DaggerDclOnBoardComponent.builder().chatComponent(this.chatComponent).dclOnBoardModule(new DclOnBoardModule()).build();
        this.childPermissionsComponent = DaggerChildPermissionsComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).build();
        this.downloadModelComponent = DaggerDownloadModelComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).build();
        this.photoPassComponent = this.dclAppComponent.getPhotoPassComponent().build();
        this.disneyUnchartedAdventureLearnMoreComponent = DaggerDisneyUnchartedAdventureLearnMoreComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).build();
        this.duaAssetManager = this.dclOnBoardCommonsComponent.provideDuaAssetManager();
        this.dclFlutterComponent = DaggerDclFlutterComponent.builder().chatComponent(this.chatComponent).dclNavigationComponent(dclNavigationComponentBuild).flutterModule(this.flutterModule).flutterDCLDeepLinksModule(flutterDCLDeepLinksModule).build();
        try {
            secureRandomFix.tryApplyFixes();
        } catch (KeyChainException e) {
            this.dclCommonsComponent.provideAppMetricsHelper().recordHandledException(e);
            Logger.e(Logger.Tag.ERROR, e, String.format("KeyChainException secureRandomFix(): %s", e.getMessage()));
        }
        initAtHomeComponent();
        this.dclOnBoardAuthenticationComponent = DaggerDclOnBoardAuthenticationComponent.builder().chatComponent(this.chatComponent).dclOnBoardAuthenticationModule(new DclOnBoardAuthenticationModule(this.dclOnBoardCommonsComponent.provideOnBoardBookableSettings())).dclAtHomeModule(new DclAtHomeModule(this.atHomeComponent.provideAtHomeAnalytics(), this.atHomeComponent.getAuthenticationManager(), this.atHomeComponent.getProfileComponent().getProfileConfiguration(), this.atHomeComponent.getAtHomeConfigPreference(), this.atHomeComponent.provideAtHomeToOnboardDataSource(), this.dclCommonsComponent.provideAtHomeToOnboardSharedPreferences(), this.atHomeComponent.provideShipSelectionAnalytics())).build();
        this.dclCommonsComponent.provideAppMetricsHelper().initAgent(this);
        EmoMain.init(getApplicationContext(), "sticky_lib.zip", new EmoMain.OnUnzipListener() { // from class: com.disney.cruise.disneycruise.DclBaseApplication.1
            @Override // disney.com.stickies.lib.EmoMain.OnUnzipListener
            public void onUnzipFailure() {
            }

            @Override // disney.com.stickies.lib.EmoMain.OnUnzipListener
            public void onUnzipSuccess() {
                EmoFinishUnzipIntentHelper.notifyFinishUnzip(DclBaseApplication.this.getApplicationContext());
            }
        });
        GtmConfig.init(this);
        RemoteConfig.init(this);
        RemindersManager.getInstance();
        AppFlowControlPreferences.init(this);
        GuestData.init(this);
        GuestApiClient.init(this);
        this.oneTrustInitializer = new OneTrustInitializer(this.dclCommonsComponent.provideOneTrustHelper(), this.dclCommonsComponent.provideNetworkConnectionHelper(), this.dclCommonsComponent.provideGuestData(), this.dclOnBoardCommonsComponent.provideRemoteConfig(), this.atHomeComponent.provideEwcsFetchConsentTokenTriggerUseCase(), this.dclCommonsComponent.provideConsentTokenStorage(), this.dclCommonsComponent.provideOneTrustContextStorage(), this.atHomeComponent.provideReinitOneTrustWithCountryUseCase());
        this.dclCommonsComponent.provideOneTrustHelper().setSdkRecoveryTrigger(new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$0();
            }
        });
        this.atHomeComponent.provideAtHomeOneTrustProfileSyncDelegate();
        this.dclCommonsComponent.provideOneTrustProfileSyncDelegateHolder().setDelegate(this.atHomeComponent.provideAtHomeOneTrustProfileSyncDelegate());
        AppLifecycleHandler appLifecycleHandler = new AppLifecycleHandler(this.dclCommonsComponent.provideDclDataStorage(), this.dclCommonsComponent.provideResourcesProvider(), this.dclOnBoardCommonsComponent.provideVoyageStateManager(), this.chatComponent.provideChatMetricsAnalytics(), this.dclCommonsComponent.providePerformanceMetricsAnalytics(), this.dclCommonsComponent.providePerformancePreferences(), this.dclCommonsComponent.provideNetworkConnectionHelper(), this.atHomeComponent.getAuthenticationManager(), this.atHomeComponent.getUMManager(), this.atHomeComponent.getAtHomeConfigPreference(), this.atHomeComponent.provideAtHomeAnalytics(), this.atHomeComponent.provideUMBrazeSyncHelper(), this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper(), this.dclCommonsComponent.provideApiHeaderProvider(), this.dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper(), this.atHomeComponent.provideDCLPresentationDelegate(), this.oneTrustInitializer, this.atHomeComponent.provideEwcsFetchConsentTokenTriggerUseCase());
        this.appLifecycleHandler = appLifecycleHandler;
        registerActivityLifecycleCallbacks(appLifecycleHandler);
        registerActivityLifecycleCallbacks(this.dclAppComponent.getDeepLinkActivityLifecycleCallbacks());
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        this.dclCommonsComponent.providePowerSaveModeManager().registerPowerSaveModeReceiver(this);
        this.adobeAnalyticsHelper = this.dclCommonsComponent.provideAdobeAnalyticsHelper();
        this.adobeNotificationHelper = this.dclCommonsComponent.provideAdobeNotificationHelper();
        this.universalNotificationWrapper = this.dclCommonsComponent.provideUniversalNotificationWrapper();
        this.onBoardMetricsAnalyticsHelper = this.dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper();
        this.shipConnectivityLiveData = this.dclCommonsComponent.provideShipConnectivityLiveData();
        this.networkConnectionHelper = this.dclCommonsComponent.provideNetworkConnectionHelper();
        initializeBraze();
        initAJONotifications();
        this.mbleComponent = provideMbleComponent();
        RetrofitHelper retrofitHelperProvideRetrofitHelper = this.dclCommonsComponent.provideRetrofitHelper();
        GuestData guestDataProvideGuestData = this.dclCommonsComponent.provideGuestData();
        Context applicationContext = getApplicationContext();
        RemoteConfig remoteConfigProvideRemoteConfig = this.dclOnBoardCommonsComponent.provideRemoteConfig();
        this.remoteResource = new MBleRemoteResourceImpl(new MBleNASApiClientImpl(retrofitHelperProvideRetrofitHelper, remoteConfigProvideRemoteConfig, guestDataProvideGuestData, applicationContext));
        CoroutineDispatcherProvider coroutineDispatcherProviderProvideCoroutineDispatcherProvider = this.dclCommonsComponent.provideCoroutineDispatcherProvider();
        this.mbleUiComponent = DaggerMbleUiComponent.builder().provideMBleAnalyticsModule(new MBleAnalyticsModule(new DclOnBoardAnalyticsHelper(this.adobeAnalyticsHelper, this.dclOnBoardCommonsComponent.provideVoyageShipData(), guestDataProvideGuestData), applicationContext)).provideDclCommonsComponent(this.dclCommonsComponent).provideMbleNASApiClientModule(new MBleNASApiClientModule(retrofitHelperProvideRetrofitHelper, remoteConfigProvideRemoteConfig, guestDataProvideGuestData, applicationContext)).provideMBleNASRepositoryModule(new MBleNASRepositoryModule(this.remoteResource, coroutineDispatcherProviderProvideCoroutineDispatcherProvider)).provideMBleUsecaseModule(new MBleUsecaseModule(new MBleNASRepositoryImpl(this.remoteResource, coroutineDispatcherProviderProvideCoroutineDispatcherProvider))).build();
        addDefaultLifeCycleObserver();
        registerActivityLifecycleCallbacks(new BrazeActivityLifecycleCallbackListener());
        this.videoPlayerComponent = DaggerDclVideoPlayerComponent.builder().commonsComponent(this.atHomeComponent.getCommonsComponent()).dclVideoPlayerModule(new DclVideoPlayerModule(new DclVideoAnalyticsImpl(this.atHomeComponent.provideAtHomeAnalytics()), this.dclCommonsComponent.provideBrazeNewRelicAnalytics(), this, buildAppConfiguration())).build();
        setNotificationServiceUser();
        initOnBoardDclRouterRoutes();
        initAtHomeDclRoutes();
        initCommonDclRoutes();
        VirtualAssistantComponent virtualAssistantComponentBuild = DaggerVirtualAssistantComponent.builder().dclCommonsComponent(this.dclCommonsComponent).virtualAssistantModule(new VirtualAssistantModule(this, this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper())).build();
        this.virtualAssistantComponent = virtualAssistantComponentBuild;
        this.virtualAssistantManager = virtualAssistantComponentBuild.provideVirtualAssistantManager();
        initVirtualAssistant();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        this.oneTrustInitializer.recoverSdkForBanner(this.atHomeComponent.getAtHomeConfigPreference());
    }

    public OneTrustEmbarkInitializer provideOneTrustEmbarkInitializer() {
        return this.oneTrustInitializer;
    }

    public OneTrustInitializer getOneTrustInitializer() {
        return this.oneTrustInitializer;
    }

    public void ensureOneTrustColdStartInit() {
        if (this.oneTrustColdStartInitDone.compareAndSet(false, true)) {
            String userSwid = this.atHomeComponent.getAuthenticationManager().getUserSwid();
            OneTrustInitializer oneTrustInitializer = this.oneTrustInitializer;
            AtHomeConfigPreference atHomeConfigPreference = this.atHomeComponent.getAtHomeConfigPreference();
            if (userSwid == null) {
                userSwid = "";
            }
            oneTrustInitializer.initOnColdStart(atHomeConfigPreference, userSwid);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.DclBaseApplication$2, reason: invalid class name */
    @Instrumented
    class AnonymousClass2 implements DefaultLifecycleObserver {
        MBleAnalyticsBuilderOnAppLaunch mBleAnalyticsBuilderOnAppLaunch;
        boolean scenarioHandledByOnCreate = false;

        AnonymousClass2() {
            this.mBleAnalyticsBuilderOnAppLaunch = DclBaseApplication.this.mbleUiComponent.getMBleAnalyticsBuilderOnAppLaunch();
        }

        public void onResume(LifecycleOwner owner) {
            if (!this.scenarioHandledByOnCreate) {
                DclBaseApplication.this.dclAppComponent.provideStickyEventBus().register(this);
                DclBaseApplication.this.handleScenario(new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$2$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onResume$0();
                    }
                });
            }
            this.scenarioHandledByOnCreate = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResume$0() {
            DclBaseApplication.this.sendOnResumeBroadcast();
        }

        public void onPause(LifecycleOwner owner) {
            LogInstrumentation.d("DclBaseApplication*****", "onPause: ");
            DclBaseApplication.this.dclAppComponent.provideStickyEventBus().unregister(this);
            DclBaseApplication.this.turnOnCounter = 1;
            this.scenarioHandledByOnCreate = false;
        }

        public void onCreate(LifecycleOwner owner) {
            super.onCreate(owner);
            DclBaseApplication.this.dclAppComponent.provideStickyEventBus().register(this);
            Runnable runnable = new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onCreate$1();
                }
            };
            this.scenarioHandledByOnCreate = true;
            DclBaseApplication.this.handleScenario(runnable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCreate$1() {
            DclBaseApplication.this.saveFromLaunchFlag();
        }

        @Subscribe
        public void onStartAdvertisingEvent(MbleCoreManager.MbleStartAdvertisingEvent event) {
            RemoteConfig remoteConfigProvideRemoteConfig = DclBaseApplication.this.dclOnBoardCommonsComponent.provideRemoteConfig();
            Handler handler = new Handler(Looper.getMainLooper());
            try {
                MagicBLEEventLogger magicBLEEventLoggerProvideMagicBLEEventLogger = DclBaseApplication.this.dclAppComponent.provideMagicBLEEventLogger();
                if (event.isSuccess()) {
                    magicBLEEventLoggerProvideMagicBLEEventLogger.logCustomMagicBLEEvent("Advertising started successfully");
                } else {
                    magicBLEEventLoggerProvideMagicBLEEventLogger.logBroadcastStoppedEvent();
                    DclBaseApplication.this.scheduleAdvertisingRetry(remoteConfigProvideRemoteConfig, handler);
                }
            } catch (Exception unused) {
                if (event.isSuccess()) {
                    return;
                }
                DclBaseApplication.this.scheduleAdvertisingRetry(remoteConfigProvideRemoteConfig, handler);
            }
        }
    }

    private void addDefaultLifeCycleObserver() {
        ProcessLifecycleOwner.get().getLifecycle().addObserver(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleAdvertisingRetry(RemoteConfig remoteConfig, Handler handler) {
        if (this.turnOnCounter <= remoteConfig.getDclMbleRetryMaxAmount()) {
            handler.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda48
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$scheduleAdvertisingRetry$1();
                }
            }, remoteConfig.getDclMbleRetryDelayTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleAdvertisingRetry$1() {
        this.dclAppComponent.provideMbleCoreManager().turnOn(-1);
        this.turnOnCounter++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleScenario(Runnable lifecycleHandler) {
        MBleScenarioHandlerInstance mbleScenarioHandler = this.mbleComponent.getMbleScenarioHandler();
        GuestData guestDataProvideGuestData = this.dclCommonsComponent.provideGuestData();
        ConfigValues configValuesConfigValuesMapper = mbleScenarioHandler.configValuesMapper();
        if (this.dclOnBoardCommonsComponent.provideVoyageStateManager().isStateInVoyage() && guestDataProvideGuestData.isAuthenticated()) {
            if (mbleScenarioHandler.execute(configValuesConfigValuesMapper)) {
                this.dclOnBoardCommonsComponent.provideRemoteConfig().setDclActualLaunchCount();
                if (mbleScenarioHandler.handleLaunchCount(configValuesConfigValuesMapper)) {
                    handleUiWrapperResult(lifecycleHandler);
                    return;
                }
                return;
            }
            if (configValuesConfigValuesMapper.getCanUseBluetooth()) {
                return;
            }
            try {
                MagicBLEEventLogger magicBLEEventLoggerProvideMagicBLEEventLogger = this.dclAppComponent.provideMagicBLEEventLogger();
                magicBLEEventLoggerProvideMagicBLEEventLogger.logCustomMagicBLEEvent("canUseBluetooth false, BLE capability disabled by service");
                magicBLEEventLoggerProvideMagicBLEEventLogger.logPermissionEvent(false, "canUseBluetooth false, BLE capability disabled by service");
            } catch (Exception unused) {
            }
        }
    }

    private void handleUiWrapperResult(final Runnable lifecycleHandler) {
        this.remoteResource.getMBleUiResourceWrapper(new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda49
            public final Object invoke(Object obj) {
                return this.f$0.lambda$handleUiWrapperResult$2(lifecycleHandler, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$handleUiWrapperResult$2(Runnable runnable, Resource resource) {
        if (resource instanceof Resource.Success) {
            runnable.run();
            return null;
        }
        if (!Objects.equals(resource.getMessage(), "401")) {
            return null;
        }
        ((ActivityManager) getSystemService("activity")).clearApplicationUserData();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOnResumeBroadcast() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent("actionLaunchCountUpdated"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveFromLaunchFlag() {
        this.dclOnBoardCommonsComponent.provideDclSettings().putBoolean("fromLaunch", Boolean.TRUE);
    }

    private void initializeBraze() {
        BrazeEnvironment environment = this.dclCommonsComponent.provideBrazeSettings().getEnvironment();
        Braze.configure(this, new BrazeConfig.Builder().setApiKey(environment.getBrazeApiKey()).setIsFirebaseCloudMessagingRegistrationEnabled(true).setFirebaseCloudMessagingSenderIdKey(environment.getBrazeFcmSenderId()).setHandlePushDeepLinksAutomatically(false).setBadNetworkDataFlushInterval(-1).setGoodNetworkDataFlushInterval(-1).setGreatNetworkDataFlushInterval(-1).build());
        Braze.setCustomBrazeNotificationFactory(new DclBrazeNotificationFactory() { // from class: com.disney.cruise.disneycruise.DclBaseApplication.3
            @Override // com.disney.cruise.disneycruise.DclBrazeNotificationFactory, com.braze.IBrazeNotificationFactory
            public Notification createNotification(BrazeNotificationPayload brazeNotificationPayload) {
                if (brazeNotificationPayload == null || NotificationUtilsKt.isChatPushNotification(brazeNotificationPayload.getBrazeExtras())) {
                    return null;
                }
                return BrazeNotificationFactory.getInstance().createNotification(brazeNotificationPayload);
            }
        });
    }

    private void initAJONotifications() {
        this.adobeNotificationHelper.createNotificationChannel(this.dclCommonsComponent.provideApplication());
    }

    private void setNotificationServiceUser() {
        String userSwid;
        if (GuestData.getInstance().isLoggedIn()) {
            userSwid = GuestData.getInstance().getCastawayId();
        } else {
            userSwid = this.atHomeComponent.getAuthenticationManager().getUserSwid();
        }
        if (userSwid != null) {
            this.dclCommonsComponent.provideBrazeUserHandler().onLogin(userSwid);
        }
    }

    private Intent getOnBoardEntryPointIntent() {
        Intent intent = new Intent(this, (Class<?>) DclFoundationParentActivity.class);
        intent.addFlags(603979776);
        return intent;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onAppForegrounded() {
        this.appLifecycleHandler.onAppForegrounded();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppBackgrounded() {
        this.appLifecycleHandler.onAppBackgrounded();
        registerActivityLifecycleCallbacks(this.dclAppComponent.getDeepLinkActivityLifecycleCallbacks());
    }

    private void initAtHomeComponent() {
        AtHomeComponent atHomeComponentBuild = DaggerAtHomeComponent.builder().applicationModule(new ApplicationModule(this, buildAppConfiguration(), createSettingsIntent(), createAtHomeUrlsProvider(), createAppTroubleshootingQrIntent(), createPrivacyFragment(), createHelpFragment(), createLandingPageIntent(), createOnBoardFlowIntent(), createHowToConnectShipNetworkIntent())).analyticsModule(this.analyticsModule).flutterModule(this.flutterModule).dclNetworkModule(this.dclNetworkModule).dclCommonsModule(this.dclCommonsModule).build();
        this.atHomeComponent = atHomeComponentBuild;
        VendomaticGuestJourney.INSTANCE.setVendomaticGjeConnectionTimeoutFlutter(atHomeComponentBuild.getAtHomeConfigPreference().getFeatureGuestJourneyPastReservationConnectMaxTime());
    }

    private Intent createLandingPageIntent() {
        return new Intent(this, (Class<?>) LandingPageActivity.class);
    }

    private Intent createOnBoardFlowIntent() {
        return new Intent(this, (Class<?>) ConfirmationScreenActivity.class);
    }

    private Intent createHowToConnectShipNetworkIntent() {
        return new Intent(this, (Class<?>) ShipConnectActivity.class);
    }

    public AtHomeComponent getAtHomeComponent() {
        return this.atHomeComponent;
    }

    public CommonsComponent getCommonsComponent() {
        return this.atHomeComponent.getCommonsComponent();
    }

    public PhotoPassComponent getPhotoPassComponent() {
        return this.photoPassComponent;
    }

    public DclVideoPlayerComponent getVideoPlayerComponent() {
        return this.videoPlayerComponent;
    }

    public VirtualAssistantComponent provideVirtualAssistantComponent() {
        return this.virtualAssistantComponent;
    }

    public ShipNetworkErrorAnalytics provideShipNetworkErrorAnalytics() {
        return this.dclOnBoardCommonsComponent.provideOnboardShipSelectionAnalytics();
    }

    private ParkAppConfiguration buildAppConfiguration() {
        return new ParkAppConfiguration.Builder().withAppNameResource(R$string.app_name).withAppId("com.disney.cruise.sept_goo").withAppVersionCode(143000).withAppVersionName("5.53.0").withAppBuildInfo("release").withIsRelease(Boolean.TRUE).withDestinationCode("DCL").withAppBuildConfig(new AppBuildConfig()).withAppIdentifier(ParkAppIdentifier.DLR).build();
    }

    private Intent createAppTroubleshootingQrIntent() {
        Intent intent = new Intent(this, (Class<?>) TroubleshootingQrActivity.class);
        intent.putExtra("level2Flag", true);
        return intent;
    }

    protected Intent createEditNickNameIntent() {
        Intent intent = new Intent(this, (Class<?>) EditNicknameActivity.class);
        intent.putExtra("level2Flag", true);
        return intent;
    }

    private Fragment createPrivacyFragment() {
        return PrivacyHelpFragment.newInstance("privacy_legal", false);
    }

    private Fragment createHelpFragment() {
        return PrivacyHelpFragment.newInstance("help_about", false);
    }

    private AtHomeUrlsProvider createAtHomeUrlsProvider() {
        return new AtHomeUrlsProviderImpl();
    }

    public ProfileComponent getProfileUiComponent() {
        return this.atHomeComponent.getProfileComponent();
    }

    public DclCommonsComponent getDclCommonsComponent() {
        return this.dclCommonsComponent;
    }

    public DclOnBoardCommonsComponent getDclOnBoardCommonsComponent() {
        return this.dclOnBoardCommonsComponent;
    }

    public DclOnBoardContentComponent getDclOnBoardContentComponent() {
        return this.dclOnBoardContentComponent;
    }

    public DclOnBoardDashboardComponent getDclOnBoardDashboardComponent() {
        return this.dclOnBoardDashboardComponent;
    }

    public DclOnBoardVirtualQueueComponent getDclOnBoardVirtualQueueComponent() {
        return this.dclOnBoardVirtualQueueComponent;
    }

    public DclOnBoardFolioComponent getDclOnBoardFolioComponent() {
        return this.dclOnBoardFolioComponent;
    }

    public DclOnBoardLegacyFolioComponent getDclOnBoardLegacyFolioComponent() {
        return this.dclOnBoardLegacyFolioComponent;
    }

    public DclOnBoardPinComponent getDclOnboardPinComponent() {
        return this.dclOnBoardPinComponent;
    }

    public DclOnboardEServicesComponent getDclOnboardEServicesComponent() {
        return this.dclOnboardEServicesComponent;
    }

    public ChatComponent getChatComponent() {
        return this.chatComponent;
    }

    public UnityComponent getUnityComponent() {
        return this.unityComponent;
    }

    public ManageSelectorPagerComponent getSelectorPagerComponent() {
        return this.selectorPagerComponent;
    }

    public ManagementOptionsComponent getManagementOptionComponent() {
        return this.managementOptionsComponent;
    }

    @Override // com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider
    public DclOnBoardAuthenticationComponent getDclOnBoardAuthenticationComponent() {
        return this.dclOnBoardAuthenticationComponent;
    }

    public DclOnBoardGuestMessagingComponent getDclOnBoardGuestMessagingComponent() {
        return this.dclOnBoardGuestMessagingComponent;
    }

    @Override // com.disney.cruise.disneycruise.menu.di.MenuComponentProvider
    public MenuComponent getMenuComponent() {
        return this.menuComponent;
    }

    @Override // com.disney.cruise.disneycruise.feature.more.di.MoreScreenComponentProvider
    public MoreScreenComponent getMoreScreenComponent() {
        return this.moreScreenComponent;
    }

    public DclPaymentMethodComponent provideDclPaymentMethodComponent() {
        return this.paymentMethodComponent;
    }

    public DclOnBoardComponent getDclOnBoardComponent() {
        return this.dclOnBoardComponent;
    }

    @Override // com.disney.cruise.disneycruise.di.MyAccountComponentProvider
    public MyAccountComponent provideMyAccountComponent() {
        return this.myAccountComponent;
    }

    public ChildPermissionsComponent provideChildPermissionsComponent() {
        return this.childPermissionsComponent;
    }

    public DclFlutterComponent provideFlutterComponent() {
        return this.dclFlutterComponent;
    }

    public DisneyUnchartedAdventureLearnMoreComponent getDisneyUnchartedAdventureLearnMoreComponent() {
        return this.disneyUnchartedAdventureLearnMoreComponent;
    }

    public Calendar getAuthenticationBirthDate() {
        return this.authenticationBirthDate;
    }

    public void setAuthenticationBirthDate(Calendar authenticationBirthDate) {
        this.authenticationBirthDate = authenticationBirthDate;
    }

    public void clearAppData() {
        this.dclCommonsComponent.provideBrazeUserHandler().onLogout();
        this.duaAssetManager.removeAssets();
        new Thread(new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$clearAppData$3();
            }
        }).start();
        new Handler().postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$clearAppData$4();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearAppData$3() {
        this.chatComponent.provideChatManager().closeOFConnection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearAppData$4() {
        ((ActivityManager) getSystemService("activity")).clearApplicationUserData();
    }

    public void logOutGuest() {
        logout();
        if (isMbleAdvertising()) {
            turnOffMble();
        }
        new Thread(new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$logOutGuest$5();
            }
        }).start();
        new Handler().postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$logOutGuest$6();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logOutGuest$5() {
        this.chatComponent.provideChatManager().closeOFConnection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logOutGuest$6() {
        ((ActivityManager) getSystemService("activity")).clearApplicationUserData();
    }

    private boolean isMbleAdvertising() {
        String string = getSharedPreferences("SERVICE_SHARED_PREFERENCES", 0).getString("SERVICE_STATE", null);
        return MbleAdvertiserService.AdvertisingServiceState.STARTED.name().equals(string) || MbleAdvertiserService.AdvertisingServiceState.FAST_PING.name().equals(string);
    }

    public void clearAppDataGracefully() {
        if (this.dclOnBoardCommonsComponent.provideGuestData().isAuthenticated()) {
            logout();
        }
        turnOffMble();
        clearReminders();
        clearAllNotifications();
        clearData();
        clearGuestDataFromAnalytics();
        this.dclCommonsComponent.provideRetrofitHelper().enableIfNoneMatchStrippingInterceptor();
    }

    public void turnOffMble() {
        try {
            try {
                this.dclAppComponent.provideMagicBLEEventLogger().logBroadcastStoppedAfterReset();
                AnalyticsControllerImpl.getInstance().getEventManager().setTransmitRequired();
                Harvest.harvestNow(false, true);
            } catch (Exception e) {
                DLog.w("Failed to log BLE broadcast stopped event: " + e.getMessage(), new Object[0]);
            }
            this.dclAppComponent.provideMbleCoreManager().turnOff((Integer) null);
            this.dclOnBoardCommonsComponent.provideRemoteConfig().setDclActualLaunchCountToZero();
            getApplicationContext().revokeSelfPermissionsOnKill(MBleLandingFragment.getAllBluetoothPermissions());
        } catch (Exception unused) {
        }
    }

    private void clearReminders() {
        RemindersManager.getInstance().cancelAllAlarms();
        RemindersManager.getInstance().deleteLocalReminders();
    }

    private void clearGuestDataFromAnalytics() {
        this.onBoardMetricsAnalyticsHelper.setDefaultValuesToBasicData();
        this.adobeAnalyticsHelper.setPushIdentifier("");
        this.adobeAnalyticsHelper.setCastawayIdTrackingInfo("");
    }

    public void clearDatabases() {
        ChatDatabase chatDatabaseProvideChatDatabase = this.chatComponent.provideChatDatabase();
        DCLDatabaseManager dCLDatabaseManager = DCLDatabaseManager.getInstance();
        ContentDatabase contentDatabaseProvideContentDatabase = this.dclOnBoardContentComponent.provideContentDatabase();
        StateDBPreferenceCache.getInstance().clear();
        MenuDatabase menuDatabaseProvideMenuDatabase = this.menuComponent.provideMenuDatabase();
        MoreScreenDatabase moreScreenDatabaseProvideMoreScreenDatabase = this.moreScreenComponent.provideMoreScreenDatabase();
        dCLDatabaseManager.getFrontDB().clearAllTables();
        dCLDatabaseManager.getBackDB().clearAllTables();
        contentDatabaseProvideContentDatabase.clearAllTables();
        try {
            chatDatabaseProvideChatDatabase.clearAllTables();
        } catch (Exception e) {
            DLog.w(e, "clearAllTables failed for ChatDatabase, deleting file", new Object[0]);
            DbCipherUtils.INSTANCE.deleteDatabaseIfExists(getApplicationContext(), "new_chat_rework_db.db");
        }
        menuDatabaseProvideMenuDatabase.clearAllTables();
        try {
            moreScreenDatabaseProvideMoreScreenDatabase.clearAllTables();
        } catch (Exception e2) {
            DLog.w(e2, "clearAllTables failed for MoreScreenDatabase, deleting file", new Object[0]);
            DbCipherUtils.INSTANCE.deleteDatabaseIfExists(getApplicationContext(), MoreScreenDatabase.DATABASE_NAME);
        }
        try {
            this.dclOnBoardFolioComponent.provideOnboardFolioDataBase().clearAllTables();
        } catch (Exception e3) {
            DLog.w(e3, "clearAllTables failed for OnboardFolioDataBase, deleting file", new Object[0]);
            DbCipherUtils.INSTANCE.deleteDatabaseIfExists(getApplicationContext(), "onboard.folio.db");
        }
    }

    private void clearAllNotifications() {
        ((NotificationManager) getSystemService("notification")).cancelAll();
    }

    private void logout() {
        this.dclCommonsComponent.provideBrazeUserHandler().onLogout();
        this.duaAssetManager.removeAssets();
        this.atHomeComponent.provideEwcsIntegrationCoordinator().clearAllOnLogout();
        GuestApiClient.getInstance().logout(new MegalodonCallback<ResponseBody>() { // from class: com.disney.cruise.disneycruise.DclBaseApplication.4
            public void onFailure(Exception e) {
            }

            public void onResponseError(int errorCode) {
            }

            public void onResponseSuccess(ResponseBody responseBody, boolean fromCache) {
            }
        });
    }

    public void clearPreferences() {
        this.dclOnBoardCommonsComponent.provideVoyageShipData().clear();
        this.dclOnBoardCommonsComponent.provideGuestData().clear();
        this.dclOnBoardCommonsComponent.provideVoyageStateManager().setDefaultState();
        this.dclOnboardEServicesComponent.provideRoomServicesCache().clear();
        this.dclOnBoardCommonsComponent.provideGlobalEagleRepository().clearData();
        this.dclCommonsComponent.provideApiHeaderProvider().deleteConversationID();
        this.dclCommonsComponent.provideAtHomeToOnboardDataSource().clearData();
        this.dclOnBoardCommonsComponent.provideAtHomeToOnboardSettings().clear();
        this.dclOnBoardCommonsComponent.provideFavoritesPreferences().clear();
        AppFlowControlPreferences.getInstance().clear();
        ContentETagCache.getInstance().clear();
        ContentCache.getInstance().clear();
        MyPlansCacheInfo.getInstance().clear();
        SignaturesValidatorCache.getInstance().clear();
        DeactivatedMinorDialogShownCache.getInstance().clear();
        this.dclOnBoardAuthenticationComponent.provideAppOfflineCachePreferences().clear();
    }

    @Override // com.disney.cruise.disneycruise.di.DclAppComponentProvider
    public DclAppComponent getDclAppComponent() {
        return this.dclAppComponent;
    }

    private void initAtHomeDclRoutes() {
        this.atHomeComponent.provideDclRouter().addRoute("nativeVideoPlayer", new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda47
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initAtHomeDclRoutes$7((Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initAtHomeDclRoutes$7(Uri uri) {
        return VideoActivity.getNavigationEntry(this, uri);
    }

    private void initOnBoardDclRouterRoutes() {
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = this.dclOnBoardCommonsComponent.provideOnBoardDclRouter();
        Function1 function1 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$8((Uri) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda17
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$9((Uri) obj);
            }
        };
        Function1 function3 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda28
            public final Object invoke(Object obj) {
                return InterstitialQueueFragment.getNavigationIntent((Uri) obj);
            }
        };
        Function1 function4 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda39
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$11((Uri) obj);
            }
        };
        Function1 function5 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda41
            public final Object invoke(Object obj) {
                return MusterLandingFragment.getNavigationEntry();
            }
        };
        Function1 function6 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda42
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$13((Uri) obj);
            }
        };
        Function1 function7 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda43
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$14((Uri) obj);
            }
        };
        Function1 function8 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda44
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$15((Uri) obj);
            }
        };
        Function1 function9 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda45
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$16((Uri) obj);
            }
        };
        Function1 function10 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda46
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$17((Uri) obj);
            }
        };
        Function1 function11 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return MusterLearnMoreFragment.getLearnMoreNavigationEntry(Utils.getJsonContentFormDeepLink(uri.toString()), Utils.getPresentationParameterFormDeepLink(uri));
            }
        };
        Function1 function12 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$19((Uri) obj);
            }
        };
        Function1 function13 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$20((Uri) obj);
            }
        };
        Function1 function14 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$21((Uri) obj);
            }
        };
        Function1 function15 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$22((Uri) obj);
            }
        };
        Function1 function16 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$23((Uri) obj);
            }
        };
        Function1 function17 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda13
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$24((Uri) obj);
            }
        };
        Function1 function18 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$25((Uri) obj);
            }
        };
        Function1 function19 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.getNavigationEntry();
            }
        };
        Function1 function20 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda16
            public final Object invoke(Object obj) {
                return MagicBandGuideFragment.getNavigationEntry();
            }
        };
        Function1 function21 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda18
            public final Object invoke(Object obj) {
                return MBleLandingFragment.getNavigationEntry();
            }
        };
        Function1 function22 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda19
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$29((Uri) obj);
            }
        };
        Function1 function23 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda20
            public final Object invoke(Object obj) {
                return DestinationInfoFragment.getNavigationEntry(((Uri) obj).getQueryParameter("day"));
            }
        };
        Function1 function24 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda21
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return SpotlightDetailsFragment.getNavigationEntry(uri.getQueryParameter("title"), uri.getQueryParameter("description"), uri.getQueryParameter("imageUrl"));
            }
        };
        Function1 function25 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$32((Uri) obj);
            }
        };
        Function1 function26 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda23
            public final Object invoke(Object obj) {
                return VacationPlanningFragment.getNavigationEntry();
            }
        };
        Function1 function27 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda24
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$34((Uri) obj);
            }
        };
        Function1 function28 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda25
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return DiningMenuListFragment.getNavigationEntry(uri.getQueryParameter("venueTimeInformation"), uri.getQueryParameter("eventName"), uri.getQueryParameter("eventCategory"));
            }
        };
        Function1 function29 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda26
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return FinderDetailsFragment.getNavigationEntry(uri.getQueryParameter(FeatureFlag.ID), uri.getQueryParameter("venueId"), uri.getQueryParameter("date"));
            }
        };
        Function1 function30 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda27
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$37((Uri) obj);
            }
        };
        Function1 function31 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda29
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return DiningMenuDetailsFragment.getNavigationEntry(uri.getQueryParameter("venueTimeInformation"), uri.getQueryParameter("eventName"), uri.getQueryParameter("eventCategory"));
            }
        };
        Function1 function32 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda30
            public final Object invoke(Object obj) {
                return DebarkationInfoFragment.getNavigationEntry();
            }
        };
        Function1 function33 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda31
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return DisneyPortMapFragment.getNavigationEntry(uri.getQueryParameter("port"), uri.getQueryParameter("cmp"));
            }
        };
        Function1 function34 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda32
            public final Object invoke(Object obj) {
                return DeckPlansFragment.getNavigationEntry();
            }
        };
        Function1 function35 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda33
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initOnBoardDclRouterRoutes$42((Uri) obj);
            }
        };
        Function1 function36 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda34
            public final Object invoke(Object obj) {
                return DclFlutterFinderSearchFragment.getNavigationEntry(EngineType.FINDERSEARCH, R$id.finder_fragment_container);
            }
        };
        Function1 function37 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda35
            public final Object invoke(Object obj) {
                return MyAccountFragment.getNavigationEntry();
            }
        };
        Function1 function38 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda36
            public final Object invoke(Object obj) {
                return DiningRotationFragment.getNavigationEntry();
            }
        };
        Function1 function39 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda37
            public final Object invoke(Object obj) {
                return ShipTipsFragment.getNavigationEntry();
            }
        };
        Function1 function40 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda38
            public final Object invoke(Object obj) {
                return FinderFragment.getNavigationEntry();
            }
        };
        Function1 function41 = new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda40
            public final Object invoke(Object obj) {
                return ConnectAtSeaFragment.getNavigationEntry();
            }
        };
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("myplans", function2);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("chat/guestservices/queue", function3);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("any/onboardhybridflow", function1);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("chat/guestservices", function4);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/muster-drill/landing", function5);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("nativeVideoPlayer", function6);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/muster-drill/checkInFlow/mapScreen", function7);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/cruise-folio", function8);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/cruise-folio/detail", function9);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/cruise-folio/error", function10);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/muster-drill/learn-more", function11);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/my_account/payment-method", function12);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/my_account/payment-method/charging-privileges", function13);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/my_account/payment-method/pay-for", function14);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/my_account/payment-method/faq", function15);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/my_account/payment-method/modify", function16);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("unity-game", function17);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("disney-uncharted-adventures/learn-more", function18);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("magic-bands/details", function19);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("magic-bands/guide", function20);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("explore/venue_detail", function22);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("destination_info", function23);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("spotlight-at-sea/details", function24);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("chat/inbox", function25);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/magicBLE", function21);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/future_cruise", function26);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("explore/activity_detail", function27);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("menu", function28);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("finder-details", function29);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("menu/learn_more", function30);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("menu/details", function31);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/debarkation", function32);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("destination_info/port_map", function33);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("explore/deckplans", function34);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("chat-bot", function35);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("finder-search", function36);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/my_account", function37);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/dining_schedule", function38);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/ship_tips", function39);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/connect_at_sea", function41);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("explore/daily_activities", function40);
        onBoardDclRouterProvideOnBoardDclRouter.addRoute("more/connectatsea", function41);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$8(Uri uri) {
        return OnboardBookablesActivity.getNavigationEntry(this, uri.getQueryParameter("bookablesTitles"), uri.getQueryParameter("dayOfVoyage"), uri.getQueryParameter(Constants.BRAZE_WEBVIEW_URL_EXTRA), uri.getQueryParameter("requestCode") != null ? Integer.parseInt(uri.getQueryParameter("requestCode")) : -1, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$9(Uri uri) {
        return DclFoundationParentActivity.getNavigationEntry(this, TabValue.MY_PLANS, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$11(Uri uri) {
        return ChatInboxActivity.getNavigationEntry(this, ChatInboxActivity.ChatScreen.DESK_SELECTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$13(Uri uri) {
        return VideoActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$14(Uri uri) {
        return MusterMapActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$15(Uri uri) {
        return FolioActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$16(Uri uri) {
        return FolioActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$17(Uri uri) {
        return FolioActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$19(Uri uri) {
        return PaymentMethodActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$20(Uri uri) {
        return PaymentMethodActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$21(Uri uri) {
        return PaymentMethodActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$22(Uri uri) {
        return PaymentMethodActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$23(Uri uri) {
        return PaymentMethodActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$24(Uri uri) {
        return DuaInterstitialActivity.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$25(Uri uri) {
        return DisneyUnchartedAdventureLearnMoreActivity.getNavigationEntry(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$29(Uri uri) {
        ExploreNavigation exploreDetail = ExploreNavigationFactory.INSTANCE.getExploreDetail(ExploreType.ExploreVenueDetail.INSTANCE, uri);
        return FinderDetailsActivity.getNavigationEntry(this, exploreDetail.getFinderList(), exploreDetail.getPresentation(), exploreDetail.getSource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$32(Uri uri) {
        return ChatInboxActivity.getNavigationEntry(this, ChatInboxActivity.ChatScreen.CHAT_INBOX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$34(Uri uri) {
        ExploreNavigation exploreDetail = ExploreNavigationFactory.INSTANCE.getExploreDetail(ExploreType.ExploreActivityDetail.INSTANCE, uri);
        return FinderDetailsActivity.getNavigationEntry(this, exploreDetail.getFinderList(), exploreDetail.getPresentation(), exploreDetail.getSource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$37(Uri uri) {
        return MenuActivity.INSTANCE.getNavigationEntry(this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initOnBoardDclRouterRoutes$42(Uri uri) {
        return DclFoundationParentActivity.getNavigationEntry(this, uri.toString());
    }

    private void initCommonDclRoutes() {
        this.dclCommonsComponent.provideCommonDclRouter().addRoute("explore/venue_detail", new Function1() { // from class: com.disney.cruise.disneycruise.DclBaseApplication$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return this.f$0.lambda$initCommonDclRoutes$49((Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ NavigationEntry lambda$initCommonDclRoutes$49(Uri uri) {
        ExploreNavigation exploreDetail = ExploreNavigationFactory.INSTANCE.getExploreDetail(ExploreType.ExploreVenueDetail.INSTANCE, uri);
        return FinderDetailsActivity.getNavigationEntry(this, exploreDetail.getFinderList(), exploreDetail.getPresentation(), exploreDetail.getSource());
    }

    public PaymentsComponent getPaymentsComponent() {
        return this.dclCommonsComponent.providePaymentsComponent();
    }

    public MbleComponent provideMbleComponent() {
        MbleComponent mbleComponentBuild = DaggerMbleComponent.builder().dclOnBoardCommonsComponent(this.dclOnBoardCommonsComponent).build();
        this.mbleComponent = mbleComponentBuild;
        return mbleComponentBuild;
    }

    public MbleUiComponent provideMbleUiComponent() {
        return this.mbleUiComponent;
    }

    public MbleCoreComponent getMbleCoreComponent() {
        return this.dclAppComponent.provideMbleCoreComponent();
    }

    public Configuration getWorkManagerConfiguration() {
        DelegatingWorkerFactory delegatingWorkerFactory = new DelegatingWorkerFactory();
        delegatingWorkerFactory.addFactory(this.chatComponent.provideChatWorkerFactory());
        delegatingWorkerFactory.addFactory(this.atHomeComponent.provideVendomaticWorkerFactory());
        delegatingWorkerFactory.addFactory(this.dclFlutterComponent.providesWarmUpWorkerFactory());
        delegatingWorkerFactory.addFactory(this.downloadModelComponent.provideDownloadModelFactory());
        delegatingWorkerFactory.addFactory(this.photoPassComponent.workerFactory());
        return new Configuration.Builder().setMinimumLoggingLevel(4).setWorkerFactory(delegatingWorkerFactory).build();
    }

    private void initVirtualAssistant() {
        this.virtualAssistantManager.initialize(this);
    }

    public void onSignPayloadRequest(Map<String, Object> map, UjetPayloadType ujetPayloadType, UjetTokenCallback ujetTokenCallback) {
        this.virtualAssistantManager.onSignPayloadRequest(map, ujetPayloadType, ujetTokenCallback);
    }
}
