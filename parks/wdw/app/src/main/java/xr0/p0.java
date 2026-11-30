package xr0;

import EOv.Nzn;
import FLN.SRk.GMq.THq;
import HRX.Nqm.JwB;
import OOZ.HuE.FHR;
import a0.d1;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.cyberfend.cyfsecurity.CYFWebViewService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class p0 {
    public static int G = 8362;
    public static int H = 5869;
    private static final String I = p0.class.toString();

    /* JADX INFO: Incorrect field signature: Lint; */
    private volatile String C;
    private volatile String D;
    private volatile String E;
    private volatile String F;
    private volatile String b;
    private volatile String c;
    private volatile String d;
    private volatile String e;
    private volatile String f;
    private volatile Nzn g;
    private volatile String h;
    private volatile Fzn i;
    private volatile String j;
    private volatile JwB k;
    private volatile String[] l;
    private Runnable y;
    private Application a = null;
    private volatile boolean m = true;

    /* JADX INFO: Incorrect field signature: LJkX/QVz/ERf; */
    private volatile int n = 0;
    private final AtomicBoolean o = new AtomicBoolean(false);
    private final IOQ p = new AtomicBoolean(false);
    private final AtomicBoolean q = new AtomicBoolean(false);
    private final AtomicBoolean r = new AtomicBoolean(false);
    private final AtomicBoolean s = new AtomicBoolean(false);
    private final AtomicBoolean t = new AtomicBoolean(false);
    private final AtomicBoolean u = new AtomicBoolean(false);
    private final AtomicBoolean v = new AtomicBoolean(false);
    private final AtomicBoolean w = new AtomicBoolean(false);

    /* JADX INFO: Incorrect field signature: Llong; */
    private final Handler x = new Handler(Looper.getMainLooper());
    private final AtomicReference z = new AtomicReference(null);
    private o A = null;
    private final Object B = new Object();

    class a implements Runnable {
        static String b;
        static String c;

        static {
            a(false);
        }

        a() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("rxjy\\aD\u0003Y]IUZ\rXBnUA}t\u000b\u0012GHP_P[OUUU\u0001f_XMfbib");
            c = s0.b("rxjy\\aD\u0003^@EBAXX\u000bqE@faR^V\u001a\\JEQO\u0006\u001b");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (p0.this.q.get()) {
                    return;
                }
                if (p0.this.M()) {
                    p0.this.e0();
                } else {
                    a.a.h(p0.I, b, new Throwable[0]);
                    p0.this.h();
                }
            } catch (Exception e) {
                a.a.d(p0.I, c + e.getMessage(), new Throwable[0]);
            }
        }
    }

    class b implements Runnable {
        static Pkg b;
        static THq c;
        static String d;

        class a implements o.a {
            static FHR b;
            static String c;
            static String d;
            static String e;

            /* JADX INFO: Incorrect field signature: Lint; */
            static String f;
            static String g;

            static {
                b(false);
            }

            a() {
            }

            public static /* synthetic */ void b(boolean z) {
                if (z) {
                    b(false);
                }
                b = s0.b("RxlMXrsFL[MTFdB_fBXil\u0010WAHVJ\r\u001e");
                c = s0.b("etjjVv\u0001Q_GFB\\\rOJo\\Lic[\u0012VHKWE\u0004\u001d");
                d = s0.b("RxlMXrkPy@OIOA\fNqBAz:\u0010");
                e = s0.b("RxlLEpkPy@OIOA{BwXzgkU\\\u0013_KJXL\u0007\u001c");
                f = s0.b("RxlMXrnQNLZ\u0007K_^Dq\n\u000e");
                g = s0.b("RxlMXrePIlFFLAIO#U\\zoB\b\u0013");
            }

            @Override // xr0.o.a
            public void a(o.d dVar) {
                AtomicBoolean atomicBoolean;
                if (dVar == null) {
                    return;
                }
                try {
                    int i = q0.a[dVar.a.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                if (dVar.b == o.d.b.BMP && p0.this.o.compareAndSet(false, true)) {
                                    if (p0.this.e()) {
                                        p0.this.c();
                                    }
                                    if (!p0.this.a()) {
                                        atomicBoolean = p0.this.p;
                                        atomicBoolean.set(true);
                                    }
                                } else if (dVar.b == o.d.b.CPR && p0.this.p.compareAndSet(false, true)) {
                                    if (p0.this.a()) {
                                        p0.this.x0();
                                    }
                                    if (!p0.this.e()) {
                                        atomicBoolean = p0.this.o;
                                        atomicBoolean.set(true);
                                    }
                                }
                            }
                        } else if (dVar.b == o.d.b.BMP && !p0.this.o.get()) {
                            p0.this.o.set(true);
                            p0.this.c();
                        } else if (dVar.b == o.d.b.CPR && !p0.this.p.get()) {
                            p0.this.p.set(true);
                            p0.this.x0();
                        }
                    } else if (dVar.b == o.d.b.BMP && !p0.this.o.get()) {
                        p0.this.o.set(true);
                        try {
                            p0 p0Var = p0.this;
                            Integer num = dVar.g;
                            p0Var.s0(num != null ? num.intValue() : 0);
                        } catch (Exception e2) {
                            a.a.h(p0.I, ((String) b) + e2.getMessage(), new Throwable[0]);
                        }
                        try {
                            p0.this.r0(dVar.f);
                        } catch (Exception e3) {
                            a.a.h(p0.I, f + e3.getMessage(), new Throwable[0]);
                        }
                        try {
                            p0 p0Var2 = p0.this;
                            Boolean bool = dVar.h;
                            p0Var2.n0(bool != null ? bool.booleanValue() : true);
                        } catch (Exception e4) {
                            a.a.h(p0.I, g + e4.getMessage(), new Throwable[0]);
                        }
                        try {
                            p0.this.q0(dVar.c);
                        } catch (Exception e5) {
                            a.a.h(p0.I, d + e5.getMessage(), new Throwable[0]);
                        }
                    } else if (dVar.b == o.d.b.CPR && !p0.this.p.get()) {
                        p0.this.p.set(true);
                        try {
                            p0.this.v0(dVar.c, dVar.d);
                        } catch (Exception e6) {
                            a.a.h(p0.I, e + e6.getMessage(), new Throwable[0]);
                        }
                    }
                    if (p0.this.d0()) {
                        p0.this.s.set(true);
                        p0.this.L();
                        com.cyberfend.cyfsecurity.c.q(true);
                    }
                } catch (Exception e7) {
                    a.a.d(p0.I, c + e7.getMessage(), new Throwable[0]);
                    p0.this.o.set(true);
                    p0.this.p.set(true);
                    if (p0.this.e()) {
                        p0.this.c();
                    }
                    if (p0.this.a()) {
                        p0.this.x0();
                    }
                    p0.this.L();
                    com.cyberfend.cyfsecurity.c.s(5);
                }
            }
        }

        static {
            a(false);
        }

        b() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("RxlMXrkPlL\\DF~XJqDKl U@AUK\u0002\u0017");
            c = s0.b("RxlLEpkPlL\\DF~XJqDKl U@AUK\u0002\u0017");
            d = s0.b("etjjVv\u0001tOK~NKZ\fYv^@ib\\W\u0013\\XQ[KOY\u0001\u0012");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                o oVar = new o(p0.this.a, p0.this.b, p0.this.c, p0.this.i, p0.this.k, Long.toString(w0.a), new a());
                synchronized (p0.this.B) {
                    p0.this.A = oVar;
                }
                if (p0.this.e()) {
                    try {
                        p0.this.p0();
                    } catch (Exception e) {
                        a.a.h(p0.I, ((String) b) + e.getMessage(), new Throwable[0]);
                    }
                }
                if (p0.this.a()) {
                    try {
                        p0.this.u0();
                    } catch (Exception e2) {
                        a.a.h(p0.I, ((String) c) + e2.getMessage(), new Throwable[0]);
                    }
                }
                oVar.D();
            } catch (Exception e3) {
                a.a.d(p0.I, d + e3.getMessage(), new Throwable[0]);
                f0.b(e3);
                p0.this.o.set(true);
                p0.this.p.set(true);
                if (p0.this.e()) {
                    p0.this.c();
                }
                if (p0.this.a()) {
                    p0.this.x0();
                }
                p0.this.L();
                com.cyberfend.cyfsecurity.c.s(6);
            }
        }
    }

    public p0(Application application, String str, String str2, String str3, String str4) {
        g(application, str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        try {
            synchronized (this.B) {
                try {
                    o oVar = this.A;
                    if (oVar != null) {
                        oVar.w();
                        this.A = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("Bq}n[wQ`_[ZB@Y{NafGmwbG]T\\J\u0017[ONT@\u001b ") + e.getMessage(), new Throwable[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean M() {
        ActivityManager activityManager;
        try {
            Application application = this.a;
            if (application == null || (activityManager = (ActivityManager) application.getSystemService(s0.b("@~lfCkUZ"))) == null) {
                return false;
            }
            Iterator<ActivityManager.RunningServiceInfo> it = activityManager.getRunningServices(Integer.MAX_VALUE).iterator();
            while (it.hasNext()) {
                if (CYFWebViewService.class.getName().equals(it.next().service.getClassName())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            a.a.d(I, s0.b("HnKjGtH@O{]I@DBL#U\\zoB\b\u0013") + e.getMessage(), new Throwable[0]);
            return true;
        }
    }

    private void P() {
        try {
            l();
            Q();
            if (this.a != null && this.b != null && !this.b.trim().isEmpty()) {
                this.o.set(false);
                this.p.set(false);
                L();
                b bVar = new b();
                if (d1.a(this.z, (Object) null, bVar)) {
                    this.x.post(bVar);
                    return;
                }
                return;
            }
            a.a.d(I, s0.b("b|vaZv\u0001P^HZS\u000eIEYfSZ(WUPeS\\O\f\u001ePUHAHnY\u0014Bkm~lps.b~+@pcjsgx"), new Throwable[0]);
        } catch (Exception e) {
            a.a.d(I, s0.b("Riy}AUDA\\@MPjD^N`DBq U@AUK\u0002\u0017") + e.getMessage(), new Throwable[0]);
        }
    }

    private void Q() {
        try {
            Runnable runnable = (Runnable) this.z.getAndSet(null);
            if (runnable != null) {
                this.x.removeCallbacks(runnable);
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("B|vlPnqFDMAIIiEYfSZ_eRdZ_NjBPS]Y^D [FSkq0)") + e.getMessage(), new Throwable[0]);
        }
    }

    private void R() {
        String strD;
        try {
            this.d = this.c;
            if (this.c == null || (strD = h.d(this.c)) == null) {
                return;
            }
            k.j().u(strD);
        } catch (Exception e) {
            a.a.d(I, s0.b("Sx~}PqIaGY{B\\[IYPYIfa\\\u0012VHKWE\u0004\u001d") + e.getMessage(), new Throwable[0]);
        }
    }

    private boolean S(String str, String str2) {
        int i;
        if (str != null) {
            return str.equals(str2);
        }
        int i2 = G ^ 8362;
        if (str2 == null) {
            if (i2 == 0) {
                return true;
            }
        } else if (i2 == 0) {
            return false;
        }
        while (true) {
            int i3 = G;
            int i4 = i3 + 39;
            if (i4 == 78) {
                G = (i3 % 98) >> 52;
            } else if (i4 != 94) {
                if (i4 == 140) {
                    i = ((i3 + i3) % 39) * 71;
                    G = i;
                } else if (i4 == 189) {
                    break;
                }
            }
            i = (G % 46) ^ 5244;
            G = i;
        }
        while (true) {
            G = (G >> 79) * 68;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return (this.i == null || this.i.trim().isEmpty() || this.k == null || this.k.trim().isEmpty()) ? false : true;
    }

    private void b() {
        this.v.set(false);
        this.w.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.o.set(true);
        try {
            xr0.a.p().o(Boolean.FALSE);
        } catch (Exception unused) {
        }
        R();
        try {
            if (t.f()) {
                int iK = com.cyberfend.cyfsecurity.c.t().K();
                if (iK == 2) {
                    com.cyberfend.cyfsecurity.c.t().b0(5);
                } else if (iK == 4) {
                    com.cyberfend.cyfsecurity.c.t().b0(7);
                } else {
                    com.cyberfend.cyfsecurity.c.t().b0(8);
                }
            } else {
                com.cyberfend.cyfsecurity.c.t().b0(6);
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("rxl{\\lF\u0003hdx\u0007K_^Dq\u0010]|aDG@\u001a\\JEQO\u0006\u001b") + e.getMessage(), new Throwable[0]);
        }
    }

    private void d() {
        try {
            boolean z = this.t.get() || this.u.get() || !e();
            boolean z2 = this.v.get() || this.w.get() || !a();
            if (z && z2) {
                if ((!e() || !this.u.get()) && (!a() || !this.w.get())) {
                    com.cyberfend.cyfsecurity.c.q(true);
                } else {
                    if (this.r.get()) {
                        return;
                    }
                    q(false);
                }
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("@iljXrUsEZ\\tK_ZB`Uhil\\PRYR\u0018RLOSI\b\u0001") + e.getMessage(), new Throwable[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d0() {
        boolean z;
        if (this.o.get() || !e()) {
            if ((G ^ 8362) != 0) {
                while (true) {
                    int i = G;
                    int i2 = i + 39;
                    if (i2 == 4) {
                        while (true) {
                            G = (G + i) % 55;
                        }
                    } else if (i2 == 154) {
                        G = i + i + i;
                    } else if (i2 == 257) {
                        G = (i >> 97) + i + i;
                        break;
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        return z && (this.p.get() || !a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006b, code lost:
    
        r2 = (xr0.p0.G ^ 4929) >> 111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e() {
        /*
            r2 = this;
            java.lang.String r0 = r2.b
            if (r0 == 0) goto L89
            java.lang.String r0 = r2.b
            java.lang.String r0 = r0.trim()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L89
            java.lang.String r0 = r2.c
            if (r0 == 0) goto L89
            java.lang.String r2 = r2.c
            java.lang.String r2 = r2.trim()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L89
            int r2 = xr0.p0.H
            r2 = r2 ^ 5869(0x16ed, float:8.224E-42)
            if (r2 == 0) goto L87
        L26:
            int r2 = xr0.p0.H
            int r0 = r2 + 26
            r1 = 93
            if (r0 == r1) goto L82
            r1 = 257(0x101, float:3.6E-43)
            if (r0 == r1) goto L37
            r1 = 321(0x141, float:4.5E-43)
            if (r0 == r1) goto L7a
            goto L26
        L37:
            int r0 = xr0.p0.G
            r1 = 8361(0x20a9, float:1.1716E-41)
            if (r0 > r1) goto L74
        L3d:
            int r2 = xr0.p0.G
            int r0 = r2 + 91
            r1 = 89
            if (r0 == r1) goto L63
            r1 = 166(0xa6, float:2.33E-43)
            if (r0 == r1) goto L6d
            r1 = 315(0x13b, float:4.41E-43)
            if (r0 == r1) goto L5a
            r1 = 415(0x19f, float:5.82E-43)
            if (r0 == r1) goto L52
            goto L3d
        L52:
            int r0 = r2 + r2
            r0 = r0 ^ 4631(0x1217, float:6.49E-42)
            int r0 = r0 * 91
            xr0.p0.G = r0
        L5a:
            int r0 = xr0.p0.G
            int r0 = r0 + r2
            int r0 = r0 % 22
            int r0 = r0 * 103
            xr0.p0.G = r0
        L63:
            int r2 = xr0.p0.G
            int r2 = r2 % 102
            r2 = r2 ^ 1289(0x509, float:1.806E-42)
            int r2 = r2 >> 4
        L6b:
            xr0.p0.G = r2
        L6d:
            int r2 = xr0.p0.G
            r2 = r2 ^ 4929(0x1341, float:6.907E-42)
            int r2 = r2 >> 111
            goto L6b
        L74:
            int r0 = r2 * 2604
            r0 = r0 ^ 3953(0xf71, float:5.54E-42)
            xr0.p0.H = r0
        L7a:
            int r0 = xr0.p0.H
            int r0 = r0 + r2
            r2 = r0 ^ 4826(0x12da, float:6.763E-42)
        L7f:
            xr0.p0.H = r2
            goto L26
        L82:
            int r2 = r2 % 22
            r2 = r2 ^ 4425(0x1149, float:6.201E-42)
            goto L7f
        L87:
            r2 = 1
            return r2
        L89:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.p0.e():boolean");
    }

    private void f() {
        try {
            if (this.a == null) {
                a.a.d(I, s0.b("`mhc\\a@WCFF\u0007MBB_fHZ(nE^_\u0001\u0019[VPSSO\u0012Rt_FU$po{~nmh"), new Throwable[0]);
                h();
            } else if (o() && !M()) {
                this.a.startService(l0());
                p();
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("Riy}AUDA|@MP}H^]jSK(eHQVJMQXP\u0007\u001c") + e.getMessage(), new Throwable[0]);
            f0.b(e);
            h();
        }
    }

    private void g(Application application, String str, String str2, String str3, String str4) {
        try {
            if (application == null) {
                a.a.d(I, s0.b("`mhc\\a@WCFF\u0007@X@G#Y@(i^[GSXT^DX"), new Throwable[0]);
                return;
            }
            this.a = application;
            this.b = str;
            this.c = str2;
            this.i = str3;
            this.k = str4;
            this.C = str;
            this.D = str2;
            this.E = str3;
            this.F = str4;
            m();
            b();
            f();
        } catch (Exception e) {
            a.a.d(I, s0.b("Hsq{\\cMJPL\bBVNI[wYAf:\u0010") + e.getMessage(), new Throwable[0]);
            f0.b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        q(true);
    }

    private boolean i(String str, String str2, String str3, String str4) {
        int i;
        if (!S(this.C, str) || !S(this.D, str2) || !S(this.E, str3) || !S(this.F, str4)) {
            return false;
        }
        if ((H ^ 5869) == 0) {
            return true;
        }
        if (G <= 8361) {
            while (true) {
                i = G;
                int i2 = i + 39;
                if (i2 != 68) {
                    if (i2 == 96) {
                        break;
                    }
                    if (i2 == 149) {
                        G = ((i >> 124) % 48) >> 63;
                    }
                }
                G = (G % 2) + i + i;
            }
            while (true) {
                G = (G + i) ^ 1722;
            }
        } else {
            while (true) {
                int i3 = H;
                int i4 = i3 + 26;
                if (i4 != 22) {
                    if (i4 == 199) {
                        H = (i3 + i3) * 126;
                        return true;
                    }
                    if (i4 == 348) {
                        H = i3 ^ 4287;
                    }
                }
                H ^= 850;
            }
        }
    }

    private void j() {
        this.p.set(true);
        try {
            xr0.a.p().f(Boolean.TRUE);
        } catch (Exception unused) {
        }
        try {
            com.cyberfend.cyfsecurity.c.t().a0(1);
            com.cyberfend.cyfsecurity.c.t().l0();
        } catch (Exception e) {
            a.a.d(I, s0.b("rxl{\\lF\u0003iyz\u0007]XOHfC](sDSGOJ\u0018RLOSI\b\u0001") + e.getMessage(), new Throwable[0]);
        }
    }

    private String k(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty() && !"0".equals(str)) {
                    String[] strArrSplit = str.split(s0.b("}a"));
                    if (strArrSplit.length >= 4) {
                        String strTrim = strArrSplit[3].trim();
                        if (!strTrim.isEmpty()) {
                            return strTrim;
                        }
                    }
                    return null;
                }
            } catch (Exception e) {
                a.a.d(I, s0.b("Del}TaUw]_mIM_U[wUJXaI^\\[]\u0018RLOSI\b\u0001") + e.getMessage(), new Throwable[0]);
            }
        }
        return null;
    }

    private boolean k0(String str) {
        if (str == null) {
            return true;
        }
        try {
            return (str.contains(s0.b("\u001dn{}\\rU\u001d")) || str.contains(s0.b("K|nnFaSJZ]\u0012")) || str.contains(s0.b("Dkyc\u001d")) || str.contains(s0.b("ghvlAkNM\u0002")) || str.length() > 10000) ? false : true;
        } catch (Exception e) {
            a.a.d(I, s0.b("W|tfQcUFy@OIOAeEwUIziDK\u0013_KJXL\u0007\u001c") + e.getMessage(), new Throwable[0]);
            return false;
        }
    }

    private void l() {
        try {
            Runnable runnable = this.y;
            if (runnable != null) {
                this.x.removeCallbacks(runnable);
                this.y = null;
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("B|vlPnrFX_ADKyEFf_[| U@AUK\u0002\u0017") + e.getMessage(), new Throwable[0]);
        }
    }

    private Intent l0() {
        Intent intent = new Intent(this.a, (Class<?>) CYFWebViewService.class);
        intent.putExtra(s0.b("Tot"), this.b);
        intent.putExtra(s0.b("Cph\\PpWFXzACK~ELmQB"), this.c);
        intent.putExtra(s0.b("BmjEFWSO"), (String) this.i);
        intent.putExtra(s0.b("BmjEFVNHOG"), (String) this.k);
        intent.putExtra(s0.b("Riy}AVHNO"), Long.toString(w0.a));
        return intent;
    }

    private void m() {
        this.t.set(false);
        this.u.set(false);
    }

    private void m0() {
        this.o.set(true);
        try {
            xr0.a.p().o(Boolean.TRUE);
        } catch (Exception unused) {
        }
        R();
        try {
            int iK = com.cyberfend.cyfsecurity.c.t().K();
            if (iK == 3) {
                com.cyberfend.cyfsecurity.c.t().b0(11);
            } else if (iK == 2) {
                com.cyberfend.cyfsecurity.c.t().b0(10);
            } else if (this.c == null) {
                com.cyberfend.cyfsecurity.c.t().b0(9);
            } else {
                com.cyberfend.cyfsecurity.c.t().b0(1);
                try {
                    com.cyberfend.cyfsecurity.c.t().l0();
                } catch (Exception unused2) {
                }
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("rxl{\\lF\u0003hdx\u0007]XOHfC](sDSGOJ\u0018RLOSI\b\u0001") + e.getMessage(), new Throwable[0]);
        }
    }

    private String n(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty() && !"0".equals(str)) {
                    String[] strArrSplit = str.split(s0.b("}a"));
                    if (strArrSplit.length < 4) {
                        return str;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 3 && i < strArrSplit.length; i++) {
                        if (i > 0) {
                            sb.append("|");
                        }
                        sb.append(strArrSplit[i]);
                    }
                    return sb.toString();
                }
            } catch (Exception e) {
                a.a.d(I, s0.b("RijfEVVUoGKUW]XNg`Oql_SW\u001a\\JEQO\u0006\u001b") + e.getMessage(), new Throwable[0]);
            }
        }
        return str;
    }

    private boolean o() {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            Application application = this.a;
            if (application == null || (activityManager = (ActivityManager) application.getSystemService(s0.b("@~lfCkUZ"))) == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            String packageName = this.a.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(packageName)) {
                    return runningAppProcessInfo.importance <= 200;
                }
            }
            return false;
        } catch (Exception e) {
            a.a.d(I, s0.b("HnY\u007fEKOeE[M@\\BYEg\u007f\\ZeSW]NUAv]IUMW\u0001eLFNv9*") + e.getMessage(), new Throwable[0]);
            return true;
        }
    }

    private void p() {
        l();
        a aVar = new a();
        this.y = aVar;
        this.x.postDelayed(aVar, 10000L);
        if (M()) {
            e0();
        }
    }

    private void q(boolean z) {
        int iH;
        int iK;
        Application application;
        if (this.r.compareAndSet(false, true)) {
            l();
            this.s.compareAndSet(false, true);
            try {
                if (!this.q.get() && M() && (application = this.a) != null) {
                    application.stopService(l0());
                }
            } catch (Exception e) {
                a.a.d(I, s0.b("g|qcPf\u0001P^FXWGCK\u000bpU\\~iSW\u0013^LJ^PZ\u001c_[Se]@\u0001bbfejfmf6+") + e.getMessage(), new Throwable[0]);
            }
            if (z) {
                try {
                    if (e() && (iK = com.cyberfend.cyfsecurity.c.t().K()) != 15 && iK != 16) {
                        com.cyberfend.cyfsecurity.c.t().b0(16);
                    }
                    if (a() && (iH = com.cyberfend.cyfsecurity.c.t().H()) != 15 && iH != 16) {
                        com.cyberfend.cyfsecurity.c.t().a0(16);
                    }
                } catch (Exception e2) {
                    a.a.d(I, s0.b("rxl{\\lF\u0003YLZQGNI\u000bpDOzt\u0010TRSU]S\u001eNHZFTs\u001eQSvlx3(") + e2.getMessage(), new Throwable[0]);
                }
            }
            P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        this.p.set(true);
        try {
            xr0.a.p().f(Boolean.FALSE);
        } catch (Exception unused) {
        }
        try {
            if (t.f()) {
                com.cyberfend.cyfsecurity.c.t().a0(8);
            } else {
                com.cyberfend.cyfsecurity.c.t().a0(6);
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("rxl{\\lF\u0003iyz\u0007K_^Dq\u0010]|aDG@\u001a\\JEQO\u0006\u001b") + e.getMessage(), new Throwable[0]);
        }
    }

    public void N(Application application, String str, String str2, String str3, String str4) {
        try {
            if (application == null) {
                a.a.d(I, s0.b("`mhc\\a@WCFF\u0007@X@G#Y@(c_\\US^ME["), new Throwable[0]);
                return;
            }
            this.r.set(false);
            if (i(str, str2, str3, str4)) {
                return;
            }
            this.o.set(false);
            this.p.set(false);
            this.q.set(false);
            this.a = application;
            this.b = str;
            this.c = str2;
            this.i = str3;
            this.k = str4;
            this.C = str;
            this.D = str2;
            this.E = str3;
            this.F = str4;
            m();
            b();
            f();
        } catch (Exception e) {
            a.a.d(I, s0.b("Brvi\\eTQO\tM_MH\\_j_@2 ") + e.getMessage(), new Throwable[0]);
            f0.b(e);
        }
    }

    public void O() {
        try {
            this.r.set(false);
            l();
            Q();
            L();
            this.x.removeCallbacksAndMessages(null);
            this.f = null;
            this.j = null;
            this.k = null;
            this.p.set(false);
            this.q.set(false);
            b();
        } catch (Exception e) {
            a.a.d(I, s0.b("Bq}n[wQ\u0003O[ZH\\\u0017\f") + e.getMessage(), new Throwable[0]);
        }
    }

    public String T() {
        if (this.m) {
            return this.e;
        }
        return null;
    }

    public String[] U() {
        return this.l;
    }

    public int V() {
        return this.n;
    }

    public String W() {
        return this.d;
    }

    public String X() {
        if (this.g != null && !this.g.isEmpty() && !"0".equals(this.g)) {
            return this.g;
        }
        String strG = k.j().g();
        return (strG == null || strG.isEmpty() || "0".equals(strG)) ? "0" : strG;
    }

    public String Y() {
        if (this.f == null || this.f.isEmpty()) {
            return null;
        }
        return this.f;
    }

    public String Z() {
        if (this.j != null && !this.j.isEmpty() && !"0".equals(this.j)) {
            return this.j;
        }
        String strH = k.j().h();
        return (strH == null || strH.isEmpty() || "0".equals(strH)) ? "0" : strH;
    }

    public String a0() {
        if (this.h != null && !this.h.isEmpty()) {
            return this.h;
        }
        String strO = k.j().o();
        return (strO == null || strO.isEmpty()) ? "" : strO;
    }

    public Boolean b0() {
        try {
            return Boolean.valueOf((this.d == null || T() == null) ? false : true);
        } catch (Exception e) {
            a.a.d(I, s0.b("HnZbEQHDDHDfXLEGbRBm U@AUK\u0002\u0017") + e.getMessage(), new Throwable[0]);
            return Boolean.FALSE;
        }
    }

    public boolean c0() {
        return this.s.get();
    }

    public void e0() {
        try {
            this.q.set(true);
            l();
        } catch (Exception e) {
            a.a.d(I, s0.b("OrlfS{rFX_ADK~XJqDKl U@AUK\u0002\u0017") + e.getMessage(), new Throwable[0]);
        }
    }

    public void f0() {
        if (this.u.compareAndSet(false, true)) {
            d();
        }
    }

    public void g0() {
        if (this.t.compareAndSet(false, true)) {
            d();
        }
    }

    public void h0() {
        if (this.w.compareAndSet(false, true)) {
            d();
        }
    }

    public void i0() {
        if (this.v.compareAndSet(false, true)) {
            d();
        }
    }

    public void j0() {
        q(false);
    }

    public void n0(boolean z) {
        this.m = z;
    }

    public void o0() {
        try {
            c();
            this.e = null;
            this.l = null;
            this.n = 0;
        } catch (Exception e) {
            a.a.d(I, s0.b("RxlMXrkPlL\\DFkMBoUJ(eB@\\H\u0003\u0018") + e.getMessage(), new Throwable[0]);
        }
    }

    public void p0() {
        try {
            com.cyberfend.cyfsecurity.c.t().b0(14);
        } catch (Exception unused) {
        }
    }

    public void q0(String str) {
        try {
            if (!k0(str)) {
                o0();
            } else {
                this.e = str;
                m0();
            }
        } catch (Exception e) {
            a.a.d(I, s0.b("RxlMXrkPy@OIOA\fNqBAz:\u0010") + e.getMessage(), new Throwable[0]);
        }
    }

    public void r0(String[] strArr) {
        this.l = strArr;
    }

    public void s0(int i) {
        this.n = i;
    }

    public void t0() {
        try {
            x0();
            this.f = null;
            this.j = null;
        } catch (Exception e) {
            a.a.d(I, s0.b("RxlLEpkPlL\\DFkMBoUJ(eB@\\H\u0003\u0018") + e.getMessage(), new Throwable[0]);
        }
    }

    public void u0() {
        try {
            com.cyberfend.cyfsecurity.c.t().a0(14);
        } catch (Exception unused) {
        }
    }

    public void v0(String str, String str2) {
        String strK;
        try {
            if (!k0(str)) {
                a.a.h(I, s0.b("bMJ/FkFMKE\bAOD@Ng\u0010GftUUASMA\u0017]UYXY"), new Throwable[0]);
            } else if (str2 == null || str2.trim().isEmpty()) {
                a.a.h(I, s0.b("bMJ/AmJFD\tAT\u000eCYGo\u001fKepDK\u0013\u0017\u0019[VPSSO\u0012ReJ\u0014Rmddhd'ydxcMdd/Ptxz~9lxuxr"), new Throwable[0]);
            } else {
                if (str != null && !str.trim().isEmpty()) {
                    if (com.cyberfend.cyfsecurity.c.z() && (strK = k(str)) != null && !strK.isEmpty()) {
                        this.h = strK;
                        k.j().z(strK);
                    }
                    String strN = n(str);
                    this.f = str;
                    this.g = strN;
                    this.j = str2;
                    k.j().x(str2, strN);
                    j();
                    return;
                }
                a.a.h(I, s0.b("bMJ/FkFMKE\bN]\rB^o\\\u0001mm@FJ\u001a\u0014\u0018T_SRTF\u0001s[@\u0001plalf'ydxcMdd/Ptxz~9k~ys}w"), new Throwable[0]);
            }
            t0();
        } catch (Exception e) {
            a.a.d(I, s0.b("RxlLEpkPy@OIOA{BwXzgkU\\\u0013_KJXL\u0007\u001c") + e.getMessage(), new Throwable[0]);
        }
    }

    public void w0() {
        try {
            R();
            if (e()) {
                com.cyberfend.cyfsecurity.c.t().b0(15);
            }
            if (a()) {
                com.cyberfend.cyfsecurity.c.t().a0(15);
            }
            this.o.set(true);
            this.p.set(true);
            L();
            j0();
        } catch (Exception e) {
            a.a.d(I, s0.b("RxlXP`wJO^aIGYjJj\\Kl U@AUK\u0002\u0017") + e.getMessage(), new Throwable[0]);
        }
    }
}
