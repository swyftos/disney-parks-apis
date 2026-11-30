package com.disney.wdpro.park;

import android.app.Application;
import android.content.Context;
import com.couchbase.lite.CouchbaseLite;
import com.couchbase.lite.Database;
import com.couchbase.lite.Log;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class o0 extends dagger.android.support.b implements s0, com.disney.wdpro.facilityui.b, ProfileUIComponentProvider, com.disney.wdpro.commons.di.b, h70.p, com.disney.wdpro.aligator.a, androidx.work.c.c {

    @Inject
    com.disney.wdpro.dash.couchbase.b anrWatcher;

    @Inject
    a appStartUpEntities;

    @Inject
    com.disney.wdpro.commons.utils.a appVersionUtils;
    private com.disney.wdpro.commons.di.a commonsComponent;

    @Inject
    sk0.a<com.disney.wdpro.analytics.o> crashHelper;
    private boolean databaseInitialized;

    @Inject
    sk0.a<com.disney.wdpro.dash.couchbase.m> dbManager;
    private g0 dependencyInjector;

    @Inject
    ScheduledExecutorService executorService;

    @Inject
    sk0.a<yn.i> experienceRepositoryLazy;
    private com.disney.wdpro.facilityui.a facilityUIComponent;

    @Inject
    il.a lifecycleObserver;

    @Inject
    sk0.a<LiveConfigurations> liveConfigurations;
    private com.disney.wdpro.aligator.c navigator;
    private Locale originalDeviceLocale;
    private r0 parkLibComponent;

    @Inject
    sk0.a<com.disney.wdpro.park.feature_flags.a> parkLibLaunchDarklyClientManager;

    @Inject
    com.disney.wdpro.park.settings.u parkLibSecretConfig;
    private ProfileComponent profileComponent;
    private boolean secondaryProcess;
    public boolean showSplashScreen = true;

    @Inject
    com.disney.wdpro.ref_unify_messaging.manager.a subscriptionListsManager;
    private h70.o supportComponent;

    @Inject
    sk0.a<com.disney.wdpro.analytics.t> timeTracker;

    @Inject
    sk0.a<com.disney.wdpro.analytics.u> timerTrackerConfig;

    @Inject
    androidx.work.c workerConfiguration;

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        gn.c.l(1, (gn.b) this.crashHelper.get());
        ((com.disney.wdpro.analytics.t) this.timeTracker.get()).l((com.disney.wdpro.analytics.u) this.timerTrackerConfig.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void M() {
        String strL = com.disney.wdpro.commons.utils.x.l(this, getString(a7.settings_couchbase_logging_level_key), LogLevel.WARNING.toString());
        Log log = Database.log;
        log.getConsole().setDomains(LogDomain.ALL_DOMAINS);
        log.getConsole().setLevel(com.disney.wdpro.park.helpers.m.parseLogLevel.apply(strL));
        Objects.toString(log.getConsole().getLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        CompletableFuture completableFutureAwaitIsSocketEnabled = ((LiveConfigurations) this.liveConfigurations.get()).awaitIsSocketEnabled();
        final com.disney.wdpro.commons.httpClient.socket.e eVar = com.disney.wdpro.commons.httpClient.socket.e.INSTANCE;
        Objects.requireNonNull(eVar);
        completableFutureAwaitIsSocketEnabled.thenAccept(new Consumer() { // from class: com.disney.wdpro.park.n0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                eVar.g(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        ExperienceInfo.Config configuration = ((yn.i) this.experienceRepositoryLazy.get()).getConfiguration();
        if (configuration != null) {
            com.disney.wdpro.dash.couchbase.c.b.INSTANCE.l(this.appVersionUtils.b(configuration.getMinAppVersionForCBToMapAndroid(), false));
        }
    }

    public abstract g0 B();

    public abstract String C();

    public Locale D() {
        return this.originalDeviceLocale;
    }

    public void E() {
        if (this.databaseInitialized) {
            return;
        }
        ((com.disney.wdpro.dash.couchbase.m) this.dbManager.get()).i();
        this.databaseInitialized = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void G() {
        db0.e.p(this);
        CouchbaseLite.init(this, J());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void H() {
        androidx.work.t0.o(getApplicationContext(), this.workerConfiguration);
    }

    public boolean I() {
        return this.databaseInitialized;
    }

    protected boolean J() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean K() {
        return getPackageName().equals(Application.getProcessName());
    }

    protected boolean L() {
        return this.secondaryProcess;
    }

    public void P() {
        this.executorService.execute(new Runnable() { // from class: com.disney.wdpro.park.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context context) {
        this.originalDeviceLocale = context.getResources().getConfiguration().getLocales().get(0);
        super/*android.content.ContextWrapper*/.attachBaseContext(context);
    }

    @Override // com.disney.wdpro.park.s0
    public synchronized r0 g() {
        try {
            if (this.parkLibComponent == null) {
                this.parkLibComponent = this.dependencyInjector.g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.parkLibComponent;
    }

    public com.disney.wdpro.aligator.c getNavigator() {
        return this.navigator;
    }

    public synchronized ProfileComponent getProfileUiComponent() {
        try {
            if (this.profileComponent == null) {
                this.profileComponent = this.dependencyInjector.getProfileUiComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.profileComponent;
    }

    public synchronized com.disney.wdpro.facilityui.a m() {
        try {
            if (this.facilityUIComponent == null) {
                this.facilityUIComponent = this.dependencyInjector.m();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.facilityUIComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        if (!K()) {
            this.secondaryProcess = true;
            G();
            return;
        }
        gn.c.s(this);
        CouchbaseLite.init(this, J());
        super/*dagger.android.c*/.onCreate();
        com.disney.wdpro.dash.couchbase.x.INSTANCE.a(this, (com.disney.wdpro.analytics.o) this.crashHelper.get());
        synchronized (this) {
            try {
                if (this.dependencyInjector == null) {
                    this.dependencyInjector = B();
                }
                this.dependencyInjector.j(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        ((com.disney.wdpro.park.feature_flags.a) this.parkLibLaunchDarklyClientManager.get()).c(this);
        this.anrWatcher.e();
        this.executorService.execute(new Runnable() { // from class: com.disney.wdpro.park.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.O();
            }
        });
        this.executorService.execute(new Runnable() { // from class: com.disney.wdpro.park.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.F();
            }
        });
        this.executorService.execute(new Runnable() { // from class: com.disney.wdpro.park.l0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.N();
            }
        });
        H();
        this.appStartUpEntities.a(this);
        String strL = com.disney.wdpro.commons.utils.x.l(this, e0.LAST_ACTIVITY, (String) null);
        String strL2 = com.disney.wdpro.commons.utils.x.l(this, e0.ACTIVITIES_PATH, (String) null);
        if (strL != null) {
            if (strL2 != null && strL2.length() > 300) {
                strL2 = strL2.substring(strL2.length() - PaymentsConstants.ACTION_SCAN_CARD);
            }
            HashMap map = new HashMap();
            if (!strL.isEmpty()) {
                map.put(e0.LAST_ACTIVITY, strL);
            }
            if (!strL2.isEmpty()) {
                map.put(e0.ACTIVITIES_PATH, strL2);
            }
            ((com.disney.wdpro.analytics.o) this.crashHelper.get()).recordCustomEvent("AppCrashTracking", "AppAbnormalTermination", map);
        }
        com.disney.wdpro.commons.utils.x.u(this, e0.ACTIVITIES_PATH);
        P();
        androidx.lifecycle.x0.k().getLifecycle().a(this.lifecycleObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTerminate() {
        this.anrWatcher.f();
        this.executorService.shutdown();
        super/*android.app.Application*/.onTerminate();
    }

    public void p(com.disney.wdpro.aligator.c cVar) {
        this.navigator = cVar;
    }

    public synchronized h70.o q() {
        try {
            if (this.supportComponent == null) {
                this.supportComponent = this.dependencyInjector.q();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.supportComponent;
    }

    public androidx.work.c s() {
        return this.workerConfiguration;
    }

    public synchronized com.disney.wdpro.commons.di.a u() {
        try {
            if (this.commonsComponent == null) {
                this.commonsComponent = this.dependencyInjector.u();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.commonsComponent;
    }
}
