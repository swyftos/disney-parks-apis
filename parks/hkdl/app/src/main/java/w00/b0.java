package w00;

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
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.analytics.AnalyticsUserSettings;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityVersionMonitor;
import com.disney.wdpro.profile_ui.ui.activities.base.SignInCancelListener;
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

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
public class b0 implements Application.ActivityLifecycleCallbacks {
    private static final AtomicInteger activityCounter = new AtomicInteger();
    private static final AtomicBoolean isForegroundTracked = new AtomicBoolean(false);
    private static final AtomicBoolean isLaunchActivity = new AtomicBoolean(true);
    private final bl0.a<qm.a> abTestingHelper;
    private final bl0.a<o60.a> analyticsCacheUiPreference;
    private final bl0.a<qm.j> analyticsHelper;
    private final bl0.a<o20.a> analyticsUserSettingsTracker;
    private final bl0.a<com.disney.wdpro.park.analytics.f> analyticsUtil;
    private final bl0.a<ep.d> appLifecycleState;
    private final bl0.a<AuthenticationManager> authenticationManager;
    private Object authenticatorListener;
    private final bl0.a<c10.c> brazeHelper;
    private bl0.a<Bus> bus;
    private final bl0.a<h10.c> contentSquareSdk;
    private final bl0.a<qm.n> crashHelper;
    private final bl0.a<ep.m> dbManager;
    private final bl0.a<v10.s> deepLinkDispatcher;
    Set<Class<? extends Activity>> edgeToEdgeExcludedActivities;
    Set<Class<? extends Activity>> edgeToEdgeSetExcludedActivities;
    private final bl0.a<e20.d> eventWatcherHelper;
    private final bl0.a<b20.b> finderConfiguration;
    private WeakReference<Activity> foundationTabHostRef;
    private final bl0.a<IdentityVersionMonitor> identityVersionMonitor;
    private final bl0.a<o20.f> locationUpdateDelegate;
    private final bl0.a<s70.i0> navigationBarStrategy;
    private final bl0.a<com.disney.wdpro.commons.n> parkAppConfiguration;
    private final bl0.a<ep.v> performanceTrackingUtil;
    private final bl0.a<PowerManager> powerManager;
    private final bl0.a<ProfileConfiguration> profileConfiguration;
    private final bl0.a<o20.k> reachabilityHelper;
    private final bl0.a<RemoteConfigManager> remoteConfigManager;
    private ExecutorService replicationExecutor;
    private ScheduledExecutorService scheduledExecutorService;
    private final Provider<ScheduledExecutorService> scheduledExecutorServiceProvider;
    private final bl0.a<com.disney.wdpro.commons.v> takeOverManager;

    class a implements i70.a {
        final /* synthetic */ Activity val$activity;

        a(Activity activity) {
            this.val$activity = activity;
        }

        @Subscribe
        public void displaySignIn(g20.a.C0042a c0042a) {
            SignInCancelListener signInCancelListener = this.val$activity;
            IntentNavigationEntry intentNavigationEntryM = signInCancelListener instanceof SignInCancelListener ? (IntentNavigationEntry) signInCancelListener.getCancelSignInNavigation() : null;
            if (intentNavigationEntryM == null) {
                intentNavigationEntryM = new IntentNavigationEntry.b(new Intent(this.val$activity, (Class<?>) FinderActivity.class)).n().p().m();
            }
            if (this.val$activity instanceof vo.b) {
                this.val$activity.navigate("LOG_IN", ((ProfileConfiguration) b0.this.profileConfiguration.get()).getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this.val$activity).withCancelNavigationEntry(intentNavigationEntryM).withAnimations(new p70.d()).build());
            }
        }

