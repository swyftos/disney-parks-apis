package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.activity.AddReservationActivity;
import com.go.disney.disneycruise.athome.activity.DclWebViewActivity;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.remote.AtHomeApiClient;
import com.go.disney.disneycruise.athome.remote.AtHomeApiClientImpl;
import com.go.disney.disneycruise.athome.remote.AtHomeContentRemoteSource;
import com.go.disney.disneycruise.athome.remote.AtHomeExploreRemoteSource;
import com.go.disney.disneycruise.athome.repository.AtHomeContentRepository;
import com.go.disney.disneycruise.athome.repository.AtHomeExploreRepository;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.contentpage.data.ContentRemoteSource;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import com.go.disney.disneycruise.explore.data.ExploreRemoteSource;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.twilio.voice.EventGroupType;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: compiled from: AtHomeModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J2\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J2\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010\u000e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J0\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0007J\u0018\u0010+\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.H\u0007J\b\u0010/\u001a\u000200H\u0007¨\u00061"}, d2 = {"Lcom/go/disney/disneycruise/athome/di/AtHomeModule;", "", "<init>", "()V", "provideDclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "context", "Landroid/content/Context;", "reservationRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "provideAtHomeExploreRepository", "Lcom/go/disney/disneycruise/explore/data/ExploreRepository;", "remoteSource", "Lcom/go/disney/disneycruise/explore/data/ExploreRemoteSource;", "reservationsLocalDataSource", "Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;", "coroutineDispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", EventGroupType.SETTINGS_GROUP, "Lcom/go/disney/disneycruise/athome/profile/settings/Settings;", "provideAtHomeExploreRemoteSource", "atHomeApiClient", "Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClient;", "provideAtHomeContentRepository", "Lcom/go/disney/disneycruise/contentpage/data/ContentRepository;", "Lcom/go/disney/disneycruise/contentpage/data/ContentRemoteSource;", "dispatcherProvider", "provideAtHomeContentRemoteSource", "provideAtHomeApiClient", "dclApiClientHelper", "Lcom/go/disney/disneycruise/athome/network/DclApiClientHelper;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "requestMetricsAnalytics", "Lcom/go/disney/disneycruise/analytics/RequestMetricsAnalytics;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "provideAtHomeGuestDataPreferences", "Landroid/content/SharedPreferences;", "cryptoSecurityUtils", "Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;", "provideDCLPresentationDelegate", "Lcom/go/disney/disneycruise/athome/utils/DCLPresentationDelegate;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class AtHomeModule {
    public static final int $stable = 0;

    @Provides
    @Singleton
    @Named(Constants.AT_HOME_DCL_ROUTER)
    public final DclRouter provideDclRouter(final Context context, final ReservationsRepository reservationRepository, final AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reservationRepository, "reservationRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        DclRouter dclRouter = new DclRouter(null, null, null, 7, null);
        dclRouter.addRoute("add-reservation", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeModule.provideDclRouter$lambda$7$lambda$0(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("reservation_list", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeModule$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeModule.provideDclRouter$lambda$7$lambda$1(authenticationManager, (Uri) obj);
            }
        });
        dclRouter.addRoute("magic-bands/athome-guide", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeModule$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeModule.provideDclRouter$lambda$7$lambda$2((Uri) obj);
            }
        });
        dclRouter.addRoute("athome/hybridflow/bookables", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeModule$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeModule.provideDclRouter$lambda$7$lambda$3(reservationRepository, context, (Uri) obj);
            }
        });
        dclRouter.addRoute("athome/hybridflow", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeModule$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeModule.provideDclRouter$lambda$7$lambda$4(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("magic-bands/bab", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeModule$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeModule.provideDclRouter$lambda$7$lambda$5(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("reservation/prohibited_items", new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeModule$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeModule.provideDclRouter$lambda$7$lambda$6(reservationRepository, (Uri) obj);
            }
        });
        return dclRouter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7$lambda$0(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AddReservationActivity.INSTANCE.getNavigationEntry(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7$lambda$1(AuthenticationManager authenticationManager, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentNavigationEntry navigationEntry = ReservationListFragment.getNavigationEntry(authenticationManager.getUserSwid());
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7$lambda$2(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AtHomeMagicBandGuideFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7$lambda$3(ReservationsRepository reservationsRepository, Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (NavigationEntry) BuildersKt__BuildersKt.runBlocking$default(null, new AtHomeModule$provideDclRouter$1$4$1(reservationsRepository, context, it, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7$lambda$4(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DclWebViewActivity.INSTANCE.getAnyHybridNavigationEntry(context, WebConstants.ENTRY_POINT_ID_ANY_HYBRID, it.getQueryParameter("url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7$lambda$5(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DclWebViewActivity.INSTANCE.getBabHybridNavigationEntry(context, WebConstants.ENTRY_POINT_ID_BUILD_A_BAND, it.getQueryParameter(WebConstants.X_BAND_REQUEST_ID));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7$lambda$6(ReservationsRepository reservationsRepository, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (NavigationEntry) BuildersKt__BuildersKt.runBlocking$default(null, new AtHomeModule$provideDclRouter$1$7$1(reservationsRepository, null), 1, null);
    }

    @Provides
    @Singleton
    @Named(AtHomeExploreRepository.AT_HOME_EXPLORE_REPOSITORY_KEY)
    public final ExploreRepository provideAtHomeExploreRepository(@Named(AtHomeExploreRemoteSource.AT_HOME_EXPLORE_REMOTE_SOURCE_KEY) ExploreRemoteSource remoteSource, ReservationsLocalDataSource reservationsLocalDataSource, CoroutineDispatcherProvider coroutineDispatcherProvider, ResourceProvider resourceProvider, Settings settings) {
        Intrinsics.checkNotNullParameter(remoteSource, "remoteSource");
        Intrinsics.checkNotNullParameter(reservationsLocalDataSource, "reservationsLocalDataSource");
        Intrinsics.checkNotNullParameter(coroutineDispatcherProvider, "coroutineDispatcherProvider");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new AtHomeExploreRepository(remoteSource, reservationsLocalDataSource, coroutineDispatcherProvider, resourceProvider, settings);
    }

    @Provides
    @Singleton
    @Named(AtHomeExploreRemoteSource.AT_HOME_EXPLORE_REMOTE_SOURCE_KEY)
    public final ExploreRemoteSource provideAtHomeExploreRemoteSource(AtHomeApiClient atHomeApiClient) {
        Intrinsics.checkNotNullParameter(atHomeApiClient, "atHomeApiClient");
        return new AtHomeExploreRemoteSource(atHomeApiClient);
    }

    @Provides
    @Singleton
    @Named(AtHomeContentRepository.AT_HOME_CONTENT_REPOSITORY_KEY)
    public final ContentRepository provideAtHomeContentRepository(@Named(AtHomeContentRemoteSource.AT_HOME_CONTENT_REMOTE_SOURCE_KEY) ContentRemoteSource remoteSource, ReservationsLocalDataSource reservationsLocalDataSource, CoroutineDispatcherProvider dispatcherProvider, ResourceProvider resourceProvider, Settings settings) {
        Intrinsics.checkNotNullParameter(remoteSource, "remoteSource");
        Intrinsics.checkNotNullParameter(reservationsLocalDataSource, "reservationsLocalDataSource");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new AtHomeContentRepository(remoteSource, reservationsLocalDataSource, dispatcherProvider, resourceProvider, settings);
    }

    @Provides
    @Singleton
    @Named(AtHomeContentRemoteSource.AT_HOME_CONTENT_REMOTE_SOURCE_KEY)
    public final ContentRemoteSource provideAtHomeContentRemoteSource(AtHomeApiClient atHomeApiClient) {
        Intrinsics.checkNotNullParameter(atHomeApiClient, "atHomeApiClient");
        return new AtHomeContentRemoteSource(atHomeApiClient);
    }

    @Provides
    @Singleton
    public final AtHomeApiClient provideAtHomeApiClient(DclApiClientHelper dclApiClientHelper, ApiHeaderProvider apiHeaderProvider, AtHomeConfigPreference environment, RequestMetricsAnalytics requestMetricsAnalytics, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(dclApiClientHelper, "dclApiClientHelper");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(requestMetricsAnalytics, "requestMetricsAnalytics");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return new AtHomeApiClientImpl(dclApiClientHelper, apiHeaderProvider, environment, requestMetricsAnalytics, parkAppConfiguration, null, 32, null);
    }

    @Provides
    @Named(AtHomeGuestData.AT_HOME_GUEST_DATA_PREFS)
    public final SharedPreferences provideAtHomeGuestDataPreferences(Context context, CryptoSecurityUtils cryptoSecurityUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cryptoSecurityUtils, "cryptoSecurityUtils");
        return cryptoSecurityUtils.getEncryptedSharedPreferences(context, AtHomeGuestData.AT_HOME_GUEST_DATA_PREFS);
    }

    @Provides
    @Singleton
    public final DCLPresentationDelegate provideDCLPresentationDelegate() {
        return new DCLPresentationDelegate();
    }
}
