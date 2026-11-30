package th;

import aj.c;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import bj.d;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog.DeactivationActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.developer.DeveloperActivationActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.tutorial.ClientModeTutorialActivity;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import t4.k;
import yj.jb;
import yj.u0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements d.b {
    public final u0 a;
    public final c b;
    public final xi.b c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: th.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lth/a$a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class C0252a implements DefaultLifecycleObserver, Application.ActivityLifecycleCallbacks {
        public C0252a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            a.this.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        public final void onPause(e0 e0Var) {
            Intrinsics.checkNotNullParameter(e0Var, "owner");
            a aVar = a.this;
            if (aVar.d) {
                u0 u0Var = aVar.a;
                if (u0Var.f == 1) {
                    u0Var.a.stopService(new Intent(u0Var.a, (Class<?>) OverlayService.class));
                }
                a.this.e = false;
            }
        }
    }

    public static final class b implements k<Activity> {
        public static final Set<Class<?>> a = SetsKt.setOf(new Class[]{ClientModeTutorialActivity.class, SettingsActivity.class, DeactivationActivity.class, DeveloperActivationActivity.class});

        public final boolean test(Object obj) {
            Activity activity = (Activity) obj;
            Intrinsics.checkNotNullParameter(activity, "activity");
            return a.contains(activity.getClass());
        }
    }

    public a(u0 u0Var, Application application, e0 e0Var, jb jbVar) {
        JsonConfig.InAppConfig inAppConfig;
        Intrinsics.checkNotNullParameter(u0Var, "navigator");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        this.a = u0Var;
        c cVar = new c("ClientModeManagerImpl");
        this.b = cVar;
        ni.a.Companion companion = ni.a.INSTANCE;
        xi.b configuration = companion.c(application).getConfiguration();
        this.c = configuration;
        companion.c(application).getPreferencesStore().n(this);
        JsonConfig.ProjectConfiguration projectConfigurationB = configuration.b();
        boolean enabled = (projectConfigurationB == null || (inAppConfig = projectConfigurationB.getInAppConfig()) == null) ? false : inAppConfig.getEnabled();
        this.d = enabled;
        if (enabled) {
            cVar.j("Contentsquare in-app features configuration is enabled");
        } else {
            cVar.j("Contentsquare in-app features configuration is disabled");
        }
        C0252a c0252a = new C0252a();
        e0Var.getLifecycle().a(c0252a);
        application.registerActivityLifecycleCallbacks(c0252a);
        Activity activity = jbVar.a.get();
        if (activity != null) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            a();
        }
    }

    public final void a() {
        if (!this.d || this.e) {
            return;
        }
        this.e = true;
        u0 u0Var = this.a;
        int i = u0Var.f;
        if (i != 0) {
            if (i == 1) {
                u0Var.a();
                return;
            }
            return;
        }
        u0Var.f = 2;
        if (u0Var.c.b(bj.c.CLIENT_MODE_ACTIVATION_STATE, false)) {
            if (!u0Var.c.b(bj.c.CLIENT_MODE_TUTORIAL, true)) {
                u0Var.a();
                return;
            }
            int i2 = ClientModeTutorialActivity.e;
            Application application = u0Var.a;
            Intrinsics.checkNotNullParameter(application, "source");
            Intent intent = new Intent(application, (Class<?>) ClientModeTutorialActivity.class);
            intent.addFlags(268435456);
            application.startActivity(intent);
        }
    }

    @Override // bj.d.b
    public final void c(bj.c cVar) {
        JsonConfig.InAppConfig inAppConfig;
        Intrinsics.checkNotNullParameter(cVar, "key");
        if (cVar == bj.c.RAW_CONFIGURATION_AS_JSON) {
            JsonConfig.ProjectConfiguration projectConfigurationB = this.c.b();
            boolean enabled = (projectConfigurationB == null || (inAppConfig = projectConfigurationB.getInAppConfig()) == null) ? false : inAppConfig.getEnabled();
            this.d = enabled;
            if (enabled) {
                this.b.j("Contentsquare in-app features configuration is enabled");
            } else {
                this.b.j("Contentsquare in-app features configuration is disabled");
            }
            a();
        }
    }
}
