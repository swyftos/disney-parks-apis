package com.cyberfend.cyfsecurity;

import EZX.NfK;
import JGz.QSn;
import NNe.OYI.QIT.HbU;
import Tle.LCL;
import Tsg.KCh;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import hq0.f0;
import hq0.h;
import hq0.k;
import hq0.l;
import hq0.l0;
import hq0.p0;
import hq0.s0;
import hq0.t;
import hq0.t0;
import hq0.w0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@SuppressLint({"Registered"})
@Instrumented
@Deprecated
public class c {
    private static HbU a;
    private static boolean b;
    private static boolean c;

    /* JADX INFO: Incorrect field signature: LElU/OEd; */
    private static boolean d;
    private static String e;
    private static String f;
    private static int[] g;

    /* JADX INFO: Incorrect field signature: LGEx/Qep; */
    private static boolean h;
    private static final AtomicBoolean i;
    private static final AtomicBoolean j;
    private static volatile long k;
    private static final LCL l;
    private static final ScheduledExecutorService m;
    private static volatile ScheduledFuture n;
    private static volatile boolean o;
    public static final /* synthetic */ int p = 0;

    class a implements Runnable {
        final /* synthetic */ Boolean a;
        final /* synthetic */ QSn b;

        a(Boolean bool, Application application) {
            this.a = bool;
            this.b = application;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            c.e(this.a.booleanValue(), this.b);
        }
    }

    class b implements Runnable {
        static String e;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String f;
        final /* synthetic */ Application a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        static {
            a(false);
        }

        b(Application application, String str, String str2, String str3) {
            this.a = application;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            e = s0.b("bD^BZlHWE[");
            f = s0.b("extnLgE\u0003nzk\u0007GCE_jQBazQFZUW\u0018Q_TP^V\u001b ");
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                c.a.S(this.a, c.e, this.b, this.c, this.d);
            } catch (Exception e2) {
                a.a.d(e, f + e2.getMessage(), new Throwable[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.cyberfend.cyfsecurity.c$c, reason: collision with other inner class name */
    class C0023c implements t0.b {
        static String c;
        static String d;
        final /* synthetic */ boolean a;
        final /* synthetic */ Application b;

        static {
            c(false);
        }

        C0023c(boolean z, Application application) {
            this.a = z;
            this.b = application;
        }

        public static /* synthetic */ void c(boolean z) {
            if (z) {
                c(false);
            }
            c = s0.b("RxjyPpRJNL[NICMG");
            d = s0.b("ExtnL");
        }

        public void a() {
            c.a.b0(3);
            t.g();
            hq0.a.p().g(false);
        }

        public void b(JSONObject jSONObject) throws Throwable {
            String string;
            t.i();
            c.a.G();
            if (this.a) {
                l0.i().o(this.b, c.e, jSONObject);
            }
            String string2 = null;
            try {
                string = jSONObject.getString(c);
                try {
                    string2 = jSONObject.getString(d);
                } catch (JSONException unused) {
                    c.a.b0(4);
                }
            } catch (JSONException unused2) {
                string = null;
            }
            c.a.b0(17);
            c.d(this.b, string, string2);
            hq0.a.p().g(true);
        }

        public void onFailure(String str) throws Throwable {
            if (this.a) {
                l0.i().o(this.b, c.e, (JSONObject) null);
            }
            c.a.G();
            c.a.b0(2);
            c.d(this.b, null, null);
            hq0.a.p().g(false);
        }
    }

    class d implements t0.b {
        static KCh d;
        static String e;
        static String f;
        static String g;
        static String h;
        final /* synthetic */ Application a;
        final /* synthetic */ NfK b;
        final /* synthetic */ String c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                c.c(d.this.a);
            }
        }

        static {
            c(false);
        }

        d(Application application, String str, String str2) {
            this.a = application;
            this.b = str;
            this.c = str2;
        }

        public static /* synthetic */ void c(boolean z) {
            if (z) {
                c(false);
            }
            d = s0.b("BmjP_q~VXE");
            e = s0.b("Ursj[");
            f = s0.b("Sxl}L]GQOX");
            g = s0.b("bD^BZlHWE[");
            h = s0.b("hsnnYkE\u0003XL\\UW\rEEwU\\~a\\\b\u0013");
        }

        public void a() throws Throwable {
            c.a.a0(20);
            c.v(this.a, this.b, this.c, null, null);
            boolean unused = c.h = false;
        }

        public void b(JSONObject jSONObject) throws Throwable {
            String string;
            String string2;
            c.a.G();
            String string3 = null;
            try {
                string = jSONObject.getString(d);
                try {
                    string2 = jSONObject.getString(e);
                    try {
                        string3 = jSONObject.getString(f);
                    } catch (JSONException unused) {
                        c.a.a0(22);
                    }
                } catch (JSONException unused2) {
                    string2 = null;
                }
            } catch (JSONException unused3) {
                string = null;
                string2 = null;
            }
            c.a.a0(21);
            boolean z = (string == null || string.isEmpty() || string2 == null || string2.isEmpty()) ? false : true;
            boolean unused4 = c.o = z;
            c.v(this.a, this.b, this.c, string, string2);
            if (z && string3 != null && !string3.isEmpty() && c.g == null) {
                String[] strArrSplit = string3.split(",");
                int iMin = Math.min(strArrSplit.length, 10);
                int[] unused5 = c.g = new int[iMin];
                for (int i = 0; i < iMin; i++) {
                    try {
                        c.g[i] = Integer.parseInt(strArrSplit[i].trim());
                        c.l.schedule(new a(), Math.max(0, c.g[i]), TimeUnit.SECONDS);
                    } catch (NumberFormatException unused6) {
                        a.a.h(g, h + strArrSplit[i], new Throwable[0]);
                    }
                }
            }
            boolean unused7 = c.h = false;
            if (z) {
                hq0.a.p().h(true);
            }
        }

        public void onFailure(String str) throws Throwable {
            c.a.G();
            c.a.a0(19);
            c.v(this.a, this.b, this.c, null, null);
            boolean unused = c.h = false;
        }
    }

    class e implements Runnable {
        static RMJ a;
        static String b;

        static {
            a(false);
        }

        e() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            a = s0.b("bD^BZlHWE[");
            b = s0.b("doj`G\"BOOHFN@J\f^s\u0010j[C\u0010_RTX_RL\u0007\u001c");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p0 p0VarJ = c.a.J();
                if (p0VarJ != null) {
                    p0VarJ.O();
                }
            } catch (Exception e) {
                a.a.d(a, b + e.getMessage(), new Throwable[0]);
            }
        }
    }

