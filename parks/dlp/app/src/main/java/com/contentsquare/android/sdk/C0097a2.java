package com.contentsquare.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import com.contentsquare.android.core.utils.SystemInstantiable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0097a2 implements R6, InterfaceC0316w3, Application.ActivityLifecycleCallbacks, InterfaceC0334y3 {

    @NotNull
    public final Application a;

    @NotNull
    public final C0245p0 b;

    @NotNull
    public final H1 c;

    @NotNull
    public final C0127d2 d;

    public C0097a2(Application application, C0245p0 c0245p0, H1 h1) {
        SystemInstantiable systemInstantiable = new SystemInstantiable();
        C0127d2 c0127d2 = new C0127d2(application, systemInstantiable);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(c0245p0, "captureTouchEvent");
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(c0127d2, "gestureProcessor");
        this.a = application;
        this.b = c0245p0;
        this.c = h1;
        this.d = c0127d2;
        application.registerActivityLifecycleCallbacks(this);
        c0245p0.getClass();
        Intrinsics.checkNotNullParameter(this, "onTouchListener");
        c0245p0.c.add(new WeakReference<>(this));
        c0127d2.d = this;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0316w3
    public final void a(@NotNull Z1 z1) {
        Intrinsics.checkNotNullParameter(z1, "event");
        H1 h1 = this.c;
        synchronized (h1) {
            Intrinsics.checkNotNullParameter(z1, "event");
            h1.a.add(z1);
        }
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
        this.b.a(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0245p0 c0245p0 = this.b;
        c0245p0.getClass();
        Intrinsics.checkNotNullParameter(this, "onTouchListener");
        c0245p0.c.add(new WeakReference<>(this));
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

    @Override // com.contentsquare.android.sdk.InterfaceC0334y3
    public final synchronized void a(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        this.d.a(motionEvent);
    }

    @Override // com.contentsquare.android.sdk.R6
    public final synchronized void a() {
        this.a.unregisterActivityLifecycleCallbacks(this);
        this.b.a(this);
        this.d.d = null;
    }
}
