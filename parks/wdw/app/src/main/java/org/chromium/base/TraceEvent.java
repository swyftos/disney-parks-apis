package org.chromium.base;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.Log;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import internal.org.jni_zero.CalledByNative;
import java.util.ArrayList;
import org.chromium.base.task.PostTask;

/* JADX INFO: loaded from: classes10.dex */
public class TraceEvent implements AutoCloseable {
    private static volatile boolean b;
    private static volatile boolean c;
    private static boolean d;
    private final String a;

    public static class a {
        public String a;
        public ArrayList<g> b = new ArrayList<>(125);

        public a(String str) {
            this.a = str;
        }
    }

    static class b implements Printer {
        private static final int b = 18;
        private String a;

        b() {
        }

        private static String c(String str) {
            int iIndexOf = str.indexOf(40, b);
            int iIndexOf2 = iIndexOf == -1 ? -1 : str.indexOf(41, iIndexOf);
            return iIndexOf2 != -1 ? str.substring(iIndexOf + 1, iIndexOf2) : "";
        }

        private static String d(String str) {
            int iIndexOf = str.indexOf(125, b);
            int iIndexOf2 = iIndexOf == -1 ? -1 : str.indexOf(58, iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = str.length();
            }
            return iIndexOf != -1 ? str.substring(iIndexOf + 2, iIndexOf2) : "";
        }

        static String e(String str) {
            if (TraceEvent.d) {
                return "Looper.dispatch: EVENT_NAME_FILTERED";
            }
            return "Looper.dispatch: " + c(str) + "(" + d(str) + ")";
        }

        void a(String str) {
            boolean zF = EarlyTraceEvent.f();
            if (TraceEvent.b || zF) {
                this.a = e(str);
                if (TraceEvent.b) {
                    y.n().b(this.a);
                } else {
                    EarlyTraceEvent.a(this.a, true);
                }
            }
        }

        void b(String str) {
            boolean zF = EarlyTraceEvent.f();
            if ((TraceEvent.b || zF) && this.a != null) {
                if (TraceEvent.b) {
                    y.n().d();
                } else {
                    EarlyTraceEvent.g(this.a, true);
                }
            }
            this.a = null;
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (str.startsWith(">")) {
                a(str);
            } else {
                b(str);
            }
        }
    }

    @Instrumented
    private static final class c extends b implements MessageQueue.IdleHandler {
        private long c;
        private long d;
        private int e;
        private int f;
        private int g;
        private boolean h;

        private final void f() {
            if (TraceEvent.b && !this.h) {
                this.c = u.a();
                Looper.myQueue().addIdleHandler(this);
                this.h = true;
                LogInstrumentation.v("TraceEvt_LooperMonitor", "attached idle handler");
                return;
            }
            if (!this.h || TraceEvent.b) {
                return;
            }
            Looper.myQueue().removeIdleHandler(this);
            this.h = false;
            LogInstrumentation.v("TraceEvt_LooperMonitor", "detached idle handler");
        }

        private static void g(int i, String str) {
            TraceEvent.U("TraceEvent.LooperMonitor:IdleStats", str);
            Log.println(i, "TraceEvt_LooperMonitor", str);
        }

        @Override // org.chromium.base.TraceEvent.b
        final void a(String str) {
            if (this.g == 0) {
                TraceEvent.H("Looper.queueIdle");
            }
            this.d = u.a();
            f();
            super.a(str);
        }

        @Override // org.chromium.base.TraceEvent.b
        final void b(String str) {
            long jA = u.a() - this.d;
            if (jA > 16) {
                g(5, "observed a task that took " + jA + "ms: " + str);
            }
            super.b(str);
            f();
            this.e++;
            this.g++;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jA = u.a();
            if (this.c == 0) {
                this.c = jA;
            }
            long j = jA - this.c;
            this.f++;
            TraceEvent.E("Looper.queueIdle", this.g + " tasks since last idle.");
            if (j > 48) {
                g(3, this.e + " tasks and " + this.f + " idles processed so far, " + this.g + " tasks bursted and " + j + "ms elapsed since last idle");
            }
            this.c = jA;
            this.g = 0;
            return true;
        }

        private c() {
        }
    }

    private static final class d {
        private static final b a;

        static {
            a = org.chromium.base.d.c().e("enable-idle-tracing") ? new c() : new b();
        }
    }

    interface e {
        boolean a();

        void b(String str);

        void c();

        void d();

        void e(long j, long j2);

        void f(int i, int i2, boolean z, boolean z2, String str, String str2, long j);

        void g(String str, long j);

        void h(long j, Object obj);

        void i(String str, String str2);

        void j(long j);

        void k(String str, String str2);

        long l(String str, long j);

