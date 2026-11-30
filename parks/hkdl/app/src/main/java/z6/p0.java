package z6;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p0 extends h<Integer> {
    private static final x5.r w = new x5.r.c().d("MergingMediaSource").a();
    private final boolean k;
    private final boolean l;
    private final d0[] m;
    private final List<List<d>> n;
    private final x5.d0[] o;
    private final ArrayList<d0> p;
    private final j q;
    private final Map<Object, Long> r;
    private final com.google.common.collect.w0<Object, e> s;
    private int t;
    private long[][] u;
    private c v;

    private static final class b extends w {
        private final long[] f;
        private final long[] g;

        public b(x5.d0 d0Var, Map<Object, Long> map) {
            super(d0Var);
            int iP = d0Var.p();
            this.g = new long[d0Var.p()];
            x5.d0.c cVar = new x5.d0.c();
            for (int i = 0; i < iP; i++) {
                this.g[i] = d0Var.n(i, cVar).m;
            }
            int i2 = d0Var.i();
            this.f = new long[i2];
            x5.d0.b bVar = new x5.d0.b();
            for (int i3 = 0; i3 < i2; i3++) {
                d0Var.g(i3, bVar, true);
                long jLongValue = ((Long) com.google.common.base.p.s(map.get(bVar.b))).longValue();
                long[] jArr = this.f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.d : jLongValue;
                jArr[i3] = jLongValue;
                long j = bVar.d;
                if (j != -9223372036854775807L) {
                    long[] jArr2 = this.g;
                    int i4 = bVar.c;
                    jArr2[i4] = jArr2[i4] - (j - jLongValue);
                }
            }
        }

        @Override // z6.w
        public x5.d0.b g(int i, x5.d0.b bVar, boolean z) {
            super.g(i, bVar, z);
            bVar.d = this.f[i];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // z6.w
        public x5.d0.c o(int i, x5.d0.c cVar, long j) {
            long jMin;
            super.o(i, cVar, j);
            long j2 = this.g[i];
            cVar.m = j2;
            if (j2 != -9223372036854775807L) {
                long j3 = cVar.l;
                if (j3 == -9223372036854775807L) {
                    jMin = cVar.l;
                } else {
                    jMin = Math.min(j3, j2);
                }
            } else {
                jMin = cVar.l;
            }
            cVar.l = jMin;
            return cVar;
        }
    }

    public static final class c extends IOException {
        public final int a;

        public c(int i) {
            this.a = i;
        }
    }

    private static final class d {
        private final d0.b a;
        private final c0 b;

        private d(d0.b bVar, c0 c0Var) {
            this.a = bVar;
            this.b = c0Var;
        }
    }

    public p0(d0... d0VarArr) {
        this(false, d0VarArr);
    }

    private void M() {
        x5.d0.b bVar = new x5.d0.b();
        for (int i = 0; i < this.t; i++) {
            long j = -this.o[0].f(i, bVar).o();
            int i2 = 1;
            while (true) {
                x5.d0[] d0VarArr = this.o;
                if (i2 < d0VarArr.length) {
                    this.u[i][i2] = j - (-d0VarArr[i2].f(i, bVar).o());
                    i2++;
                }
            }
        }
    }

    private void P() {
        x5.d0[] d0VarArr;
        x5.d0.b bVar = new x5.d0.b();
        for (int i = 0; i < this.t; i++) {
            int i2 = 0;
            long j = Long.MIN_VALUE;
            while (true) {
                d0VarArr = this.o;
                if (i2 >= d0VarArr.length) {
                    break;
                }
                long jK = d0VarArr[i2].f(i, bVar).k();
                if (jK != -9223372036854775807L) {
                    long j2 = jK + this.u[i][i2];
                    if (j == Long.MIN_VALUE || j2 < j) {
                        j = j2;
                    }
                }
                i2++;
            }
            Object objM = d0VarArr[0].m(i);
            this.r.put(objM, Long.valueOf(j));
            Iterator it = this.s.get(objM).iterator();
            while (it.hasNext()) {
                ((e) it.next()).y(0L, j);
            }
        }
    }

    @Override // z6.h, z6.a
    protected void D(c6.d0 d0Var) {
        super.D(d0Var);
        for (int i = 0; i < this.m.length; i++) {
            L(Integer.valueOf(i), this.m[i]);
        }
    }

    @Override // z6.h, z6.a
    protected void F() {
        super.F();
        Arrays.fill(this.o, (Object) null);
        this.t = -1;
        this.v = null;
        this.p.clear();
        Collections.addAll(this.p, this.m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z6.h
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public d0.b H(Integer num, d0.b bVar) {
        List<d> list = this.n.get(num.intValue());
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).a.equals(bVar)) {
                return this.n.get(0).get(i).a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z6.h
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void K(Integer num, d0 d0Var, x5.d0 d0Var2) {
        if (this.v != null) {
            return;
        }
        if (this.t == -1) {
            this.t = d0Var2.i();
        } else if (d0Var2.i() != this.t) {
            this.v = new c(0);
            return;
        }
        if (this.u.length == 0) {
            this.u = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.t, this.o.length);
        }
        this.p.remove(d0Var);
        this.o[num.intValue()] = d0Var2;
        if (this.p.isEmpty()) {
            if (this.k) {
                M();
            }
            x5.d0 bVar = this.o[0];
            if (this.l) {
                P();
                bVar = new b(bVar, this.r);
            }
            E(bVar);
        }
    }

    @Override // z6.d0
    public x5.r a() {
        d0[] d0VarArr = this.m;
        return d0VarArr.length > 0 ? d0VarArr[0].a() : w;
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        if (this.l) {
            e eVar = (e) c0Var;
            for (Map.Entry entry : this.s.a()) {
                if (((e) entry.getValue()).equals(eVar)) {
                    this.s.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            c0Var = eVar.a;
        }
        o0 o0Var = (o0) c0Var;
        for (int i = 0; i < this.m.length; i++) {
            List<d> list = this.n.get(i);
            c0 c0VarO = o0Var.o(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (list.get(i2).b.equals(c0VarO)) {
                    list.remove(i2);
                    break;
                }
            }
            this.m[i].b(o0Var.o(i));
        }
    }

    @Override // z6.d0
    public c0 c(d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        int length = this.m.length;
        c0[] c0VarArr = new c0[length];
        int iB = this.o[0].b(bVar.a);
        for (int i = 0; i < length; i++) {
            d0.b bVarA = bVar.a(this.o[i].m(iB));
            c0VarArr[i] = this.m[i].c(bVarA, bVar2, j - this.u[iB][i]);
            this.n.get(i).add(new d(bVarA, c0VarArr[i]));
        }
        o0 o0Var = new o0(this.q, this.u[iB], c0VarArr);
        if (!this.l) {
            return o0Var;
        }
        e eVar = new e(o0Var, false, 0L, ((Long) com.google.common.base.p.s(this.r.get(bVar.a))).longValue());
        this.s.put(bVar.a, eVar);
        return eVar;
    }

    @Override // z6.d0
    public void d(x5.r rVar) {
        this.m[0].d(rVar);
    }

    @Override // z6.h, z6.d0
    public void g() throws IOException {
        c cVar = this.v;
        if (cVar != null) {
            throw cVar;
        }
        super.g();
    }

    public p0(boolean z, d0... d0VarArr) {
        this(z, false, d0VarArr);
    }

    public p0(boolean z, boolean z2, d0... d0VarArr) {
        this(z, z2, new k(), d0VarArr);
    }

    public p0(boolean z, boolean z2, j jVar, d0... d0VarArr) {
        this.k = z;
        this.l = z2;
        this.m = d0VarArr;
        this.q = jVar;
        this.p = new ArrayList<>(Arrays.asList(d0VarArr));
        this.t = -1;
        this.n = new ArrayList(d0VarArr.length);
        for (int i = 0; i < d0VarArr.length; i++) {
            this.n.add(new ArrayList());
        }
        this.o = new x5.d0[d0VarArr.length];
        this.u = new long[0][];
        this.r = new HashMap();
        this.s = com.google.common.collect.x0.a().a().e();
    }
}
