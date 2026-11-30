package yj;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nGesturesInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GesturesInterceptor.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/gestures/GesturesInterceptor\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,75:1\n26#2:76\n*S KotlinDebug\n*F\n+ 1 GesturesInterceptor.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/gestures/GesturesInterceptor\n*L\n30#1:76\n*E\n"})
public final class rm implements p3 {
    public final t4.k<Activity> a;
    public final uj b;
    public final bl c;
    public String d;
    public String e;
    public ci.a[] f;
    public final aj.c g;
    public WeakReference<ViewGroup> h;
    public boolean i;

    public rm(t4.k<Activity> kVar, uj ujVar, bl blVar) {
        Intrinsics.checkNotNullParameter(kVar, "activitiesFilter");
        Intrinsics.checkNotNullParameter(ujVar, "gestureProcessor");
        Intrinsics.checkNotNullParameter(blVar, "captureTouchEvent");
        this.a = kVar;
        this.b = ujVar;
        this.c = blVar;
        this.f = new ci.a[0];
        this.g = new aj.c("GesturesInterceptor");
        this.h = new WeakReference<>(null);
    }

    public final void a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "liveActivity");
        this.g.l("attaching Glass");
        Window window = activity.getWindow();
        View view = null;
        if ((window != null ? window.getDecorView() : null) instanceof ViewGroup) {
            View decorView = window.getDecorView();
            Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.h = new WeakReference<>((ViewGroup) decorView);
            if (this.a.test(activity)) {
                return;
            }
            bl blVar = this.c;
            blVar.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            kf kfVar = blVar.b;
            List<WeakReference<h7>> list = blVar.c;
            kfVar.getClass();
            Intrinsics.checkNotNullParameter(list, "listeners");
            kfVar.a.getClass();
            Intrinsics.checkNotNullParameter(list, "listeners");
            sd.f = list;
            kf kfVar2 = blVar.b;
            kfVar2.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Window window2 = activity.getWindow();
            View decorView2 = window2 != null ? window2.getDecorView() : null;
            if (decorView2 instanceof ViewGroup) {
                view = decorView2;
            } else {
                kfVar2.b.f("Cannot get decor view from activity.");
            }
            if (view != null && view.getViewTreeObserver().isAlive()) {
                kfVar2.c = new WeakReference<>(activity.getWindow());
                view.getViewTreeObserver().addOnGlobalLayoutListener(kfVar2);
                kfVar2.b.f("Listen to DecorView global layout.");
            }
            Window window3 = activity.getWindow();
            if (window3 != null) {
                blVar.a.getClass();
                sd.b.a(window3);
            }
        }
    }

    public final void b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "liveActivity");
        this.g.l("detaching Glass");
        bl blVar = this.c;
        blVar.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        kf kfVar = blVar.b;
        List<? extends WeakReference<h7>> listEmptyList = CollectionsKt.emptyList();
        kfVar.getClass();
        Intrinsics.checkNotNullParameter(listEmptyList, "listeners");
        kfVar.a.getClass();
        Intrinsics.checkNotNullParameter(listEmptyList, "listeners");
        sd.f = listEmptyList;
        blVar.b.a(activity);
        Window window = activity.getWindow();
        if (window != null) {
            blVar.a.getClass();
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(window, "window");
            Window.Callback callback = window.getCallback();
            if (callback instanceof sd) {
                window.setCallback(((sd) callback).a);
            }
        }
        this.h = new WeakReference<>(null);
    }
}
