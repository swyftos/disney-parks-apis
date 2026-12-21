package com.disney.cruise.disneycruise.views;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.R$style;
import com.disney.cruise.disneycruise.activities.BackgroundForegroundEventsActivity;
import com.disney.cruise.disneycruise.activities.ConfirmationScreenActivity;
import com.disney.cruise.disneycruise.activities.LandingPageActivity;
import com.disney.cruise.disneycruise.activities.PostVoyageActivity;
import com.disney.cruise.disneycruise.activities.ShipConnectActivity;
import com.disney.cruise.disneycruise.activities.SplashScreenActivity;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.manager.RefreshManagerWorker;
import com.disney.cruise.disneycruise.model.VoyageDayPort;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.analytics.PerformanceMetricsAnalytics;
import com.go.disney.disneycruise.analytics.PerformancePreferences;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.app.navigation.SystemBarScrims;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.activity.UserProfileActivity;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchConsentTokenTriggerUseCase;
import com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.utils.UMUtils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.di.video.DclVideoPlayerActivity;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializer;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: AppLifecycleHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 `2\u00020\u0001:\u0001`B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u001a\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020)2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0010\u0010=\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0016J\u0010\u0010>\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0016J\u0010\u0010?\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0016J\u0010\u0010@\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0016J\u0018\u0010A\u001a\u0002092\u0006\u0010:\u001a\u00020)2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010B\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0016J\u0006\u0010C\u001a\u000209J\u0010\u0010D\u001a\u0002052\u0006\u0010(\u001a\u00020)H\u0002J\u0006\u0010E\u001a\u000209J\b\u0010F\u001a\u000209H\u0002J\u0010\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020IH\u0002J\b\u0010J\u001a\u00020KH\u0002J\b\u0010L\u001a\u000209H\u0002J\u0012\u0010M\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u00010)H\u0002J\u0012\u0010N\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u00010)H\u0002J\u0010\u0010O\u001a\u0002052\u0006\u0010:\u001a\u00020)H\u0002J\b\u0010P\u001a\u000209H\u0002J\u0010\u0010Q\u001a\u0002092\u0006\u0010R\u001a\u00020SH\u0002J\b\u0010T\u001a\u000209H\u0002J\u0010\u0010U\u001a\u0002052\u0006\u0010R\u001a\u00020SH\u0002J\u0010\u0010V\u001a\u0002052\u0006\u0010R\u001a\u00020SH\u0002J\b\u0010W\u001a\u000209H\u0002J\u0010\u0010X\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0002J\u0010\u0010Y\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0002J\u0010\u0010Z\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0002J\u0018\u0010[\u001a\u0002092\u0006\u0010:\u001a\u00020)2\u0006\u0010\\\u001a\u00020+H\u0002J\u0010\u0010]\u001a\u0002092\u0006\u0010:\u001a\u00020)H\u0002J\u0010\u0010^\u001a\u0002052\u0006\u0010:\u001a\u00020)H\u0002J\u0010\u0010_\u001a\u0002052\u0006\u0010:\u001a\u00020)H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/disney/cruise/disneycruise/views/AppLifecycleHandler;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "dclDataStorage", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "voyageStateManager", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "chatMetricsAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "performanceMetricsAnalytics", "Lcom/go/disney/disneycruise/analytics/PerformanceMetricsAnalytics;", "performancePreferences", "Lcom/go/disney/disneycruise/analytics/PerformancePreferences;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "umManager", "Lcom/go/disney/disneycruise/athome/um/UMManager;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "umNotificationSyncHelper", "Lcom/go/disney/disneycruise/athome/um/UMNotificationSyncHelper;", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "onBoardMetricsAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "dclPresentationDelegate", "Lcom/go/disney/disneycruise/athome/utils/DCLPresentationDelegate;", "oneTrustEmbarkInitializer", "Lcom/go/disney/disneycruise/util/OneTrustEmbarkInitializer;", "ewcsFetchConsentTokenTriggerUseCase", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;", "<init>", "(Lcom/go/disney/disneycruise/cache/DclDataStorage;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;Lcom/go/disney/disneycruise/analytics/PerformanceMetricsAnalytics;Lcom/go/disney/disneycruise/analytics/PerformancePreferences;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/um/UMManager;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/um/UMNotificationSyncHelper;Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;Lcom/go/disney/disneycruise/util/ApiHeaderProvider;Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;Lcom/go/disney/disneycruise/athome/utils/DCLPresentationDelegate;Lcom/go/disney/disneycruise/util/OneTrustEmbarkInitializer;Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;)V", "visibleActivity", "Landroid/app/Activity;", "activityCounter", "", "ewcsJob", "Lkotlinx/coroutines/CompletableJob;", "ewcsScope", "Lkotlinx/coroutines/CoroutineScope;", "batteryInitialPercentage", "batteryFinalPercentage", "batteryTrackStartTime", "", "shouldUpdateUserAppLaunchCount", "", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "onActivityCreated", "", "activity", "bundle", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "onAppForegrounded", "shouldRedirectToOnboardExperience", "onAppBackgrounded", "trackBatteryUsage", "getBatteryPercentage", "context", "Landroid/content/Context;", "getBatteryUsagePerMinute", "", "resetBatteryTrackValues", "isAtHomeExperienceActivity", "isReservationListFragment", "isAtHomeMoreTabVisible", "performPreferenceCenterTakeoverCheck", "checkSubscriptionAndLaunchCount", "userSwid", "", "refreshAnalyticsVoyageData", "isLaunchCountEligibleForPrefCenterTakeover", "isPreferenceCenterTakeoverDisplayed", "updateAppMetricNetworkDataAttributes", "handlePostVoyage", "applyAtHomeAuthStatusBarIfNeeded", "applyAtHomeLoginSystemBars", "reapplyAtHomeLoginSystemBars", "statusWhite", "applyLoginTopInsetAsMargin", "usesPreVoyageBlueSystemBars", "isAtHomeAuthOrProfileActivity", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nAppLifecycleHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppLifecycleHandler.kt\ncom/disney/cruise/disneycruise/views/AppLifecycleHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,586:1\n1#2:587\n*E\n"})
public final class AppLifecycleHandler implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = AppLifecycleHandler.class.getSimpleName();
    private static final int UJET_PRIMARY_COLOR = Color.parseColor("#169DBE");
    private int activityCounter;
    private final ApiHeaderProvider apiHeaderProvider;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AuthenticationManager authenticationManager;
    private int batteryFinalPercentage;
    private int batteryInitialPercentage;
    private long batteryTrackStartTime;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final DclDataStorage dclDataStorage;
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;
    private final DCLPresentationDelegate dclPresentationDelegate;
    private final EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase;
    private final CompletableJob ewcsJob;
    private final CoroutineScope ewcsScope;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private final OneTrustEmbarkInitializer oneTrustEmbarkInitializer;
    private final PerformanceMetricsAnalytics performanceMetricsAnalytics;
    private final PerformancePreferences performancePreferences;
    private final ResourceProvider resourceProvider;
    private ShipNetworkViewModel shipNetworkViewModel;
    private boolean shouldUpdateUserAppLaunchCount;
    private final UMManager umManager;
    private final UMNotificationSyncHelper umNotificationSyncHelper;
    private Activity visibleActivity;
    private final VoyageStateManager voyageStateManager;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public AppLifecycleHandler(DclDataStorage dclDataStorage, ResourceProvider resourceProvider, VoyageStateManager voyageStateManager, ChatMetricsAnalytics chatMetricsAnalytics, PerformanceMetricsAnalytics performanceMetricsAnalytics, PerformancePreferences performancePreferences, NetworkConnectionHelper networkConnectionHelper, AuthenticationManager authenticationManager, UMManager uMManager, AtHomeConfigPreference atHomeConfigPreference, AtHomeAnalytics atHomeAnalytics, UMNotificationSyncHelper uMNotificationSyncHelper, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, ApiHeaderProvider apiHeaderProvider, OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper, DCLPresentationDelegate dCLPresentationDelegate, OneTrustEmbarkInitializer oneTrustEmbarkInitializer, EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase) {
        Intrinsics.checkNotNullParameter(dclDataStorage, "dclDataStorage");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        Intrinsics.checkNotNullParameter(performanceMetricsAnalytics, "performanceMetricsAnalytics");
        Intrinsics.checkNotNullParameter(performancePreferences, "performancePreferences");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(uMManager, "umManager");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(uMNotificationSyncHelper, "umNotificationSyncHelper");
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(onBoardMetricsAnalyticsHelper, "onBoardMetricsAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dCLPresentationDelegate, "dclPresentationDelegate");
        Intrinsics.checkNotNullParameter(oneTrustEmbarkInitializer, "oneTrustEmbarkInitializer");
        Intrinsics.checkNotNullParameter(ewcsFetchConsentTokenTriggerUseCase, "ewcsFetchConsentTokenTriggerUseCase");
        this.dclDataStorage = dclDataStorage;
        this.resourceProvider = resourceProvider;
        this.voyageStateManager = voyageStateManager;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.performanceMetricsAnalytics = performanceMetricsAnalytics;
        this.performancePreferences = performancePreferences;
        this.networkConnectionHelper = networkConnectionHelper;
        this.authenticationManager = authenticationManager;
        this.umManager = uMManager;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeAnalytics = atHomeAnalytics;
        this.umNotificationSyncHelper = uMNotificationSyncHelper;
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
        this.apiHeaderProvider = apiHeaderProvider;
        this.onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper;
        this.dclPresentationDelegate = dCLPresentationDelegate;
        this.oneTrustEmbarkInitializer = oneTrustEmbarkInitializer;
        this.ewcsFetchConsentTokenTriggerUseCase = ewcsFetchConsentTokenTriggerUseCase;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.ewcsJob = completableJobSupervisorJob$default;
        this.ewcsScope = CoroutineScopeKt.CoroutineScope(completableJobSupervisorJob$default.plus(Dispatchers.getIO()));
        this.shouldUpdateUserAppLaunchCount = true;
        ServiceProvider.getInstance().getUIService().setPresentationDelegate(dCLPresentationDelegate);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activityCounter++;
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        ShipNetworkViewModel shipNetworkViewModel = null;
        if (StringsKt.contains$default(localClassName, "com.disney.id.android.lightbox.LightboxActivity", false, 2, (Object) null) && Build.VERSION.SDK_INT >= 35) {
            activity.setTheme(R$style.AppTheme_Polaris_NoActionBar_MyOneID);
            activity.requestWindowFeature(1);
            activity.getWindow().clearFlags(512);
        }
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt.contains$default(name, "co.ujet.android", false, 2, (Object) null) && (i = Build.VERSION.SDK_INT) >= 35) {
            if (i >= 36) {
                activity.getWindow().setStatusBarContrastEnforced(false);
                activity.getWindow().setNavigationBarContrastEnforced(false);
            }
            SystemBarScrims.applyEdgeToEdgeSystemBarScrims(activity, UJET_PRIMARY_COLOR, -16777216);
            View viewFindViewById = activity.findViewById(R.id.content);
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.disney.cruise.disneycruise.views.AppLifecycleHandler$$ExternalSyntheticLambda1
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return AppLifecycleHandler.onActivityCreated$lambda$0(view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(viewFindViewById);
        }
        applyAtHomeAuthStatusBarIfNeeded(activity);
        if (AppStateManager.getInstance().getState() == AppVoyageState.PRE_VOYAGE && (activity instanceof SplashScreenActivity)) {
            this.dclPresentationDelegate.setShowMessages(false);
        }
        if (activity instanceof FragmentActivity) {
            ShipNetworkViewModel companion = ShipNetworkViewModel.Companion.getInstance((FragmentActivity) activity);
            this.shipNetworkViewModel = companion;
            if (companion == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shipNetworkViewModel");
            } else {
                shipNetworkViewModel = companion;
            }
            shipNetworkViewModel.getShipNetworkObserver().observe((LifecycleOwner) activity, new AppLifecycleHandler$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.views.AppLifecycleHandler$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return AppLifecycleHandler.onActivityCreated$lambda$1(this.f$0, activity, ((Boolean) obj).booleanValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onActivityCreated$lambda$0(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$1(AppLifecycleHandler appLifecycleHandler, Activity activity, boolean z) {
        if (z) {
            RemindersManager.getInstance().scheduleTodayReminders();
            appLifecycleHandler.voyageStateManager.calculateNextState();
            if (appLifecycleHandler.voyageStateManager.isStatePostVoyage()) {
                appLifecycleHandler.handlePostVoyage(activity);
            }
            if (appLifecycleHandler.voyageStateManager.isStateInVoyage() && !appLifecycleHandler.voyageStateManager.isStatePostVoyage()) {
                WorkManager.getInstance(activity).enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, OneTimeWorkRequest.Companion.from(RefreshManagerWorker.class));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.voyageStateManager.calculateNextState();
        if (this.voyageStateManager.isStatePostVoyage()) {
            handlePostVoyage(activity);
        }
        if (!this.authenticationManager.isUserAuthenticated()) {
            this.atHomeAnalytics.clearSWID();
            this.atHomeAnalytics.setDefaultValueToReservationIds();
        }
        this.chatMetricsAnalytics.trackReceivedMessageSuccessInBackground();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.visibleActivity = activity;
        Application application = MobileCore.getApplication();
        if (application != null) {
            MobileCore.setApplication(application);
        }
        MobileCore.lifecycleStart((Map) null);
        applyAtHomeAuthStatusBarIfNeeded(activity);
        boolean z = activity instanceof LandingPageActivity;
        if (z || (activity instanceof DclFoundationAtHomeActivity)) {
            this.dclPresentationDelegate.show();
        }
        if (z) {
            this.shouldUpdateUserAppLaunchCount = true;
        } else if (this.atHomeConfigPreference.isVideoPreferenceCenterEnabled() && this.shouldUpdateUserAppLaunchCount && isAtHomeExperienceActivity(activity)) {
            if (isReservationListFragment(activity)) {
                this.shouldUpdateUserAppLaunchCount = false;
                String userSwid = this.authenticationManager.getUserSwid();
                if (userSwid != null) {
                    this.dclDataStorage.setUserAppLaunchCount(userSwid);
                }
            } else {
                performPreferenceCenterTakeoverCheck();
            }
        }
        refreshAnalyticsVoyageData();
        updateAppMetricNetworkDataAttributes();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof SplashScreenActivity) {
            this.dclPresentationDelegate.setShowMessages(true);
        }
        MobileCore.lifecyclePause();
        if ((activity instanceof DclVideoPlayerActivity) && ((DclVideoPlayerActivity) activity).isFinishing()) {
            this.shouldUpdateUserAppLaunchCount = true;
            activity.overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.atHomeConfigPreference.isInLowTrustMode() && isAtHomeExperienceActivity(activity)) {
            this.shouldUpdateUserAppLaunchCount = true;
        }
        if (this.atHomeConfigPreference.isVideoPreferenceCenterEnabled() && isAtHomeExperienceActivity(this.visibleActivity) && !isReservationListFragment(this.visibleActivity)) {
            performPreferenceCenterTakeoverCheck();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.activityCounter - 1;
        this.activityCounter = i;
        if (i == 0) {
            RefreshManager.getInstance().clearTime();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAppForegrounded() {
        Activity activity;
        Activity activity2 = this.visibleActivity;
        if (activity2 != 0) {
            BackgroundForegroundEventsActivity backgroundForegroundEventsActivity = activity2 instanceof BackgroundForegroundEventsActivity ? (BackgroundForegroundEventsActivity) activity2 : null;
            if (backgroundForegroundEventsActivity != null) {
                backgroundForegroundEventsActivity.onForegrounded();
            }
            trackBatteryUsage();
            this.batteryTrackStartTime = System.currentTimeMillis();
            this.batteryInitialPercentage = getBatteryPercentage(activity2);
            Activity activity3 = this.visibleActivity;
            Intrinsics.checkNotNull(activity3);
            if (shouldRedirectToOnboardExperience(activity3)) {
                this.oneTrustEmbarkInitializer.initOnEmbarkToOnboard();
                this.apiHeaderProvider.deleteConversationID();
                Intent intent = new Intent(activity2.getApplicationContext(), (Class<?>) ConfirmationScreenActivity.class);
                intent.setFlags(268468224);
                activity2.startActivity(intent);
                activity2.overridePendingTransition(com.go.disney.disneycruise.R.anim.fade_in, R$anim.do_nothing);
                return;
            }
            if (this.voyageStateManager.isStateInVoyage() && !this.voyageStateManager.isStatePostVoyage() && this.networkConnectionHelper.isConnectedToShipNetwork() && (activity = this.visibleActivity) != null) {
                WorkManager.getInstance(activity).enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, OneTimeWorkRequest.Companion.from(RefreshManagerWorker.class));
            }
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null && userSwid.length() != 0 && isAtHomeExperienceActivity(activity2)) {
                UMNotificationSyncHelper uMNotificationSyncHelper = this.umNotificationSyncHelper;
                String userSwid2 = this.authenticationManager.getUserSwid();
                if (userSwid2 == null) {
                    userSwid2 = "";
                }
                uMNotificationSyncHelper.syncNotificationWithUMSubscriptionList(userSwid2);
            }
            if (this.networkConnectionHelper.isConnectedToShipNetwork() || !isAtHomeExperienceActivity(activity2) || isAtHomeMoreTabVisible(activity2)) {
                return;
            }
            BuildersKt.launch$default(this.ewcsScope, (CoroutineContext) null, (CoroutineStart) null, new AppLifecycleHandler$onAppForegrounded$1$2(this, null), 3, (Object) null);
        }
    }

    private final boolean shouldRedirectToOnboardExperience(Activity visibleActivity) {
        return ((visibleActivity instanceof ShipConnectActivity) || (visibleActivity instanceof AboutAppActivity)) && this.networkConnectionHelper.isConnectedToShipNetwork();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAppBackgrounded() {
        JobKt.cancelChildren$default(this.ewcsJob, (CancellationException) null, 1, (Object) null);
        Activity activity = this.visibleActivity;
        if (activity != 0) {
            BackgroundForegroundEventsActivity backgroundForegroundEventsActivity = activity instanceof BackgroundForegroundEventsActivity ? (BackgroundForegroundEventsActivity) activity : null;
            if (backgroundForegroundEventsActivity != null) {
                backgroundForegroundEventsActivity.onBackgrounded();
            }
            int batteryPercentage = getBatteryPercentage(activity);
            this.batteryFinalPercentage = batteryPercentage;
            if (batteryPercentage < this.batteryInitialPercentage) {
                this.performancePreferences.putBatteryUsagePerMinute(getBatteryUsagePerMinute());
            }
            if (isAtHomeExperienceActivity(activity)) {
                this.shouldUpdateUserAppLaunchCount = true;
            }
        }
    }

    private final void trackBatteryUsage() {
        float batteryUsagePerMinute = this.performancePreferences.getBatteryUsagePerMinute();
        if (batteryUsagePerMinute == 0.0f) {
            return;
        }
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(batteryUsagePerMinute)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        float f = Float.parseFloat(str);
        LogInstrumentation.d(TAG, "trackBatteryUsage with: " + f);
        this.performanceMetricsAnalytics.trackBatteryUsage(f);
        this.performancePreferences.clear();
        resetBatteryTrackValues();
    }

    private final int getBatteryPercentage(Context context) {
        Object systemService = context.getSystemService("batterymanager");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
        return ((BatteryManager) systemService).getIntProperty(4);
    }

    private final float getBatteryUsagePerMinute() {
        return (this.batteryInitialPercentage - this.batteryFinalPercentage) / (((System.currentTimeMillis() - this.batteryTrackStartTime) / 1000.0f) / 60);
    }

    private final void resetBatteryTrackValues() {
        this.batteryInitialPercentage = 0;
        this.batteryFinalPercentage = 0;
        this.batteryTrackStartTime = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAtHomeExperienceActivity(Activity activity) {
        return (activity instanceof AtHomeFoundationBaseActivity) || (activity instanceof AtHomeStackBaseActivity);
    }

    private final boolean isReservationListFragment(Activity activity) {
        if (activity instanceof DclFoundationAtHomeActivity) {
            return ((DclFoundationAtHomeActivity) activity).getSupportFragmentManager().findFragmentById(com.go.disney.disneycruise.R.id.fragment_container) instanceof ReservationListFragment;
        }
        return false;
    }

    private final boolean isAtHomeMoreTabVisible(Activity activity) {
        if (activity instanceof DclFoundationAtHomeActivity) {
            return ((DclFoundationAtHomeActivity) activity).getSupportFragmentManager().findFragmentById(com.go.disney.disneycruise.R.id.fragment_container) instanceof AtHomeMoreFragment;
        }
        return false;
    }

    private final void performPreferenceCenterTakeoverCheck() {
        if (this.atHomeConfigPreference.isInLowTrustMode()) {
            return;
        }
        this.shouldUpdateUserAppLaunchCount = false;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || !this.authenticationManager.isUserAuthenticated()) {
            return;
        }
        checkSubscriptionAndLaunchCount(userSwid);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.views.AppLifecycleHandler$checkSubscriptionAndLaunchCount$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppLifecycleHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.views.AppLifecycleHandler$checkSubscriptionAndLaunchCount$1", f = "AppLifecycleHandler.kt", i = {}, l = {C4Constants.HttpError.IM_A_TEAPOT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userSwid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userSwid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppLifecycleHandler.this.new AnonymousClass1(this.$userSwid, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1 appLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1 = new AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1(AppLifecycleHandler.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, appLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Collection collection = (Collection) obj;
                if (collection != null) {
                    boolean zIsRecommendationsAndOffersEnabled = UMUtils.INSTANCE.isRecommendationsAndOffersEnabled(collection);
                    AppLifecycleHandler.this.dclDataStorage.setUserAppLaunchCount(this.$userSwid);
                    if (!zIsRecommendationsAndOffersEnabled && AppLifecycleHandler.this.isLaunchCountEligibleForPrefCenterTakeover(this.$userSwid) && !AppLifecycleHandler.this.isPreferenceCenterTakeoverDisplayed(this.$userSwid)) {
                        AppLifecycleHandler appLifecycleHandler = AppLifecycleHandler.this;
                        if (appLifecycleHandler.isAtHomeExperienceActivity(appLifecycleHandler.visibleActivity)) {
                            AppLifecycleHandler.this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.IN_APP_MESSAGE_CONTEXT).trackAction("AtHomePromoMessageTrigger");
                            AppLifecycleHandler.this.dclDataStorage.setPrefCenterTakeoverDisplayed(this.$userSwid);
                        }
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } catch (Exception unused) {
                DLog.e("Exception calling UMManager fetchNotificationPreferencesByTag function", new Object[0]);
            }
        }
    }

    private final void checkSubscriptionAndLaunchCount(String userSwid) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(userSwid, null), 3, (Object) null);
    }

    private final void refreshAnalyticsVoyageData() {
        VoyageData.getInstance().refreshVoyageDay(new VoyageData.Callback() { // from class: com.disney.cruise.disneycruise.views.AppLifecycleHandler.refreshAnalyticsVoyageData.1
            @Override // com.disney.cruise.disneycruise.cache.VoyageData.Callback
            public void onExecutionFailure() {
            }

            @Override // com.disney.cruise.disneycruise.cache.VoyageData.Callback
            public void onExecutionSuccessful() {
                VoyageDayPort voyageDayPort = VoyageData.getInstance().getVoyageDayPort();
                if (voyageDayPort != null) {
                    voyageDayPort.voyageDay.setPortObject(voyageDayPort.port);
                    AppLifecycleHandler.this.dclOnBoardAnalyticsHelper.updateItineraryData(voyageDayPort.voyageDay.getDay(), voyageDayPort.port.getName(), voyageDayPort.voyageDay.getItineraryType());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLaunchCountEligibleForPrefCenterTakeover(String userSwid) {
        return this.dclDataStorage.getUserAppLaunchCount(userSwid) >= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPreferenceCenterTakeoverDisplayed(String userSwid) {
        return this.dclDataStorage.isPrefCenterTakeoverDisplayed(userSwid);
    }

    private final void updateAppMetricNetworkDataAttributes() {
        if (this.voyageStateManager.isStateInVoyage()) {
            this.onBoardMetricsAnalyticsHelper.setNetworkDataAttrs(this.networkConnectionHelper.getMacAddress(), StringsKt.replace$default(this.networkConnectionHelper.getSsid(), "\"", "", false, 4, (Object) null));
        } else {
            this.onBoardMetricsAnalyticsHelper.setNetworkDataAttrs("N/A", "N/A");
        }
    }

    private final void handlePostVoyage(final Activity activity) {
        RemindersManager.getInstance().cancelAllAlarms();
        LottieCompositionFactory.fromAsset(activity.getApplicationContext(), "ship_water_background_post_voyage.json").addListener(new LottieListener() { // from class: com.disney.cruise.disneycruise.views.AppLifecycleHandler$$ExternalSyntheticLambda0
            public final void onResult(Object obj) {
                AppLifecycleHandler.handlePostVoyage$lambda$9(activity, (LottieComposition) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePostVoyage$lambda$9(Activity activity, LottieComposition lottieComposition) {
        Intent intent = new Intent(activity, (Class<?>) SplashScreenActivity.class);
        Intent intent2 = new Intent(activity, (Class<?>) PostVoyageActivity.class);
        intent.setFlags(268468224);
        intent2.putExtra("level2Flag", true);
        activity.startActivities(new Intent[]{intent, intent2});
        activity.overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
    }

    private final void applyAtHomeAuthStatusBarIfNeeded(Activity activity) {
        if (AppStateManager.getInstance().getState() != AppVoyageState.PRE_VOYAGE) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 36) {
            activity.getWindow().setStatusBarContrastEnforced(false);
            activity.getWindow().setNavigationBarContrastEnforced(false);
        }
        if (isAtHomeAuthOrProfileActivity(activity)) {
            applyAtHomeLoginSystemBars(activity);
        } else if (usesPreVoyageBlueSystemBars(activity)) {
            SystemBarScrims.applyEdgeToEdgeSystemBarScrims(activity, ContextCompat.getColor(activity, com.go.disney.disneycruise.R.color.snowball_blue_dark), -16777216);
        }
    }

    private final void applyAtHomeLoginSystemBars(final Activity activity) {
        final int color = ContextCompat.getColor(activity, com.go.disney.disneycruise.R.color.white);
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().setStatusBarColor(color);
        if (Build.VERSION.SDK_INT >= 36) {
            SystemBarScrims.applyEdgeToEdgeSystemBarScrims(activity, color, -16777216);
            applyLoginTopInsetAsMargin(activity);
        } else {
            WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), true);
            WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView()).setAppearanceLightStatusBars(true);
            SystemBarScrims.applyBlackNavigationBarScrim(activity);
        }
        ViewCompat.requestApplyInsets(activity.getWindow().getDecorView());
        activity.getWindow().getDecorView().post(new Runnable() { // from class: com.disney.cruise.disneycruise.views.AppLifecycleHandler$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.reapplyAtHomeLoginSystemBars(activity, color);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reapplyAtHomeLoginSystemBars(Activity activity, int statusWhite) {
        activity.getWindow().setStatusBarColor(statusWhite);
        if (Build.VERSION.SDK_INT >= 36) {
            SystemBarScrims.applyEdgeToEdgeSystemBarScrims(activity, statusWhite, -16777216);
            applyLoginTopInsetAsMargin(activity);
        } else {
            WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), true);
            WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView()).setAppearanceLightStatusBars(true);
        }
        ViewCompat.requestApplyInsets(activity.getWindow().getDecorView());
    }

    private final void applyLoginTopInsetAsMargin(Activity activity) {
        View viewFindViewById;
        if (Build.VERSION.SDK_INT >= 36 && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.disney.cruise.disneycruise.views.AppLifecycleHandler$$ExternalSyntheticLambda4
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return AppLifecycleHandler.applyLoginTopInsetAsMargin$lambda$12(view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(viewFindViewById);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyLoginTopInsetAsMargin$lambda$12(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = insets.top;
            view.setLayoutParams(marginLayoutParams);
        }
        return windowInsetsCompat;
    }

    private final boolean usesPreVoyageBlueSystemBars(Activity activity) {
        return (activity instanceof LandingPageActivity) || (activity instanceof AboutAppActivity) || (activity instanceof UserProfileActivity);
    }

    private final boolean isAtHomeAuthOrProfileActivity(Activity activity) {
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt.contains$default(localClassName, "com.disney.id.android.lightbox.LightboxActivity", false, 2, (Object) null) || StringsKt.startsWith$default(localClassName, "com.disney.wdpro.profile_ui", false, 2, (Object) null);
    }
}
