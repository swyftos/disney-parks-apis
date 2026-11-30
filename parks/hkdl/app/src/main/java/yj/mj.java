package yj;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class mj implements Application.ActivityLifecycleCallbacks {
    public final Application a;
    public final i6 b;

    public mj(Application application, i6 i6Var) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(i6Var, "onDrawObserver");
        this.a = application;
        this.b = i6Var;
    }

    public final void a() {
        this.a.registerActivityLifecycleCallbacks(this);
    }

    public final void b() {
        this.a.unregisterActivityLifecycleCallbacks(this);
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
        i6 i6Var = this.b;
        ViewTreeObserver viewTreeObserverA = i6Var.a();
        if (viewTreeObserverA != null) {
            viewTreeObserverA.removeOnPreDrawListener(i6Var);
            i6Var.a.f("Listener to onDraw removed.");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        i6 i6Var = this.b;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewTreeObserver viewTreeObserverA = i6Var.a();
        if (viewTreeObserverA != null) {
            viewTreeObserverA.removeOnPreDrawListener(i6Var);
            i6Var.a.f("Listener to onDraw removed.");
        }
        i6Var.e = new WeakReference<>(activity.getWindow());
        ViewTreeObserver viewTreeObserverA2 = i6Var.a();
        if (viewTreeObserverA2 != null) {
            viewTreeObserverA2.addOnPreDrawListener(i6Var);
            i6Var.a.f("Listen to draws.");
        }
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
}
