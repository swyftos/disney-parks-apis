package ak;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class vh implements i3, Application.ActivityLifecycleCallbacks, h7 {

    @NotNull
    public final Application a;

    @Nullable
    public final bl b;

    @NotNull
    public final a9 c;

    @NotNull
    public final ij d;

    public vh(Application application, bl blVar, a9 a9Var) {
        gj.t tVar = new gj.t();
        ij ijVar = new ij(application, tVar);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(ijVar, "gestureProcessor");
        this.a = application;
        this.b = blVar;
        this.c = a9Var;
        this.d = ijVar;
        application.registerActivityLifecycleCallbacks(this);
        if (blVar != null) {
            Intrinsics.checkNotNullParameter(this, "onTouchListener");
            blVar.c.add(new WeakReference<>(this));
        }
        ijVar.d = this;
    }

    @Override // ak.h7
    public final synchronized void a(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        this.d.b(motionEvent);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        bl blVar = this.b;
        if (blVar != null) {
            blVar.a(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        bl blVar = this.b;
        if (blVar != null) {
            Intrinsics.checkNotNullParameter(this, "onTouchListener");
            blVar.c.add(new WeakReference<>(this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // ak.i3
    public final synchronized void a() {
        try {
            this.a.unregisterActivityLifecycleCallbacks(this);
            bl blVar = this.b;
            if (blVar != null) {
                blVar.a(this);
            }
            this.d.d = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
