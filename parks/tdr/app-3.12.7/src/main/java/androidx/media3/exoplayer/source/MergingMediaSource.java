package androidx.media3.exoplayer.source;

import M0.C1466a;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class MergingMediaSource extends AbstractC2362c<Integer> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final J0.u f20545v = new J0.u.c().c("MergingMediaSource").a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f20546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f20547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final r[] f20548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final J0.E[] f20549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList<r> f20550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final X0.e f20551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map<Object, Long> f20552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p267u5.E<Object, C2361b> f20553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long[][] f20555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private IllegalMergeException f20556u;

    public static final class IllegalMergeException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20557a;

        public IllegalMergeException(int i10) {
            this.f20557a = i10;
        }
    }

    private static final class a extends m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f20558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long[] f20559g;

        public a(J0.E e10, Map<Object, Long> map) {
            super(e10);
            int iP = e10.p();
            this.f20559g = new long[e10.p()];
            J0.E.c cVar = new J0.E.c();
            for (int i10 = 0; i10 < iP; i10++) {
                this.f20559g[i10] = e10.n(i10, cVar).f3160m;
            }
            int i11 = e10.i();
            this.f20558f = new long[i11];
            J0.E.b bVar = new J0.E.b();
            for (int i12 = 0; i12 < i11; i12++) {
                e10.g(i12, bVar, true);
                long jLongValue = ((Long) C1466a.e(map.get(bVar.f3126b))).longValue();
                long[] jArr = this.f20558f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f3128d : jLongValue;
                jArr[i12] = jLongValue;
                long j10 = bVar.f3128d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f20559g;
                    int i13 = bVar.f3127c;
                    jArr2[i13] = jArr2[i13] - (j10 - jLongValue);
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public J0.E.b g(int i10, J0.E.b bVar, boolean z10) {
            super.g(i10, bVar, z10);
            bVar.f3128d = this.f20558f[i10];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // androidx.media3.exoplayer.source.m, J0.E
        public J0.E.c o(int i10, J0.E.c cVar, long j10) {
            long jMin;
            super.o(i10, cVar, j10);
            long j11 = this.f20559g[i10];
            cVar.f3160m = j11;
            if (j11 != -9223372036854775807L) {
                long j12 = cVar.f3159l;
                if (j12 == -9223372036854775807L) {
                    jMin = cVar.f3159l;
                } else {
                    jMin = Math.min(j12, j11);
                }
            } else {
                jMin = cVar.f3159l;
            }
            cVar.f3159l = jMin;
            return cVar;
        }
    }

    public MergingMediaSource(r... rVarArr) {
        this(false, rVarArr);
    }

    private void H() {
        J0.E.b bVar = new J0.E.b();
        for (int i10 = 0; i10 < this.f20554s; i10++) {
            long j10 = -this.f20549n[0].f(i10, bVar).n();
            int i11 = 1;
            while (true) {
                J0.E[] eArr = this.f20549n;
                if (i11 < eArr.length) {
                    this.f20555t[i10][i11] = j10 - (-eArr[i11].f(i10, bVar).n());
                    i11++;
                }
            }
        }
    }

    private void K() {
        J0.E[] eArr;
        J0.E.b bVar = new J0.E.b();
        for (int i10 = 0; i10 < this.f20554s; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                eArr = this.f20549n;
                if (i11 >= eArr.length) {
                    break;
                }
                long j11 = eArr[i11].f(i10, bVar).j();
                if (j11 != -9223372036854775807L) {
                    long j12 = j11 + this.f20555t[i10][i11];
                    if (j10 == Long.MIN_VALUE || j12 < j10) {
                        j10 = j12;
                    }
                }
                i11++;
            }
            Object objM = eArr[0].m(i10);
            this.f20552q.put(objM, Long.valueOf(j10));
            Iterator<C2361b> it = this.f20553r.get(objM).iterator();
            while (it.hasNext()) {
                it.next().u(0L, j10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.AbstractC2360a
    protected void A() {
        super.A();
        Arrays.fill(this.f20549n, (Object) null);
        this.f20554s = -1;
        this.f20556u = null;
        this.f20550o.clear();
        Collections.addAll(this.f20550o, this.f20548m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC2362c
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public r.b C(Integer num, r.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC2362c
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void F(Integer num, r rVar, J0.E e10) {
        if (this.f20556u != null) {
            return;
        }
        if (this.f20554s == -1) {
            this.f20554s = e10.i();
        } else if (e10.i() != this.f20554s) {
            this.f20556u = new IllegalMergeException(0);
            return;
        }
        if (this.f20555t.length == 0) {
            this.f20555t = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f20554s, this.f20549n.length);
        }
        this.f20550o.remove(rVar);
        this.f20549n[num.intValue()] = e10;
        if (this.f20550o.isEmpty()) {
            if (this.f20546k) {
                H();
            }
            J0.E aVar = this.f20549n[0];
            if (this.f20547l) {
                K();
                aVar = new a(aVar, this.f20552q);
            }
            z(aVar);
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public J0.u c() {
        r[] rVarArr = this.f20548m;
        return rVarArr.length > 0 ? rVarArr[0].c() : f20545v;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void g(q qVar) {
        if (this.f20547l) {
            C2361b c2361b = (C2361b) qVar;
            for (Map.Entry<Object, C2361b> entry : this.f20553r.a()) {
                if (entry.getValue().equals(c2361b)) {
                    this.f20553r.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            qVar = c2361b.f20569a;
        }
        v vVar = (v) qVar;
        int i10 = 0;
        while (true) {
            r[] rVarArr = this.f20548m;
            if (i10 >= rVarArr.length) {
                return;
            }
            rVarArr[i10].g(vVar.l(i10));
            i10++;
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public q h(r.b bVar, p002a1.b bVar2, long j10) {
        int length = this.f20548m.length;
        q[] qVarArr = new q[length];
        int iB = this.f20549n[0].b(bVar.f20664a);
        for (int i10 = 0; i10 < length; i10++) {
            qVarArr[i10] = this.f20548m[i10].h(bVar.a(this.f20549n[i10].m(iB)), bVar2, j10 - this.f20555t[iB][i10]);
        }
        v vVar = new v(this.f20551p, this.f20555t[iB], qVarArr);
        if (!this.f20547l) {
            return vVar;
        }
        C2361b c2361b = new C2361b(vVar, true, 0L, ((Long) C1466a.e(this.f20552q.get(bVar.f20664a))).longValue());
        this.f20553r.put(bVar.f20664a, c2361b);
        return c2361b;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void j(J0.u uVar) {
        this.f20548m[0].j(uVar);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.r
    public void n() throws IOException {
        IllegalMergeException illegalMergeException = this.f20556u;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.n();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.AbstractC2360a
    protected void y(O0.o oVar) {
        super.y(oVar);
        for (int i10 = 0; i10 < this.f20548m.length; i10++) {
            G(Integer.valueOf(i10), this.f20548m[i10]);
        }
    }

    public MergingMediaSource(boolean z10, r... rVarArr) {
        this(z10, false, rVarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, r... rVarArr) {
        this(z10, z11, new X0.f(), rVarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, X0.e eVar, r... rVarArr) {
        this.f20546k = z10;
        this.f20547l = z11;
        this.f20548m = rVarArr;
        this.f20551p = eVar;
        this.f20550o = new ArrayList<>(Arrays.asList(rVarArr));
        this.f20554s = -1;
        this.f20549n = new J0.E[rVarArr.length];
        this.f20555t = new long[0][];
        this.f20552q = new HashMap();
        this.f20553r = p267u5.F.a().a().e();
    }
}
