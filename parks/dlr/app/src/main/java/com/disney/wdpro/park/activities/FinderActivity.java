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
import androidx.core.app.ActivityCompat;
import androidx.core.app.SharedElementCallback;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.dashboard.z0;
import com.disney.wdpro.park.o0;
import com.disney.wdpro.park.tutorial.TutorialActivity;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.bottombar.q0;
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

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class FinderActivity extends com.disney.wdpro.commons.d implements com.disney.wdpro.park.deeplink.x, com.disney.wdpro.support.activities.b, com.disney.wdpro.support.permissions.l, com.disney.wdpro.facilityui.fragments.filters.g.a, com.disney.wdpro.support.util.gradient.a {
    public static final int DEEP_LINK_FILTER_LIST_STYLE = 2;
    public static final int DEEP_LINK_FILTER_MAP_STYLE = 1;
    public static final String EXTRA_TAB_POSITION = "TAB_POSITION";
    public static final String SHOULD_FINISH_ACTIVITY = "shouldFinishActivity";
    public static final int TAB_ACTION_SHEET = 2;
    public static final int TAB_FINDER = 1;
    public static final int TAB_HOME = 0;
    public static final int TAB_MORE = 4;
    public static final int TAB_SEARCH = 3;

    @Inject
    public com.disney.wdpro.commons.monitor.d analyticsTimeTracker;

    @Inject
    public com.google.common.base.p<com.disney.wdpro.park.b> autoLoginHandlerOptional;

    @Inject
    public com.disney.wdpro.park.braze.c brazeHelper;

    @Inject
    public sk0.a<com.disney.wdpro.dash.couchbase.m> dbManager;

    @Inject
    public com.disney.wdpro.dash.couchbase.h ddAnimationUtils;

    @Inject
    public com.disney.wdpro.park.deeplink.s deepLinkDispatcher;

    @Inject
    @Named("locationSettingsDefault")
    public com.disney.wdpro.support.permissions.m defaultLocationSettings;

    @Inject
    public com.disney.wdpro.commons.i18n.a disneyLocale;
    private ExecutorService executorService;

    @Inject
    public yn.i experienceRepository;

    @Inject
    public com.disney.wdpro.park.finder.b finderConfiguration;

    @Inject
    public sk0.a<com.disney.wdpro.park.deeplink.y> finderDeepLinkHandler;

    @Inject
    public com.disney.wdpro.dash.couchbase.j googlePlayServicesChecker;

    @Inject
    com.disney.wdpro.support.util.gradient.b gradientVisibilityState;

    @Inject
    @Named("launcherRegistration")
    public k70.g launcherRegistration;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Inject
    public com.google.common.base.p<com.disney.wdpro.dash.couchbase.m> locationEventListener;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    @Named("locationSettingsOnboarding")
    public com.disney.wdpro.support.permissions.m onboardingLocationSettings;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @Inject
    public i40.a parkWorkManagerUtils;

    @Inject
    public com.disney.wdpro.dash.couchbase.t performanceTrackingUtil;

    @Inject
    public com.disney.wdpro.support.permissions.a0 permissionsUtil;

    @Inject
    public kl.g pushNav;

    @Inject
    public com.disney.wdpro.park.splash.f splashAnimationHelper;

    @Inject
    public z0 startupMessages;
    private com.disney.wdpro.park.finder.j tabFragment;
    private View tabs;

    @Inject
    public com.disney.wdpro.analytics.t timeTracker;

    @Inject
    public com.disney.wdpro.park.tutorial.p tutorialUtils;

    @Inject
    public Vendomatic vendomatic;
    private com.disney.wdpro.park.dashboard.l viewModel;

    @Inject
    public u1.c viewModelProviderFactory;
    private final int CHAT_SCREEN_LOAD_DELAY = com.disney.wdpro.park.checklist.adapters.c.MAXIMUM_GROUP_AMOUNT;
    private com.disney.wdpro.support.permissions.k locationServiceChecker = new com.disney.wdpro.support.permissions.k();
    private g.c<IntentSenderRequest> _locationServiceLauncher = null;

    class a extends SharedElementCallback {
        a() {
        }

        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            super.onSharedElementEnd(list, list2, list3);
            for (View view : list2) {
                if (view.getAlpha() == ActionSheetAnimator.FINAL_POSITION_ZERO) {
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
                com.disney.wdpro.commons.monitor.h.b((Context) r2, r2.locationMonitor);
                com.disney.wdpro.dash.couchbase.m mVar = (com.disney.wdpro.dash.couchbase.m) FinderActivity.this.locationEventListener.h();
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    public static final class c extends com.disney.wdpro.commons.m<Void, Void, Void> {
        private final String corruptedDbExceptionMessage;
        private final sk0.a<com.disney.wdpro.dash.couchbase.m> dbManager;
        private final String exceptionDialogButtonTitle;
        private final WeakReference<Activity> mActivity;
        private final o0 parkApplication;

        c(o0 o0Var, Activity activity, sk0.a<com.disney.wdpro.dash.couchbase.m> aVar, String str, String str2) {
            this.parkApplication = o0Var;
            this.dbManager = aVar;
            this.mActivity = new WeakReference<>(activity);
            this.corruptedDbExceptionMessage = str;
            this.exceptionDialogButtonTitle = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Activity activity) {
            FinderActivity.n0(activity, this.corruptedDbExceptionMessage, this.exceptionDialogButtonTitle);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            if (!((com.disney.wdpro.dash.couchbase.m) this.dbManager.get()).f()) {
                this.parkApplication.E();
                return null;
            }
            final Activity activity = this.mActivity.get();
            if (activity == null || activity.isDestroyed()) {
                return null;
            }
            activity.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.park.activities.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(activity);
                }
            });
            return null;
        }
    }

    public static /* synthetic */ void c0(Activity activity, DialogInterface dialogInterface, int i) {
        activity.finishAffinity();
        Process.killProcess(Process.myPid());
    }

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) FinderActivity.class);
    }

    private String e0(com.disney.wdpro.dash.g<ExperienceInfo> gVar) {
        try {
            return ((ExperienceInfo) gVar.get(gVar.size() - 1)).getConfigSection().getGeneralSection().getDistinctlyDisneyAnimationUrl();
        } catch (NullPointerException e) {
            e.getMessage();
            return null;
        }
    }

    private void f0() {
        try {
            this.executorService = Executors.newSingleThreadExecutor();
            this.experienceRepository.d().q1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.activities.s
                public final void a(Object obj) {
                    this.a.i0((com.disney.wdpro.dash.g) obj);
                }
            });
        } catch (NullPointerException e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean g0(ActivityResult activityResult) {
        m0();
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m0 h0(String str) throws Exception {
        return this.parkWorkManagerUtils.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(com.disney.wdpro.dash.g gVar) {
        final String strE0;
        if (gVar == null || gVar.isEmpty() || (strE0 = e0(gVar)) == null || strE0.isEmpty() || this.ddAnimationUtils.i(strE0) || !this.ddAnimationUtils.a(strE0, com.disney.wdpro.dash.couchbase.h.MP4_EXTENSION, com.disney.wdpro.dash.couchbase.h.JSON_EXTENSION)) {
            return;
        }
        this.executorService.submit(new Callable() { // from class: com.disney.wdpro.park.activities.v
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.h0(strE0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void j0() {
        if (isFinishing()) {
            return;
        }
        this.startupMessages.e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit k0() {
        m0();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void l0() {
        this.pushNav.a(asContext(), getIntent(), ((com.disney.wdpro.commons.d) this).navigator);
    }

    private void m0() {
        this.permissionsUtil.m();
    }

    static void n0(final Activity activity, String str, String str2) {
        new AlertDialog.Builder(activity).setMessage(str).setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FinderActivity.c0(activity, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    @Override // com.disney.wdpro.park.deeplink.x
    public void F() {
        this.tabFragment.C0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Context asContext() {
        return this;
    }

    public com.disney.wdpro.support.util.gradient.b getGradientVisibilityState() {
        return this.gradientVisibilityState;
    }

    public g.c<IntentSenderRequest> getLocationServiceLauncher() {
        if (this._locationServiceLauncher == null) {
            this._locationServiceLauncher = this.launcherRegistration.n(this, this, getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.park.activities.t
                public final Object invoke(Object obj) {
                    return this.a.g0((ActivityResult) obj);
                }
            });
        }
        return this._locationServiceLauncher;
    }

    @Override // com.disney.wdpro.park.deeplink.x
    public void m() {
        this.tabFragment.B0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigate(String str, NavigationEntry navigationEntry) {
        super.navigate(str, navigationEntry);
        if (SHOULD_FINISH_ACTIVITY.equals(str)) {
            finish();
        }
    }

    public void onApplyFilter(Object obj) {
    }

    public void onApplyLiveFilter(Object obj) {
    }

    public void onBackPressed() {
        com.disney.wdpro.park.finder.j jVar = this.tabFragment;
        if (jVar == null || !jVar.onBackPressed()) {
            super/*androidx.activity.s*/.onBackPressed();
        }
    }

    public void onClearFilter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(y6.activity_finder);
        this.tabs = findViewById(w6.tabs);
        this.viewModel = v1.f(this, this.viewModelProviderFactory).a(com.disney.wdpro.park.dashboard.r.class);
        Iterator<androidx.lifecycle.d0> it = this.finderConfiguration.d().iterator();
        while (it.hasNext()) {
            getLifecycle().a(it.next());
        }
        final com.disney.wdpro.park.splash.b bVarE = new com.disney.wdpro.park.splash.b.c(this).g(new com.disney.wdpro.park.splash.b.d() { // from class: com.disney.wdpro.park.activities.o
            @Override // com.disney.wdpro.park.splash.b.d
            public final void a() {
                this.a.j0();
            }
        }).h(this.splashAnimationHelper).f(this.analyticsTimeTracker).e();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (bundle == null) {
            findViewById(w6.splash_container_views).setVisibility(0);
            Handler handler = new Handler();
            Objects.requireNonNull(bVarE);
            handler.post(new Runnable() { // from class: com.disney.wdpro.park.activities.p
                @Override // java.lang.Runnable
                public final void run() {
                    bVarE.g();
                }
            });
            this.tabFragment = new com.disney.wdpro.park.finder.j();
            supportFragmentManager.r().b(w6.tabs, this.tabFragment).k();
        } else {
            this.tabFragment = supportFragmentManager.n0(w6.tabs);
        }
        com.disney.wdpro.rate_app.views.a.b(this, ((com.disney.wdpro.commons.d) this).analyticsHelper).i(7).h(0).e(365).g(3).f(7).j();
        ActivityCompat.setExitSharedElementCallback(this, new a());
        new c((o0) getApplication(), this, this.dbManager, this.parkLibLocalizationUtils.c(a7.cb_couchBase_corruptedDbExceptionDialogMessage), this.parkLibLocalizationUtils.c(a7.cb_couchBase_exceptionDialogButtonTitle)).execute(new Void[0]);
        this.permissionsUtil.i().observe(this, new b());
        if (jm.g.e(this, jm.f.LOCATION) && this.viewModel.isOnProperty()) {
            this.locationServiceChecker.e(this, new Function0() { // from class: com.disney.wdpro.park.activities.q
                public final Object invoke() {
                    return this.a.k0();
                }
            });
        }
        f0();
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

    public void onFiltersClose(com.disney.wdpro.facilityui.model.finderfilter.f fVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        String stringExtra;
        super.onNewIntent(intent);
        if (intent.hasExtra(com.disney.wdpro.park.deeplink.s.PENDING_DEEPLINK)) {
            navigate(null, intent.getParcelableExtra(com.disney.wdpro.park.deeplink.s.PENDING_DEEPLINK));
            return;
        }
        if (intent.hasExtra(com.disney.wdpro.park.finder.j.TRIPS_DEEPLINK_URI_KEY) && (stringExtra = intent.getStringExtra(com.disney.wdpro.park.finder.j.TRIPS_DEEPLINK_URI_KEY)) != null) {
            this.tabFragment.D0(Uri.parse(stringExtra));
            return;
        }
        if (intent.getBooleanExtra(com.disney.wdpro.park.deeplink.b0.IS_DEEP_LINK, false)) {
            setIntent(intent);
            if (intent.getData() != null) {
                ((com.disney.wdpro.park.deeplink.y) this.finderDeepLinkHandler.get()).b(this, intent.getData());
            }
        }
        if (intent.hasExtra("TAB_POSITION")) {
            this.tabFragment.y0(intent.getIntExtra("TAB_POSITION", 0));
        }
    }

    public void onPause() {
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPostResume() {
        super/*androidx.appcompat.app.d*/.onPostResume();
        if (this.tutorialUtils.b()) {
            ((com.disney.wdpro.commons.d) this).navigator.w(TutorialActivity.S0(this)).o().q().navigate();
            this.performanceTrackingUtil.s(true);
        } else {
            this.deepLinkDispatcher.r(this, true);
        }
        this.googlePlayServicesChecker.a(this);
    }

    protected void onResume() {
        super.onResume();
        if (this.autoLoginHandlerOptional.d()) {
            ((com.disney.wdpro.park.b) this.autoLoginHandlerOptional.c()).a();
        } else {
            this.brazeHelper.b("language", this.disneyLocale.a());
        }
        this.tabs.postDelayed(new Runnable() { // from class: com.disney.wdpro.park.activities.r
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l0();
            }
        }, 1000L);
    }

    public void onShouldDismissFilter() {
    }

    protected void onStop() {
        super.onStop();
        try {
            this.experienceRepository.d().O1();
        } catch (NullPointerException e) {
            e.getMessage();
        }
        this.performanceTrackingUtil.g();
    }

    @Override // com.disney.wdpro.park.deeplink.x
    public void s(String str) {
        this.tabFragment.A0(str);
    }

    @Override // com.disney.wdpro.park.deeplink.x
    public void t(String str, boolean z, String str2, List<String> list, List<String> list2) {
        this.tabFragment.z0(str, z, str2, list, list2);
    }

    public Map<String, Boolean> tabGradientDefaults() {
        return n.a(new Map.Entry[]{new AbstractMap.SimpleEntry(q0.TAB_TYPE_FINDER, Boolean.FALSE)});
    }
}
