package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.monitor.LocationManagerMonitor;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.ProfileLandingRows;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.LoginProvider;
import com.go.disney.disneycruise.athome.manager.ReservationInterface;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessagingImpl;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.presenter.APIRepoImplementation;
import com.go.disney.disneycruise.athome.presenter.CheckAuthPresenter;
import com.go.disney.disneycruise.athome.presenter.LoginCancelPlugin;
import com.go.disney.disneycruise.athome.presenter.ReservationPresenter;
import com.go.disney.disneycruise.athome.profile.DclCrashHelper;
import com.go.disney.disneycruise.athome.profile.listeners.ProfileOAuthListener;
import com.go.disney.disneycruise.athome.profile.manager.ProfilePluginProviderImpl;
import com.go.disney.disneycruise.athome.profile.settings.Environment;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.um.UMManagerImpl;
import com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticConfigEnvironment;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticErrorConfigEnvironment;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.cb.DclCouchBaseChannel;
import com.go.disney.disneycruise.di.DclCommonsModule;
import com.go.disney.disneycruise.di.video.EmptyAnalyticsHelper;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.notification.NotificationAtHomeOAuthListener;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import dagger.Module;
import dagger.Provides;
import java.util.List;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module(includes = {DclCommonsModule.class})
public class DCLProfileModule {
    public static final String IO_DISPATCHER = "IO_DISPATCHER";

    @Provides
    @Singleton
    DclUnifyMessaging provideDclUnifyMessaging(DclUnifyMessagingImpl dclUnifyMessaging) {
        return dclUnifyMessaging;
    }

    @Provides
    @Singleton
    LocationMonitor provideLocationMonitor(LocationManagerMonitor locationMonitor) {
        return locationMonitor;
    }

    @Provides
    @Singleton
    AnalyticsHelper provideAnalyticsHelper() {
        return new EmptyAnalyticsHelper();
    }

    @Provides
    @Singleton
    CommonsEnvironment provideCommonsEnvironment(Settings settings) {
        return settings.getEnvironment();
    }

    @Provides
    @Singleton
    Environment provideEnvironment(Settings settings) {
        return settings.getEnvironment();
    }

    @Provides
    @Singleton
    ProfileConfiguration providesProfileConfiguration(final Settings settings, ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProvider) {
        return new ProfileConfiguration.Builder().withResetPinAvailable(true).withSecurityQuestions(true).withBaymaxConfiguration(ProfileConfiguration.BaymaxType.BAYMAX_APP).withNoMarketingIncrementalReg(false).withPaymentMethodPhoneEnabled(true).withProfileLandingRows(new ProfileLandingRows().addItemWithIcon(R.string.profile_row_payment_method_header, 2).addItemWithoutIcon(R.string.profile_row_memberships_and_passes_header, 3)).withProfileNavEntriesBuilderProvider(profileNavEntriesBuilderProvider).build();
    }

    @Provides
    @Singleton
    Time providesTime() {
        return new Time();
    }

    private static /* synthetic */ LatitudeLongitudeBounds lambda$providesCommonsMapConfiguration$0() {
        return new LatitudeLongitudeBounds(new LatitudeLongitude(33.803351d, -117.928298d), new LatitudeLongitude(33.816206d, -117.915337d));
    }

    @Provides
    @Singleton
    CommonsMapConfiguration providesCommonsMapConfiguration() {
        return new CommonsMapConfiguration() { // from class: com.go.disney.disneycruise.athome.profile.di.DCLProfileModule$$ExternalSyntheticLambda0
        };
    }

    @Provides
    @Singleton
    ProfilePluginProvider provideProfilePluginProvider() {
        return new ProfilePluginProviderImpl();
    }

    @Provides
    @Singleton
    LocationMonitor.LocationMonitorListener provideLocationMonitorListener() {
        return new LocationMonitor.LocationMonitorListener() { // from class: com.go.disney.disneycruise.athome.profile.di.DCLProfileModule.1
            public void onConnected() {
            }

            public void onLocationAlreadyListening() {
            }

            public void onLocationUnchanged(Location lastLocation) {
            }

            public void onLocationUpdate(Location location) {
            }

            public void onNoLocationProvider() {
            }
        };
    }

    @Provides
    @Singleton
    LocationManager providesLocationManager(Context context) {
        return (LocationManager) context.getSystemService("location");
    }

