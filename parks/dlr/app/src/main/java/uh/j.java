package uh;

import ak.b2;
import ak.c8;
import ak.d1;
import ak.fm;
import ak.gd;
import ak.ik;
import ak.n4;
import ak.o1;
import ak.p2;
import ak.q7;
import ak.rm;
import ak.t6;
import ak.ul;
import ak.w1;
import ak.wa;
import ak.wd;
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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class j {
    public static final cj.c a = new cj.c("Contentsquare");

    public j() {
        throw new UnsupportedOperationException("This class cannot be instantiated.");
    }

    public static void b(MotionEvent motionEvent, ik ikVar) {
        if (wj.b.i() != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            rm rmVar = (rm) wj.b.i().h();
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

    public static void c(ei.f fVar, ik ikVar) {
        wa waVar = ikVar.a;
        Intrinsics.checkNotNullParameter(fVar, "transaction");
        q7 q7VarD = waVar.k.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
        w1.a aVar = (w1.a) q7.b(q7VarD, 16);
        try {
            aVar.t(fVar);
            waVar.c.a(aVar);
        } catch (IllegalArgumentException e) {
            wd.a(waVar.h, "Transaction not registered", e);
        }
    }

    public static void d(String str, long j, ik ikVar) {
        ei.b bVar = new ei.b(str, j);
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
        waVar.c.a(aVar);
    }

    public static void e(String str, ik ikVar) {
        Intrinsics.checkNotNullParameter(str, "screenName");
        n4.a(new p2(str, null, false, null, 14));
    }

    public static void f(String str, String str2, ik ikVar) {
        ei.c cVar = new ei.c(str, str2);
        wa waVar = ikVar.a;
        Intrinsics.checkNotNullParameter(cVar, "dynamicVarStringValidator");
        q7 q7VarD = waVar.k.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
        fm.a aVar = (fm.a) q7.b(q7VarD, 18);
        String key = cVar.getKey();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        aVar.l = key;
        String strC = cVar.getValue();
        Intrinsics.checkNotNullParameter(strC, "value");
        aVar.k = strC;
        waVar.c.a(aVar);
    }

    public static void g(ik ikVar) {
        try {
            pi.a aVarF = pi.a.f();
            Objects.requireNonNull(aVarF);
            wj.b bVarI = wj.b.i();
            Objects.requireNonNull(bVarI);
            wj.c cVarC = wj.c.c();
            Objects.requireNonNull(cVarC);
            ContentsquareModule contentsquareModuleB = ContentsquareModule.b();
            Objects.requireNonNull(contentsquareModuleB);
            aVarF.getPreferencesStore().h(dj.c.IS_OPT_OUT, false);
            aVarF.getPreferencesStore().h(dj.c.FORGET_ME, false);
            bVarI.m().getUserId();
            Activity activity = contentsquareModuleB.d().a.get();
            if (activity != null) {
                t6 t6VarB = cVarC.b();
                t6VarB.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                t6.d(activity, t6VarB.r, t6VarB.d);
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
            tj.a.a.e("opt_in");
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
            tj.a.a.e("opt_out");
            pi.a aVarF = pi.a.f();
            Objects.requireNonNull(aVarF);
            wj.b bVarI = wj.b.i();
            Objects.requireNonNull(bVarI);
            n4.b.clear();
            aVarF.getPreferencesStore().h(dj.c.IS_OPT_OUT, true);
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
        tj.a.a.e("consume_event");
        d1.a.a(new x4.b() { // from class: uh.h
            public final void accept(Object obj) {
                j.b(motionEvent, (ik) obj);
            }
        });
    }

    public static void j(ik ikVar) {
        pi.a aVarF = pi.a.f();
        if (aVarF != null) {
            aVarF.getPreferencesStore().h(dj.c.PAUSE_TRACKING, true);
        }
        n4.b.clear();
        ikVar.c.g = true;
        wj.b bVarI = wj.b.i();
        if (bVarI != null) {
            bVarI.c().y();
        }
        a.j("Stopping Tracker");
    }

    public static void k() {
        a.f("CS_API, optIn");
        d1.a.c(true, new x4.b() { // from class: uh.e
            public final void accept(Object obj) {
                j.g((ik) obj);
            }
        });
    }

    public static void l() {
        a.f("CS_API, optOut");
        d1.a.c(true, new x4.b() { // from class: uh.g
            public final void accept(Object obj) {
                j.h((ik) obj);
            }
        });
    }

    public static void m(final ei.f fVar) {
        a.f("CS_API, send with transaction = " + fVar);
        tj.a.a.e("send_transaction");
        d1.a.a(new x4.b() { // from class: uh.f
            public final void accept(Object obj) {
                j.c(fVar, (ik) obj);
            }
        });
    }

    public static void n(final String str) {
        a.f("CS_API, screenName = " + str);
        tj.a.a.e("send_screen_name");
        d1.a.a(new x4.b() { // from class: uh.i
            public final void accept(Object obj) {
                j.e(str, (ik) obj);
            }
        });
    }

    public static void o(final String str, final long j) {
        a.f("CS_API send, with key = " + str + ", value(long) = " + j);
        tj.a.a.e("send_dynamic_var");
        d1.a.a(new x4.b() { // from class: uh.b
            public final void accept(Object obj) {
                j.d(str, j, (ik) obj);
            }
        });
    }

    public static void p(final String str, final String str2) {
        a.f("CS_API send, with key = " + str + ", value(string) = " + str2);
        tj.a.a.e("send_dynamic_var");
        d1.a.a(new x4.b() { // from class: uh.d
            public final void accept(Object obj) {
                j.f(str, str2, (ik) obj);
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
        tj.a.a.e("start");
        d1Var.a(new x4.b() { // from class: uh.a
            public final void accept(Object obj) {
                wj.b.j((Application) context.getApplicationContext()).c().w();
            }
        });
    }

    public static void r() {
        a.f("CS_API, stopTracking");
        tj.a.a.e("stop_tracking");
        d1.a.a(new x4.b() { // from class: uh.c
            public final void accept(Object obj) {
                j.j((ik) obj);
            }
        });
    }
}