        void m(long j, long j2, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f implements MessageQueue.IdleHandler {
        private static f b;
        private long a;

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(a aVar, int i, View view) {
            ThreadUtils.c();
            int id = view.getId();
            aVar.b.add(new g(id, i, view.isShown(), view.isDirty(), view.getClass().getSimpleName(), view.getResources()));
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    c(aVar, id, viewGroup.getChildAt(i2));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void d(boolean z) {
            ThreadUtils.c();
            f fVar = b;
            if (fVar == null && z) {
                b = new f();
                Looper.myQueue().addIdleHandler(b);
            } else {
                if (fVar == null || z) {
                    return;
                }
                Looper.myQueue().removeIdleHandler(b);
                b = null;
            }
        }

        public static void e() {
            PostTask.m(7, new Runnable() { // from class: org.chromium.base.w
                @Override // java.lang.Runnable
                public final void run() {
                    TraceEvent.f.d(y.n().a());
                }
            });
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jA = u.a();
            long j = this.a;
            if (j != 0 && jA - j <= 1000) {
                return true;
            }
            this.a = jA;
            TraceEvent.i0();
            return true;
        }
    }

    public static class g {
        private final int a;
        private final int b;
        private final boolean c;
        private final boolean d;
        private final String e;
        private final Resources f;

        public g(int i, int i2, boolean z, boolean z2, String str, Resources resources) {
            this.a = i;
            this.b = i2;
            this.c = z;
            this.d = z2;
            this.e = str;
            this.f = resources;
        }
    }

    private TraceEvent(String str, String str2) {
        this.a = str;
        E(str, str2);
    }

    public static void E(String str, String str2) {
        EarlyTraceEvent.a(str, false);
        if (b) {
            y.n().i(str, str2);
        }
    }

    public static boolean F() {
        return b;
    }

    public static void H(String str) {
        K(str, null);
    }

    public static void K(String str, String str2) {
        M(str, str2, 0L);
    }

    public static void M(String str, String str2, long j) {
        EarlyTraceEvent.g(str, false);
        if (b) {
            y.n().g(str2, j);
        }
    }

    public static void Q(String str, long j) {
        EarlyTraceEvent.h(str, j);
        if (b) {
            y.n().j(j);
        }
    }

    public static void U(String str, String str2) {
        if (b) {
            y.n().k(str, str2);
        }
    }

    public static void V() {
        y.n().c();
    }

    static void X() {
        c = true;
        if (b) {
            f.e();
        }
    }

    public static TraceEvent b0(String str) {
        return d0(str, null);
    }

    public static TraceEvent d0(String str, String str2) {
        if (EarlyTraceEvent.f() || F()) {
            return new TraceEvent(str, str2);
        }
        return null;
    }

    @CalledByNative
    public static void dumpViewHierarchy(long j, Object obj) {
        String resourceName;
        if (ApplicationStatus.e()) {
            for (a aVar : (ArrayList) obj) {
                long jL = y.n().l(aVar.a, j);
                for (g gVar : aVar.b) {
                    try {
                        resourceName = gVar.f != null ? (gVar.a == 0 || gVar.a == -1) ? "__no_id__" : gVar.f.getResourceName(gVar.a) : "__no_resources__";
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "__name_not_found__";
                    }
                    y.n().f(gVar.a, gVar.b, gVar.c, gVar.d, gVar.e, resourceName, jL);
                }
            }
        }
    }

    public static void i0() {
        if (b && y.n().a()) {
            q("instantAndroidViewHierarchy");
            final ArrayList<a> arrayListJ0 = j0();
            if (arrayListJ0.isEmpty()) {
                H("instantAndroidViewHierarchy");
                return;
            }
            final long jHashCode = arrayListJ0.hashCode();
            PostTask.k(0, new Runnable() { // from class: org.chromium.base.v
                @Override // java.lang.Runnable
                public final void run() {
                    y.n().h(jHashCode, arrayListJ0);
                }
            });
            M("instantAndroidViewHierarchy", null, jHashCode);
        }
    }

    public static ArrayList<a> j0() {
        if (!ApplicationStatus.e()) {
            return new ArrayList<>();
        }
        ArrayList<a> arrayList = new ArrayList<>(2);
        for (Activity activity : ApplicationStatus.d()) {
            arrayList.add(new a(activity.getClass().getName()));
            f.c(arrayList.get(arrayList.size() - 1), 0, activity.getWindow().getDecorView().getRootView());
        }
        return arrayList;
    }

    public static void q(String str) {
        E(str, null);
    }

    @CalledByNative
    public static void setEnabled(boolean z) {
        if (z) {
            EarlyTraceEvent.b();
        }
        if (b != z) {
            b = z;
            ThreadUtils.e().setMessageLogging(z ? d.a : null);
        }
        if (b) {
            EarlyTraceEvent.c();
        }
        if (c) {
            f.e();
        }
    }

    @CalledByNative
    public static void setEventNameFilteringEnabled(boolean z) {
        d = z;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        H(this.a);
    }
}
