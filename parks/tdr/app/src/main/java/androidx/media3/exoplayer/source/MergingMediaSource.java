package androidx.media3.exoplayer.source;

import N0.C0574a;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class MergingMediaSource extends AbstractC0889c<Integer> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final K0.u f11193v = new K0.u.c().c("MergingMediaSource").a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f11194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f11195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final r[] f11196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final K0.E[] f11197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList<r> f11198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Y0.e f11199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map<Object, Long> f11200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final v5.E<Object, C0888b> f11201r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11202s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long[][] f11203t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private IllegalMergeException f11204u;

    public static final class IllegalMergeException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11205a;

        public IllegalMergeException(int i5) {
            this.f11205a = i5;
        }
    }

    private static final class a extends m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f11206f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long[] f11207g;

        public a(K0.E e5, Map<Object, Long> map) {
            super(e5);
            int iP = e5.p();
            this.f11207g = new long[e5.p()];
            K0.E.c cVar = new K0.E.c();
            for (int i5 = 0; i5 < iP; i5++) {
                this.f11207g[i5] = e5.n(i5, cVar).f1605m;
            }
            int i6 = e5.i();
            this.f11206f = new long[i6];
            K0.E.b bVar = new K0.E.b();
            for (int i7 = 0; i7 < i6; i7++) {
                e5.g(i7, bVar, true);
                long jLongValue = ((Long) C0574a.e(map.get(bVar.f1571b))).longValue();
                long[] jArr = this.f11206f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f1573d : jLongValue;
                jArr[i7] = jLongValue;
                long j5 = bVar.f1573d;
                if (j5 != -9223372036854775807L) {
                    long[] jArr2 = this.f11207g;
                    int i8 = bVar.f1572c;
                    jArr2[i8] = jArr2[i8] - (j5 - jLongValue);
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.b g(int i5, K0.E.b bVar, boolean z4) {
            super.g(i5, bVar, z4);
            bVar.f1573d = this.f11206f[i5];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.c o(int i5, K0.E.c cVar, long j5) {
            long jMin;
            super.o(i5, cVar, j5);
            long j6 = this.f11207g[i5];
            cVar.f1605m = j6;
            if (j6 != -9223372036854775807L) {
                long j7 = cVar.f1604l;
                if (j7 == -9223372036854775807L) {
                    jMin = cVar.f1604l;
                } else {
                    jMin = Math.min(j7, j6);
                }
            } else {
                jMin = cVar.f1604l;
            }
            cVar.f1604l = jMin;
            return cVar;
        }
    }

    public MergingMediaSource(r... rVarArr) {
        this(false, rVarArr);
    }

    private void H() {
        K0.E.b bVar = new K0.E.b();
        for (int i5 = 0; i5 < this.f11202s; i5++) {
            long j5 = -this.f11197n[0].f(i5, bVar).n();
            int i6 = 1;
            while (true) {
                K0.E[] eArr = this.f11197n;
                if (i6 < eArr.length) {
                    this.f11203t[i5][i6] = j5 - (-eArr[i6].f(i5, bVar).n());
                    i6++;
                }
            }
        }
    }

    private void K() {
        K0.E[] eArr;
        K0.E.b bVar = new K0.E.b();
        for (int i5 = 0; i5 < this.f11202s; i5++) {
            int i6 = 0;
            long j5 = Long.MIN_VALUE;
            while (true) {
                eArr = this.f11197n;
                if (i6 >= eArr.length) {
                    break;
                }
                long j6 = eArr[i6].f(i5, bVar).j();
                if (j6 != -9223372036854775807L) {
                    long j7 = j6 + this.f11203t[i5][i6];
                    if (j5 == Long.MIN_VALUE || j7 < j5) {
                        j5 = j7;
                    }
                }
                i6++;
            }
            Object objM = eArr[0].m(i5);
            this.f11200q.put(objM, Long.valueOf(j5));
            Iterator it = this.f11201r.get(objM).iterator();
            while (it.hasNext()) {
                ((C0888b) it.next()).u(0L, j5);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.AbstractC0887a
    protected void A() {
        super.A();
        Arrays.fill(this.f11197n, (Object) null);
        this.f11202s = -1;
        this.f11204u = null;
        this.f11198o.clear();
        Collections.addAll(this.f11198o, this.f11196m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC0889c
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public r.b C(Integer num, r.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC0889c
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void F(Integer num, r rVar, K0.E e5) {
        if (this.f11204u != null) {
            return;
        }
        if (this.f11202s == -1) {
            this.f11202s = e5.i();
        } else if (e5.i() != this.f11202s) {
            this.f11204u = new IllegalMergeException(0);
            return;
        }
        if (this.f11203t.length == 0) {
            this.f11203t = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f11202s, this.f11197n.length);
        }
        this.f11198o.remove(rVar);
        this.f11197n[num.intValue()] = e5;
        if (this.f11198o.isEmpty()) {
            if (this.f11194k) {
                H();
            }
            K0.E aVar = this.f11197n[0];
            if (this.f11195l) {
                K();
                aVar = new a(aVar, this.f11200q);
            }
            z(aVar);
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public void c(K0.u uVar) {
        this.f11196m[0].c(uVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, p008b1.b bVar2, long j5) {
        int length = this.f11196m.length;
        q[] qVarArr = new q[length];
        int iB = this.f11197n[0].b(bVar.f11312a);
        for (int i5 = 0; i5 < length; i5++) {
            qVarArr[i5] = this.f11196m[i5].d(bVar.a(this.f11197n[i5].m(iB)), bVar2, j5 - this.f11203t[iB][i5]);
        }
        v vVar = new v(this.f11199p, this.f11203t[iB], qVarArr);
        if (!this.f11195l) {
            return vVar;
        }
        C0888b c0888b = new C0888b(vVar, true, 0L, ((Long) C0574a.e(this.f11200q.get(bVar.f11312a))).longValue());
        this.f11201r.put(bVar.f11312a, c0888b);
        return c0888b;
    }

    @Override // androidx.media3.exoplayer.source.r
    public K0.u e() {
        r[] rVarArr = this.f11196m;
        return rVarArr.length > 0 ? rVarArr[0].e() : f11193v;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        if (this.f11195l) {
            C0888b c0888b = (C0888b) qVar;
            for (Map.Entry entry : this.f11201r.a()) {
                if (((C0888b) entry.getValue()).equals(c0888b)) {
                    this.f11201r.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            qVar = c0888b.f11217a;
        }
        v vVar = (v) qVar;
        int i5 = 0;
        while (true) {
            r[] rVarArr = this.f11196m;
            if (i5 >= rVarArr.length) {
                return;
            }
            rVarArr[i5].h(vVar.n(i5));
            i5++;
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.r
    public void n() throws IOException {
        IllegalMergeException illegalMergeException = this.f11204u;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.n();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.AbstractC0887a
    protected void y(P0.o oVar) {
        super.y(oVar);
        for (int i5 = 0; i5 < this.f11196m.length; i5++) {
            G(Integer.valueOf(i5), this.f11196m[i5]);
        }
    }

    public MergingMediaSource(boolean z4, r... rVarArr) {
        this(z4, false, rVarArr);
    }

    public MergingMediaSource(boolean z4, boolean z5, r... rVarArr) {
        this(z4, z5, new Y0.f(), rVarArr);
    }

    public MergingMediaSource(boolean z4, boolean z5, Y0.e eVar, r... rVarArr) {
        this.f11194k = z4;
        this.f11195l = z5;
        this.f11196m = rVarArr;
        this.f11199p = eVar;
        this.f11198o = new ArrayList<>(Arrays.asList(rVarArr));
        this.f11202s = -1;
        this.f11197n = new K0.E[rVarArr.length];
        this.f11203t = new long[0][];
        this.f11200q = new HashMap();
        this.f11201r = v5.F.a().a().e();
    }
}
