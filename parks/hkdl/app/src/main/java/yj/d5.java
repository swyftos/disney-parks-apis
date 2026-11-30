package yj;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.contentsquare.android.api.bridge.flutter.FlutterInterface;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSingleWindowSessionReplayProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleWindowSessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SingleWindowSessionReplayProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,593:1\n1855#2,2:594\n800#2,11:596\n*S KotlinDebug\n*F\n+ 1 SingleWindowSessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SingleWindowSessionReplayProcessor\n*L\n289#1:594,2\n517#1:596,11\n*E\n"})
public final class d5 extends x5 implements vk, b0 {
    public final bi.a A;
    public final n9 B;
    public final u7 C;
    public final ai D;
    public final ta E;
    public final c4 F;
    public final ti G;
    public final aj.c H;
    public final Object I;
    public final wj.b J;
    public boolean K;
    public final ah b;
    public final i6 c;
    public final jb d;
    public final androidx.lifecycle.e0 e;
    public final w4 f;
    public final rb g;
    public final a9 h;
    public final List<i3> i;
    public final t j;
    public final jn k;
    public final a2 l;
    public final l0 m;
    public final Handler n;
    public final mj o;
    public final bm p;
    public final mk q;
    public final qj r;
    public final xe s;
    public final bj t;
    public final nm u;
    public final cj v;
    public final in w;
    public final gn x;
    public final ng y;
    public final ba z;

