package ak;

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
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.contentsquare.android.api.bridge.flutter.FlutterInterface;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$EventPayload;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSingleWindowSessionReplayProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleWindowSessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SingleWindowSessionReplayProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,593:1\n1855#2,2:594\n800#2,11:596\n*S KotlinDebug\n*F\n+ 1 SingleWindowSessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SingleWindowSessionReplayProcessor\n*L\n289#1:594,2\n517#1:596,11\n*E\n"})
public final class d5 extends x5 implements vk, b0 {

    @NotNull
    public final di.a A;

    @NotNull
    public final n9 B;

    @NotNull
    public final u7 C;

    @NotNull
    public final ai D;

    @NotNull
    public final ta E;

    @NotNull
    public final c4 F;

    @NotNull
    public final ti G;

    @NotNull
    public final cj.c H;

    @NotNull
    public final Object I;

    @NotNull
    public final yj.b J;
    public boolean K;

    @NotNull
    public final ah b;

    @NotNull
    public final i6 c;

    @NotNull
    public final jb d;

    @NotNull
    public final androidx.view.e0 e;

    @NotNull
    public final w4 f;

    @NotNull
    public final rb g;

    @NotNull
    public final a9 h;

    @NotNull
    public final List<i3> i;

    @NotNull
    public final t j;

    @NotNull
    public final jn k;

    @NotNull
    public final a2 l;

    @NotNull
    public final l0 m;

    @NotNull
    public final Handler n;

    @NotNull
    public final mj o;

    @NotNull
    public final bm p;

    @Nullable
    public final mk q;

    @Nullable
    public final qj r;

    @NotNull
    public final xe s;

    @NotNull
    public final bj t;

    @NotNull
    public final nm u;

    @NotNull
    public final cj v;

    @NotNull
    public final in w;

    @NotNull
    public final gn x;

    @NotNull
    public final ng y;

    @NotNull
    public final ba z;

    public d5(Application application, ah ahVar, yj yjVar, uk ukVar, fj.e eVar, i6 i6Var, jb jbVar, androidx.view.e0 e0Var, w4 w4Var, rb rbVar, a9 a9Var, List list, t tVar, jn jnVar, a2 a2Var, l0 l0Var, oa oaVar, di.a aVar) {
        mk mkVar;
        Handler handler = new Handler(Looper.getMainLooper());
        mj mjVar = new mj(application, i6Var);
        bm bmVar = new bm(new gj.t(), handler, 200L);
        pi.a.Companion companion = pi.a.INSTANCE;
        if (zi.c.a(companion.a(), "sr_detect_animations") || companion.c(application).getPreferencesStore().b(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, false)) {
            gj.t tVar2 = new gj.t();
            mkVar = new mk(tVar2, new ck(), new nk(oaVar, tVar2));
        } else {
            mkVar = null;
        }
        qj qjVar = mkVar != null ? new qj(mkVar, handler) : null;
        xe xeVar = new xe(ahVar, mkVar);
        bj bjVar = new bj();
        nm nmVar = new nm(ahVar);
        j jVar = new j(yjVar);
        cj cjVar = new cj(new gj.t(), (ui.a) vj.c.getValue(), mkVar, bjVar, jVar);
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
        in inVar = new in(applicationContext, companion.c(application).getPreferencesStore());
        gn gnVar = new gn();
        ng ngVar = new ng();
        ahVar.getClass();
        ba w5Var = zi.c.a(companion.a(), "sr_new_image_processor") ? new w5(eVar) : new j7();
        n9 n9Var = new n9(aVar.n() ? SessionRecordingV1$EventPayload.b.POSITION_RELATIVE : SessionRecordingV1$EventPayload.b.POSITION_ABSOLUTE);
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
        ej.c cVarM = wj.b.j(application).m();
        Intrinsics.checkNotNullExpressionValue(cVarM, "getInstance(application).session");
        ai aiVar = new ai(ahVar, lVar, cVarM, CollectionsKt.listOf(new v3[]{g8Var, u7Var, o9Var, p1Var, z3Var}), (xi.b) vj.d.getValue(), eVar.getBuildInformation());
        ta taVar = new ta(eVar, ahVar, rbVar);
        c4 c4Var = new c4(n9Var);
        ti tiVar = new ti();
        cj.c cVar = new cj.c("SessionReplayProcessor");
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
        this.J = new yj.b(this);
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        i6Var.c = this;
        Intrinsics.checkNotNullParameter(bmVar, "<set-?>");
        i6Var.b = bmVar;
        synchronized (n9Var) {
            Intrinsics.checkNotNullParameter(z9Var, "listener");
            n9Var.d.add(z9Var);
        }
        n9Var.c(e1Var);
        n9Var.c(o3Var);
        if (qjVar2 == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        qjVar2.c = this;
    }

    public static final void e(d5 d5Var) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        if (d5Var.K && d5Var.A.n() && !d5Var.A.o()) {
            d5Var.A.b(true);
        }
    }

