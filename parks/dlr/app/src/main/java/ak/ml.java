package ak;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.contentsquare.android.api.bridge.flutter.FlutterInterface;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$EventPayload;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nMultiWindowSessionReplayProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWindowSessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MultiWindowSessionReplayProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,700:1\n1855#2,2:701\n1855#2,2:703\n1855#2,2:705\n1559#2:707\n1590#2,4:708\n800#2,11:712\n*S KotlinDebug\n*F\n+ 1 MultiWindowSessionReplayProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MultiWindowSessionReplayProcessor\n*L\n263#1:701,2\n277#1:703,2\n427#1:705,2\n455#1:707\n455#1:708,4\n659#1:712,11\n*E\n"})
public final class ml implements vk, b0, qk0.e, di.b {

    @NotNull
    public final cj A;

    @NotNull
    public final ti B;

    @NotNull
    public final hg C;

    @NotNull
    public final in D;

    @NotNull
    public final rk E;

    @NotNull
    public final cj.c F;

    @NotNull
    public final Object G;
    public boolean H;
    public boolean I;

    @NotNull
    public final yj.a J;

    @NotNull
    public final Lazy K;

    @NotNull
    public final Application a;

    @NotNull
    public final ah b;

    @NotNull
    public final androidx.view.e0 c;

    @NotNull
    public final di.a d;

    @NotNull
    public final l0 e;

    @NotNull
    public final w4 f;

    @NotNull
    public final rb g;

    @NotNull
    public final ta h;

    @NotNull
    public final a2 i;

    @NotNull
    public final vh j;

    @NotNull
    public final a9 k;

    @NotNull
    public final Handler l;

    @NotNull
    public final List<i3> m;

    @NotNull
    public final t n;

    @NotNull
    public final u7 o;

    @NotNull
    public final bm p;

    @NotNull
    public final ai q;

    @NotNull
    public final ba r;

    @NotNull
    public final n9 s;

    @NotNull
    public final jn t;

    @NotNull
    public final hm u;

    @NotNull
    public final c4 v;

    @Nullable
    public final mk w;

    @NotNull
    public final xe x;

    @NotNull
    public final bj y;