    public d5(Application application, ah ahVar, yj yjVar, uk ukVar, dj.e eVar, i6 i6Var, jb jbVar, androidx.lifecycle.e0 e0Var, w4 w4Var, rb rbVar, a9 a9Var, List list, t tVar, jn jnVar, a2 a2Var, l0 l0Var, oa oaVar, bi.a aVar) {
        mk mkVar;
        Handler handler = new Handler(Looper.getMainLooper());
        mj mjVar = new mj(application, i6Var);
        bm bmVar = new bm(new ej.t(), handler, 200L);
        ni.a.Companion companion = ni.a.INSTANCE;
        if (xi.c.a(companion.a(), "sr_detect_animations") || companion.c(application).getPreferencesStore().b(bj.c.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, false)) {
            ej.t tVar2 = new ej.t();
            mkVar = new mk(tVar2, new ck(), new nk(oaVar, tVar2));
        } else {
            mkVar = null;
        }
        qj qjVar = mkVar != null ? new qj(mkVar, handler) : null;
        xe xeVar = new xe(ahVar, mkVar);
        bj bjVar = new bj();
        nm nmVar = new nm(ahVar);
        j jVar = new j(yjVar);
        cj cjVar = new cj(new ej.t(), (si.a) vj.c.getValue(), mkVar, bjVar, jVar);
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
        in inVar = new in(applicationContext, companion.c(application).getPreferencesStore());
        gn gnVar = new gn();
        ng ngVar = new ng();
        ahVar.getClass();
        ba w5Var = xi.c.a(companion.a(), "sr_new_image_processor") ? new w5(eVar) : new j7();
        n9 n9Var = new n9(aVar.n() ? SessionRecordingV1.EventPayload.b.POSITION_RELATIVE : SessionRecordingV1.EventPayload.b.POSITION_ABSOLUTE);
        g8 g8Var = new g8(ukVar);
        qj qjVar2 = qjVar;
        u7 u7Var = new u7();
        mk mkVar2 = mkVar;
        z9 z9Var = new z9();
        o9 o9Var = new o9(z9Var);
        e1 e1Var = new e1();
        p1 p1Var = new p1(e1Var);
        o3 o3Var = new o3();
        z3 z3Var = new z3(o3Var);
        l lVar = new l(companion.c(application).getPreferencesStore(), companion.c(application).getConfiguration());
        cj.c cVarM = uj.b.j(application).m();
        Intrinsics.checkNotNullExpressionValue(cVarM, "getInstance(application).session");
        ai aiVar = new ai(ahVar, lVar, cVarM, CollectionsKt.listOf(new v3[]{g8Var, u7Var, o9Var, p1Var, z3Var}), (vi.b) vj.d.getValue(), eVar.getBuildInformation());
        ta taVar = new ta(eVar, ahVar, rbVar);
        c4 c4Var = new c4(n9Var);
        ti tiVar = new ti();
        aj.c cVar = new aj.c("SessionReplayProcessor");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
        Intrinsics.checkNotNullParameter(yjVar, "sessionReplayMaskingStateManager");
        Intrinsics.checkNotNullParameter(ukVar, "samplingMode");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(i6Var, "onDrawObserver");
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(w4Var, "qualitySettings");
        Intrinsics.checkNotNullParameter(rbVar, "batchStorageProcessor");
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(list, "stoppableEventProviders");
        Intrinsics.checkNotNullParameter(tVar, "viewMutationEventProvider");
        Intrinsics.checkNotNullParameter(jnVar, "startStopEventProvider");
        Intrinsics.checkNotNullParameter(a2Var, "appStateEventProvider");
        Intrinsics.checkNotNullParameter(l0Var, "sessionStateManager");
        Intrinsics.checkNotNullParameter(handler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(mjVar, "lifecycleCallbacks");
        Intrinsics.checkNotNullParameter(bmVar, "throttleOperator");
        Intrinsics.checkNotNullParameter(oaVar, "srQuickLink");
        Intrinsics.checkNotNullParameter(xeVar, "forceMaskingResolver");
        Intrinsics.checkNotNullParameter(bjVar, "viewCache");
        Intrinsics.checkNotNullParameter(nmVar, "viewLightMaskingResolver");
        Intrinsics.checkNotNullParameter(jVar, "viewMaskingTagger");
        Intrinsics.checkNotNullParameter(cjVar, "androidViewToViewLightConverter");
        Intrinsics.checkNotNullParameter(inVar, "sessionReplayTreeLogger");
        Intrinsics.checkNotNullParameter(gnVar, "screenCapturer");
        Intrinsics.checkNotNullParameter(ngVar, "perViewBitmapCapturer");
        Intrinsics.checkNotNullParameter(w5Var, "recyclableViewAppearance");
        Intrinsics.checkNotNullParameter(aVar, "bridgeManager");
        Intrinsics.checkNotNullParameter(n9Var, "eventsToBatchProcessor");
        Intrinsics.checkNotNullParameter(g8Var, "recordingTypeProvider");
        Intrinsics.checkNotNullParameter(u7Var, "recordingStartTimeProvider");
        Intrinsics.checkNotNullParameter(z9Var, "lastEventTimeTracker");
        Intrinsics.checkNotNullParameter(o9Var, "lastEventTimeProvider");
        Intrinsics.checkNotNullParameter(e1Var, "etrScreenEventTracker");
        Intrinsics.checkNotNullParameter(p1Var, "etrScreenEventUrlProvider");
        Intrinsics.checkNotNullParameter(o3Var, "etrSessionEventTracker");
        Intrinsics.checkNotNullParameter(z3Var, "etrSessionEventUrlProvider");
        Intrinsics.checkNotNullParameter(aiVar, "urlGenerator");
        Intrinsics.checkNotNullParameter(taVar, "batchDispatcher");
        Intrinsics.checkNotNullParameter(c4Var, "screenViewEventProvider");
        Intrinsics.checkNotNullParameter(tiVar, "gestureEventViewMapper");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.b = ahVar;
        this.c = i6Var;
        this.d = jbVar;
        this.e = e0Var;
        this.f = w4Var;
        this.g = rbVar;
        this.h = a9Var;
        this.i = list;
        this.j = tVar;
        this.k = jnVar;
        this.l = a2Var;
        this.m = l0Var;
        this.n = handler;
        this.o = mjVar;
        this.p = bmVar;
        this.q = mkVar2;
        this.r = qjVar2;
        this.s = xeVar;
        this.t = bjVar;
        this.u = nmVar;
        this.v = cjVar;
        this.w = inVar;
        this.x = gnVar;
        this.y = ngVar;
        this.z = w5Var;
        this.A = aVar;
        this.B = n9Var;
        this.C = u7Var;
        this.D = aiVar;
        this.E = taVar;
        this.F = c4Var;
        this.G = tiVar;
        this.H = cVar;
        this.I = new Object();
        this.J = new wj.b(this);
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        i6Var.c = this;
        Intrinsics.checkNotNullParameter(bmVar, "<set-?>");
        i6Var.b = bmVar;
        synchronized (n9Var) {
            Intrinsics.checkNotNullParameter(z9Var, "listener");
            n9Var.d.add(z9Var);
        }
        n9Var.d(e1Var);
        n9Var.d(o3Var);
        if (qjVar2 == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        qjVar2.c = this;
    }

    public static final void h(d5 d5Var) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        if (d5Var.K && d5Var.A.n() && !d5Var.A.o()) {
            d5Var.A.b(true);
        }
    }

    public static final void i(d5 d5Var, long j, List list, q qVar) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(qVar, "$currentSessionState");
        synchronized (d5Var.I) {
            try {
                d5Var.B.c(list);
                d5Var.F.a.c(CollectionsKt.listOf(new c(j)));
                d5Var.l(d5Var.n(qVar));
                d5Var.F.a.c(CollectionsKt.listOf(new s3(j)));
                if (d5Var.b.c()) {
                    d5Var.j.b();
                    d5Var.z.g.a.evictAll();
                    sc scVar = d5Var.z.d;
                    scVar.a.a();
                    scVar.b.a();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        d5Var.C.a = j;
    }

    public static final void j(d5 d5Var, List list, q qVar) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(qVar, "$currentSessionState");
        synchronized (d5Var.I) {
            d5Var.B.c(list);
            d5Var.l(d5Var.n(qVar));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void k(d5 d5Var, sa saVar) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(saVar, "$batchToStore");
        try {
            d5Var.g.b(saVar);
            d5Var.E.a();
        } catch (Exception e) {
            wd.a(d5Var.H, "Something went wrong while trying to store or dispatch.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(hh hhVar, d5 d5Var, wi.c cVar, long j, q qVar, List list) {
        d5 d5Var2;
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$viewLight");
        Intrinsics.checkNotNullParameter(qVar, "$sessionState");
        Intrinsics.checkNotNullParameter(list, "$srEvents");
        try {
            if (hhVar == null) {
                d5Var.f(cVar, j, null, qVar, list);
                return;
            }
            try {
                gn.c cVar2 = (gn.c) hhVar.a();
                if (cVar2 == null) {
                    if (d5Var.A.n()) {
                        d5Var.f(cVar, j, null, qVar, list);
                    }
                } else {
                    try {
                        d5Var.f(cVar, j, cVar2, qVar, list);
                    } catch (Exception e) {
                        e = e;
                        d5Var2 = d5Var;
                        wd.a(d5Var2.H, "Something went wrong while processing sr events.", e);
                    }
                }
            } catch (Exception e2) {
                e = e2;
                d5Var2 = d5Var;
            }
        } catch (Exception e3) {
            e = e3;
            d5Var2 = hhVar;
        }
    }

    @Override // yj.vk
    public final void a(boolean z) {
        this.b.getClass();
        String str = xi.c.a(ni.a.INSTANCE.a(), "sr_new_image_processor") ? "new" : "old";
        this.H.j("Session Replay started with " + str + " processor");
        this.k.a(z);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.C.a = jCurrentTimeMillis;
        synchronized (this.I) {
            this.F.a.c(CollectionsKt.listOf(new s3(jCurrentTimeMillis)));
            Unit unit = Unit.INSTANCE;
        }
        this.A.B(this.c);
        qj qjVar = this.r;
        if (qjVar != null) {
            i6 i6Var = this.c;
            i6Var.getClass();
            Intrinsics.checkNotNullParameter(qjVar, "onPreDrawListener");
            i6Var.d.add(qjVar);
        }
        Activity activity = this.d.a.get();
        if (activity != null) {
            i6 i6Var2 = this.c;
            i6Var2.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            ViewTreeObserver viewTreeObserverA = i6Var2.a();
            if (viewTreeObserverA != null) {
                viewTreeObserverA.removeOnPreDrawListener(i6Var2);
                i6Var2.a.f("Listener to onDraw removed.");
            }
            i6Var2.e = new WeakReference<>(activity.getWindow());
            ViewTreeObserver viewTreeObserverA2 = i6Var2.a();
            if (viewTreeObserverA2 != null) {
                viewTreeObserverA2.addOnPreDrawListener(i6Var2);
                i6Var2.a.f("Listen to draws.");
            }
            this.c.onPreDraw();
        }
        this.o.a();
        this.e.getLifecycle().a(this.J);
        this.m.d = this;
        if (this.w.a.b(bj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false) && z) {
            in inVar = this.w;
            inVar.d = null;
            inVar.c = null;
            inVar.e = 0;
            if (inVar.f.exists()) {
                FilesKt.deleteRecursively(inVar.f);
            }
        }
        this.K = true;
    }

    @Override // yj.b0
    public final void b(final q qVar) {
        final List list;
        Intrinsics.checkNotNullParameter(qVar, "currentSessionState");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        a9 a9Var = this.h;
        synchronized (a9Var) {
            list = CollectionsKt.toList(a9Var.a);
            a9Var.a.clear();
        }
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: yj.a5
            @Override // java.lang.Runnable
            public final void run() {
                d5.i(this.a, jCurrentTimeMillis, list, qVar);
            }
        });
        Handler handler = this.n;
        d5 d5Var = this.c.c;
        if (d5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onDrawListener");
            d5Var = null;
        }
        handler.post(d5Var);
    }

    @Override // yj.vk
    public final void c(j5 j5Var) {
        Intrinsics.checkNotNullParameter(j5Var, "crashEvent");
        synchronized (this.I) {
            this.B.c(this.h.a());
            this.B.c(CollectionsKt.listOf(j5Var));
            this.F.a.c(CollectionsKt.listOf(new c(System.currentTimeMillis())));
            this.g.b(n(this.m.a()));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void d(Window window, wi.c cVar, q qVar, List<? extends da> list) {
        hh<gn.c> hhVarA;
        this.b.getClass();
        if (xi.c.a(ni.a.INSTANCE.a(), "sr_new_image_processor")) {
            this.y.a(cVar);
            gn.c cVar2 = new gn.c();
            hhVarA = new hh<>();
            hhVarA.c(cVar2);
        } else {
            gn gnVar = this.x;
            w4 w4Var = this.f;
            w4Var.getClass();
            float densityScaleDown = com.contentsquare.android.core.features.config.model.a.values()[w4Var.h].getDensityScaleDown();
            gnVar.getClass();
            Intrinsics.checkNotNullParameter(window, "window");
            hhVarA = gnVar.a.a(window, densityScaleDown);
        }
        g(cVar, hhVarA, qVar, list);
    }

    public final void e(final wi.c cVar, final long j, final hh<gn.c> hhVar, final q qVar, final List<? extends da> list) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(qVar, "sessionState");
        Intrinsics.checkNotNullParameter(list, "srEvents");
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: yj.y4
            @Override // java.lang.Runnable
            public final void run() {
                d5.m(hhVar, this, cVar, j, qVar, list);
            }
        });
    }

    public final void f(wi.c cVar, long j, gn.c cVar2, q qVar, List<? extends da> list) {
        wi.a aVar;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(qVar, "sessionState");
        Intrinsics.checkNotNullParameter(list, "srEvents");
        Bitmap bitmapCopy = null;
        if (!this.A.n()) {
            this.u.a(cVar, null);
        }
        bj.d dVar = this.w.a;
        bj.c cVar3 = bj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE;
        if (dVar.b(cVar3, false)) {
            in inVar = this.w;
            if (cVar2 != null && (aVar = cVar2.a) != null && (bitmap = aVar.getBitmap()) != null) {
                bitmapCopy = bitmap.copy(Bitmap.Config.RGB_565, false);
            }
            inVar.d = bitmapCopy;
            in inVar2 = this.w;
            inVar2.getClass();
            Intrinsics.checkNotNullParameter(cVar, "viewLight");
            inVar2.c = cVar;
        }
        if (cVar2 != null) {
            this.z.d(cVar, cVar2);
        }
        if (this.w.a.b(cVar3, false)) {
            this.w.b();
        }
        ArrayList arrayListA = this.j.a(cVar, j);
        synchronized (this.I) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ih) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.G.getClass();
                    ti.a(arrayList, cVar);
                }
                n9 n9Var = this.B;
                if (n9Var.c.c > n9Var.a) {
                    l(n(qVar));
                }
                this.B.c(list);
                this.B.c(arrayListA);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p();
    }