    @Provides
    @Singleton
    OAuthNotifier provideOAuthNotifier(AuthenticationManager authenticationManager, UMManager umManager, UMNotificationSyncHelper umNotificationSyncHelper, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, AtHomeToOnboardDataSource atHomeToOnboardDataSource, AtHomeConfigPreference atHomeConfigPreference, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, EwcsIntegrationCoordinator ewcsIntegrationCoordinator, OneTrustHelper oneTrustHelper, @Named("NotificationAuthenticationListener") AuthenticationListener notificationAuthenticationListener) {
        return new OAuthNotifier.Builder().addOAuthListener(new ProfileOAuthListener(umManager, umNotificationSyncHelper, authenticationManager, apiHeaderProvider, atHomeAnalytics, reservationsRepository, atHomeToOnboardDataSource, atHomeConfigPreference, reinitOneTrustWithCountryUseCase, ewcsIntegrationCoordinator, oneTrustHelper, CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()))).addOAuthListener(new NotificationAtHomeOAuthListener(authenticationManager, notificationAuthenticationListener)).build();
    }

    @Provides
    @Singleton
    BulkHttpApiClient provideBulkHttpClientAdapter(OAuthApiClient client, HttpApiClient httpClient, CommonsEnvironment env) {
        return new BulkHttpApiClient(client, httpClient, env.getServiceBaseUrl());
    }

    private static Provider<NavigationEntry<?>> entryForTab(final Context context, int position) {
        return new Provider() { // from class: com.go.disney.disneycruise.athome.profile.di.DCLProfileModule$$ExternalSyntheticLambda1
            public final Object get() {
                return DCLProfileModule.$r8$lambda$ha7mKZdE5_uHxN2nvspXYREIlig(context);
            }
        };
    }

    public static /* synthetic */ NavigationEntry $r8$lambda$ha7mKZdE5_uHxN2nvspXYREIlig(Context context) {
        IntentNavigationEntry.Builder builderSingleTop = new IntentNavigationEntry.Builder(new Intent(context, (Class<?>) DclFoundationAtHomeActivity.class)).clearTop().singleTop();
        int i = com.disney.wdpro.R.anim.do_nothing;
        return builderSingleTop.withAnimations(new NavigationEntry.CustomAnimations(i, i)).build();
    }

    @Provides
    @Singleton
    List<BottomTabBarItem> provideTabBarItems(Context context) {
        return ImmutableList.copyOf(new BottomTabBarItem[0]);
    }

    @Provides
    @Singleton
    CheckAuthPresenter checkAuthPresenter(DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference authEnvironment, AtHomeAnalytics atHomeAnalytics, ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        return new CheckAuthPresenter(dclApiClientHelper, authEnvironment, atHomeAnalytics, apiHeaderProvider, requestMetricsAnalytics, responseErrorHelper);
    }

    @Provides
    @Singleton
    LoginProvider provideCancelPluginProvider() {
        return new LoginCancelPlugin();
    }

    @Provides
    @Singleton
    ReservationInterface provideReservationManager(ProxyFactory proxyFactory, ReservationPresenter reservationPresenter) {
        return (ReservationInterface) proxyFactory.createProxy(reservationPresenter);
    }

    @Provides
    @Singleton
    ReservationPresenter reservationPresenter(DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        return new ReservationPresenter(dclApiClientHelper, environment, apiHeaderProvider, atHomeAnalytics, requestMetricsAnalytics, responseErrorHelper);
    }

    @Provides
    APIRepo provideAPIRepo(ProxyFactory proxyFactory, APIRepoImplementation apiRepoImplementation) {
        return (APIRepo) proxyFactory.createProxy(apiRepoImplementation);
    }

    @Provides
    APIRepoImplementation provideAPIRepoImplementation(DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, GtmConfig gtmConfig, ParkAppConfiguration parkAppConfiguration, ResponseErrorHelper responseErrorHelper, AtHomeGuestData atHomeGuestData) {
        return new APIRepoImplementation(dclApiClientHelper, environment, apiHeaderProvider, requestMetricsAnalytics, gtmConfig, parkAppConfiguration, responseErrorHelper, atHomeGuestData);
    }

    @Provides
    @Named(IO_DISPATCHER)
    CoroutineDispatcher provideIODispatcher() {
        return Dispatchers.getIO();
    }

    @Provides
    VendomaticConfigEnvironment provideVendoConfigEnvironment(Settings settings) {
        return new VendomaticConfigEnvironment(settings);
    }

    @Provides
    VendomaticErrorConfigEnvironment provideErrorConfig(Settings settings) {
        return new VendomaticErrorConfigEnvironment(settings);
    }

    @Provides
    @Singleton
    UMManager provideUMManager(ProxyFactory proxyFactory, UMManagerImpl manager) {
        return (UMManager) proxyFactory.createProxy(manager);
    }

    @Provides
    @Singleton
    UMNotificationSyncHelper provideUMBrazeSyncHelper(UMManagerImpl manager, ResourceProvider resourceProvider, UniversalNotificationWrapper universalNotificationWrapper, DclDataStorage dclDataStorage, CoroutineDispatcher dispatcher) {
        return new UMNotificationSyncHelper(manager, resourceProvider, universalNotificationWrapper, dclDataStorage, dispatcher);
    }

    @Provides
    @Named("finderDB")
    Database provideFinderDB(Context context, DclCrashHelper emptyCrashHelper) {
        return new Database.Builder(context, emptyCrashHelper).withDBName("finderDclDb").withChannels(Lists.newArrayList(new CouchBaseChannel[]{DclCouchBaseChannel.PERMISSIONS})).build();
    }
}
