package ak;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nCsActivityCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CsActivityCallbacks.kt\ncom/contentsquare/android/analytics/internal/listeners/CsActivityCallbacks\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n1#2:305\n*E\n"})
public final class t6 implements Application.ActivityLifecycleCallbacks {

    @NotNull
    public final wa a;

    @NotNull
    public final dj.a b;

    @NotNull
    public final rc c;

    @NotNull
    public final List<x4.k<Activity>> d;

    @NotNull
    public final n4 e;

    @NotNull
    public final q7 f;

    @NotNull
    public final p3 g;

    @NotNull
    public final o5 h;

    @NotNull
    public final jb i;

    @NotNull
    public final fj.e j;

    @NotNull
    public final lc k;

    @NotNull
    public final cj.c l;

    @Nullable
    public Activity m;

    @NotNull
    public final Handler n;

    @Nullable
    public Runnable o;

    @NotNull
    public final x4.b<Activity> p;

    @NotNull
    public final f6 q;

    @NotNull
    public final x4.b<Activity> r;

    @JvmOverloads
    public t6() {
        throw null;
    }

    public static final void b(t6 t6Var, an.a aVar) {
        Intrinsics.checkNotNullParameter(t6Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$builder");
        t6Var.l.f("emitting AppHide");
        t6Var.c.a(aVar);
        t6Var.b.c();
        t6Var.h.d.d = true;
        t6Var.o = null;
    }

    public static final void c(t6 t6Var, Activity activity) {
        Intrinsics.checkNotNullParameter(t6Var, "this$0");
        t6Var.m = activity;
        o5 o5Var = t6Var.h;
        t6Var.e.getClass();
        o5Var.a(n4.b);
        p3 p3Var = t6Var.g;
        Intrinsics.checkNotNullExpressionValue(activity, "target");
        ((rm) p3Var).a(activity);
        t6Var.k.a(activity);
        String canonicalName = activity.getClass().getCanonicalName();
        if (canonicalName != null) {
            wa waVar = t6Var.a;
            waVar.getClass();
            Intrinsics.checkNotNullParameter(canonicalName, "name");
            q7 q7VarD = waVar.k.d();
            Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
            fb.a aVar = (fb.a) q7.b(q7VarD, 30);
            aVar.k = canonicalName;
            waVar.c.a(aVar);
        }
    }

    public static void d(Activity activity, x4.b bVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((x4.k) it.next()).test(activity)) {
                return;
            }
        }
        bVar.accept(activity);
    }

    public static final void e(t6 t6Var, Activity activity) {
        Intrinsics.checkNotNullParameter(t6Var, "this$0");
        if (activity != null) {
            ((rm) t6Var.g).b(activity);
            t6Var.k.d(activity);
        } else {
            t6Var.l.f("[onActivityPaused]: the activity was null when trying to detach interceptors");
        }
        t6Var.m = null;
        t6Var.a();
    }

    public final void a() {
        final an.a aVar = (an.a) q7.b(this.f, 2);
        aVar.getClass();
        an anVar = new an(aVar);
        cj.c cVar = r7.a;
        Intrinsics.checkNotNullParameter(anVar, "event");
        JSONObject jSONObjectC = r7.c(anVar);
        String string = jSONObjectC == null ? jSONObjectC.toString() : JSONObjectInstrumentation.toString(jSONObjectC);
        Intrinsics.checkNotNullExpressionValue(string, "serializedHideEvent.toString()");
        this.b.h(true);
        this.b.f(string);
        Runnable runnable = new Runnable() { // from class: ak.s6
            @Override // java.lang.Runnable
            public final void run() {
                t6.b(this.a, aVar);
            }
        };
        this.o = runnable;
        this.l.f("scheduling hide");
        this.n.postDelayed(runnable, 700L);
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
        d(activity, this.p, this.d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        d(activity, this.q, this.d);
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

    @JvmOverloads
    public t6(@NotNull wa waVar, @NotNull dj.a aVar, @NotNull rc rcVar, @NotNull List list, @NotNull q7 q7Var, @NotNull p3 p3Var, @NotNull o5 o5Var, @NotNull jb jbVar, @NotNull fj.e eVar, @NotNull lc lcVar) {
        n4 n4Var = n4.a;
        Intrinsics.checkNotNullParameter(waVar, "legacyComponentsHolder");
        Intrinsics.checkNotNullParameter(aVar, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(list, "notToBeTrackedActivityFilters");
        Intrinsics.checkNotNullParameter(n4Var, "screenViewEventsHandler");
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(p3Var, "gesturesInterceptor");
        Intrinsics.checkNotNullParameter(o5Var, "screenViewHandler");
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(lcVar, "scrollWatcherController");
        this.a = waVar;
        this.b = aVar;
        this.c = rcVar;
        this.d = list;
        this.e = n4Var;
        this.f = q7Var;
        this.g = p3Var;
        this.h = o5Var;
        this.i = jbVar;
        this.j = eVar;
        this.k = lcVar;
        this.l = new cj.c("CsActivityCallbacks");
        this.n = new Handler(Looper.getMainLooper());
        u5 u5Var = new u5(this);
        lcVar.getClass();
        Intrinsics.checkNotNullParameter(u5Var, "<set-?>");
        lcVar.c = u5Var;
        this.p = new x4.b() { // from class: ak.q6
            public final void accept(Object obj) {
                t6.e(this.a, (Activity) obj);
            }
        };
        this.q = new f6(this);
        this.r = new x4.b() { // from class: ak.r6
            public final void accept(Object obj) {
                t6.c(this.a, (Activity) obj);
            }
        };
    }
}