    public final void g(wi.c cVar, hh<gn.c> hhVar, q qVar, List<? extends da> list) {
        d5 d5Var;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f.e();
            this.H.f("Switching to worker thread");
            d5Var = this;
            try {
                d5Var.e(cVar, jCurrentTimeMillis, hhVar, qVar, list);
            } catch (Exception e) {
                e = e;
                wd.a(d5Var.H, "Something went wrong on completeUiThreadProcess.", e);
            }
        } catch (Exception e2) {
            e = e2;
            d5Var = this;
        }
    }

    public final void l(final sa saVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(saVar, "batchToStore");
        yk ykVar = k4.a;
        Runnable runnable = new Runnable() { // from class: yj.c5
            @Override // java.lang.Runnable
            public final void run() {
                d5.k(this.a, saVar);
            }
        };
        Intrinsics.checkNotNullParameter(runnable, "task");
        yk ykVar2 = k4.a;
        synchronized (ykVar2) {
            Intrinsics.checkNotNullParameter(runnable, "task");
            try {
                ykVar2.a.execute(runnable);
                z = true;
            } catch (RejectedExecutionException e) {
                ykVar2.b.g(e, "addTask failed");
                z = false;
            }
        }
        if (z) {
            return;
        }
        k4.b.h("the IOThreadPool is full, a task was skipped");
    }

    public final sa n(q qVar) {
        sa saVarA;
        synchronized (this.I) {
            saVarA = this.B.a(this.D.a(qVar));
            this.B.b();
        }
        return saVarA;
    }

    public final void o() {
        final List list;
        final q qVarA = this.m.a();
        a9 a9Var = this.h;
        synchronized (a9Var) {
            list = CollectionsKt.toList(a9Var.a);
            a9Var.a.clear();
        }
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: yj.z4
            @Override // java.lang.Runnable
            public final void run() {
                d5.j(this.a, list, qVarA);
            }
        });
    }

    public final void p() {
        if (!this.A.n() || this.A.o()) {
            return;
        }
        this.n.post(new Runnable() { // from class: yj.b5
            @Override // java.lang.Runnable
            public final void run() {
                d5.h(this.a);
            }
        });
    }

    @Override // yj.vk
    public final void a() {
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            ((i3) it.next()).a();
        }
        a9 a9Var = this.h;
        synchronized (a9Var) {
            a9Var.a.clear();
        }
        this.o.b();
        qj qjVar = this.r;
        if (qjVar != null) {
            i6 i6Var = this.c;
            i6Var.getClass();
            Intrinsics.checkNotNullParameter(qjVar, "onPreDrawListener");
            i6Var.d.remove(qjVar);
        }
        i6 i6Var2 = this.c;
        ViewTreeObserver viewTreeObserverA = i6Var2.a();
        if (viewTreeObserverA != null) {
            viewTreeObserverA.removeOnPreDrawListener(i6Var2);
            i6Var2.a.f("Listener to onDraw removed.");
        }
        this.t.b();
        this.z.g.a.evictAll();
        sc scVar = this.z.d;
        scVar.a.a();
        scVar.b.a();
        this.e.getLifecycle().d(this.J);
        this.A.b(false);
        this.A.B(null);
        this.m.d = null;
        this.K = false;
    }

    @Override // yj.x5
    public final void a(Window window) {
        List<? extends da> list;
        Intrinsics.checkNotNullParameter(window, "window");
        try {
            bm bmVar = this.p;
            w4 w4Var = this.f;
            bmVar.c = 1000 / w4Var.g;
            hk hkVar = w4Var.e;
            e5 e5Var = hkVar.a;
            hkVar.d = SystemClock.elapsedRealtime();
            mk mkVar = this.q;
            if (mkVar != null) {
                mkVar.a();
            }
            q qVarA = this.m.a();
            cj cjVar = this.v;
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            wi.c cVarB = cjVar.b(decorView, false);
            xe xeVar = this.s;
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
            lf lfVarA = xeVar.a(decorView2);
            nm nmVar = this.u;
            nmVar.getClass();
            Intrinsics.checkNotNullParameter(lfVarA, "forceMaskingSource");
            nmVar.b = lfVarA;
            a9 a9Var = this.h;
            synchronized (a9Var) {
                list = CollectionsKt.toList(a9Var.a);
                a9Var.a.clear();
            }
            if (this.A.n() && this.A.o()) {
                if (FlutterInterface.isFirstFlutterEventAdded()) {
                    g(cVarB, null, qVarA, list);
                    return;
                }
                return;
            }
            d(window, cVarB, qVarA, list);
        } catch (Throwable th2) {
            wd.a(this.H, "Something went wrong in onDraw.", th2);
        }
    }
}