        public String getStickyListenerId() {
            return "com.disney.wdpro.httpclient.authentication.signInEvent";
        }
    }

    @Inject
    public b0(bl0.a<qm.j> aVar, bl0.a<Bus> aVar2, bl0.a<qm.n> aVar3, bl0.a<b20.b> aVar4, bl0.a<qm.a> aVar5, bl0.a<com.disney.wdpro.commons.v> aVar6, bl0.a<ep.m> aVar7, bl0.a<o20.k> aVar8, bl0.a<RemoteConfigManager> aVar9, bl0.a<com.disney.wdpro.commons.n> aVar10, bl0.a<ProfileConfiguration> aVar11, bl0.a<o60.a> aVar12, bl0.a<v10.s> aVar13, bl0.a<ep.v> aVar14, bl0.a<ep.d> aVar15, Provider<ScheduledExecutorService> provider, bl0.a<o20.f> aVar16, bl0.a<c10.c> aVar17, bl0.a<AuthenticationManager> aVar18, bl0.a<com.disney.wdpro.park.analytics.f> aVar19, bl0.a<o20.a> aVar20, bl0.a<e20.d> aVar21, bl0.a<PowerManager> aVar22, @Named("ExcludedActivities") Set<Class<? extends Activity>> set, @Named("ExcludedSetEdgeToEdgeActivities") Set<Class<? extends Activity>> set2, bl0.a<s70.i0> aVar23, @Named("replicationExecutor") ExecutorService executorService, bl0.a<IdentityVersionMonitor> aVar24, bl0.a<h10.c> aVar25) {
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
        Runnable runnable = new Runnable() { // from class: w00.w
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        scheduledExecutorService.schedule(runnable, 0L, timeUnit);
        this.scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: w00.x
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
            String strL = bp.x.l(activity, "ViewedActivityList", (String) null);
            if (strL == null) {
                str = simpleName;
            } else {
                str = strL + ", " + simpleName;
            }
            bp.x.s(activity, "LastViewedActivity", simpleName);
            bp.x.s(activity, "ViewedActivityList", str);
        }
        if (aVar == androidx.lifecycle.u.a.ON_STOP) {
            bp.x.u(activity, "LastViewedActivity");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i(Activity activity) {
        Context applicationContext = activity.getApplicationContext();
        ((qm.n) this.crashHelper.get()).setAttribute("conversationID", ((l0) applicationContext).A());
        if (((AuthenticationManager) this.authenticationManager.get()).isUserAuthenticated()) {
            ((qm.n) this.crashHelper.get()).setAttribute("swid", ((AuthenticationManager) this.authenticationManager.get()).getUserSwid());
        } else {
            ((qm.n) this.crashHelper.get()).removeAttribute("swid");
        }
        PowerManager powerManager = (PowerManager) applicationContext.getSystemService("power");
        ((qm.n) this.crashHelper.get()).setAttribute("isIgnoringBatteryOptimizations", String.valueOf(powerManager != null && powerManager.isIgnoringBatteryOptimizations(applicationContext.getPackageName())));
    }

    private boolean j(Activity activity) {
        return activity.getClass().getName().startsWith("apptentive.com.android");
    }

    private boolean k(Activity activity) {
        return ((l0) activity.getApplication()).G();
    }

    private boolean l(Activity activity) {
        if (activity instanceof com.disney.wdpro.support.activities.f) {
            return ((com.disney.wdpro.support.activities.f) activity).getType() == com.disney.wdpro.aligator.d.FOUNDATION;
        }
        return activity instanceof com.disney.wdpro.support.activities.b;
    }

    private boolean m(Activity activity) {
        return l(activity) && (((s70.i0) this.navigationBarStrategy.get()).getType() == s70.i0.a.TRIP_EXPLORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        try {
            ((ep.m) this.dbManager.get()).h();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        try {
            ((ep.m) this.dbManager.get()).i();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        ((qm.j) this.analyticsHelper.get()).n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        ((ep.v) this.performanceTrackingUtil.get()).A(isLaunchActivity.compareAndSet(true, false) ? ep.u.APP_LAUNCH : ep.u.FOREGROUNDING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        ((ep.v) this.performanceTrackingUtil.get()).A(ep.u.FOREGROUNDED);
        x();
    }

    private void s() {
        ((ep.d) this.appLifecycleState.get()).c();
        ((qm.n) this.crashHelper.get()).removeAttribute("isAppInForeground");
    }

    private void t() {
        ((ep.d) this.appLifecycleState.get()).b();
        ((qm.n) this.crashHelper.get()).setAttribute("isAppInForeground", String.valueOf(true));
    }

    private void u(Activity activity) {
        Account[] accountsByType = AccountManager.get(activity.getApplicationContext()).getAccountsByType(((b20.b) this.finderConfiguration.get()).a());
        if (accountsByType.length > 0) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", true);
            bundle.putBoolean("expedited", true);
            ContentResolver.requestSync(accountsByType[0], ((b20.b) this.finderConfiguration.get()).c(), bundle);
        }
    }

    private void v() {
        View viewFindViewById;
        if (((s70.i0) this.navigationBarStrategy.get()).getType() != s70.i0.a.LEGACY) {
            return;
        }
        WeakReference<Activity> weakReference = this.foundationTabHostRef;
        Activity activity = weakReference != null ? weakReference.get() : null;
        if (activity == null || activity.isDestroyed() || activity.isFinishing() || (viewFindViewById = activity.findViewById(k6.tabContainer)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
        viewFindViewById.setAlpha(1.0f);
        viewFindViewById.setTranslationY(0.0f);
    }

    private void w() {
        new Thread(new Runnable() { // from class: w00.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p();
            }
        }).start();
    }

    private void x() {
        ((o20.f) this.locationUpdateDelegate.get()).c();
    }

    private boolean y(final Activity activity) {
        return !(this.edgeToEdgeExcludedActivities.stream().anyMatch(new Predicate() { // from class: w00.z
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Class) obj).isInstance(activity);
            }
        }) || j(activity));
    }

    private boolean z(final Activity activity) {
        return !(this.edgeToEdgeSetExcludedActivities.stream().anyMatch(new Predicate() { // from class: w00.y
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Class) obj).isInstance(activity);
            }
        }) || j(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (z(activity)) {
            bp.k.g(activity);
        }
        if (y(activity)) {
            bp.k.d(activity, !m(activity));
        }
        activity.getClass();
        if (l(activity)) {
            this.foundationTabHostRef = new WeakReference<>(activity);
        }
        ((qm.a) this.abTestingHelper.get()).a(((com.disney.wdpro.commons.n) this.parkAppConfiguration.get()).j());
        i(activity);
        ((qm.j) this.analyticsHelper.get()).f(activity.getApplication());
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
        ((qm.j) this.analyticsHelper.get()).i();
        ((o20.k) this.reachabilityHelper.get()).c();
        if (this.authenticatorListener != null) {
            ((Bus) this.bus.get()).unregister(this.authenticatorListener);
            this.authenticatorListener = null;
        }
        com.disney.wdpro.support.dialog.c.e();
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
            ((h10.c) this.contentSquareSdk.get()).b("swid", ((AuthenticationManager) this.authenticationManager.get()).getUserSwid());
        }
        AnalyticsUserSettings analyticsUserSettings = ((o20.a) this.analyticsUserSettingsTracker.get()).getAnalyticsUserSettings();
        AnalyticsUserSettings analyticsUserSettingsO = ((com.disney.wdpro.park.analytics.f) this.analyticsUtil.get()).o();
        if (analyticsUserSettings != null && !analyticsUserSettings.equals(analyticsUserSettingsO)) {
            ((com.disney.wdpro.park.analytics.f) this.analyticsUtil.get()).A(analyticsUserSettingsO);
        }
        ((qm.j) this.analyticsHelper.get()).f(activity.getApplication());
        boolean zK = k(activity);
        ((e20.d) this.eventWatcherHelper.get()).f();
        if (!(activity instanceof SplashActivity)) {
            ((IdentityVersionMonitor) this.identityVersionMonitor.get()).startMonitoring(activity);
        }
        if (!isForegroundTracked.getAndSet(true)) {
            ((o60.a) this.analyticsCacheUiPreference.get()).d();
            ((qm.j) this.analyticsHelper.get()).e("BatteryLevel", new Map.Entry[]{com.google.common.collect.v0.k("lowbattery", ((PowerManager) this.powerManager.get()).isPowerSaveMode() ? "1" : "0")});
            ((qm.j) this.analyticsHelper.get()).e("Foreground", new Map.Entry[]{com.google.common.collect.v0.k(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "Lifetime")});
            if (zK) {
                this.replicationExecutor.execute(new Runnable() { // from class: w00.u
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
        ((o20.k) this.reachabilityHelper.get()).b(activity, atomicInteger.get());
        this.authenticatorListener = new a(activity);
        ((Bus) this.bus.get()).register(this.authenticatorListener);
        ((com.disney.wdpro.commons.v) this.takeOverManager.get()).b(activity);
        ((v10.s) this.deepLinkDispatcher.get()).p(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activityCounter.incrementAndGet() == 1) {
            ((o20.k) this.reachabilityHelper.get()).f(true);
            A();
            x();
            ((c10.c) this.brazeHelper.get()).g();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activityCounter.decrementAndGet() == 0) {
            C(activity, androidx.lifecycle.u.a.ON_STOP);
            ((qm.j) this.analyticsHelper.get()).e("Background", new Map.Entry[]{com.google.common.collect.v0.k(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "Lifetime")});
            isForegroundTracked.set(false);
            ((qm.n) this.crashHelper.get()).trackTimedActionsFlagAsBackgrounded();
            if (k(activity)) {
                this.replicationExecutor.execute(new Runnable() { // from class: w00.v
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
