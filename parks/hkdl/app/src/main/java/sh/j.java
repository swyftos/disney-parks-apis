package sh;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.r0;
import yj.b2;
import yj.c8;
import yj.d1;
import yj.fm;
import yj.gd;
import yj.ik;
import yj.n4;
import yj.o1;
import yj.p2;
import yj.q7;
import yj.rm;
import yj.t6;
import yj.ul;
import yj.w1;
import yj.wa;
import yj.wd;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class j {
    public static final aj.c a = new aj.c("Contentsquare");

    public j() {
        throw new UnsupportedOperationException("This class cannot be instantiated.");
    }

    public static void b(MotionEvent motionEvent, ik ikVar) {
        if (uj.b.i() != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            rm rmVar = (rm) uj.b.i().h();
            rmVar.getClass();
            Intrinsics.checkNotNullParameter(motionEventObtain, "event");
            if (rmVar.i) {
                rmVar.g.f("consumeAndRecycle() called with event [" + motionEventObtain + ']');
                ViewGroup viewGroup = rmVar.h.get();
                if (viewGroup != null) {
                    rmVar.b.b(motionEventObtain, viewGroup);
                }
                motionEventObtain.recycle();
            }
        }
    }

    public static void c(ci.f fVar, ik ikVar) {
        wa waVar = ikVar.a;
        Intrinsics.checkNotNullParameter(fVar, "transaction");
        q7 q7VarD = waVar.k.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
        w1.a aVar = (w1.a) q7.b(q7VarD, 16);
        try {
            aVar.t(fVar);
            waVar.c.b(aVar);
        } catch (IllegalArgumentException e) {
            wd.a(waVar.h, "Transaction not registered", e);
        }
    }

    public static void d(String str, long j, ik ikVar) {
        ci.b bVar = new ci.b(str, j);
        wa waVar = ikVar.a;
        Intrinsics.checkNotNullParameter(bVar, "dynamicVarLongValidator");
        q7 q7VarD = waVar.k.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
        ul.a aVar = (ul.a) q7.b(q7VarD, 19);
        String key = bVar.getKey();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        aVar.l = key;
        aVar.k = bVar.getValue();
        waVar.c.b(aVar);
    }

    public static void e(String str, String str2, ik ikVar) {
        ci.c cVar = new ci.c(str, str2);
        wa waVar = ikVar.a;
        Intrinsics.checkNotNullParameter(cVar, "dynamicVarStringValidator");
        q7 q7VarD = waVar.k.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
        fm.a aVar = (fm.a) q7.b(q7VarD, 18);
        String key = cVar.getKey();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        aVar.l = key;
        String value = cVar.getValue();
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.k = value;
        waVar.c.b(aVar);
    }

    public static void f(String str, ik ikVar) {
        Intrinsics.checkNotNullParameter(str, "screenName");
        n4.a(new p2(str, null, false, null, 14));
    }

    public static void g(ik ikVar) {
        try {
            ni.a aVarF = ni.a.f();
            Objects.requireNonNull(aVarF);
            uj.b bVarI = uj.b.i();
            Objects.requireNonNull(bVarI);
            uj.c cVarC = uj.c.c();
            Objects.requireNonNull(cVarC);
            ContentsquareModule contentsquareModuleB = ContentsquareModule.b();
            Objects.requireNonNull(contentsquareModuleB);
            aVarF.getPreferencesStore().h(bj.c.IS_OPT_OUT, false);
            aVarF.getPreferencesStore().h(bj.c.FORGET_ME, false);
            bVarI.m().a();
            Activity activity = contentsquareModuleB.d().a.get();
            if (activity != null) {
                t6 t6VarB = cVarC.b();
                t6VarB.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                t6.b(activity, t6VarB.r, t6VarB.d);
            }
            bVarI.l().a();
            bVarI.c().q();
            Iterator<Map.Entry<WebView, c8>> it = gd.g.entrySet().iterator();
            while (it.hasNext()) {
                c8 value = it.next().getValue();
                value.getClass();
                if (c8.b()) {
                    value.g.a();
                }
            }
            rj.a.a.e("opt_in");
            String strA = ikVar.a();
            if (strA != null) {
                a.j("Opt-in successful. User ID: ".concat(strA));
            } else {
                a.j("Opt-in failed. User ID: UNKNOWN");
            }
        } catch (NullPointerException unused) {
            a.k("Failed to optIn. SDK was not initialized properly");
        }
    }

    public static void h(ik ikVar) {
        try {
            rj.a.a.e("opt_out");
            ni.a aVarF = ni.a.f();
            Objects.requireNonNull(aVarF);
            uj.b bVarI = uj.b.i();
            Objects.requireNonNull(bVarI);
            n4.b.clear();
            aVarF.getPreferencesStore().h(bj.c.IS_OPT_OUT, true);
            ikVar.b.b();
            bVarI.l().a();
            bVarI.c().r();
            Iterator<Map.Entry<WebView, c8>> it = gd.g.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().g.h();
            }
            a.j("Opting out");
        } catch (NullPointerException unused) {
            a.k("Failed to optOut. SDK was not initialized properly");
        }
    }

    public static void i(final MotionEvent motionEvent) {
        a.f("CS_API, consumeEvent with event " + motionEvent);
        rj.a.a.e("consume_event");
        d1.a.a(new t4.b() { // from class: sh.g
            public final void accept(Object obj) {
                j.b(motionEvent, (ik) obj);
            }
        });
    }

    public static void j(ik ikVar) {
        ni.a aVarF = ni.a.f();
        if (aVarF != null) {
            aVarF.getPreferencesStore().h(bj.c.PAUSE_TRACKING, true);
        }
        n4.b.clear();
        ikVar.c.g = true;
        uj.b bVarI = uj.b.i();
        if (bVarI != null) {
            bVarI.c().y();
        }
        a.j("Stopping Tracker");
    }

    public static void k() {
        a.f("CS_API, optIn");
        d1.a.c(true, new t4.b() { // from class: sh.d
            public final void accept(Object obj) {
                j.g((ik) obj);
            }
        });
    }

    public static void l() {
        a.f("CS_API, optOut");
        d1.a.c(true, new t4.b() { // from class: sh.f
            public final void accept(Object obj) {
                j.h((ik) obj);
            }
        });
    }

    public static void m(final ci.f fVar) {
        a.f("CS_API, send with transaction = " + fVar);
        rj.a.a.e("send_transaction");
        d1.a.a(new t4.b() { // from class: sh.e
            public final void accept(Object obj) {
                j.c(fVar, (ik) obj);
            }
        });
    }

    public static void n(final String str) {
        a.f("CS_API, screenName = " + str);
        rj.a.a.e("send_screen_name");
        d1.a.a(new t4.b() { // from class: sh.i
            public final void accept(Object obj) {
                j.f(str, (ik) obj);
            }
        });
    }

    public static void o(final String str, final long j) {
        a.f("CS_API send, with key = " + str + ", value(long) = " + j);
        rj.a.a.e("send_dynamic_var");
        d1.a.a(new t4.b() { // from class: sh.b
            public final void accept(Object obj) {
                j.d(str, j, (ik) obj);
            }
        });
    }

    public static void p(final String str, final String str2) {
        a.f("CS_API send, with key = " + str + ", value(string) = " + str2);
        rj.a.a.e("send_dynamic_var");
        d1.a.a(new t4.b() { // from class: sh.c
            public final void accept(Object obj) {
                j.e(str, str2, (ik) obj);
            }
        });
    }

    public static void q(final Context context) {
        d1 d1Var = d1.a;
        d1.c = true;
        l0 l0Var = b2.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null || kotlinx.coroutines.i.d(b2.b, g1.c().getImmediate(), (r0) null, new o1(applicationContext, null), 2, (Object) null) == null) {
            b2.e.j("Could not initialize Contentsquare SDK because application context is null.");
        }
        rj.a.a.e("start");
        d1Var.a(new t4.b() { // from class: sh.a
            public final void accept(Object obj) {
                uj.b.j((Application) context.getApplicationContext()).c().w();
            }
        });
    }

    public static void r() {
        a.f("CS_API, stopTracking");
        rj.a.a.e("stop_tracking");
        d1.a.a(new t4.b() { // from class: sh.h
            public final void accept(Object obj) {
                j.j((ik) obj);
            }
        });
    }
}