    static {
        LogInstrumentation.i(s0.b("bD^BZlHWE["), s0.b("hsq{\\cMJP@F@\u000elGJnQG(Bqb\u0013i}s\u0017hXNH[Nn\u001e\u0000\u000f6-;"));
        a = new com.cyberfend.cyfsecurity.b();
        b = false;
        c = false;
        d = false;
        e = null;
        f = null;
        g = null;
        h = false;
        i = new AtomicBoolean(false);
        j = new AtomicBoolean(false);
        k = 0L;
        l = Executors.newSingleThreadScheduledExecutor();
        m = Executors.newSingleThreadScheduledExecutor();
        o = false;
    }

    static boolean A(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    String protocol = new URL(str).getProtocol();
                    return s0.b("Iil\u007f").equalsIgnoreCase(protocol) || s0.b("Iil\u007fF").equalsIgnoreCase(protocol);
                }
            } catch (MalformedURLException unused) {
            }
        }
        return false;
    }

    public static void B(boolean z) {
        d = z;
    }

    private static void a(Boolean bool, Application application) {
        try {
            l.execute(new a(bool, application));
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BZlHWE["), s0.b("g|qcPf\u0001WE\t[DFHH^oU\u000eLSs\u0012U_M[_\u001eITIW@d\u0004\u0014") + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    public static void b(Activity activity) {
        try {
            if (com.cyberfend.cyfsecurity.b.B(activity.getWindow())) {
                a.X(activity, activity.getWindow());
                a.W((ViewGroup) activity.findViewById(R.id.content));
                a.C(activity);
                com.cyberfend.cyfsecurity.b.V(activity.getWindow());
            }
        } catch (Exception unused) {
        }
    }

    static void c(Application application) throws Throwable {
        p0 p0VarJ;
        p0 p0VarJ2;
        try {
            if ((!o || (p0VarJ2 = a.J()) == null || p0VarJ2.Y() == null) && (p0VarJ = a.J()) != null && p0VarJ.Y() == null && y()) {
                a.a0(23);
                l.execute(new e());
                e(false, application);
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BZlHWE["), s0.b("doj`G\"HM\nJXU|HXYz\n\u000e") + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    static void d(Application application, String str, String str2) throws Throwable {
        try {
            a.F();
            String str3 = e;
            if (str3 != null && str3.length() > 0) {
                a.a0(18);
                t0.f().e(application, e, f, new d(application, str2, str));
            } else {
                a.a.h(s0.b("bD^BZlHWE["), s0.b("~{}{VjnQxLNUK^DhSb\u0014(bQAVoKT\u0017WN\u001cUGMl\u001e[S$fgy|~\"-ojL\u007f\u007f{\u0006ef|y|}s"), new Throwable[0]);
                h = false;
                s(4);
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BZlHWE["), s0.b("de{jEvHLD\tAI\u000eKI_`XazRUTA_JPtno\u0006\u001b"), new Throwable[]{e2});
            a.G();
            h = false;
            v(application, str2, str, null, null);
            s(5);
        }
    }

    public static void e(boolean z, Application application) throws Throwable {
        try {
            a.F();
            String str = e;
            if (str == null || str.length() <= 0) {
                return;
            }
            h = true;
            int i2 = z ? 3 : 2;
            a.b0(13);
            t0.f().g(application, e, i2, new C0023c(z, application));
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BZlHWE["), s0.b("de{jEvHLD\tAI\u000eKI_`XazRUTA_JPsm~\u0006\u001b"), new Throwable[]{e2});
            h = false;
            d(application, null, null);
        }
    }

    public static boolean f() {
        return a.U().booleanValue();
    }

    public static void g(Application application) throws Throwable {
        HbU hbU;
        try {
            if (h || (hbU = a) == null || !hbU.A().booleanValue()) {
                return;
            }
            g = null;
            e(false, application);
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    public static void h(Activity activity) {
        try {
            a.a.g(s0.b("bD^BZlHWE["), s0.b("riy}A\"BLFEMDZDBL#CKfs_@\u0013^XLV"), new Throwable[0]);
            if (w0.c == 0) {
                w0.c = SystemClock.uptimeMillis();
            }
            if (w0.a == 0) {
                w0.a = System.currentTimeMillis();
            }
            a.g0();
            a.h0();
            if (com.cyberfend.cyfsecurity.b.B(activity.getWindow())) {
                return;
            }
            a.e0(activity.getWindow());
            a.d0((ViewGroup) activity.findViewById(R.id.content), activity.getApplication().getBaseContext());
            a.c0(activity);
        } catch (Exception unused) {
            hq0.a.p().k(Boolean.FALSE);
        }
    }

    public static void i() {
        try {
            a.a.g(s0.b("bD^BZlHWE["), s0.b("riw\u007f\u0015aNOFLKSGCK\u000bpU@{oB\u0012W[MY"), new Throwable[0]);
            a.i0();
            a.j0();
        } catch (Exception unused) {
        }
    }

    public static void q(boolean z) {
        if (j.compareAndSet(true, false)) {
            i.set(false);
            k = SystemClock.elapsedRealtime();
            a.f0(z ? 3 : 5);
        }
    }

    public static boolean r() {
        return i.getAndSet(false);
    }

    public static void s(int i2) {
        if (j.compareAndSet(true, false)) {
            i.set(false);
            k = SystemClock.elapsedRealtime();
            a.f0(i2);
        }
    }

    public static com.cyberfend.cyfsecurity.b t() {
        return a;
    }

    public static synchronized String u() {
        String strL;
        try {
            strL = a.L();
            if (strL == null) {
                strL = s0.b("Ex~n@nU\u000eGFJNBH");
            }
        } catch (Throwable th) {
            a.a.d(s0.b("bD^BZlHWE["), s0.b("boq{\\a@O\nLZUA_\fBm\u0010ImtcW]IVJs_I]"), new Throwable[]{th});
            return s0.b("Ex~n@nU\u000eGFJNBH");
        }
        return strL;
    }

    static void v(Application application, String str, String str2, String str3, String str4) throws Throwable {
        int i2;
        if (a.K() == 2 && a.H() == 19) {
            return;
        }
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    try {
                        i2 = Integer.parseInt(str.trim());
                    } catch (NumberFormatException unused) {
                        a.a.h(s0.b("bD^BZlHWE["), s0.b("hsnnYkE\u0003NLDFW\rZJoEK('") + str + s0.b("\u0006=\u200b/QgGB_E\\N@J\f_l\u0010GemUVZ[M]\u0017WSUO[@lWN@pjeg&"), new Throwable[0]);
                        i2 = 0;
                    }
                    if (i2 == -1) {
                        a.a.g(s0.b("bD^BZlHWE["), s0.b("eN[/\\q\u0001GCZIEBHH\u000baI\u000e{eBDVH\u0019\u0010\u001a\u000f\u001dX^^@y\u0017\u001a"), new Throwable[0]);
                        return;
                    }
                    if (i2 < 0) {
                        a.a.h(s0.b("bD^BZlHWE["), s0.b("ox\u007fnAkWF\nMMKOT\f\u0003") + i2 + s0.b("\b=w{]gS\u0003^AII\u000e\u0000\u001d\u000bf^Mgu^FVH\\\\\u0017\u202d\u001dIH[Og\u001e]Lifn`isk-eeKeynJ|nrnpwy0"), new Throwable[0]);
                        i2 = 0;
                    }
                    if (i2 > 300000) {
                        a.a.h(s0.b("bD^BZlHWE["), s0.b("extnL\"") + i2 + s0.b("Ln8jMaDFNZ\bJOU\f\u0003") + 300000 + s0.b("\b&8lYcLSCGO\t"), new Throwable[0]);
                        i2 = 300000;
                    }
                    if (i2 == 0) {
                        a.a.g(s0.b("bD^BZlHWE["), s0.b("hsq{\\cMJP@F@\u000ei\u007fh#YCeeT[RN\\TN\u001e\u0015X^^@y\u0003\u0004\b*"), new Throwable[0]);
                        a.S(application, e, str2, str3, str4);
                        return;
                    }
                    a.a.g(s0.b("bD^BZlHWE["), s0.b("r~pjQwMJDN\bc}n\fBmYZaa\\[I[MQXP\u001dUU\u0012") + i2 + s0.b("\u0001pk!"), new Throwable[0]);
                    if (n != null && !n.isDone()) {
                        n.cancel(false);
                    }
                    n = m.schedule(new b(application, str2, str3, str4), i2, TimeUnit.MILLISECONDS);
                    return;
                }
            } catch (Exception e2) {
                a.a.d(s0.b("bD^BZlHWE["), e2.getMessage(), new Throwable[0]);
                return;
            }
        }
        a.a.g(s0.b("bD^BZlHWE["), s0.b("hsq{\\cMJP@F@\u000ei\u007fh#GG|h\u0010\\\\\u001aJ]EHXN\u0016BSoH]Eag*mmkot\""), new Throwable[0]);
        a.S(application, e, str2, str3, str4);
    }

    public static synchronized void w(Application application, String str) {
        x(application, str, Boolean.FALSE);
    }

    static void x(Application application, String str, Boolean bool) {
        LogInstrumentation.i(s0.b("bD^BZlHWE["), s0.b("hsq{\\cMJP@F@\u000elGJnQG(Bqb\u0013wVV^JRN"));
        String strF = h.f(str);
        if (!A(strF)) {
            a.a.d(s0.b("bD^BZlHWE["), s0.b("hsq{\u0015D@JFLL\u0007\u0003\reEuQBad\u0010gav"), new Throwable[0]);
            throw new RuntimeException(s0.b("uu}/`Pm\u0003LFZJOY\fBp\u0010Yzo^U\u001d\u001atWE[\u001dX^F@iRG\u0001lw~y{=!\"xnAyt`Ef:rqxuvw3\u007ft~-pyekTA\u0000O_@'Y_M`_kL%r@[I[cC-JYW\u001aBhkb\rjjykhbH~n!KwcqWw>umn2Tk{}z\u007fh\u001cqAH"));
        }
        if (c) {
            return;
        }
        if (SensorDataBuilder.b) {
            a.a.g(s0.b("bD^BZlHWE["), s0.b("mryk\u0015NHAXHZ^\u000ekMBoE\\m"), new Throwable[0]);
            return;
        }
        t.h(application);
        LogInstrumentation.i(s0.b("bD^BZlHWE["), s0.b("`\u007fwzA\"UL\nJIKB\rorEy@|eW@ZN@{_[^W^@"));
        hq0.a.q(application).n(strF, bool.booleanValue());
        a.Z(strF);
        a.b0(0);
        a.a0(0);
        long jUptimeMillis = SystemClock.uptimeMillis();
        a.a.g(s0.b("bD^BZlHWE["), s0.b("sx\u007ffFvDQCGO\u0007ONXBuYZq \\[U_ZATRX\u001cXSMl\\UBop"), new Throwable[0]);
        k.j().q(application);
        a.T(application);
        a.R(application);
        a.Q(application);
        a.D(application);
        a.E(application);
        l.q().t();
        application.registerActivityLifecycleCallbacks(new hq0.b());
        c = true;
        b = true;
        e = strF;
        a(bool, application);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        a.a.g(s0.b("bD^BZlHWE["), s0.b("hsq{\\cMJPL\u0005sG@I\u0011#") + jUptimeMillis2 + s0.b("Ln"), new Throwable[0]);
    }

    public static boolean y() {
        return d;
    }

    public static boolean z() {
        return j.get();
    }
}
