package w00;

import android.app.Application;
import android.content.Context;
import com.couchbase.lite.CouchbaseLite;
import com.couchbase.lite.Database;
import com.couchbase.lite.Log;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class l0 extends dagger.android.support.d implements p0, ls.b, ProfileUIComponentProvider, po.b, j70.p, com.disney.wdpro.aligator.a, androidx.work.c.c {

    @Inject
    ep.b anrWatcher;

    @Inject
    a appStartUpEntities;

    @Inject
    bp.a appVersionUtils;
    private po.a commonsComponent;

    @Inject
    bl0.a<qm.n> crashHelper;
    private boolean databaseInitialized;

    @Inject
    bl0.a<ep.m> dbManager;
    private d0 dependencyInjector;

    @Inject
    ScheduledExecutorService executorService;

    @Inject
    bl0.a<js.j> experienceRepositoryLazy;
    private ls.a facilityUIComponent;

    @Inject
    tm.a lifecycleObserver;

    @Inject
    bl0.a<LiveConfigurations> liveConfigurations;
    private com.disney.wdpro.aligator.c navigator;
    private Locale originalDeviceLocale;
    private o0 parkLibComponent;

    @Inject
    bl0.a<a20.a> parkLibLaunchDarklyClientManager;

    @Inject
    y20.u parkLibSecretConfig;
    private ProfileComponent profileComponent;
    private boolean secondaryProcess;
    public boolean showSplashScreen = true;

    @Inject
    r60.a subscriptionListsManager;
    private j70.o supportComponent;

    @Inject
    bl0.a<qm.r> timeTracker;

    @Inject
    bl0.a<qm.s> timerTrackerConfig;

    @Inject
    androidx.work.c workerConfiguration;

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        jr.c.i(1, (jr.b) this.crashHelper.get());
        ((qm.r) this.timeTracker.get()).l((qm.s) this.timerTrackerConfig.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void K() {
        String strL = bp.x.l(this, getString(o6.settings_couchbase_logging_level_key), LogLevel.WARNING.toString());
        Log log = Database.log;
        log.getConsole().setDomains(LogDomain.ALL_DOMAINS);
        log.getConsole().setLevel(e20.m.parseLogLevel.apply(strL));
        Objects.toString(log.getConsole().getLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        CompletableFuture completableFutureAwaitIsSocketEnabled = ((LiveConfigurations) this.liveConfigurations.get()).awaitIsSocketEnabled();
        final ro.e eVar = ro.e.INSTANCE;
        Objects.requireNonNull(eVar);
        completableFutureAwaitIsSocketEnabled.thenAccept(new Consumer() { // from class: w00.j0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                eVar.g(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        ExperienceInfo.Config configuration = ((js.j) this.experienceRepositoryLazy.get()).getConfiguration();
        if (configuration != null) {
            ep.c.b.INSTANCE.l(this.appVersionUtils.b(configuration.getMinAppVersionForCBToMapAndroid(), false));
        }
    }

    public abstract String A();

    public Locale B() {
        return this.originalDeviceLocale;
    }

    public void C() {
        if (this.databaseInitialized) {
            return;
        }
        ((ep.m) this.dbManager.get()).h();
        this.databaseInitialized = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void E() {
        ec0.e.p(this);
        CouchbaseLite.init(this, H());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void F() {
        androidx.work.t0.l(getApplicationContext(), this.workerConfiguration);
    }

    public boolean G() {
        return this.databaseInitialized;
    }

    protected boolean H() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean I() {
        return getPackageName().equals(Application.getProcessName());
    }

    protected boolean J() {
        return this.secondaryProcess;
    }

    public void N() {
        this.executorService.execute(new Runnable() { // from class: w00.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.K();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context context) {
        this.originalDeviceLocale = context.getResources().getConfiguration().getLocales().get(0);
        super/*android.content.ContextWrapper*/.attachBaseContext(context);
    }

    @Override // w00.p0
    public synchronized o0 g() {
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

    public synchronized ls.a k() {
        try {
            if (this.facilityUIComponent == null) {
                this.facilityUIComponent = this.dependencyInjector.k();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.facilityUIComponent;
    }

    public void n(com.disney.wdpro.aligator.c cVar) {
        this.navigator = cVar;
    }

    public synchronized j70.o o() {
        try {
            if (this.supportComponent == null) {
                this.supportComponent = this.dependencyInjector.o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.supportComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        if (!I()) {
            this.secondaryProcess = true;
            E();
            return;
        }
        jr.c.p(this);
        CouchbaseLite.init(this, H());
        super/*cl0.c*/.onCreate();
        ep.z.INSTANCE.a(this, (qm.n) this.crashHelper.get());
        synchronized (this) {
            try {
                if (this.dependencyInjector == null) {
                    this.dependencyInjector = z();
                }
                this.dependencyInjector.e(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        ((a20.a) this.parkLibLaunchDarklyClientManager.get()).c(this);
        this.anrWatcher.e();
        this.executorService.execute(new Runnable() { // from class: w00.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M();
            }
        });
        this.executorService.execute(new Runnable() { // from class: w00.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D();
            }
        });
        this.executorService.execute(new Runnable() { // from class: w00.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.L();
            }
        });
        F();
        this.appStartUpEntities.a(this);
        String strL = bp.x.l(this, "LastViewedActivity", (String) null);
        String strL2 = bp.x.l(this, "ViewedActivityList", (String) null);
        if (strL != null) {
            if (strL2 != null && strL2.length() > 300) {
                strL2 = strL2.substring(strL2.length() - 300);
            }
            HashMap map = new HashMap();
            if (!strL.isEmpty()) {
                map.put("LastViewedActivity", strL);
            }
            if (!strL2.isEmpty()) {
                map.put("ViewedActivityList", strL2);
            }
            ((qm.n) this.crashHelper.get()).recordCustomEvent("AppCrashTracking", "AppAbnormalTermination", map);
        }
        bp.x.u(this, "ViewedActivityList");
        N();
        androidx.lifecycle.x0.k().getLifecycle().a(this.lifecycleObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTerminate() {
        this.anrWatcher.f();
        this.executorService.shutdown();
        super/*android.app.Application*/.onTerminate();
    }

    public androidx.work.c q() {
        return this.workerConfiguration;
    }

    public synchronized po.a s() {
        try {
            if (this.commonsComponent == null) {
                this.commonsComponent = this.dependencyInjector.s();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.commonsComponent;
    }

    public abstract d0 z();
}
