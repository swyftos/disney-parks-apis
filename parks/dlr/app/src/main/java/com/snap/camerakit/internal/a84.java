package com.snap.camerakit.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a84 implements kz1, ct5 {
    public static final Map L;
    public static final th4 M;
    public boolean B;
    public boolean C;
    public int D;
    public long F;
    public boolean H;
    public int I;
    public boolean J;
    public boolean K;
    public final Uri a;
    public final dv3 b;
    public final ya6 c;
    public final oa d;
    public final m10 e;
    public final h75 f;
    public final c45 g;
    public final si3 h;
    public final long i;
    public final ve k;
    public mp1 p;
    public yr2 q;
    public boolean t;
    public boolean u;
    public boolean v;
    public ex3 w;
    public bd2 x;
    public boolean z;
    public final o80 j = new o80();
    public final ff0 l = new ff0();
    public final Runnable m = new Runnable() { // from class: com.snap.camerakit.internal.x74
        @Override // java.lang.Runnable
        public final void run() {
            this.a.s();
        }
    };
    public final Runnable n = new Runnable() { // from class: com.snap.camerakit.internal.y74
        @Override // java.lang.Runnable
        public final void run() {
            this.a.r();
        }
    };
    public final Handler o = up3.i(null);
    public an3[] s = new an3[0];
    public m63[] r = new m63[0];
    public long G = -9223372036854775807L;
    public long E = -1;
    public long y = -9223372036854775807L;
    public int A = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        L = Collections.unmodifiableMap(map);
        s54 s54Var = new s54();
        s54Var.a = "icy";
        s54Var.k = "application/x-icy";
        M = new th4(s54Var);
    }

    public a84(Uri uri, dv3 dv3Var, ve veVar, ya6 ya6Var, h75 h75Var, oa oaVar, m10 m10Var, c45 c45Var, si3 si3Var, int i) {
        this.a = uri;
        this.b = dv3Var;
        this.c = ya6Var;
        this.f = h75Var;
        this.d = oaVar;
        this.e = m10Var;
        this.g = c45Var;
        this.h = si3Var;
        this.i = i;
        this.k = veVar;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final boolean a() {
        boolean z;
        if (this.j.b == null) {
            return false;
        }
        ff0 ff0Var = this.l;
        synchronized (ff0Var) {
            z = ff0Var.a;
        }
        return z;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final ct2 b() {
        n();
        return this.w.a;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final boolean c(long j) {
        if (this.J || this.j.c != null || this.H) {
            return false;
        }
        if (this.u && this.D == 0) {
            return false;
        }
        boolean zB = this.l.b();
        if (this.j.b != null) {
            return zB;
        }
        t();
        return true;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void d(mp1 mp1Var, long j) {
        this.p = mp1Var;
        this.l.b();
        t();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long e() {
        if (this.D == 0) {
            return Long.MIN_VALUE;
        }
        return c();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void f(long j) {
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long g(ji0[] ji0VarArr, boolean[] zArr, tg3[] tg3VarArr, boolean[] zArr2, long j) {
        ji0 ji0Var;
        n();
        ex3 ex3Var = this.w;
        ct2 ct2Var = ex3Var.a;
        boolean[] zArr3 = ex3Var.c;
        int i = this.D;
        for (int i2 = 0; i2 < ji0VarArr.length; i2++) {
            tg3 tg3Var = tg3VarArr[i2];
            if (tg3Var != null && (ji0VarArr[i2] == null || !zArr[i2])) {
                int i3 = ((bc3) tg3Var).a;
                if (!zArr3[i3]) {
                    throw new IllegalStateException();
                }
                this.D--;
                zArr3[i3] = false;
                tg3VarArr[i2] = null;
            }
        }
        boolean z = !this.B ? j == 0 : i != 0;
        for (int i4 = 0; i4 < ji0VarArr.length; i4++) {
            if (tg3VarArr[i4] == null && (ji0Var = ji0VarArr[i4]) != null) {
                int[] iArr = ji0Var.c;
                if (iArr.length != 1) {
                    throw new IllegalStateException();
                }
                if (iArr[0] != 0) {
                    throw new IllegalStateException();
                }
                ri2 ri2Var = ji0Var.a;
                int i5 = 0;
                while (true) {
                    if (i5 >= ct2Var.a) {
                        i5 = -1;
                        break;
                    }
                    if (ct2Var.b[i5] == ri2Var) {
                        break;
                    }
                    i5++;
                }
                if (zArr3[i5]) {
                    throw new IllegalStateException();
                }
                this.D++;
                zArr3[i5] = true;
                tg3VarArr[i4] = new bc3(this, i5);
                zArr2[i4] = true;
                if (!z) {
                    m63 m63Var = this.r[i5];
                    z = (m63Var.j(j, true) || m63Var.r + m63Var.t == 0) ? false : true;
                }
            }
        }
        if (this.D == 0) {
            this.H = false;
            this.C = false;
            if (this.j.b != null) {
                for (m63 m63Var2 : this.r) {
                    m63Var2.f();
                }
                jd jdVar = this.j.b;
                if (jdVar == null) {
                    throw new IllegalStateException();
                }
                jdVar.a(false);
            } else {
                for (m63 m63Var3 : this.r) {
                    m63Var3.n(false);
                }
            }
        } else if (z) {
            j = a(j);
            for (int i6 = 0; i6 < tg3VarArr.length; i6++) {
                if (tg3VarArr[i6] != null) {
                    zArr2[i6] = true;
                }
            }
        }
        this.B = true;
        return j;
    }

    public final void h(int i) {
        n();
        ex3 ex3Var = this.w;
        boolean[] zArr = ex3Var.d;
        if (zArr[i]) {
            return;
        }
        th4 th4Var = ex3Var.a.b[i].b[0];
        m10 m10Var = this.e;
        m10Var.e(new k55(el2.d(th4Var.l), th4Var, m10Var.a(this.F), -9223372036854775807L));
        zArr[i] = true;
    }

    public final void i(bd2 bd2Var) {
        this.x = this.q == null ? bd2Var : new m32(-9223372036854775807L);
        this.y = bd2Var.c();
        boolean z = this.E == -1 && bd2Var.c() == -9223372036854775807L;
        this.z = z;
        this.A = z ? 7 : 1;
        c45 c45Var = this.g;
        long j = this.y;
        boolean zA = bd2Var.a();
        boolean z2 = this.z;
        if (j == -9223372036854775807L) {
            j = c45Var.o;
        }
        if (c45Var.n || c45Var.o != j || c45Var.p != zA || c45Var.q != z2) {
            c45Var.o = j;
            c45Var.p = zA;
            c45Var.q = z2;
            c45Var.n = false;
            mg0 mg0Var = new mg0(c45Var.o, c45Var.p, c45Var.q, c45Var.g);
            ps2 ek4Var = mg0Var;
            if (c45Var.n) {
                ek4Var = new ek4(mg0Var);
            }
            c45Var.f = ek4Var;
            Iterator it = c45Var.a.iterator();
            while (it.hasNext()) {
                ((kg) it.next()).a(c45Var, ek4Var);
            }
        }
        if (this.u) {
            return;
        }
        s();
    }

    public final void j(e23 e23Var, long j, long j2) {
        bd2 bd2Var;
        if (this.y == -9223372036854775807L && (bd2Var = this.x) != null) {
            boolean zA = bd2Var.a();
            long jQ = q();
            long j3 = jQ == Long.MIN_VALUE ? 0L : jQ + 10000;
            this.y = j3;
            c45 c45Var = this.g;
            boolean z = this.z;
            if (j3 == -9223372036854775807L) {
                j3 = c45Var.o;
            }
            if (c45Var.n || c45Var.o != j3 || c45Var.p != zA || c45Var.q != z) {
                c45Var.o = j3;
                c45Var.p = zA;
                c45Var.q = z;
                c45Var.n = false;
                mg0 mg0Var = new mg0(c45Var.o, c45Var.p, c45Var.q, c45Var.g);
                ps2 ek4Var = mg0Var;
                if (c45Var.n) {
                    ek4Var = new ek4(mg0Var);
                }
                c45Var.f = ek4Var;
                Iterator it = c45Var.a.iterator();
                while (it.hasNext()) {
                    ((kg) it.next()).a(c45Var, ek4Var);
                }
            }
        }
        Uri uri = e23Var.b.c;
        t66 t66Var = new t66();
        this.d.getClass();
        m10 m10Var = this.e;
        m10Var.i(t66Var, new k55(-1, null, m10Var.a(e23Var.i), m10Var.a(this.y)));
        if (this.E == -1) {
            this.E = e23Var.k;
        }
        this.J = true;
        mp1 mp1Var = this.p;
        mp1Var.getClass();
        mp1Var.a(this);
    }

    public final void k(e23 e23Var, long j, long j2, boolean z) {
        Uri uri = e23Var.b.c;
        t66 t66Var = new t66();
        this.d.getClass();
        m10 m10Var = this.e;
        m10Var.f(t66Var, new k55(-1, null, m10Var.a(e23Var.i), m10Var.a(this.y)));
        if (z) {
            return;
        }
        if (this.E == -1) {
            this.E = e23Var.k;
        }
        for (m63 m63Var : this.r) {
            m63Var.n(false);
        }
        if (this.D > 0) {
            mp1 mp1Var = this.p;
            mp1Var.getClass();
            mp1Var.a(this);
        }
    }

    public final void l(int i) {
        n();
        boolean[] zArr = this.w.b;
        if (this.H && zArr[i] && !this.r[i].k(false)) {
            this.G = 0L;
            this.H = false;
            this.C = true;
            this.F = 0L;
            this.I = 0;
            for (m63 m63Var : this.r) {
                m63Var.n(false);
            }
            mp1 mp1Var = this.p;
            mp1Var.getClass();
            mp1Var.a(this);
        }
    }

    public final void m(final bd2 bd2Var) {
        this.o.post(new Runnable() { // from class: com.snap.camerakit.internal.z74
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(bd2Var);
            }
        });
    }

    public final void n() {
        if (!this.u) {
            throw new IllegalStateException();
        }
        this.w.getClass();
        this.x.getClass();
    }

    public final void o() {
        this.t = true;
        this.o.post(this.m);
    }

    public final int p() {
        int i = 0;
        for (m63 m63Var : this.r) {
            i += m63Var.r + m63Var.q;
        }
        return i;
    }

    public final long q() {
        long j;
        long jMax = Long.MIN_VALUE;
        for (m63 m63Var : this.r) {
            synchronized (m63Var) {
                j = m63Var.w;
            }
            jMax = Math.max(jMax, j);
        }
        return jMax;
    }

    public final void r() {
        if (this.K) {
            return;
        }
        mp1 mp1Var = this.p;
        mp1Var.getClass();
        mp1Var.a(this);
    }

    public final void s() {
        if (this.K || this.u || !this.t || this.x == null) {
            return;
        }
        for (m63 m63Var : this.r) {
            if (m63Var.o() == null) {
                return;
            }
        }
        ff0 ff0Var = this.l;
        synchronized (ff0Var) {
            ff0Var.a = false;
        }
        int length = this.r.length;
        ri2[] ri2VarArr = new ri2[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            th4 th4VarO = this.r[i].o();
            th4VarO.getClass();
            String str = th4VarO.l;
            boolean zEquals = "audio".equals(el2.c(str));
            boolean z = zEquals || "video".equals(el2.c(str));
            zArr[i] = z;
            this.v = z | this.v;
            yr2 yr2Var = this.q;
            if (yr2Var != null) {
                if (zEquals || this.s[i].b) {
                    jt3 jt3Var = th4VarO.j;
                    jt3 jt3Var2 = jt3Var == null ? new jt3(yr2Var) : new jt3((et3[]) up3.r(jt3Var.a, new et3[]{yr2Var}));
                    s54 s54Var = new s54(th4VarO);
                    s54Var.i = jt3Var2;
                    th4VarO = new th4(s54Var);
                }
                if (zEquals && th4VarO.f == -1 && th4VarO.g == -1 && yr2Var.a != -1) {
                    s54 s54Var2 = new s54(th4VarO);
                    s54Var2.f = yr2Var.a;
                    th4VarO = new th4(s54Var2);
                }
            }
            int iA = this.c.a(th4VarO);
            s54 s54Var3 = new s54(th4VarO);
            s54Var3.D = iA;
            ri2VarArr[i] = new ri2(new th4(s54Var3));
        }
        this.w = new ex3(new ct2(ri2VarArr), zArr);
        this.u = true;
        mp1 mp1Var = this.p;
        mp1Var.getClass();
        mp1Var.e(this);
    }

    public final void t() {
        e23 e23Var = new e23(this, this.a, this.b, this.k, this, this.l);
        if (this.u) {
            long j = this.G;
            if (j == -9223372036854775807L) {
                throw new IllegalStateException();
            }
            long j2 = this.y;
            if (j2 != -9223372036854775807L && j > j2) {
                this.J = true;
                this.G = -9223372036854775807L;
                return;
            }
            bd2 bd2Var = this.x;
            bd2Var.getClass();
            long j3 = bd2Var.b(this.G).a.b;
            long j4 = this.G;
            e23Var.f.a = j3;
            e23Var.i = j4;
            e23Var.h = true;
            e23Var.m = false;
            for (m63 m63Var : this.r) {
                m63Var.u = this.G;
            }
            this.G = -9223372036854775807L;
        }
        this.I = p();
        o80 o80Var = this.j;
        oa oaVar = this.d;
        int i = this.A;
        oaVar.getClass();
        int i2 = i == 7 ? 6 : 3;
        o80Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException();
        }
        o80Var.c = null;
        jd jdVar = new jd(o80Var, looperMyLooper, e23Var, this, i2, SystemClock.elapsedRealtime());
        if (o80Var.b != null) {
            throw new IllegalStateException();
        }
        o80Var.b = jdVar;
        jdVar.e = null;
        o80Var.a.execute(jdVar);
        fi4 fi4Var = e23Var.j;
        m10 m10Var = this.e;
        m10Var.k(new t66(fi4Var), new k55(-1, null, m10Var.a(e23Var.i), m10Var.a(this.y)));
    }

    public final m63 e(an3 an3Var) {
        int length = this.r.length;
        for (int i = 0; i < length; i++) {
            if (an3Var.equals(this.s[i])) {
                return this.r[i];
            }
        }
        si3 si3Var = this.h;
        Looper looper = this.o.getLooper();
        ya6 ya6Var = this.c;
        h75 h75Var = this.f;
        looper.getClass();
        ya6Var.getClass();
        m63 m63Var = new m63(si3Var, looper, ya6Var, h75Var);
        m63Var.g = this;
        int i2 = length + 1;
        an3[] an3VarArr = (an3[]) Arrays.copyOf(this.s, i2);
        an3VarArr[length] = an3Var;
        int i3 = up3.a;
        this.s = an3VarArr;
        m63[] m63VarArr = (m63[]) Arrays.copyOf(this.r, i2);
        m63VarArr[length] = m63Var;
        this.r = m63VarArr;
        return m63Var;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long f() {
        if (!this.C) {
            return -9223372036854775807L;
        }
        if (!this.J && p() <= this.I) {
            return -9223372036854775807L;
        }
        this.C = false;
        return this.F;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    @Override // com.snap.camerakit.internal.kz1
    public final void b(long j) {
        long jE;
        long j2;
        int i;
        n();
        if (this.G != -9223372036854775807L) {
            return;
        }
        boolean[] zArr = this.w.c;
        int length = this.r.length;
        int i2 = 0;
        while (i2 < length) {
            m63 m63Var = this.r[i2];
            boolean z = zArr[i2];
            gc2 gc2Var = m63Var.a;
            synchronized (m63Var) {
                try {
                    int i3 = m63Var.q;
                    jE = -1;
                    if (i3 != 0) {
                        long[] jArr = m63Var.o;
                        int i4 = m63Var.s;
                        if (j < jArr[i4]) {
                            j2 = j;
                        } else {
                            if (z && (i = m63Var.t) != i3) {
                                i3 = i + 1;
                            }
                            int i5 = i3;
                            j2 = j;
                            int iD = m63Var.d(j2, false, i4, i5);
                            if (iD != -1) {
                                jE = m63Var.e(iD);
                            }
                        }
                    } else {
                        j2 = j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            gc2Var.e(jE);
            i2++;
            j = j2;
        }
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void d() throws IOException {
        IOException iOException;
        o80 o80Var = this.j;
        oa oaVar = this.d;
        int i = this.A;
        oaVar.getClass();
        int i2 = i == 7 ? 6 : 3;
        IOException iOException2 = o80Var.c;
        if (iOException2 == null) {
            jd jdVar = o80Var.b;
            if (jdVar != null && (iOException = jdVar.e) != null && jdVar.f > i2) {
                throw iOException;
            }
            if (this.J && !this.u) {
                throw new z11("Loading finished before preparation is complete.", null, true, 1);
            }
            return;
        }
        throw iOException2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[LOOP:1: B:25:0x0056->B:26:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079 A[LOOP:2: B:34:0x0077->B:35:0x0079, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0052, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0070, please report this as an issue */
    @Override // com.snap.camerakit.internal.kz1
    public final long a(long j) {
        o80 o80Var;
        int i;
        int i2;
        jd jdVar;
        n();
        boolean[] zArr = this.w.b;
        if (!this.x.a()) {
            j = 0;
        }
        this.C = false;
        this.F = j;
        if (this.G != -9223372036854775807L) {
            this.G = j;
            return j;
        }
        if (this.A != 7) {
            int length = this.r.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (!this.r[i3].j(j, false) && (zArr[i3] || !this.v)) {
                    this.H = false;
                    this.G = j;
                    this.J = false;
                    o80Var = this.j;
                    if (o80Var.b != null) {
                        for (m63 m63Var : this.r) {
                            m63Var.f();
                        }
                        jdVar = this.j.b;
                        if (jdVar != null) {
                            jdVar.a(false);
                            return j;
                        }
                        throw new IllegalStateException();
                    }
                    o80Var.c = null;
                    for (m63 m63Var2 : this.r) {
                        m63Var2.n(false);
                    }
                    break;
                }
            }
        } else {
            this.H = false;
            this.G = j;
            this.J = false;
            o80Var = this.j;
            if (o80Var.b != null) {
                while (i2 < r2) {
                    m63Var.f();
                }
                jdVar = this.j.b;
                if (jdVar != null) {
                    jdVar.a(false);
                    return j;
                }
                throw new IllegalStateException();
            }
            o80Var.c = null;
            while (i < r0) {
                m63Var2.n(false);
            }
            break;
            break;
        }
        return j;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long c() {
        long jQ;
        boolean z;
        n();
        boolean[] zArr = this.w.b;
        if (this.J) {
            return Long.MIN_VALUE;
        }
        long j = this.G;
        if (j != -9223372036854775807L) {
            return j;
        }
        if (this.v) {
            int length = this.r.length;
            jQ = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i]) {
                    m63 m63Var = this.r[i];
                    synchronized (m63Var) {
                        z = m63Var.x;
                    }
                    if (!z) {
                        jQ = Math.min(jQ, this.r[i].m());
                    }
                }
            }
        } else {
            jQ = Long.MAX_VALUE;
        }
        if (jQ == LongCompanionObject.MAX_VALUE) {
            jQ = q();
        }
        return jQ == Long.MIN_VALUE ? this.F : jQ;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007e A[RETURN] */
    @Override // com.snap.camerakit.internal.kz1
    public final long c(long j, in2 in2Var) {
        n();
        if (!this.x.a()) {
            return 0L;
        }
        zs1 zs1VarB = this.x.b(j);
        long j2 = zs1VarB.a.a;
        long j3 = zs1VarB.b.a;
        long j4 = in2Var.a;
        if (j4 == 0 && in2Var.b == 0) {
            return j;
        }
        int i = up3.a;
        long j5 = j - j4;
        if (((j4 ^ j) & (j ^ j5)) < 0) {
            j5 = Long.MIN_VALUE;
        }
        long j6 = in2Var.b;
        long j7 = j + j6;
        if (((j6 ^ j7) & (j ^ j7)) < 0) {
            j7 = LongCompanionObject.MAX_VALUE;
        }
        boolean z = false;
        boolean z2 = j5 <= j2 && j2 <= j7;
        if (j5 <= j3 && j3 <= j7) {
            z = true;
        }
        if (z2 && z) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
            return j3;
        }
        if (!z2) {
            if (z) {
                return j3;
            }
            return j5;
        }
        return j2;
    }
}
