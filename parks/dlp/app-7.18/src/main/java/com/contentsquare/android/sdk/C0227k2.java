package com.contentsquare.android.sdk;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.util.Predicate;
import com.contentsquare.android.api.model.CustomVar;
import com.contentsquare.android.core.features.logging.Logger;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nGesturesInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GesturesInterceptor.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/gestures/GesturesInterceptor\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,75:1\n26#2:76\n*S KotlinDebug\n*F\n+ 1 GesturesInterceptor.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/gestures/GesturesInterceptor\n*L\n30#1:76\n*E\n"})
public final class C0227k2 implements InterfaceC0336v2 {

    @NotNull
    public final Predicate<Activity> a;

    @NotNull
    public final C0167e2 b;

    @NotNull
    public final C0275p0 c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @NotNull
    public CustomVar[] f;

    @NotNull
    public final Logger g;

    @NotNull
    public WeakReference<ViewGroup> h;
    public boolean i;

    public C0227k2(@NotNull C0167e2 c0167e2, @NotNull C0275p0 c0275p0) {
        Predicate<Activity> predicate = Q1.d;
        Intrinsics.checkNotNullParameter(predicate, "activitiesFilter");
        Intrinsics.checkNotNullParameter(c0167e2, "gestureProcessor");
        Intrinsics.checkNotNullParameter(c0275p0, "captureTouchEvent");
        this.a = predicate;
        this.b = c0167e2;
        this.c = c0275p0;
        this.f = new CustomVar[0];
        this.g = new Logger("GesturesInterceptor");
        this.h = new WeakReference<>(null);
    }

    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "liveActivity");
        this.g.w("attaching Glass");
        Window window = activity.getWindow();
        View view = null;
        if ((window != null ? window.getDecorView() : null) instanceof ViewGroup) {
            View decorView = window.getDecorView();
            Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.h = new WeakReference<>((ViewGroup) decorView);
            if (this.a.test(activity)) {
                return;
            }
            C0275p0 c0275p0 = this.c;
            c0275p0.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            X0 x0 = c0275p0.b;
            List<WeakReference<InterfaceC0364y3>> list = c0275p0.c;
            x0.getClass();
            Intrinsics.checkNotNullParameter(list, "listeners");
            x0.a.getClass();
            Intrinsics.checkNotNullParameter(list, "listeners");
            T8.g = list;
            X0 x1 = c0275p0.b;
            x1.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Window window2 = activity.getWindow();
            View decorView2 = window2 != null ? window2.getDecorView() : null;
            if (decorView2 instanceof ViewGroup) {
                view = decorView2;
            } else {
                x1.b.d("Cannot get decor view from activity.");
            }
            if (view != null && view.getViewTreeObserver().isAlive()) {
                x1.c = new WeakReference<>(activity.getWindow());
                view.getViewTreeObserver().addOnGlobalLayoutListener(x1);
                x1.b.d("Listen to DecorView global layout.");
            }
            Window window3 = activity.getWindow();
            if (window3 != null) {
                c0275p0.a.getClass();
                T8.b.a(window3);
            }
        }
    }

    public final void b(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "liveActivity");
        this.g.w("detaching Glass");
        C0275p0 c0275p0 = this.c;
        c0275p0.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        X0 x0 = c0275p0.b;
        List<? extends WeakReference<InterfaceC0364y3>> listEmptyList = CollectionsKt.emptyList();
        x0.getClass();
        Intrinsics.checkNotNullParameter(listEmptyList, "listeners");
        x0.a.getClass();
        Intrinsics.checkNotNullParameter(listEmptyList, "listeners");
        T8.g = listEmptyList;
        c0275p0.b.a(activity);
        Window window = activity.getWindow();
        if (window != null) {
            c0275p0.a.getClass();
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(window, "window");
            Window.Callback callback = window.getCallback();
            if (callback instanceof T8) {
                window.setCallback(((T8) callback).b);
            }
        }
        this.h = new WeakReference<>(null);
    }
}
