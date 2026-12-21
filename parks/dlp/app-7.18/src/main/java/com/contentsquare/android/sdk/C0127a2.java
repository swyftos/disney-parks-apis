package com.contentsquare.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.utils.SystemInstantiable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0127a2 implements R6, InterfaceC0346w3, Application.ActivityLifecycleCallbacks, InterfaceC0364y3 {

    @NotNull
    public final Application a;

    @NotNull
    public final C0275p0 b;

    @NotNull
    public final H1 c;

    @NotNull
    public final C0157d2 d;

    public C0127a2(Application application, C0275p0 c0275p0, H1 h1) {
        SystemInstantiable systemInstantiable = new SystemInstantiable();
        C0157d2 c0157d2 = new C0157d2(application, systemInstantiable);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(c0275p0, "captureTouchEvent");
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(c0157d2, "gestureProcessor");
        this.a = application;
        this.b = c0275p0;
        this.c = h1;
        this.d = c0157d2;
        application.registerActivityLifecycleCallbacks(this);
        c0275p0.getClass();
        Intrinsics.checkNotNullParameter(this, "onTouchListener");
        c0275p0.c.add(new WeakReference<>(this));
        c0157d2.d = this;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0346w3
    public final void a(@NotNull Z1 z1) {
        Intrinsics.checkNotNullParameter(z1, DatabaseConstants.EVENT_FIELD);
        H1 h1 = this.c;
        synchronized (h1) {
            Intrinsics.checkNotNullParameter(z1, DatabaseConstants.EVENT_FIELD);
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
        C0275p0 c0275p0 = this.b;
        c0275p0.getClass();
        Intrinsics.checkNotNullParameter(this, "onTouchListener");
        c0275p0.c.add(new WeakReference<>(this));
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

    @Override // com.contentsquare.android.sdk.InterfaceC0364y3
    public final synchronized void a(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        this.d.a(motionEvent);
    }

    @Override // com.contentsquare.android.sdk.R6
    public final synchronized void a() {
        this.a.unregisterActivityLifecycleCallbacks(this);
        this.b.a(this);
        this.d.d = null;
    }
}