    public static final void f(d5 d5Var, long j, List list, q qVar) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(qVar, "$currentSessionState");
        synchronized (d5Var.I) {
            try {
                d5Var.B.d(list);
                d5Var.F.a.d(CollectionsKt.listOf(new c(j)));
                d5Var.i(d5Var.o(qVar));
                d5Var.F.a.d(CollectionsKt.listOf(new s3(j)));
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

    public static final void g(d5 d5Var, sa saVar) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(saVar, "$batchToStore");
        try {
            d5Var.g.b(saVar);
            d5Var.E.a();
        } catch (Exception e) {
            wd.a(d5Var.H, "Something went wrong while trying to store or dispatch.", e);
        }
    }

    public static final void h(d5 d5Var, List list, q qVar) {
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(qVar, "$currentSessionState");
        synchronized (d5Var.I) {
            d5Var.B.d(list);
            d5Var.i(d5Var.o(qVar));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j(hh hhVar, d5 d5Var, yi.c cVar, long j, q qVar, List list) {
        d5 d5Var2;
        Intrinsics.checkNotNullParameter(d5Var, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$viewLight");
        Intrinsics.checkNotNullParameter(qVar, "$sessionState");
        Intrinsics.checkNotNullParameter(list, "$srEvents");
        try {
            if (hhVar == null) {
                d5Var.m(cVar, j, null, qVar, list);
                return;
            }
            try {
                gn.c cVar2 = (gn.c) hhVar.a();
                if (cVar2 == null) {
                    if (d5Var.A.n()) {
                        d5Var.m(cVar, j, null, qVar, list);
                    }
                } else {
                    try {
                        d5Var.m(cVar, j, cVar2, qVar, list);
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

    @Override // ak.vk
    public final void a(boolean z) {
        this.b.getClass();
        String str = zi.c.a(pi.a.INSTANCE.a(), "sr_new_image_processor") ? "new" : "old";
        this.H.j("Session Replay started with " + str + " processor");
        this.k.a(z);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.C.a = jCurrentTimeMillis;
        synchronized (this.I) {
            this.F.a.d(CollectionsKt.listOf(new s3(jCurrentTimeMillis)));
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
        if (this.w.a.b(dj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false) && z) {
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

    @Override // ak.x5
    public final void b(@NotNull Window window) {
        List<? extends da> list;
        Intrinsics.checkNotNullParameter(window, "window");
        try {
            bm bmVar = this.p;
            w4 w4Var = this.f;
            bmVar.c = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT / w4Var.g;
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
            yi.c cVarB = cjVar.b(decorView, false);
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
            if (!this.A.n() || !this.A.o()) {
                k(window, cVarB, qVarA, list);
            } else if (FlutterInterface.isFirstFlutterEventAdded()) {
                n(cVarB, null, qVarA, list);
            }
        } catch (Throwable th2) {
            wd.a(this.H, "Something went wrong in onDraw.", th2);
        }
    }

    @Override // ak.vk
    public final void c(@NotNull j5 j5Var) {
        Intrinsics.checkNotNullParameter(j5Var, "crashEvent");
        synchronized (this.I) {
            this.B.d(this.h.a());
            this.B.d(CollectionsKt.listOf(j5Var));
            this.F.a.d(CollectionsKt.listOf(new c(System.currentTimeMillis())));
            this.g.b(o(this.m.a()));
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // ak.b0
    public final void d(@NotNull final q qVar) {
        final List list;
        Intrinsics.checkNotNullParameter(qVar, "currentSessionState");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        a9 a9Var = this.h;
        synchronized (a9Var) {
            list = CollectionsKt.toList(a9Var.a);
            a9Var.a.clear();
        }
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: ak.a5
            @Override // java.lang.Runnable
            public final void run() {
                d5.f(this.a, jCurrentTimeMillis, list, qVar);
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

    public final void i(@NotNull final sa saVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(saVar, "batchToStore");
        yk ykVar = k4.a;
        Runnable runnable = new Runnable() { // from class: ak.c5
            @Override // java.lang.Runnable
            public final void run() {
                d5.g(this.a, saVar);
            }
        };
        Intrinsics.checkNotNullParameter(runnable, "task");
        yk ykVar2 = k4.a;
        synchronized (ykVar2) {
            try {
                Intrinsics.checkNotNullParameter(runnable, "task");
                try {
                    ykVar2.a.execute(runnable);
                    z = true;
                } catch (RejectedExecutionException e) {
                    ykVar2.b.g(e, "addTask failed");
                    z = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            return;
        }
        k4.b.h("the IOThreadPool is full, a task was skipped");
    }

    public final void k(Window window, yi.c cVar, q qVar, List<? extends da> list) {
        hh<gn.c> hhVarA;
        this.b.getClass();
        if (zi.c.a(pi.a.INSTANCE.a(), "sr_new_image_processor")) {
            this.y.a(cVar);
            gn.c cVar2 = new gn.c();
            hhVarA = new hh<>();
            hhVarA.b(cVar2);
        } else {
            gn gnVar = this.x;
            w4 w4Var = this.f;
            w4Var.getClass();
            float densityScaleDown = com.contentsquare.android.core.features.config.model.a.values()[w4Var.h].getDensityScaleDown();
            gnVar.getClass();
            Intrinsics.checkNotNullParameter(window, "window");
            hhVarA = gnVar.a.a(window, densityScaleDown);
        }
        n(cVar, hhVarA, qVar, list);
    }

    public final void l(@NotNull final yi.c cVar, final long j, @Nullable final hh<gn.c> hhVar, @NotNull final q qVar, @NotNull final List<? extends da> list) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(qVar, "sessionState");
        Intrinsics.checkNotNullParameter(list, "srEvents");
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: ak.y4
            @Override // java.lang.Runnable
            public final void run() {
                d5.j(hhVar, this, cVar, j, qVar, list);
            }
        });
    }

    public final void m(@NotNull yi.c cVar, long j, @Nullable gn.c cVar2, @NotNull q qVar, @NotNull List<? extends da> list) {
        yi.a aVar;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(qVar, "sessionState");
        Intrinsics.checkNotNullParameter(list, "srEvents");
        Bitmap bitmapCopy = null;
        if (!this.A.n()) {
            this.u.a(cVar, null);
        }
        dj.d dVar = this.w.a;
        dj.c cVar3 = dj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE;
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
        ArrayList arrayListB = this.j.b(cVar, j);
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
                    i(o(qVar));
                }
                this.B.d(list);
                this.B.d(arrayListB);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        q();
    }

    public final void n(yi.c cVar, hh<gn.c> hhVar, q qVar, List<? extends da> list) {
        d5 d5Var;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f.d();
            this.H.f("Switching to worker thread");
            d5Var = this;
            try {
                d5Var.l(cVar, jCurrentTimeMillis, hhVar, qVar, list);
            } catch (Exception e) {
                e = e;
                wd.a(d5Var.H, "Something went wrong on completeUiThreadProcess.", e);
            }
        } catch (Exception e2) {
            e = e2;
            d5Var = this;
        }
    }

    public final sa o(q qVar) {
        sa saVarA;
        synchronized (this.I) {
            saVarA = this.B.a(this.D.a(qVar));
            this.B.b();
        }
        return saVarA;
    }

    public final void p() {
        final List list;
        final q qVarA = this.m.a();
        a9 a9Var = this.h;
        synchronized (a9Var) {
            list = CollectionsKt.toList(a9Var.a);
            a9Var.a.clear();
        }
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: ak.z4
            @Override // java.lang.Runnable
            public final void run() {
                d5.h(this.a, list, qVarA);
            }
        });
    }

    public final void q() {
        if (!this.A.n() || this.A.o()) {
            return;
        }
        this.n.post(new Runnable() { // from class: ak.b5
            @Override // java.lang.Runnable
            public final void run() {
                d5.e(this.a);
            }
        });
    }

    @Override // ak.vk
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
}
