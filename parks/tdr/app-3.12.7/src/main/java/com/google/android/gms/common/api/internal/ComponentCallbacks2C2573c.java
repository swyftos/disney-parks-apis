package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ComponentCallbacks2C2573c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ComponentCallbacks2C2573c f26449e = new ComponentCallbacks2C2573c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f26450a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f26451b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f26452c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26453d = false;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.c$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface a {
        void a(boolean z10);
    }

    private ComponentCallbacks2C2573c() {
    }

    public static ComponentCallbacks2C2573c b() {
        return f26449e;
    }

    public static void c(Application application) {
        ComponentCallbacks2C2573c componentCallbacks2C2573c = f26449e;
        synchronized (componentCallbacks2C2573c) {
            try {
                if (!componentCallbacks2C2573c.f26453d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C2573c);
                    application.registerComponentCallbacks(componentCallbacks2C2573c);
                    componentCallbacks2C2573c.f26453d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z10) {
        synchronized (f26449e) {
            try {
                Iterator it = this.f26452c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        synchronized (f26449e) {
            this.f26452c.add(aVar);
        }
    }

    public boolean d() {
        return this.f26450a.get();
    }

    @TargetApi(16)
    public boolean e(boolean z10) {
        if (!this.f26451b.get()) {
            if (!A4.l.b()) {
                return z10;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f26451b.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f26450a.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f26451b;
        boolean zCompareAndSet = this.f26450a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f26451b;
        boolean zCompareAndSet = this.f26450a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f26450a.compareAndSet(false, true)) {
            this.f26451b.set(true);
            f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
