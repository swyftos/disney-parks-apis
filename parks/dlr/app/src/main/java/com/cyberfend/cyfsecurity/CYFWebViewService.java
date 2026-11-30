package com.cyberfend.cyfsecurity;

import Fvk.Hjm.NUR.ISk;
import JGK.Jag.Pwc;
import MMF.SmU;
import QRe.Nhm.GQH;
import TJc.HhN.Jux;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kq0.f0;
import kq0.o;
import kq0.s0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class CYFWebViewService extends Service {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String A = null;
    static String A0 = null;
    static GQH B = null;
    static String B0 = null;
    static String C = null;
    static String C0 = null;
    static String D = null;
    static String D0 = null;
    static String E = null;
    static String E0 = null;
    static String F = null;
    static Hju F0 = null;
    static String G = null;
    static String H = null;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String I = null;
    static String J = null;
    static String K = null;
    static String L = null;
    static String M = null;
    static String N = null;
    static String O = null;
    static String Q = null;
    static String R = null;
    static String S = null;
    static Pwc T = null;
    static String V = null;
    static String W = null;
    static String X = null;
    static String Y = null;
    static String Z = null;
    static Nkt h0 = null;
    static String m0 = null;
    static String n0 = null;
    static String o0 = null;
    static String p0 = null;
    static String q0 = null;
    static PUZ r0 = null;
    static String s0 = null;
    static String t0 = null;
    public static int u = 8271;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String u0 = null;
    public static int v = 1332;
    static String v0;
    static String w;
    static KlI w0;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String x;
    static String x0;
    static String y;
    static String y0;
    static String z;
    static String z0;
    private String a;
    private String b;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private String c;
    private String d;
    private String e;
    private String[] f;
    private Jux g;
    private boolean h;
    private String k;
    private ISk n;
    private String o;
    private String p;
    private String q;
    private final AtomicBoolean i = new AtomicBoolean(false);
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final Handler l = new Handler(Looper.getMainLooper());
    private final SmU m = new AtomicReference(null);
    private final AtomicBoolean r = new AtomicBoolean(false);
    private boolean s = false;

    /* JADX INFO: Incorrect field signature: LMxz; */
    private boolean t = false;

    class a implements Runnable {
        final /* synthetic */ Intent a;

        a(Intent intent) {
            this.a = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            CYFWebViewService.this.j(this.a);
        }
    }

    class b implements o.a {
        static String b;
        static String c;
        static String d;
        static String e;
        static String f;
        static String g;
        static String h;
        static String i;

        static {
            b(false);
        }

        b() {
        }

        public static /* synthetic */ void b(boolean z) {
            if (z) {
                b(false);
            }
            b = s0.b("ohtc\u0015pDP_E\\\u0007H_CF#B[fnU@");
            c = s0.b("@{ljG\"bbfejfmfsn[skXTy}}");
            d = s0.b("shvaPp\u0001@KEDEONG\u000bfHMmpD[\\T\u0003\u0018");
            e = s0.b("sxkzYv\u0001JMGGUKI\u0017\u000bpU\\~iSW\u0013IMWGNXX\u001bW@rRM");
            f = s0.b("@{ljG\"blgydbzh");
            g = s0.b("@{ljG\"ujglgrz");
            h = s0.b("bD^XP`wJO^{B\\[EHf");
            i = s0.b("@{ljG\"dqxfz");
        }

        public void a(o.d dVar) {
            CYFWebViewService cYFWebViewService;
            o.d.b bVar;
            try {
                if (CYFWebViewService.this.r.get()) {
                    a.a.c(h, e, new Throwable[0]);
                    return;
                }
                if (dVar == null) {
                    a.a.h(h, b, new Throwable[0]);
                    return;
                }
                int i2 = d.b[dVar.a.ordinal()];
                if (i2 == 1) {
                    int i3 = d.a[dVar.b.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2 && CYFWebViewService.this.j.compareAndSet(false, true) && CYFWebViewService.this.d(dVar.c)) {
                            CYFWebViewService.this.t = true;
                            CYFWebViewService.this.d = dVar.c;
                            CYFWebViewService.this.c = dVar.d;
                            CYFWebViewService.this.m();
                        }
                    } else if (CYFWebViewService.this.i.compareAndSet(false, true) && CYFWebViewService.this.d(dVar.c)) {
                        CYFWebViewService.this.s = true;
                        CYFWebViewService.this.e = dVar.c;
                        CYFWebViewService.this.f = dVar.f;
                        CYFWebViewService.this.g = dVar.g;
                        CYFWebViewService.this.h = Boolean.TRUE.equals(dVar.h);
                        CYFWebViewService.this.N();
                    }
                    CYFWebViewService.this.g(f);
                } else if (i2 == 2) {
                    int i4 = d.a[dVar.b.ordinal()];
                    if (i4 != 1) {
                        if (i4 == 2 && CYFWebViewService.this.j.compareAndSet(false, true) && CYFWebViewService.this.d(dVar.c)) {
                            CYFWebViewService.this.t = true;
                            cYFWebViewService = CYFWebViewService.this;
                            bVar = o.d.b.CPR;
                            cYFWebViewService.X(bVar);
                        }
                    } else if (CYFWebViewService.this.i.compareAndSet(false, true) && CYFWebViewService.this.d(dVar.c)) {
                        CYFWebViewService.this.s = true;
                        cYFWebViewService = CYFWebViewService.this;
                        bVar = o.d.b.BMP;
                        cYFWebViewService.X(bVar);
                    }
                    CYFWebViewService.this.g(i);
                } else {
                    if (i2 != 3) {
                        return;
                    }
                    o.d.b bVar2 = dVar.b;
                    o.d.b bVar3 = o.d.b.BMP;
                    if (bVar2 != bVar3) {
                        bVar3 = o.d.b.CPR;
                        if (bVar2 == bVar3 && CYFWebViewService.this.j.compareAndSet(false, true) && CYFWebViewService.this.a()) {
                            CYFWebViewService.this.X(bVar3);
                        }
                    } else if (CYFWebViewService.this.i.compareAndSet(false, true) && CYFWebViewService.this.e()) {
                        CYFWebViewService.this.X(bVar3);
                    }
                    CYFWebViewService.this.g(g);
                }
                CYFWebViewService.this.n();
            } catch (Exception e2) {
                a.a.d(h, d + e2.getMessage(), new Throwable[0]);
                f0.b(e2);
                if (CYFWebViewService.this.i.compareAndSet(false, true) && CYFWebViewService.this.s) {
                    CYFWebViewService.this.X(o.d.b.BMP);
                }
                if (CYFWebViewService.this.j.compareAndSet(false, true) && CYFWebViewService.this.t) {
                    CYFWebViewService.this.X(o.d.b.CPR);
                }
                CYFWebViewService.this.g(c);
                CYFWebViewService.this.n();
            }
        }
    }

    static {
        S(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (this.s) {
            try {
                String strW = W();
                Intent intentQ = q();
                if (strW != null) {
                    intentQ.putExtra(w, true);
                    intentQ.putExtra(B0, strW);
                } else {
                    intentQ.putExtra(w, false);
                }
                intentQ.putExtra((String) w0, k());
                intentQ.putExtra(C0, i());
                intentQ.putExtra(N, p());
                sendBroadcast(intentQ);
            } catch (Exception e) {
                a.a.d(D0, x + e.getMessage(), new Throwable[0]);
            }
        }
    }

    private String O() {
        try {
            String str = this.c;
            if (str != null && !str.isEmpty()) {
                return this.c;
            }
            return null;
        } catch (Exception e) {
            a.a.d(D0, F + e.getMessage(), new Throwable[0]);
            return null;
        }
    }

    private void P() {
        try {
            this.f = null;
            this.g = null;
            this.h = true;
        } catch (Exception e) {
            a.a.d(D0, M + e.getMessage(), new Throwable[0]);
        }
    }

    private void Q() {
        T(L, true);
        U();
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ad, code lost:
    
        com.cyberfend.cyfsecurity.CYFWebViewService.v = ((com.cyberfend.cyfsecurity.CYFWebViewService.v >> com.disney.wdpro.apcommerce.util.RecyclerViewConstants.SELECTED_PASSES_SECTION) ^ 2429) % 111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean R(String str, String str2) {
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        if (str != null) {
            return str.equals(str2);
        }
        int i5 = v;
        if (str2 == null) {
            z2 = true;
            if (i5 > 1331) {
                return true;
            }
            if ((u ^ 8271) != 0) {
                while (true) {
                    int i6 = u;
                    int i7 = i6 + 52;
                    if (i7 == 47) {
                        u = (i6 + i6) >> 46;
                    } else if (i7 != 236) {
                        if (i7 == 350) {
                            u = (i6 + i6) % 86;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    u = (u ^ 3183) >> 22;
                }
            }
        } else {
            z2 = false;
            if ((i5 ^ 1332) == 0) {
                return false;
            }
        }
        do {
            i = v;
            i2 = i + 39;
            if (i2 == 9) {
                v = i ^ 2519;
                if ((u ^ 8271) == 0) {
                    break;
                }
                while (true) {
                    i3 = u;
                    int i8 = i3 + 104;
                    if (i8 != 43) {
                        if (i8 == 142) {
                            u = ((i3 >> 66) + i3) >> 52;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    u = (u >> 5) + i3;
                }
            } else {
                if (i2 == 21) {
                    v = ((v >> RecyclerViewConstants.SELECTED_PASSES_SECTION) ^ 2429) % 111;
                } else if (i2 == 98) {
                    int i9 = i + i;
                    if (u > 8270) {
                        v = (i9 ^ 4026) * 54;
                        return z2;
                    }
                    while (true) {
                        i4 = u;
                        int i10 = i4 + RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM;
                        if (i10 != 28) {
                            if (i10 == 215) {
                                u = (u * 315) ^ 1066;
                                break;
                            }
                            if (i10 == 322) {
                                while (true) {
                                    u = ((u ^ 3494) * 82) ^ 1918;
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        u = (u >> 85) + i4;
                        u = (u * 315) ^ 1066;
                    }
                }
                while (true) {
                    v = (v + i) ^ 6026;
                    v = ((v >> RecyclerViewConstants.SELECTED_PASSES_SECTION) ^ 2429) % 111;
                }
            }
        } while (i2 != 120);
        while (true) {
            v = (v + i) ^ 6026;
            v = ((v >> RecyclerViewConstants.SELECTED_PASSES_SECTION) ^ 2429) % 111;
        }
    }

    public static /* synthetic */ void S(boolean z2) {
        if (z2) {
            S(false);
        }
        w = s0.b("CphPSgU@Bv[RMNIXp");
        x = s0.b("doj`G\"RFDMAII\rnfS\u0010]}cSW@I\u0019\\VJ\\\u0006\u001b");
        y = s0.b("hslj[v\u0001JY\tFRBA\fBm\u0010AfSDSANzWZS\\R_");
        z = s0.b("g|qcPf\u0001WE\tFHZDJR#t}KMQ\\R]\\J\u0017Q[\u001cHWSvWWD$p~hzs4-");
        A = s0.b("Hsq{jqT@IL[T");
        B = s0.b("BmjP_q~PCNFFB");
        C = s0.b("CownQa@P^yDFZKCYnvOalE@V\u001a\\JEQO\u0006\u001b");
        D = s0.b("doj`G\"FF^]AII\rnfS\u0010d[ C[TTXT\r\u001e");
        E = s0.b("`mhc\\a@WCFF\u0007MBB_fHZ(iC\u0012]OUT");
        F = s0.b("doj`G\"FF^]AII\ro{Q\u0010d[ D]X_W\u0002\u0017");
        G = s0.b("doj`G\"BOOHZN@J\fhSb\u000elaDS\t\u001a");
        H = s0.b("doj`G\"FF^]AII\rnfS\u0010AzdU@\t\u001a");
        I = s0.b("doj`G\"RF^]AII\rY[#gKjVYWD\u0000\u0019");
        J = s0.b("BmjEFVNHOG");
        K = s0.b("doj`G\"RFDMAII\ro{Q\u0010]}cSW@I\u0019\\VJ\\\u0006\u001b");
        L = s0.b("Hsq{jd@JFLL");
        M = s0.b("doj`G\"BOOHZN@J\fiN`\u000elaDS\t\u001a");
        N = s0.b("CphPGgGQOZ@xGCXNqFOd");
        O = s0.b("Riw\u007ffgME\nLZUA_\u0016\u000b");
        Q = s0.b("BmjP_q~WEBMI");
        R = s0.b("doj`G\"BKOJCN@J\fBe\u0010lEP\u0010v`y\u0019QD\u001eXRZPMeZ\u000e\u0001");
        S = s0.b("rxlzE\"SF[\\MTZHH\u000bbVZmr\u0010AGUI\u0003\u0017__SIFHnY");
        T = s0.b("CphPSgU@BvNFGAIO");
        V = s0.b("doj`G\"BOOHFN@J\f^s\u0010ymbf[VM\u0019URSRNB\b\u0001");
        W = s0.b("doj`G\"HM\nFFtZL^_@_Cea^V\t\u001a");
        X = s0.b("Tot");
        Y = s0.b("Cph\\PpWFXzACK~ELmQB");
        Z = s0.b("@{ljG\"RF^\\XpKOzBfG\u000e p_AG\u001aTYEUsSOqNnX]Fqqom!");
        h0 = s0.b("BmjP_q~P^HZSKI");
        m0 = s0.b("BmjEFWSO");
        n0 = s0.b("BmjPSgU@BvNFGAIO");
        o0 = s0.b("rxjy\\aD\u0003KEZBOIU\u000bpDAxpY\\T\u0015JLXNMY_\t\u0001iYZNvjdn(ikz,yG`ejUa");
        p0 = s0.b("\u001b=");
        q0 = s0.b("Bru!Ti@NK@\u0006PKOZBfG\u0000laDS");
        r0 = s0.b("doj`G\"FF^]AII\ro{Q\u0010d[ C[TTXT\r\u001e");
        s0 = s0.b("doj`G\"QQEJMT]DBL#CKzvYQV\u001aK]FKXOO\b\u0001");
        t0 = s0.b("doj`G\"FF^]AII\rnfS\u0010\\mfBW@R\u0019QYJXNMSM:\u001e");
        u0 = s0.b("L|jd{mU`EGNNIX^Ng`BitV]AWJ\u0018RLOSI\b\u0001");
        v0 = s0.b("doj`G\"HM\nFFcK^XYlI\u0014(");
        w0 = s0.b("CphPZpEFX");
        x0 = s0.b("BmjPSgU@Bv[RMNIXp");
        y0 = s0.b("doj`G\"RFDMAII\rNYlQJkaCF\u0013\\VJ\u0017");
        z0 = s0.b("Riy}AVHNO");
        A0 = s0.b("CphP_q~P^HZSKI");
        B0 = s0.b("CphP_q~PCNFFB");
        C0 = s0.b("CphPQqB|OGIEBHH");
        D0 = s0.b("bD^XP`wJO^{B\\[EHf");
        E0 = s0.b("doj`G\"MLKMAII\ryyO\n\u000e");
        F0 = s0.b("vxzY\\gV\u0003X\\FIK_\fBp\u0010@}l\\");
    }

    private void T(String str, boolean z2) {
        try {
            Intent intentQ = q();
            intentQ.putExtra(str, z2);
            sendBroadcast(intentQ);
        } catch (Exception e) {
            a.a.d(D0, y0 + str + p0 + e.getMessage(), new Throwable[0]);
        }
    }

    private void U() {
        if (this.r.compareAndSet(false, true)) {
            o();
            try {
                stopSelf();
            } catch (Exception e) {
                a.a.d(D0, O + e.getMessage(), new Throwable[0]);
            }
        }
    }

    private void V() {
        try {
            this.d = null;
            this.c = null;
        } catch (Exception e) {
            a.a.d(D0, G + e.getMessage(), new Throwable[0]);
        }
    }

    private String W() {
        String str;
        try {
            if (i() && (str = this.e) != null && !str.isEmpty()) {
                return this.e;
            }
            return null;
        } catch (Exception e) {
            a.a.d(D0, D + e.getMessage(), new Throwable[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(o.d.b bVar) {
        String str;
        try {
            int i = d.a[bVar.ordinal()];
            if (i == 1) {
                str = T;
            } else if (i != 2) {
                return;
            } else {
                str = n0;
            }
            T(str, true);
        } catch (Exception e) {
            a.a.d(D0, C + e.getMessage(), new Throwable[0]);
        }
    }

    private void Y() {
        try {
            if (!e()) {
                this.i.compareAndSet(false, true);
            }
            if (a()) {
                return;
            }
            this.j.compareAndSet(false, true);
        } catch (Exception e) {
            a.a.d(D0, u0 + e.getMessage(), new Throwable[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        String str;
        String str2 = this.b;
        if (str2 == null || str2.trim().isEmpty() || (str = this.c) == null || str.trim().isEmpty()) {
            return false;
        }
        if (u <= 8270) {
            while (true) {
                int i = u;
                int i2 = i + 26;
                if (i2 == 70) {
                    u = (i >> 20) ^ 5419;
                } else if (i2 != 242) {
                    if (i2 == 390) {
                        u = ((i ^ 4020) * 81) + i;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                u ^= 1849;
            }
        }
        return true;
    }

    private void b(String str, String str2, String str3, String str4) {
        this.n = str;
        this.q = str2;
        this.o = str3;
        this.p = str4;
    }

    private String c() {
        try {
            String str = this.d;
            if (str != null && !str.isEmpty()) {
                return this.d;
            }
            return null;
        } catch (Exception e) {
            a.a.d(D0, ((String) r0) + e.getMessage(), new Throwable[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        int i;
        int i2;
        String str = this.a;
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        if (u <= 8270) {
            do {
                i = u;
                i2 = i + 26;
                if (i2 == 49) {
                    while (true) {
                        u = ((u + i) >> 76) % 111;
                    }
                }
            } while (i2 != 170);
            u = (i % 3) + i;
        }
        String str2 = this.e;
        if (str2 == null || str2.trim().isEmpty()) {
            return false;
        }
        if (u > 8270) {
            return true;
        }
        while (true) {
            int i3 = u;
            int i4 = i3 + 39;
            if (i4 != 93) {
                if (i4 != 248) {
                    if (i4 == 354) {
                        u = ((i3 * 50) + i3) >> 81;
                    } else if (i4 != 363) {
                    }
                }
                while (true) {
                    u = ((u >> 3) + i3) * 30;
                }
            } else {
                u = (i3 * 23) % 82;
            }
            while (true) {
                u = ((u + i3) * 93) % 43;
            }
        }
    }

    private boolean f(String str, String str2, String str3, String str4) {
        int i;
        if (!R(this.n, str) || !R(this.q, str2)) {
            return false;
        }
        String str5 = this.o;
        if ((u ^ 8271) != 0) {
            do {
                i = u;
            } while (i + 65 != 60);
            u = (i + i) * 38;
        }
        if (!R(str5, str3) || !R(this.p, str4)) {
            return false;
        }
        if (v > 1331) {
            return true;
        }
        if (u <= 8270) {
            while (u + 39 != 85) {
            }
            while (true) {
                u = (u * 45) >> 26;
            }
        } else {
            while (true) {
                int i2 = v;
                if (i2 + 26 == 88) {
                    v = (i2 + i2) * 80;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str) {
    }

    private void h() {
        try {
            o oVar = (o) this.m.get();
            if (oVar == null) {
                a.a.d(D0, F0, new Throwable[0]);
                T(L, true);
                return;
            }
            if (e()) {
                T(A0, true);
            }
            if (a()) {
                T(h0, true);
            }
            oVar.D();
        } catch (Exception e) {
            a.a.d(D0, E0 + e.getMessage(), new Throwable[0]);
            f0.b(e);
        }
    }

    private boolean i() {
        try {
            return this.h;
        } catch (Exception e) {
            a.a.d(D0, R + e.getMessage(), new Throwable[0]);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Intent intent) {
        try {
            if (this.r.get()) {
                a.a.h(D0, o0, new Throwable[0]);
                return;
            }
            this.a = intent.getStringExtra(X);
            this.b = intent.getStringExtra(m0);
            this.c = intent.getStringExtra(J);
            this.e = intent.getStringExtra(Y);
            this.k = intent.getStringExtra(z0);
            if (f(this.a, this.e, this.b, this.c)) {
                return;
            }
            b(this.a, this.e, this.b, this.c);
            if (l()) {
                h();
            } else {
                Q();
            }
        } catch (Exception e) {
            a.a.d(D0, s0 + e.getMessage(), new Throwable[0]);
            f0.b(e);
            Q();
        }
    }

    private String[] k() {
        try {
            return this.f;
        } catch (Exception e) {
            a.a.d(D0, H + e.getMessage(), new Throwable[0]);
            return null;
        }
    }

    private boolean l() {
        try {
            if (this.r.get()) {
                a.a.h(D0, S, new Throwable[0]);
                return false;
            }
            Context applicationContext = getApplicationContext();
            if (applicationContext == null) {
                a.a.d(D0, E, new Throwable[0]);
                return false;
            }
            this.m.set(new o(applicationContext, this.a, this.e, this.b, this.c, this.k, new b()));
            Y();
            g(Z);
            n();
            return true;
        } catch (Exception e) {
            a.a.d(D0, I + e.getMessage(), new Throwable[0]);
            f0.b(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        String str;
        if (this.t) {
            try {
                Intent intentQ = q();
                if (c() == null || (str = this.c) == null || str.isEmpty()) {
                    intentQ.putExtra(x0, false);
                } else {
                    intentQ.putExtra(x0, true);
                    intentQ.putExtra((String) B, c());
                    intentQ.putExtra(Q, O());
                }
                sendBroadcast(intentQ);
            } catch (Exception e) {
                a.a.d(D0, K + e.getMessage(), new Throwable[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.i.get() && this.j.get()) {
            U();
        }
    }

    private void o() {
        try {
            P();
            V();
            o oVar = (o) this.m.getAndSet(null);
            if (oVar == null || oVar.z()) {
                return;
            }
            oVar.w();
        } catch (Exception e) {
            a.a.d(D0, V + e.getMessage(), new Throwable[0]);
            f0.b(e);
            this.m.set(null);
        }
    }

    private Integer p() {
        try {
            Jux jux = this.g;
            return Integer.valueOf(jux != null ? jux.intValue() : 0);
        } catch (Exception e) {
            a.a.d(D0, t0 + e.getMessage(), new Throwable[0]);
            return 0;
        }
    }

    private Intent q() {
        Intent intent = new Intent(this, (Class<?>) CYFWebViewBroadCastReceiver.class);
        intent.setAction(q0);
        return intent;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            T(A, true);
        } catch (Exception e) {
            a.a.d(D0, z + e.getMessage(), new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            try {
                this.l.removeCallbacksAndMessages(null);
                o();
            } catch (Exception e) {
                a.a.d(D0, v0 + e.getMessage(), new Throwable[0]);
                f0.b(e);
            }
            this.r.set(true);
            super.onDestroy();
        } catch (Throwable th) {
            this.r.set(true);
            throw th;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        try {
            if (intent != null) {
                this.l.post(new a(intent));
                return 2;
            }
            a.a.d(D0, y, new Throwable[0]);
            Q();
            return 2;
        } catch (Exception e) {
            a.a.d(D0, W + e.getMessage(), new Throwable[0]);
            f0.b(e);
            Q();
        }
    }
}
