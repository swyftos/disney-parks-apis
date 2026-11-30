package yj;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nTouchEventProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/TouchEventProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1855#2,2:90\n1855#2,2:92\n*S KotlinDebug\n*F\n+ 1 TouchEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/TouchEventProvider\n*L\n41#1:90,2\n52#1:92,2\n*E\n"})
public final class d0 implements h7, Runnable, i3, Application.ActivityLifecycleCallbacks {
    public final Application a;
    public final ej.t b;
    public final bm c;
    public final bl d;
    public final n0 e;
    public final a9 f;
    public ArrayList g;

    public d0(Application application, ej.t tVar, bm bmVar, bl blVar, n0 n0Var, a9 a9Var) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(bmVar, "throttleOperator");
        Intrinsics.checkNotNullParameter(blVar, "captureTouchEvent");
        Intrinsics.checkNotNullParameter(n0Var, "touchProcessor");
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = application;
        this.b = tVar;
        this.c = bmVar;
        this.d = blVar;
        this.e = n0Var;
        this.f = a9Var;
        application.registerActivityLifecycleCallbacks(this);
        blVar.getClass();
        Intrinsics.checkNotNullParameter(this, "onTouchListener");
        blVar.c.add(new WeakReference<>(this));
    }

    @Override // yj.h7
    public final synchronized void a(MotionEvent motionEvent) {
        try {
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            ArrayList arrayListA = this.e.a(motionEvent, this.b.a());
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    this.f.b((da) it.next());
                }
            } else {
                this.g = arrayListA;
                bm bmVar = this.c;
                Intrinsics.checkNotNullParameter(this, "runnable");
                bmVar.a(this, bmVar.c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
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
        this.d.a(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        bl blVar = this.d;
        blVar.getClass();
        Intrinsics.checkNotNullParameter(this, "onTouchListener");
        blVar.c.add(new WeakReference<>(this));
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

    @Override // java.lang.Runnable
    public final synchronized void run() {
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f.b((da) it.next());
            }
        }
    }

    @Override // yj.i3
    public final void a() {
        this.a.unregisterActivityLifecycleCallbacks(this);
        this.d.a(this);
    }
}
