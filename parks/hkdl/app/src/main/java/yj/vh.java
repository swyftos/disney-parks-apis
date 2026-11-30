package yj;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class vh implements i3, Application.ActivityLifecycleCallbacks, h7 {
    public final Application a;
    public final bl b;
    public final a9 c;
    public final ij d;

    public vh(Application application, bl blVar, a9 a9Var) {
        ej.t tVar = new ej.t();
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

    @Override // yj.h7
    public final synchronized void a(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        this.d.b(motionEvent);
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
        bl blVar = this.b;
        if (blVar != null) {
            blVar.a(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        bl blVar = this.b;
        if (blVar != null) {
            Intrinsics.checkNotNullParameter(this, "onTouchListener");
            blVar.c.add(new WeakReference<>(this));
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

    @Override // yj.i3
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
