package com.disney.wdpro.park.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.park.tutorial.TutorialActivity;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import m10.z0;
import w00.k6;
import w00.l0;
import w00.m6;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class FinderActivity extends com.disney.wdpro.commons.d implements v10.x, com.disney.wdpro.support.activities.b, q80.l, ht.g.a, x80.a {

    @Inject
    public com.disney.wdpro.commons.monitor.d analyticsTimeTracker;

    @Inject
    public com.google.common.base.m<w00.b> autoLoginHandlerOptional;

    @Inject
    public c10.c brazeHelper;

    @Inject
    public bl0.a<ep.m> dbManager;

    @Inject
    public ep.h ddAnimationUtils;

    @Inject
    public v10.s deepLinkDispatcher;

    @Inject
    @Named("locationSettingsDefault")
    public q80.m defaultLocationSettings;

    @Inject
    public so.a disneyLocale;
    private ExecutorService executorService;

    @Inject
    public js.j experienceRepository;

    @Inject
    public b20.b finderConfiguration;

    @Inject
    public bl0.a<v10.y> finderDeepLinkHandler;

    @Inject
    public ep.m googlePlayServicesChecker;

    @Inject
    x80.b gradientVisibilityState;

    @Inject
    @Named("launcherRegistration")
    public n70.g launcherRegistration;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Inject
    public com.google.common.base.m<ep.o> locationEventListener;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    @Named("locationSettingsOnboarding")
    public q80.m onboardingLocationSettings;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public ep.q parkLibLocalizationUtils;

    @Inject
    public e30.a parkWorkManagerUtils;

    @Inject
    public ep.v performanceTrackingUtil;

    @Inject
    public q80.a0 permissionsUtil;

    @Inject
    public wm.a pushNav;

    @Inject
    public z20.f splashAnimationHelper;

    @Inject
    public z0 startupMessages;
    private b20.j tabFragment;
    private View tabs;

    @Inject
    public qm.r timeTracker;

    @Inject
    public a30.o tutorialUtils;

    @Inject
    public Vendomatic vendomatic;
    private m10.l viewModel;

    @Inject
    public u1.c viewModelProviderFactory;
    private final int CHAT_SCREEN_LOAD_DELAY = 1000;
    private q80.k locationServiceChecker = new q80.k();
    private g.b<IntentSenderRequest> _locationServiceLauncher = null;

    class a extends androidx.core.app.z {
        a() {
        }

        public void f(List<String> list, List<View> list2, List<View> list3) {
            super.f(list, list2, list3);
            for (View view : list2) {
                if (view.getAlpha() == 0.0f) {
                    view.setAlpha(1.0f);
                }
            }
        }
    }

    class b implements s0<Boolean> {
        b() {
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, com.disney.wdpro.park.activities.FinderActivity] */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                ?? r2 = FinderActivity.this;
                com.disney.wdpro.commons.monitor.h.h((Context) r2, r2.locationMonitor);
                ep.o oVar = (ep.o) FinderActivity.this.locationEventListener.g();
                if (oVar != null) {
                    oVar.a();
                }
            }
        }
    }

    public static final class c extends com.disney.wdpro.commons.m<Void, Void, Void> {
        private final String corruptedDbExceptionMessage;
        private final bl0.a<ep.m> dbManager;
        private final String exceptionDialogButtonTitle;
        private final WeakReference<Activity> mActivity;
        private final l0 parkApplication;

        c(l0 l0Var, Activity activity, bl0.a<ep.m> aVar, String str, String str2) {
            this.parkApplication = l0Var;
            this.dbManager = aVar;
            this.mActivity = new WeakReference<>(activity);
            this.corruptedDbExceptionMessage = str;
            this.exceptionDialogButtonTitle = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Activity activity) {
            FinderActivity.q2(activity, this.corruptedDbExceptionMessage, this.exceptionDialogButtonTitle);
        }

        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Void b(Void... voidArr) {
            if (!((ep.m) this.dbManager.get()).e()) {
                this.parkApplication.C();
                return null;
            }
            final Activity activity = this.mActivity.get();
            if (activity == null || activity.isDestroyed()) {
                return null;
            }
            activity.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.park.activities.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.i(activity);
                }
            });
            return null;
        }
    }

    public static /* synthetic */ void Y1(Activity activity, DialogInterface dialogInterface, int i) {
        activity.finishAffinity();
        Process.killProcess(Process.myPid());
    }

    private String c2(dp.g<ExperienceInfo> gVar) {
        try {
            return ((ExperienceInfo) gVar.get(gVar.size() - 1)).getConfigSection().getGeneralSection().getDistinctlyDisneyAnimationUrl();
        } catch (NullPointerException e) {
            e.getMessage();
            return null;
        }
    }

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) FinderActivity.class);
    }

    private void f2() {
        try {
            this.executorService = Executors.newSingleThreadExecutor();
            this.experienceRepository.d().V(new dp.a() { // from class: com.disney.wdpro.park.activities.s
                public final void a(Object obj) {
                    this.a.j2((dp.g) obj);
                }
            });
        } catch (NullPointerException e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean g2(ActivityResult activityResult) {
        p2();
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m0 i2(String str) throws Exception {
        return this.parkWorkManagerUtils.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j2(dp.g gVar) {
        final String strC2;
        if (gVar == null || gVar.isEmpty() || (strC2 = c2(gVar)) == null || strC2.isEmpty() || this.ddAnimationUtils.i(strC2) || !this.ddAnimationUtils.a(strC2, "mp4", "json")) {
            return;
        }
        this.executorService.submit(new Callable() { // from class: com.disney.wdpro.park.activities.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.i2(strC2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void l2() {
        if (isFinishing()) {
            return;
        }
        this.startupMessages.e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit n2() {
        p2();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void o2() {
        this.pushNav.a(asContext(), getIntent(), ((com.disney.wdpro.commons.d) this).navigator);
    }

    private void p2() {
        this.permissionsUtil.m();
    }

    static void q2(final Activity activity, String str, String str2) {
        new AlertDialog.Builder(activity).setMessage(str).setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FinderActivity.Y1(activity, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    public Map<String, Boolean> E0() {
        return n.a(new Map.Entry[]{new AbstractMap.SimpleEntry("finder", Boolean.FALSE)});
    }

    public void I0(Object obj) {
    }

    public void J() {
    }

    public void R0(Object obj) {
    }

    public x80.b V0() {
        return this.gradientVisibilityState;
    }

    @Override // v10.x
    public void Z() {
        this.tabFragment.W2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Context asContext() {
        return this;
    }

    public void d0() {
    }

    public void g1(com.disney.wdpro.facilityui.model.finderfilter.f fVar) {
    }

    public g.b<IntentSenderRequest> getLocationServiceLauncher() {
        if (this._locationServiceLauncher == null) {
            this._locationServiceLauncher = this.launcherRegistration.n(this, this, getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.park.activities.t
                public final Object invoke(Object obj) {
                    return this.a.g2((ActivityResult) obj);
                }
            });
        }
        return this._locationServiceLauncher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigate(String str, NavigationEntry navigationEntry) {
        super.navigate(str, navigationEntry);
        if ("shouldFinishActivity".equals(str)) {
            finish();
        }
    }

    public void onBackPressed() {
        b20.j jVar = this.tabFragment;
        if (jVar == null || !jVar.onBackPressed()) {
            super/*androidx.activity.s*/.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(m6.activity_finder);
        this.tabs = findViewById(k6.tabs);
        this.viewModel = v1.d(this, this.viewModelProviderFactory).a(m10.r.class);
        Iterator<androidx.lifecycle.d0> it = this.finderConfiguration.d().iterator();
        while (it.hasNext()) {
            getLifecycle().a(it.next());
        }
        final z20.b bVarE = new z20.b.c(this).g(new z20.b.d() { // from class: com.disney.wdpro.park.activities.o
            @Override // z20.b.d
            public final void onAnimationEnd() {
                this.a.l2();
            }
        }).h(this.splashAnimationHelper).f(this.analyticsTimeTracker).e();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (bundle == null) {
            findViewById(k6.splash_container_views).setVisibility(0);
            Handler handler = new Handler();
            Objects.requireNonNull(bVarE);
            handler.post(new Runnable() { // from class: com.disney.wdpro.park.activities.p
                @Override // java.lang.Runnable
                public final void run() {
                    bVarE.g();
                }
            });
            this.tabFragment = new b20.j();
            supportFragmentManager.r().b(k6.tabs, this.tabFragment).k();
        } else {
            this.tabFragment = supportFragmentManager.n0(k6.tabs);
        }
        a40.a.b(this, ((com.disney.wdpro.commons.d) this).analyticsHelper).i(7).h(0).e(365).g(3).f(7).j();
        androidx.core.app.a.i(this, new a());
        new c((l0) getApplication(), this, this.dbManager, this.parkLibLocalizationUtils.c(o6.cb_couchBase_corruptedDbExceptionDialogMessage), this.parkLibLocalizationUtils.c(o6.cb_couchBase_exceptionDialogButtonTitle)).c(new Void[0]);
        this.permissionsUtil.i().observe(this, new b());
        if (wo.g.c(this, wo.f.LOCATION) && this.viewModel.isOnProperty()) {
            this.locationServiceChecker.e(this, new Function0() { // from class: com.disney.wdpro.park.activities.q
                public final Object invoke() {
                    return this.a.n2();
                }
            });
        }
        f2();
        getLocationServiceLauncher();
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        ExecutorService executorService = this.executorService;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.executorService.shutdownNow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        String stringExtra;
        super.onNewIntent(intent);
        if (intent.hasExtra("pending_deeplink")) {
            navigate(null, intent.getParcelableExtra("pending_deeplink"));
            return;
        }
        if (intent.hasExtra("TRIPS_DEEPLINK_URI") && (stringExtra = intent.getStringExtra("TRIPS_DEEPLINK_URI")) != null) {
            this.tabFragment.Y2(Uri.parse(stringExtra));
            return;
        }
        if (intent.getBooleanExtra("is_deep_link_flag", false)) {
            setIntent(intent);
            if (intent.getData() != null) {
                ((v10.y) this.finderDeepLinkHandler.get()).b(this, intent.getData());
            }
        }
        if (intent.hasExtra("TAB_POSITION")) {
            this.tabFragment.T2(intent.getIntExtra("TAB_POSITION", 0));
        }
    }

    public void onPause() {
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPostResume() {
        super/*androidx.appcompat.app.d*/.onPostResume();
        if (this.tutorialUtils.b()) {
            ((com.disney.wdpro.commons.d) this).navigator.w(TutorialActivity.T2(this)).n().p().navigate();
            this.performanceTrackingUtil.s(true);
        } else {
            this.deepLinkDispatcher.r(this, true);
        }
        this.googlePlayServicesChecker.a(this);
    }

    protected void onResume() {
        super.onResume();
        if (this.autoLoginHandlerOptional.d()) {
            ((w00.b) this.autoLoginHandlerOptional.c()).a();
        } else {
            this.brazeHelper.b("language", this.disneyLocale.a());
        }
        this.tabs.postDelayed(new Runnable() { // from class: com.disney.wdpro.park.activities.r
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o2();
            }
        }, 1000L);
    }

    protected void onStop() {
        super.onStop();
        try {
            this.experienceRepository.d().S1();
        } catch (NullPointerException e) {
            e.getMessage();
        }
        this.performanceTrackingUtil.g();
    }

    @Override // v10.x
    public void p0(String str) {
        this.tabFragment.V2(str);
    }

    @Override // v10.x
    public void u1() {
        this.tabFragment.X2();
    }

    @Override // v10.x
    public void v0(String str, boolean z, String str2, List<String> list, List<String> list2) {
        this.tabFragment.U2(str, z, str2, list, list2);
    }
}
