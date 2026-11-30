package com.disney.wdpro.park;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.View;
import com.adobe.marketing.mobile.Messaging;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.manager.RemoteConfigManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.analytics.AnalyticsUserSettings;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityVersionMonitor;
import com.disney.wdpro.profile_ui.ui.activities.base.SignInCancelListener;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.dialog.Banner;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class e0 implements Application.ActivityLifecycleCallbacks {
    public static final String ACTIVITIES_PATH = "ViewedActivityList";
    private static final String ANALYTICS_BACKGROUND_ACTION = "Background";
    public static final String ANALYTICS_BATTERY_LEVEL_ACTION = "BatteryLevel";
    private static final String ANALYTICS_FOREGROUND_ACTION = "Foreground";
    private static final String ANALYTICS_LINK_CATEGORY_MAP_VALUE = "Lifetime";
    public static final String ANALYTICS_LOW_BATTERY_MAP_KEY = "lowbattery";
    public static final String APPTENTIVE_ACTIVITIES_PATH = "apptentive.com.android";
    private static final int BATTERY_ANALYTICS_INTERVAL = 90000;
    public static final String LAST_ACTIVITY = "LastViewedActivity";
    private static final AtomicInteger activityCounter = new AtomicInteger();
    private static final AtomicBoolean isForegroundTracked = new AtomicBoolean(false);
    private static final AtomicBoolean isLaunchActivity = new AtomicBoolean(true);
    private final im0.a<com.disney.wdpro.analytics.a> abTestingHelper;
    private final im0.a<m60.a> analyticsCacheUiPreference;
    private final im0.a<com.disney.wdpro.analytics.k> analyticsHelper;
    private final im0.a<com.disney.wdpro.park.monitor.a> analyticsUserSettingsTracker;
    private final im0.a<com.disney.wdpro.park.analytics.f> analyticsUtil;
    private final im0.a<com.disney.wdpro.dash.couchbase.d> appLifecycleState;
    private final im0.a<AuthenticationManager> authenticationManager;
    private Object authenticatorListener;
    private final im0.a<com.disney.wdpro.park.braze.c> brazeHelper;
    private im0.a<Bus> bus;
    private final im0.a<com.disney.wdpro.park.contentsquare.c> contentSquareSdk;
    private final im0.a<com.disney.wdpro.analytics.o> crashHelper;
    private final im0.a<com.disney.wdpro.dash.couchbase.m> dbManager;
    private final im0.a<com.disney.wdpro.park.deeplink.s> deepLinkDispatcher;
    Set<Class<? extends Activity>> edgeToEdgeExcludedActivities;
    Set<Class<? extends Activity>> edgeToEdgeIncludeActivities;
    Set<Class<? extends Activity>> edgeToEdgeSetExcludedActivities;
    private final im0.a<com.disney.wdpro.park.helpers.d> eventWatcherHelper;
    private final im0.a<com.disney.wdpro.park.finder.b> finderConfiguration;
    private WeakReference<Activity> foundationTabHostRef;
    private final im0.a<IdentityVersionMonitor> identityVersionMonitor;
    private final im0.a<com.disney.wdpro.park.monitor.f> locationUpdateDelegate;
    private final im0.a<com.disney.wdpro.support.bottombar.i0> navigationBarStrategy;
    private final im0.a<com.disney.wdpro.commons.n> parkAppConfiguration;
    private final im0.a<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtil;
    private final im0.a<PowerManager> powerManager;
    private final im0.a<ProfileConfiguration> profileConfiguration;
    private final im0.a<com.disney.wdpro.park.monitor.n> reachabilityHelper;
    private final im0.a<RemoteConfigManager> remoteConfigManager;
    private ExecutorService replicationExecutor;
    private ScheduledExecutorService scheduledExecutorService;
    private final Provider<ScheduledExecutorService> scheduledExecutorServiceProvider;
    private final im0.a<com.disney.wdpro.commons.v> takeOverManager;

    class a implements StickyEventListener {
        final /* synthetic */ Activity val$activity;

        a(Activity activity) {
            this.val$activity = activity;
        }

        @Subscribe
        public void a(m40.a.C0040a c0040a) {
            SignInCancelListener signInCancelListener = this.val$activity;
            IntentNavigationEntry intentNavigationEntryM = signInCancelListener instanceof SignInCancelListener ? (IntentNavigationEntry) signInCancelListener.getCancelSignInNavigation() : null;
            if (intentNavigationEntryM == null) {
                intentNavigationEntryM = new IntentNavigationEntry.b(new Intent(this.val$activity, (Class<?>) FinderActivity.class)).o().q().m();
            }
            if (this.val$activity instanceof bn.b) {
                this.val$activity.navigate("LOG_IN", ((ProfileConfiguration) e0.this.profileConfiguration.get()).getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this.val$activity).withCancelNavigationEntry(intentNavigationEntryM).withAnimations(new com.disney.wdpro.support.anim.f()).build());
            }
        }

        public String getStickyListenerId() {
            return m40.a.SIGN_IN_STICKY_EVENT;
        }
    }

    @Inject
    public e0(im0.a<com.disney.wdpro.analytics.k> aVar, im0.a<Bus> aVar2, im0.a<com.disney.wdpro.analytics.o> aVar3, im0.a<com.disney.wdpro.park.finder.b> aVar4, im0.a<com.disney.wdpro.analytics.a> aVar5, im0.a<com.disney.wdpro.commons.v> aVar6, im0.a<com.disney.wdpro.dash.couchbase.m> aVar7, im0.a<com.disney.wdpro.park.monitor.n> aVar8, im0.a<RemoteConfigManager> aVar9, im0.a<com.disney.wdpro.commons.n> aVar10, im0.a<ProfileConfiguration> aVar11, im0.a<m60.a> aVar12, im0.a<com.disney.wdpro.park.deeplink.s> aVar13, im0.a<com.disney.wdpro.dash.couchbase.t> aVar14, im0.a<com.disney.wdpro.dash.couchbase.d> aVar15, Provider<ScheduledExecutorService> provider, im0.a<com.disney.wdpro.park.monitor.f> aVar16, im0.a<com.disney.wdpro.park.braze.c> aVar17, im0.a<AuthenticationManager> aVar18, im0.a<com.disney.wdpro.park.analytics.f> aVar19, im0.a<com.disney.wdpro.park.monitor.a> aVar20, im0.a<com.disney.wdpro.park.helpers.d> aVar21, im0.a<PowerManager> aVar22, @Named("ExcludedActivities") Set<Class<? extends Activity>> set, @Named("ExcludedSetEdgeToEdgeActivities") Set<Class<? extends Activity>> set2, im0.a<com.disney.wdpro.support.bottombar.i0> aVar23, @Named("replicationExecutor") ExecutorService executorService, im0.a<IdentityVersionMonitor> aVar24, im0.a<com.disney.wdpro.park.contentsquare.c> aVar25) {
        this.analyticsHelper = aVar;
        this.bus = aVar2;
        this.crashHelper = aVar3;
        this.finderConfiguration = aVar4;
        this.parkAppConfiguration = aVar10;
        this.profileConfiguration = aVar11;
        this.abTestingHelper = aVar5;
        this.takeOverManager = aVar6;
        this.dbManager = aVar7;
        this.reachabilityHelper = aVar8;
        this.remoteConfigManager = aVar9;
        this.analyticsCacheUiPreference = aVar12;
        this.deepLinkDispatcher = aVar13;
        this.performanceTrackingUtil = aVar14;
        this.appLifecycleState = aVar15;
        this.scheduledExecutorServiceProvider = provider;
        this.locationUpdateDelegate = aVar16;
        this.brazeHelper = aVar17;
        this.authenticationManager = aVar18;
        this.analyticsUtil = aVar19;
        this.analyticsUserSettingsTracker = aVar20;
        this.eventWatcherHelper = aVar21;
        this.powerManager = aVar22;
        this.edgeToEdgeExcludedActivities = set;
        this.edgeToEdgeSetExcludedActivities = set2;
        this.navigationBarStrategy = aVar23;
        this.replicationExecutor = executorService;
        this.identityVersionMonitor = aVar24;
        this.contentSquareSdk = aVar25;
    }

    private void A() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.scheduledExecutorServiceProvider.get();
        this.scheduledExecutorService = scheduledExecutorService;
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.park.z
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        scheduledExecutorService.schedule(runnable, 0L, timeUnit);
        this.scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: com.disney.wdpro.park.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r();
            }
        }, 90000L, 90000L, timeUnit);
    }

    private void B() {
        this.scheduledExecutorService.shutdown();
    }

    private void C(Activity activity, androidx.lifecycle.u.a aVar) {
        String str;
        String simpleName = activity.getClass().getSimpleName();
        if (aVar == androidx.lifecycle.u.a.ON_RESUME) {
            String strL = com.disney.wdpro.commons.utils.x.l(activity, ACTIVITIES_PATH, (String) null);
            if (strL == null) {
                str = simpleName;
            } else {
                str = strL + ", " + simpleName;
            }
            com.disney.wdpro.commons.utils.x.s(activity, LAST_ACTIVITY, simpleName);
            com.disney.wdpro.commons.utils.x.s(activity, ACTIVITIES_PATH, str);
        }
        if (aVar == androidx.lifecycle.u.a.ON_STOP) {
            com.disney.wdpro.commons.utils.x.u(activity, LAST_ACTIVITY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i(Activity activity) {
        Context applicationContext = activity.getApplicationContext();
        ((com.disney.wdpro.analytics.o) this.crashHelper.get()).setAttribute("conversationID", ((o0) applicationContext).I());
        if (((AuthenticationManager) this.authenticationManager.get()).isUserAuthenticated()) {
            ((com.disney.wdpro.analytics.o) this.crashHelper.get()).setAttribute(ExperienceConstants.SWID, ((AuthenticationManager) this.authenticationManager.get()).getUserSwid());
        } else {
            ((com.disney.wdpro.analytics.o) this.crashHelper.get()).removeAttribute(ExperienceConstants.SWID);
        }
        PowerManager powerManager = (PowerManager) applicationContext.getSystemService("power");
        ((com.disney.wdpro.analytics.o) this.crashHelper.get()).setAttribute("isIgnoringBatteryOptimizations", String.valueOf(powerManager != null && powerManager.isIgnoringBatteryOptimizations(applicationContext.getPackageName())));
    }

    private boolean j(Activity activity) {
        return activity.getClass().getName().startsWith(APPTENTIVE_ACTIVITIES_PATH);
    }

    private boolean k(Activity activity) {
        return ((o0) activity.getApplication()).O();
    }

    private boolean l(Activity activity) {
        if (activity instanceof com.disney.wdpro.support.activities.f) {
            return ((com.disney.wdpro.support.activities.f) activity).getType() == com.disney.wdpro.aligator.d.FOUNDATION;
        }
        return activity instanceof com.disney.wdpro.support.activities.b;
    }

    private boolean m(Activity activity) {
        return l(activity) && (((com.disney.wdpro.support.bottombar.i0) this.navigationBarStrategy.get()).getType() == com.disney.wdpro.support.bottombar.i0.a.TRIP_EXPLORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        try {
            ((com.disney.wdpro.dash.couchbase.m) this.dbManager.get()).i();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        try {
            ((com.disney.wdpro.dash.couchbase.m) this.dbManager.get()).j();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        ((com.disney.wdpro.analytics.k) this.analyticsHelper.get()).q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        ((com.disney.wdpro.dash.couchbase.t) this.performanceTrackingUtil.get()).A(isLaunchActivity.compareAndSet(true, false) ? com.disney.wdpro.dash.couchbase.s.APP_LAUNCH : com.disney.wdpro.dash.couchbase.s.FOREGROUNDING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        ((com.disney.wdpro.dash.couchbase.t) this.performanceTrackingUtil.get()).A(com.disney.wdpro.dash.couchbase.s.FOREGROUNDED);
        x();
    }

    private void s() {
        ((com.disney.wdpro.dash.couchbase.d) this.appLifecycleState.get()).c();
        ((com.disney.wdpro.analytics.o) this.crashHelper.get()).removeAttribute("isAppInForeground");
    }

    private void t() {
        ((com.disney.wdpro.dash.couchbase.d) this.appLifecycleState.get()).b();
        ((com.disney.wdpro.analytics.o) this.crashHelper.get()).setAttribute("isAppInForeground", String.valueOf(true));
    }

    private void u(Activity activity) {
        Account[] accountsByType = AccountManager.get(activity.getApplicationContext()).getAccountsByType(((com.disney.wdpro.park.finder.b) this.finderConfiguration.get()).a());
        if (accountsByType.length > 0) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", true);
            bundle.putBoolean("expedited", true);
            ContentResolver.requestSync(accountsByType[0], ((com.disney.wdpro.park.finder.b) this.finderConfiguration.get()).c(), bundle);
        }
    }

    private void v() {
        View viewFindViewById;
        if (((com.disney.wdpro.support.bottombar.i0) this.navigationBarStrategy.get()).getType() != com.disney.wdpro.support.bottombar.i0.a.LEGACY) {
            return;
        }
        WeakReference<Activity> weakReference = this.foundationTabHostRef;
        Activity activity = weakReference != null ? weakReference.get() : null;
        if (activity == null || activity.isDestroyed() || activity.isFinishing() || (viewFindViewById = activity.findViewById(v6.tabContainer)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
        viewFindViewById.setAlpha(1.0f);
        viewFindViewById.setTranslationY(ActionSheetAnimator.FINAL_POSITION_ZERO);
    }

    private void w() {
        new Thread(new Runnable() { // from class: com.disney.wdpro.park.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p();
            }
        }).start();
    }

    private void x() {
        ((com.disney.wdpro.park.monitor.f) this.locationUpdateDelegate.get()).c();
    }

    private boolean y(final Activity activity) {
        return !(this.edgeToEdgeExcludedActivities.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.park.c0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Class) obj).isInstance(activity);
            }
        }) || j(activity));
    }

    private boolean z(final Activity activity) {
        return !(this.edgeToEdgeSetExcludedActivities.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.park.b0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Class) obj).isInstance(activity);
            }
        }) || j(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (z(activity)) {
            com.disney.wdpro.commons.utils.k.f(activity);
        }
        if (y(activity)) {
            com.disney.wdpro.commons.utils.k.c(activity, !m(activity));
        }
        activity.getClass();
        if (l(activity)) {
            this.foundationTabHostRef = new WeakReference<>(activity);
        }
        ((com.disney.wdpro.analytics.a) this.abTestingHelper.get()).init(((com.disney.wdpro.commons.n) this.parkAppConfiguration.get()).j());
        i(activity);
        ((com.disney.wdpro.analytics.k) this.analyticsHelper.get()).g(activity.getApplication());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        WeakReference<Activity> weakReference = this.foundationTabHostRef;
        if (weakReference == null || weakReference.get() != activity) {
            return;
        }
        this.foundationTabHostRef = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        ((com.disney.wdpro.analytics.k) this.analyticsHelper.get()).k();
        ((com.disney.wdpro.park.monitor.n) this.reachabilityHelper.get()).d();
        if (this.authenticatorListener != null) {
            ((Bus) this.bus.get()).unregister(this.authenticatorListener);
            this.authenticatorListener = null;
        }
        Banner.dismissCurrentBanner();
        ((com.disney.wdpro.commons.v) this.takeOverManager.get()).a(activity);
        if (activityCounter.get() == 1) {
            s();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        v();
        C(activity, androidx.lifecycle.u.a.ON_RESUME);
        if (((AuthenticationManager) this.authenticationManager.get()).isUserAuthenticated()) {
            ((com.disney.wdpro.park.contentsquare.c) this.contentSquareSdk.get()).b(ExperienceConstants.SWID, ((AuthenticationManager) this.authenticationManager.get()).getUserSwid());
        }
        AnalyticsUserSettings analyticsUserSettings = ((com.disney.wdpro.park.monitor.a) this.analyticsUserSettingsTracker.get()).getAnalyticsUserSettings();
        AnalyticsUserSettings analyticsUserSettingsM = ((com.disney.wdpro.park.analytics.f) this.analyticsUtil.get()).m();
        if (analyticsUserSettings != null && !analyticsUserSettings.equals(analyticsUserSettingsM)) {
            ((com.disney.wdpro.park.analytics.f) this.analyticsUtil.get()).y(analyticsUserSettingsM);
        }
        ((com.disney.wdpro.analytics.k) this.analyticsHelper.get()).g(activity.getApplication());
        boolean zK = k(activity);
        ((com.disney.wdpro.park.helpers.d) this.eventWatcherHelper.get()).f();
        if (!(activity instanceof SplashActivity)) {
            ((IdentityVersionMonitor) this.identityVersionMonitor.get()).startMonitoring(activity);
        }
        if (!isForegroundTracked.getAndSet(true)) {
            ((m60.a) this.analyticsCacheUiPreference.get()).d();
            ((com.disney.wdpro.analytics.k) this.analyticsHelper.get()).e(ANALYTICS_BATTERY_LEVEL_ACTION, new Map.Entry[]{com.google.common.collect.t1.m(ANALYTICS_LOW_BATTERY_MAP_KEY, ((PowerManager) this.powerManager.get()).isPowerSaveMode() ? "1" : "0")});
            ((com.disney.wdpro.analytics.k) this.analyticsHelper.get()).e(ANALYTICS_FOREGROUND_ACTION, new Map.Entry[]{com.google.common.collect.t1.m("link.category", ANALYTICS_LINK_CATEGORY_MAP_VALUE)});
            if (zK) {
                this.replicationExecutor.execute(new Runnable() { // from class: com.disney.wdpro.park.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.n();
                    }
                });
            }
            ((RemoteConfigManager) this.remoteConfigManager.get()).fetchConfiguration();
            Messaging.l();
        }
        AtomicInteger atomicInteger = activityCounter;
        if (atomicInteger.get() != 1) {
            t();
        }
        if (zK) {
            u(activity);
        }
        ((com.disney.wdpro.park.monitor.n) this.reachabilityHelper.get()).b(activity, atomicInteger.get());
        this.authenticatorListener = new a(activity);
        ((Bus) this.bus.get()).register(this.authenticatorListener);
        ((com.disney.wdpro.commons.v) this.takeOverManager.get()).b(activity);
        ((com.disney.wdpro.park.deeplink.s) this.deepLinkDispatcher.get()).p(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activityCounter.incrementAndGet() == 1) {
            ((com.disney.wdpro.park.monitor.n) this.reachabilityHelper.get()).g(true);
            A();
            x();
            ((com.disney.wdpro.park.braze.c) this.brazeHelper.get()).g();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activityCounter.decrementAndGet() == 0) {
            C(activity, androidx.lifecycle.u.a.ON_STOP);
            ((com.disney.wdpro.analytics.k) this.analyticsHelper.get()).e(ANALYTICS_BACKGROUND_ACTION, new Map.Entry[]{com.google.common.collect.t1.m("link.category", ANALYTICS_LINK_CATEGORY_MAP_VALUE)});
            isForegroundTracked.set(false);
            ((com.disney.wdpro.analytics.o) this.crashHelper.get()).trackTimedActionsFlagAsBackgrounded();
            if (k(activity)) {
                this.replicationExecutor.execute(new Runnable() { // from class: com.disney.wdpro.park.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.o();
                    }
                });
            }
            B();
        }
        w();
    }
}