    @NotNull
    public final nm z;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qk0.h.values().length];
            try {
                iArr[qk0.h.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qk0.h.PHONE_WINDOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[qk0.h.POPUP_WINDOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[qk0.h.TOOLTIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[qk0.h.TOAST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public static final class b extends Lambda implements Function0<Boolean> {
        public b() {
            super(0);
        }

        public final Object invoke() {
            ml.this.x();
            return Boolean.TRUE;
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            ml.this.x();
            return Unit.INSTANCE;
        }
    }

    public static final class d extends Lambda implements Function1<MotionEvent, Unit> {
        public d() {
            super(1);
        }

        public final Object invoke(Object obj) {
            MotionEvent motionEvent = (MotionEvent) obj;
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            ml.this.u.a(motionEvent);
            vh vhVar = ml.this.j;
            synchronized (vhVar) {
                Intrinsics.checkNotNullParameter(motionEvent, "event");
                vhVar.d.b(motionEvent);
            }
            return Unit.INSTANCE;
        }
    }

    public static final class e extends Lambda implements Function1<View, Unit> {
        public e() {
            super(1);
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "decorView");
            ml.this.k(view);
            return Unit.INSTANCE;
        }
    }

    public ml(Application application, ah ahVar, uk ukVar, yj yjVar, fj.e eVar, androidx.view.e0 e0Var, di.a aVar, l0 l0Var, w4 w4Var, rb rbVar, a2 a2Var, vh vhVar, a9 a9Var, List list, t tVar, jn jnVar, hm hmVar, oa oaVar) {
        c4 c4Var;
        pi.a.Companion c0284a;
        oa oaVar2;
        mk mkVar;
        ta taVar = new ta(eVar, ahVar, rbVar);
        Handler handler = new Handler(Looper.getMainLooper());
        g8 g8Var = new g8(ukVar);
        z9 z9Var = new z9();
        o9 o9Var = new o9(z9Var);
        e1 e1Var = new e1();
        p1 p1Var = new p1(e1Var);
        o3 o3Var = new o3();
        z3 z3Var = new z3(o3Var);
        u7 u7Var = new u7();
        bm bmVar = new bm(new gj.t(), handler, 200L);
        pi.a.Companion c0284a2 = pi.a.INSTANCE;
        l lVar = new l(c0284a2.c(application).getPreferencesStore(), c0284a2.c(application).getConfiguration());
        ej.c cVarM = wj.b.j(application).m();
        Intrinsics.checkNotNullExpressionValue(cVarM, "getInstance(application).session");
        ai aiVar = new ai(ahVar, lVar, cVarM, CollectionsKt.listOf(new v3[]{g8Var, u7Var, o9Var, p1Var, z3Var}), (xi.b) vj.d.getValue(), eVar.getBuildInformation());
        ahVar.getClass();
        ba w5Var = zi.c.a(c0284a2.a(), "sr_new_image_processor") ? new w5(eVar) : new j7();
        n9 n9Var = new n9(aVar.n() ? SessionRecordingV1$EventPayload.b.POSITION_RELATIVE : SessionRecordingV1$EventPayload.b.POSITION_ABSOLUTE);
        c4 c4Var2 = new c4(n9Var);
        if (!zi.c.a(c0284a2.a(), "sr_detect_animations")) {
            c0284a = c0284a2;
            c4Var = c4Var2;
            if (!c0284a.c(application).getPreferencesStore().b(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, false)) {
                mkVar = null;
                oaVar2 = oaVar;
            }
            xe xeVar = new xe(ahVar, mkVar);
            bj bjVar = new bj();
            nm nmVar = new nm(ahVar);
            j jVar = new j(yjVar);
            mk mkVar2 = mkVar;
            cj cjVar = new cj(new gj.t(), (ui.a) vj.c.getValue(), mkVar2, bjVar, jVar);
            ti tiVar = new ti();
            hg hgVar = new hg();
            Context applicationContext = application.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
            in inVar = new in(applicationContext, c0284a.c(application).getPreferencesStore());
            rk rkVar = new rk(ahVar, inVar);
            cj.c cVar = new cj.c("SessionReplayProcessor");
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
            Intrinsics.checkNotNullParameter(ukVar, "samplingMode");
            Intrinsics.checkNotNullParameter(yjVar, "sessionReplayMaskingStateManager");
            Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
            Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(aVar, "bridgeManager");
            Intrinsics.checkNotNullParameter(l0Var, "sessionStateManager");
            Intrinsics.checkNotNullParameter(w4Var, "qualitySettings");
            Intrinsics.checkNotNullParameter(rbVar, "batchStorageProcessor");
            Intrinsics.checkNotNullParameter(taVar, "batchDispatcher");
            Intrinsics.checkNotNullParameter(a2Var, "appStateEventProvider");
            Intrinsics.checkNotNullParameter(vhVar, "gestureEventProvider");
            Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
            Intrinsics.checkNotNullParameter(handler, "mainThreadHandler");
            Intrinsics.checkNotNullParameter(g8Var, "recordingTypeProvider");
            Intrinsics.checkNotNullParameter(list, "stoppableEventProviders");
            Intrinsics.checkNotNullParameter(tVar, "viewMutationEventProvider");
            Intrinsics.checkNotNullParameter(z9Var, "lastEventTimeTracker");
            Intrinsics.checkNotNullParameter(o9Var, "lastEventTimeProvider");
            Intrinsics.checkNotNullParameter(e1Var, "etrScreenEventTracker");
            Intrinsics.checkNotNullParameter(p1Var, "etrScreenEventUrlProvider");
            Intrinsics.checkNotNullParameter(o3Var, "etrSessionEventTracker");
            Intrinsics.checkNotNullParameter(z3Var, "etrSessionEventUrlProvider");
            Intrinsics.checkNotNullParameter(u7Var, "recordingStartTimeProvider");
            Intrinsics.checkNotNullParameter(bmVar, "throttleOperator");
            Intrinsics.checkNotNullParameter(aiVar, "urlGenerator");
            Intrinsics.checkNotNullParameter(w5Var, "recyclableViewAppearance");
            Intrinsics.checkNotNullParameter(n9Var, "eventsToBatchProcessor");
            Intrinsics.checkNotNullParameter(jnVar, "startStopEventProvider");
            Intrinsics.checkNotNullParameter(hmVar, "multiWindowTouchEventProvider");
            c4 c4Var3 = c4Var;
            Intrinsics.checkNotNullParameter(c4Var3, "screenViewEventProvider");
            Intrinsics.checkNotNullParameter(oaVar2, "srQuickLink");
            Intrinsics.checkNotNullParameter(xeVar, "forceMaskingResolver");
            Intrinsics.checkNotNullParameter(bjVar, "viewCache");
            Intrinsics.checkNotNullParameter(nmVar, "viewLightMaskingResolver");
            Intrinsics.checkNotNullParameter(jVar, "viewMaskingTagger");
            Intrinsics.checkNotNullParameter(cjVar, "androidViewToViewLightConverter");
            Intrinsics.checkNotNullParameter(tiVar, "gestureEventViewMapper");
            Intrinsics.checkNotNullParameter(hgVar, "windowManager");
            Intrinsics.checkNotNullParameter(inVar, "sessionReplayTreeLogger");
            Intrinsics.checkNotNullParameter(rkVar, "screenCapturer");
            Intrinsics.checkNotNullParameter(cVar, "logger");
            this.a = application;
            this.b = ahVar;
            this.c = e0Var;
            this.d = aVar;
            this.e = l0Var;
            this.f = w4Var;
            this.g = rbVar;
            this.h = taVar;
            this.i = a2Var;
            this.j = vhVar;
            this.k = a9Var;
            this.l = handler;
            this.m = list;
            this.n = tVar;
            this.o = u7Var;
            this.p = bmVar;
            this.q = aiVar;
            this.r = w5Var;
            this.s = n9Var;
            this.t = jnVar;
            this.u = hmVar;
            this.v = c4Var3;
            this.w = mkVar2;
            this.x = xeVar;
            this.y = bjVar;
            this.z = nmVar;
            this.A = cjVar;
            this.B = tiVar;
            this.C = hgVar;
            this.D = inVar;
            this.E = rkVar;
            this.F = cVar;
            this.G = new Object();
            this.J = new yj.a(this);
            this.K = LazyKt.lazy(new wl(this));
        }
        c4Var = c4Var2;
        c0284a = c0284a2;
        gj.t tVar2 = new gj.t();
        oaVar2 = oaVar;
        mkVar = new mk(tVar2, new ck(), new nk(oaVar2, tVar2));
        xe xeVar2 = new xe(ahVar, mkVar);
        bj bjVar2 = new bj();
        nm nmVar2 = new nm(ahVar);
        j jVar2 = new j(yjVar);
        mk mkVar3 = mkVar;
        cj cjVar2 = new cj(new gj.t(), (ui.a) vj.c.getValue(), mkVar3, bjVar2, jVar2);
        ti tiVar2 = new ti();
        hg hgVar2 = new hg();
        Context applicationContext2 = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "application.applicationContext");
        in inVar2 = new in(applicationContext2, c0284a.c(application).getPreferencesStore());
        rk rkVar2 = new rk(ahVar, inVar2);
        cj.c cVar2 = new cj.c("SessionReplayProcessor");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
        Intrinsics.checkNotNullParameter(ukVar, "samplingMode");
        Intrinsics.checkNotNullParameter(yjVar, "sessionReplayMaskingStateManager");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(aVar, "bridgeManager");
        Intrinsics.checkNotNullParameter(l0Var, "sessionStateManager");
        Intrinsics.checkNotNullParameter(w4Var, "qualitySettings");
        Intrinsics.checkNotNullParameter(rbVar, "batchStorageProcessor");
        Intrinsics.checkNotNullParameter(taVar, "batchDispatcher");
        Intrinsics.checkNotNullParameter(a2Var, "appStateEventProvider");
        Intrinsics.checkNotNullParameter(vhVar, "gestureEventProvider");
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(handler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(g8Var, "recordingTypeProvider");
        Intrinsics.checkNotNullParameter(list, "stoppableEventProviders");
        Intrinsics.checkNotNullParameter(tVar, "viewMutationEventProvider");
        Intrinsics.checkNotNullParameter(z9Var, "lastEventTimeTracker");
        Intrinsics.checkNotNullParameter(o9Var, "lastEventTimeProvider");
        Intrinsics.checkNotNullParameter(e1Var, "etrScreenEventTracker");
        Intrinsics.checkNotNullParameter(p1Var, "etrScreenEventUrlProvider");
        Intrinsics.checkNotNullParameter(o3Var, "etrSessionEventTracker");
        Intrinsics.checkNotNullParameter(z3Var, "etrSessionEventUrlProvider");
        Intrinsics.checkNotNullParameter(u7Var, "recordingStartTimeProvider");
        Intrinsics.checkNotNullParameter(bmVar, "throttleOperator");
        Intrinsics.checkNotNullParameter(aiVar, "urlGenerator");
        Intrinsics.checkNotNullParameter(w5Var, "recyclableViewAppearance");
        Intrinsics.checkNotNullParameter(n9Var, "eventsToBatchProcessor");
        Intrinsics.checkNotNullParameter(jnVar, "startStopEventProvider");
        Intrinsics.checkNotNullParameter(hmVar, "multiWindowTouchEventProvider");
        c4 c4Var4 = c4Var;
        Intrinsics.checkNotNullParameter(c4Var4, "screenViewEventProvider");
        Intrinsics.checkNotNullParameter(oaVar2, "srQuickLink");
        Intrinsics.checkNotNullParameter(xeVar2, "forceMaskingResolver");
        Intrinsics.checkNotNullParameter(bjVar2, "viewCache");
        Intrinsics.checkNotNullParameter(nmVar2, "viewLightMaskingResolver");
        Intrinsics.checkNotNullParameter(jVar2, "viewMaskingTagger");
        Intrinsics.checkNotNullParameter(cjVar2, "androidViewToViewLightConverter");
        Intrinsics.checkNotNullParameter(tiVar2, "gestureEventViewMapper");
        Intrinsics.checkNotNullParameter(hgVar2, "windowManager");
        Intrinsics.checkNotNullParameter(inVar2, "sessionReplayTreeLogger");
        Intrinsics.checkNotNullParameter(rkVar2, "screenCapturer");
        Intrinsics.checkNotNullParameter(cVar2, "logger");
        this.a = application;
        this.b = ahVar;
        this.c = e0Var;
        this.d = aVar;
        this.e = l0Var;
        this.f = w4Var;
        this.g = rbVar;
        this.h = taVar;
        this.i = a2Var;
        this.j = vhVar;
        this.k = a9Var;
        this.l = handler;
        this.m = list;
        this.n = tVar;
        this.o = u7Var;
        this.p = bmVar;
        this.q = aiVar;
        this.r = w5Var;
        this.s = n9Var;
        this.t = jnVar;
        this.u = hmVar;
        this.v = c4Var4;
        this.w = mkVar3;
        this.x = xeVar2;
        this.y = bjVar2;
        this.z = nmVar2;
        this.A = cjVar2;
        this.B = tiVar2;
        this.C = hgVar2;
        this.D = inVar2;
        this.E = rkVar2;
        this.F = cVar2;
        this.G = new Object();
        this.J = new yj.a(this);
        this.K = LazyKt.lazy(new wl(this));
    }

    public static final void f(hh hhVar, ml mlVar, yi.c cVar, long j, q qVar, List list) {
        ml mlVar2;
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$viewLight");
        Intrinsics.checkNotNullParameter(qVar, "$sessionState");
        Intrinsics.checkNotNullParameter(list, "$srEvents");
        if (hhVar != null) {
            try {
                gn.c cVar2 = (gn.c) hhVar.a();
                if (cVar2 == null) {
                    return;
                }
                try {
                    mlVar.n(cVar, j, cVar2, qVar, list);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    mlVar2 = mlVar;
                }
            } catch (Exception e3) {
                e = e3;
                mlVar2 = mlVar;
            }
        } else {
            mlVar2 = mlVar;
            try {
                mlVar2.n(cVar, j, null, qVar, list);
                return;
            } catch (Exception e4) {
                e = e4;
            }
        }
        wd.a(mlVar2.F, "Something went wrong while processing sr events.", e);
    }

    public static final void g(ml mlVar) {
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        mlVar.s();
    }

    public static final void h(ml mlVar, long j, List list, q qVar) {
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(qVar, "$currentSessionState");
        synchronized (mlVar.G) {
            try {
                mlVar.s.d(list);
                mlVar.v.a.d(CollectionsKt.listOf(new ak.c(j)));
                mlVar.e(mlVar.p(qVar));
                mlVar.v.a.d(CollectionsKt.listOf(new s3(j)));
                if (mlVar.b.c()) {
                    mlVar.n.b();
                    mlVar.r.g.a.evictAll();
                    sc scVar = mlVar.r.d;
                    scVar.a.a();
                    scVar.b.a();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        mlVar.o.a = j;
    }

    public static final void i(ml mlVar, sa saVar) {
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        Intrinsics.checkNotNullParameter(saVar, "$batchToStore");
        try {
            mlVar.g.b(saVar);
            mlVar.h.a();
        } catch (Exception e2) {
            wd.a(mlVar.F, "Something went wrong while trying to store or dispatch.", e2);
        }
    }

    public static final void j(ml mlVar, List list, q qVar) {
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        Intrinsics.checkNotNullParameter(list, "$currentSrEvents");
        Intrinsics.checkNotNullParameter(qVar, "$currentSessionState");
        synchronized (mlVar.G) {
            mlVar.s.d(list);
            mlVar.e(mlVar.p(qVar));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void r(ml mlVar) {
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        mlVar.s();
    }

    public static final void t(ml mlVar) {
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        if (mlVar.H && mlVar.d.n() && !mlVar.d.o()) {
            mlVar.d.b(true);
        }
    }

    public static final void v(ml mlVar) {
        Intrinsics.checkNotNullParameter(mlVar, "this$0");
        mlVar.s();
    }

    @Override // ak.vk
    public final void a(boolean z) {
        this.b.getClass();
        String str = zi.c.a(pi.a.INSTANCE.a(), "sr_new_image_processor") ? "new" : "old";
        this.F.j("Session Replay started with " + str + " processor");
        this.t.a(z);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.o.a = jCurrentTimeMillis;
        synchronized (this.G) {
            this.v.a.d(CollectionsKt.listOf(new s3(jCurrentTimeMillis)));
            Unit unit = Unit.INSTANCE;
        }
        this.d.B(this);
        qk0.a.a().add(this);
        Iterator it = qk0.a.b().iterator();
        while (it.hasNext()) {
            b((View) it.next(), true);
        }
        this.c.getLifecycle().a(this.J);
        this.e.d = this;
        if (this.D.a.b(dj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false) && z) {
            in inVar = this.D;
            inVar.d = null;
            inVar.c = null;
            inVar.e = 0;
            if (inVar.f.exists()) {
                FilesKt.deleteRecursively(inVar.f);
            }
        }
        this.H = true;
        s();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    public final void b(@NotNull View view, boolean z) {
        View viewPeekDecorView;
        Unit unit;
        Intrinsics.checkNotNullParameter(view, "view");
        if (a.a[qk0.i.e(view).ordinal()] == 1) {
            return;
        }
        if (!z) {
            Window windowA = qk0.i.a(view);
            if (windowA == null || (viewPeekDecorView = windowA.peekDecorView()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(viewPeekDecorView, "peekDecorView()");
            this.C.b(viewPeekDecorView);
            return;
        }
        Window windowA2 = qk0.i.a(view);
        if (windowA2 == null) {
            unit = null;
        } else if (qk0.i.d(view) == 0) {
            qk0.i.f(windowA2, new e());
            unit = Unit.INSTANCE;
        } else {
            View viewPeekDecorView2 = windowA2.peekDecorView();
            if (viewPeekDecorView2 != null) {
                Intrinsics.checkNotNullExpressionValue(viewPeekDecorView2, "peekDecorView()");
                k(viewPeekDecorView2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        }
        if (unit == null) {
            k(view);
        }
    }

    @Override // ak.vk
    public final void c(@NotNull j5 j5Var) {
        Intrinsics.checkNotNullParameter(j5Var, "event");
        synchronized (this.G) {
            this.s.d(this.k.a());
            this.s.d(CollectionsKt.listOf(j5Var));
            this.v.a.d(CollectionsKt.listOf(new ak.c(System.currentTimeMillis())));
            this.g.b(p(this.e.a()));
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // ak.b0
    public final void d(@NotNull final q qVar) {
        final List list;
        Intrinsics.checkNotNullParameter(qVar, "currentSessionState");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        a9 a9Var = this.k;
        synchronized (a9Var) {
            list = CollectionsKt.toList(a9Var.a);
            a9Var.a.clear();
        }
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: ak.hl
            @Override // java.lang.Runnable
            public final void run() {
                ml.h(this.a, jCurrentTimeMillis, list, qVar);
            }
        });
        z();
    }

    public final void e(@NotNull final sa saVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(saVar, "batchToStore");
        yk ykVar = k4.a;
        Runnable runnable = new Runnable() { // from class: ak.jl
            @Override // java.lang.Runnable
            public final void run() {
                ml.i(this.a, saVar);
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
                } catch (RejectedExecutionException e2) {
                    ykVar2.b.g(e2, "addTask failed");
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

    public final void k(View view) {
        hg hgVar = this.C;
        tf tfVar = new tf(new b(), new c(), new d());
        hgVar.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tfVar, "callbacks");
        synchronized (hgVar.a) {
            try {
                view.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) tfVar.f.getValue());
                view.getViewTreeObserver().addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) tfVar.e.getValue());
                Window windowA = qk0.i.a(view);
                if (windowA != null) {
                    qk0.i.c(windowA).add((qk0.g) tfVar.d.getValue());
                }
                hgVar.a.put(view, tfVar);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00ad A[Catch: Exception -> 0x00d4, TryCatch #0 {Exception -> 0x00d4, blocks: (B:11:0x0067, B:12:0x00a7, B:14:0x00ad, B:16:0x00ba, B:18:0x00ce, B:22:0x00d6, B:23:0x00da, B:25:0x00e0), top: B:30:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00ce A[Catch: Exception -> 0x00d4, TryCatch #0 {Exception -> 0x00d4, blocks: (B:11:0x0067, B:12:0x00a7, B:14:0x00ad, B:16:0x00ba, B:18:0x00ce, B:22:0x00d6, B:23:0x00da, B:25:0x00e0), top: B:30:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00e0 A[Catch: Exception -> 0x00d4, LOOP:1: B:23:0x00da->B:25:0x00e0, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d4, blocks: (B:11:0x0067, B:12:0x00a7, B:14:0x00ad, B:16:0x00ba, B:18:0x00ce, B:22:0x00d6, B:23:0x00da, B:25:0x00e0), top: B:30:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7 A[SYNTHETIC] */
    public final void l(List<? extends View> list, yi.c cVar, q qVar, List<? extends da> list2) {
        float f;
        int[] iArr;
        ArrayList arrayList;
        Iterator it;
        CountDownLatch countDownLatchA;
        rk rkVar = this.E;
        w4 w4Var = this.f;
        w4Var.getClass();
        float densityScaleDown = com.contentsquare.android.core.features.config.model.a.values()[w4Var.h].getDensityScaleDown();
        rkVar.getClass();
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(list, "roots");
        hh<gn.c> hhVar = new hh<>();
        rkVar.a.getClass();
        pi.a.Companion c0284a = pi.a.INSTANCE;
        if (zi.c.a(c0284a.a(), "sr_new_image_processor")) {
            rkVar.d.a(cVar);
        }
        if (!list.isEmpty()) {
            if (rkVar.b.a.b(dj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false)) {
                View view = (View) CollectionsKt.first(list);
                float f2 = view.getContext().getResources().getDisplayMetrics().density;
                gn.c cVar2 = rkVar.e;
                int width = view.getWidth();
                int height = view.getHeight();
                f = f2 * densityScaleDown;
                cVar2.c = f;
                cVar2.a.l(MathKt.roundToInt(width / f), MathKt.roundToInt(height / cVar2.c));
                iArr = new int[2];
                arrayList = new ArrayList();
                for (View view2 : list) {
                    if (androidx.core.view.r0.T(view2)) {
                        view2.getLocationOnScreen(iArr);
                        float f3 = f;
                        countDownLatchA = rkVar.f.a(rkVar.e, view2, iArr[0], iArr[1], f3);
                        if (countDownLatchA != null) {
                            arrayList.add(countDownLatchA);
                        }
                        f = f3;
                    }
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((CountDownLatch) it.next()).await(1000L, TimeUnit.MILLISECONDS);
                }
            } else {
                rkVar.a.getClass();
                if (!zi.c.a(c0284a.a(), "sr_new_image_processor")) {
                    try {
                        View view3 = (View) CollectionsKt.first(list);
                        float f4 = view3.getContext().getResources().getDisplayMetrics().density;
                        gn.c cVar3 = rkVar.e;
                        int width2 = view3.getWidth();
                        int height2 = view3.getHeight();
                        f = f4 * densityScaleDown;
                        cVar3.c = f;
                        cVar3.a.l(MathKt.roundToInt(width2 / f), MathKt.roundToInt(height2 / cVar3.c));
                        iArr = new int[2];
                        arrayList = new ArrayList();
                        while (r5.hasNext()) {
                            if (androidx.core.view.r0.T(view2)) {
                                view2.getLocationOnScreen(iArr);
                                float f5 = f;
                                countDownLatchA = rkVar.f.a(rkVar.e, view2, iArr[0], iArr[1], f5);
                                if (countDownLatchA != null) {
                                    arrayList.add(countDownLatchA);
                                }
                                f = f5;
                            }
                        }
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((CountDownLatch) it.next()).await(1000L, TimeUnit.MILLISECONDS);
                        }
                    } catch (Exception e2) {
                        wd.a(rkVar.c, "Screen capture failed", e2);
                    }
                }
            }
        }
        hhVar.b(rkVar.e);
        o(cVar, hhVar, qVar, list2);
    }

    public final void m(@NotNull final yi.c cVar, final long j, @Nullable final hh<gn.c> hhVar, @NotNull final q qVar, @NotNull final List<? extends da> list) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(qVar, "sessionState");
        Intrinsics.checkNotNullParameter(list, "srEvents");
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: ak.gl
            @Override // java.lang.Runnable
            public final void run() {
                ml.f(hhVar, this, cVar, j, qVar, list);
            }
        });
    }

    public final void n(@NotNull yi.c cVar, long j, @Nullable gn.c cVar2, @NotNull q qVar, @NotNull List<? extends da> list) {
        yi.a aVar;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(qVar, "sessionState");
        Intrinsics.checkNotNullParameter(list, "srEvents");
        Bitmap bitmapCopy = null;
        if (!this.d.n()) {
            this.z.a(cVar, null);
        }
        dj.d dVar = this.D.a;
        dj.c cVar3 = dj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE;
        if (dVar.b(cVar3, false)) {
            in inVar = this.D;
            if (cVar2 != null && (aVar = cVar2.a) != null && (bitmap = aVar.getBitmap()) != null) {
                bitmapCopy = bitmap.copy(Bitmap.Config.RGB_565, false);
            }
            inVar.d = bitmapCopy;
            in inVar2 = this.D;
            inVar2.getClass();
            Intrinsics.checkNotNullParameter(cVar, "viewLight");
            inVar2.c = cVar;
        }
        if (cVar2 != null) {
            this.r.d(cVar, cVar2);
        }
        if (this.D.a.b(cVar3, false)) {
            this.D.b();
        }
        ArrayList arrayListB = this.n.b(cVar, j);
        synchronized (this.G) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ih) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.B.getClass();
                    ti.a(arrayList, cVar);
                }
                n9 n9Var = this.s;
                if (n9Var.c.c > n9Var.a) {
                    e(p(qVar));
                }
                this.s.d(list);
                this.s.d(arrayListB);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        y();
    }

    public final void o(yi.c cVar, hh<gn.c> hhVar, q qVar, List<? extends da> list) {
        ml mlVar;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f.d();
            this.F.f("Switching to worker thread");
            mlVar = this;
            try {
                mlVar.m(cVar, jCurrentTimeMillis, hhVar, qVar, list);
            } catch (Exception e2) {
                e = e2;
                wd.a(mlVar.F, "Something went wrong on completeUiThreadProcess.", e);
            }
        } catch (Exception e3) {
            e = e3;
            mlVar = this;
        }
    }

    public final sa p(q qVar) {
        sa saVarA;
        synchronized (this.G) {
            saVarA = this.s.a(this.q.a(qVar));
            this.s.b();
        }
        return saVarA;
    }

    public final void q() {
        final List list;
        final q qVarA = this.e.a();
        a9 a9Var = this.k;
        synchronized (a9Var) {
            list = CollectionsKt.toList(a9Var.a);
            a9Var.a.clear();
        }
        yk ykVar = dk.a;
        dk.a(new rj() { // from class: ak.fl
            @Override // java.lang.Runnable
            public final void run() {
                ml.j(this.a, list, qVarA);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    public final void s() {
        List<? extends da> list;
        boolean z;
        String str;
        try {
            if (this.C.c().isEmpty()) {
                return;
            }
            bm bmVar = this.p;
            w4 w4Var = this.f;
            bmVar.c = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT / w4Var.g;
            hk hkVar = w4Var.e;
            e5 e5Var = hkVar.a;
            hkVar.d = SystemClock.elapsedRealtime();
            mk mkVar = this.w;
            if (mkVar != null) {
                mkVar.a();
            }
            q qVarA = this.e.a();
            Point pointW = w();
            nm nmVar = this.z;
            lf lfVar = lf.b;
            nmVar.getClass();
            Intrinsics.checkNotNullParameter(lfVar, "forceMaskingSource");
            nmVar.b = lfVar;
            List<View> listC = this.C.c();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
            int i = 0;
            for (Object obj : listC) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View view = (View) obj;
                lf lfVarA = this.x.a(view);
                if (lfVarA != lf.b) {
                    nm nmVar2 = this.z;
                    nmVar2.getClass();
                    Intrinsics.checkNotNullParameter(lfVarA, "forceMaskingSource");
                    nmVar2.b = lfVarA;
                }
                if (i <= 0 || (view.getWidth() >= pointW.x && view.getHeight() >= pointW.y)) {
                    z = false;
                } else {
                    this.b.getClass();
                    if (zi.c.a(pi.a.INSTANCE.a(), "sr_multiwindow_force_mask")) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                yi.c cVarB = this.A.b(view, z);
                int i3 = a.a[qk0.i.e(view).ordinal()];
                if (i3 == 1) {
                    str = "this is ignored by capture";
                } else if (i3 == 2) {
                    str = "window";
                } else if (i3 == 3) {
                    str = "window";
                } else if (i3 == 4) {
                    str = "tooltip";
                } else {
                    if (i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "toast";
                }
                cVarB.c0('[' + str + ':' + i + ']');
                cVarB.d0(i);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                cj cjVar = this.A;
                int i4 = iArr[0];
                int i5 = iArr[1];
                cjVar.getClass();
                cj.f(cVarB, i4, i5);
                arrayList.add(cVarB);
                i = i2;
            }
            this.A.getClass();
            yi.c cVarC = cj.c(arrayList, pointW);
            a9 a9Var = this.k;
            synchronized (a9Var) {
                list = CollectionsKt.toList(a9Var.a);
                a9Var.a.clear();
            }
            if (this.d.n() && this.d.o()) {
                if (FlutterInterface.isFirstFlutterEventAdded()) {
                    o(cVarC, null, qVarA, list);
                }
            } else {
                l(this.C.c(), cVarC, qVarA, list);
            }
        } catch (Throwable th2) {
            wd.a(this.F, "Something went wrong in onDraw.", th2);
        }
    }

    public final void u() {
        boolean z = this.I;
        boolean z2 = false;
        this.I = false;
        Iterator<T> it = this.C.c().iterator();
        while (true) {
            boolean z3 = true;
            if (!it.hasNext()) {
                break;
            }
            View view = (View) it.next();
            if (!this.I) {
                mk mkVar = this.w;
                if (!(mkVar != null ? mkVar.b(view) : false)) {
                    z3 = false;
                }
            }
            this.I = z3;
        }
        if (z && !this.I) {
            z2 = true;
        }
        if (z2) {
            this.l.post(new Runnable() { // from class: ak.kl
                @Override // java.lang.Runnable
                public final void run() {
                    ml.g(this.a);
                }
            });
        }
    }

    public final Point w() {
        Point point = new Point();
        if (Build.VERSION.SDK_INT < 30) {
            ((WindowManager) this.K.getValue()).getDefaultDisplay().getRealSize(point);
            return point;
        }
        Rect bounds = ((WindowManager) this.K.getValue()).getCurrentWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "androidWindowManager.currentWindowMetrics.bounds");
        point.x = bounds.width();
        point.y = bounds.height();
        return point;
    }

    public final void x() {
        bm bmVar = this.p;
        Runnable runnable = new Runnable() { // from class: ak.el
            @Override // java.lang.Runnable
            public final void run() {
                ml.r(this.a);
            }
        };
        bmVar.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        bmVar.a(runnable, bmVar.c);
        u();
    }

    public final void y() {
        if (!this.d.n() || this.d.o()) {
            return;
        }
        this.l.post(new Runnable() { // from class: ak.ll
            @Override // java.lang.Runnable
            public final void run() {
                ml.t(this.a);
            }
        });
    }

    public final void z() {
        this.l.post(new Runnable() { // from class: ak.il
            @Override // java.lang.Runnable
            public final void run() {
                ml.v(this.a);
            }
        });
    }

    @Override // ak.vk
    public final void a() {
        qk0.a.a().remove(this);
        Iterator<T> it = this.m.iterator();
        while (it.hasNext()) {
            ((i3) it.next()).a();
        }
        a9 a9Var = this.k;
        synchronized (a9Var) {
            a9Var.a.clear();
        }
        this.C.a();
        this.y.b();
        this.E.f.a();
        this.r.g.a.evictAll();
        sc scVar = this.r.d;
        scVar.a.a();
        scVar.b.a();
        this.c.getLifecycle().d(this.J);
        this.d.b(false);
        this.d.B(null);
        this.e.d = null;
        this.H = false;
    }
}
