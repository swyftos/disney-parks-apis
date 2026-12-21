package com.contentsquare.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.MotionEvent;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.utils.SystemInstantiable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTouchEventProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/TouchEventProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1855#2,2:90\n1855#2,2:92\n*S KotlinDebug\n*F\n+ 1 TouchEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/TouchEventProvider\n*L\n41#1:90,2\n52#1:92,2\n*E\n"})
public final class C7 implements InterfaceC0364y3, Runnable, R6, Application.ActivityLifecycleCallbacks {

    @NotNull
    public final Application a;

    @NotNull
    public final SystemInstantiable b;

    @NotNull
    public final C0359x7 c;

    @NotNull
    public final C0275p0 d;

    @NotNull
    public final D7 e;

    @NotNull
    public final H1 f;

    @Nullable
    public ArrayList g;

    public C7(@NotNull Application application, @NotNull SystemInstantiable systemInstantiable, @NotNull C0359x7 c0359x7, @NotNull C0275p0 c0275p0, @NotNull D7 d7, @NotNull H1 h1) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(c0359x7, "throttleOperator");
        Intrinsics.checkNotNullParameter(c0275p0, "captureTouchEvent");
        Intrinsics.checkNotNullParameter(d7, "touchProcessor");
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        this.a = application;
        this.b = systemInstantiable;
        this.c = c0359x7;
        this.d = c0275p0;
        this.e = d7;
        this.f = h1;
        application.registerActivityLifecycleCallbacks(this);
        c0275p0.getClass();
        Intrinsics.checkNotNullParameter(this, "onTouchListener");
        c0275p0.c.add(new WeakReference<>(this));
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0364y3
    public final synchronized void a(@NotNull MotionEvent motionEvent) {
        try {
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
            long jCurrentTimeMillis = this.b.currentTimeMillis();
            D7 d7 = this.e;
            d7.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            if (motionEvent.getPointerCount() > 1) {
                motionEvent.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                int pointerCount = motionEvent.getPointerCount();
                for (int i = 0; i < pointerCount; i++) {
                    d7.a(motionEvent.getPointerId(i), jCurrentTimeMillis, (int) motionEvent.getX(i), (int) motionEvent.getY(i));
                }
            } else {
                d7.a(motionEvent.getPointerId(0), jCurrentTimeMillis, (int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            }
            ArrayList arrayList = new ArrayList();
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                int size = d7.b.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(d7.b.valueAt(i2));
                }
                d7.b = new SparseArray<>();
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f.a((AbstractC0211i6) it.next());
                }
            } else {
                this.g = arrayList;
                C0359x7 c0359x7 = this.c;
                c0359x7.getClass();
                Intrinsics.checkNotNullParameter(this, "runnable");
                c0359x7.a(this, c0359x7.c);
            }
        } catch (Throwable th) {
            throw th;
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
        this.d.a(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0275p0 c0275p0 = this.d;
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

    @Override // java.lang.Runnable
    public final synchronized void run() {
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f.a((AbstractC0211i6) it.next());
            }
        }
    }

    @Override // com.contentsquare.android.sdk.R6
    public final void a() {
        this.a.unregisterActivityLifecycleCallbacks(this);
        this.d.a(this);
    }
}
