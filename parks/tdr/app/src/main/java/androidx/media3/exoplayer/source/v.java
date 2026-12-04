package androidx.media3.exoplayer.source;

import N0.C0574a;
import androidx.media3.exoplayer.T;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: MergingMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class v implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q[] f11323a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Y0.e f11325c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q.a f11328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Y0.v f11329g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private G f11331i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<q> f11326d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<K0.F, K0.F> f11327e = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap<Y0.q, Integer> f11324b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q[] f11330h = new q[0];

    /* JADX INFO: compiled from: MergingMediaPeriod.java */
    private static final class a implements p002a1.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p002a1.x f11332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final K0.F f11333b;

        public a(p002a1.x xVar, K0.F f5) {
            this.f11332a = xVar;
            this.f11333b = f5;
        }

        @Override // p002a1.A
        public K0.r a(int i5) {
            return this.f11333b.a(this.f11332a.b(i5));
        }

        @Override // p002a1.A
        public int b(int i5) {
            return this.f11332a.b(i5);
        }

        @Override // p002a1.A
        public int c(int i5) {
            return this.f11332a.c(i5);
        }

        @Override // p002a1.A
        public K0.F d() {
            return this.f11333b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11332a.equals(aVar.f11332a) && this.f11333b.equals(aVar.f11333b);
        }

        @Override // p002a1.x
        public void g() {
            this.f11332a.g();
        }

        public int hashCode() {
            return ((527 + this.f11333b.hashCode()) * 31) + this.f11332a.hashCode();
        }

        @Override // p002a1.x
        public void i(float f5) {
            this.f11332a.i(f5);
        }

        @Override // p002a1.x
        public void j() {
            this.f11332a.j();
        }

        @Override // p002a1.x
        public void k(boolean z4) {
            this.f11332a.k(z4);
        }

        @Override // p002a1.x
        public void l() {
            this.f11332a.l();
        }

        @Override // p002a1.A
        public int length() {
            return this.f11332a.length();
        }

        @Override // p002a1.x
        public int m() {
            return this.f11332a.m();
        }

        @Override // p002a1.x
        public K0.r n() {
            return this.f11333b.a(this.f11332a.m());
        }

        @Override // p002a1.x
        public void o() {
            this.f11332a.o();
        }
    }

    public v(Y0.e eVar, long[] jArr, q... qVarArr) {
        this.f11325c = eVar;
        this.f11323a = qVarArr;
        this.f11331i = eVar.b();
        for (int i5 = 0; i5 < qVarArr.length; i5++) {
            long j5 = jArr[i5];
            if (j5 != 0) {
                this.f11323a[i5] = new K(qVarArr[i5], j5);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        if (this.f11326d.isEmpty()) {
            return this.f11331i.a(t5);
        }
        int size = this.f11326d.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f11326d.get(i5).a(t5);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return this.f11331i.b();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f11331i.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return this.f11331i.d();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j5) {
        this.f11331i.e(j5);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        this.f11326d.remove(qVar);
        if (!this.f11326d.isEmpty()) {
            return;
        }
        int i5 = 0;
        for (q qVar2 : this.f11323a) {
            i5 += qVar2.p().f5326a;
        }
        K0.F[] fArr = new K0.F[i5];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            q[] qVarArr = this.f11323a;
            if (i6 >= qVarArr.length) {
                this.f11329g = new Y0.v(fArr);
                ((q.a) C0574a.e(this.f11328f)).f(this);
                return;
            }
            Y0.v vVarP = qVarArr[i6].p();
            int i8 = vVarP.f5326a;
            int i9 = 0;
            while (i9 < i8) {
                K0.F fB = vVarP.b(i9);
                K0.r[] rVarArr = new K0.r[fB.f1611a];
                for (int i10 = 0; i10 < fB.f1611a; i10++) {
                    K0.r rVarA = fB.a(i10);
                    K0.r.b bVarA = rVarA.a();
                    StringBuilder sb = new StringBuilder();
                    sb.append(i6);
                    sb.append(":");
                    String str = rVarA.f1895a;
                    if (str == null) {
                        str = "";
                    }
                    sb.append(str);
                    rVarArr[i10] = bVarA.a0(sb.toString()).K();
                }
                K0.F f5 = new K0.F(i6 + ":" + fB.f1612b, rVarArr);
                this.f11327e.put(f5, fB);
                fArr[i7] = f5;
                i9++;
                i7++;
            }
            i6++;
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(long j5) {
        long jG = this.f11330h[0].g(j5);
        int i5 = 1;
        while (true) {
            q[] qVarArr = this.f11330h;
            if (i5 >= qVarArr.length) {
                return jG;
            }
            if (qVarArr[i5].g(jG) != jG) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i5++;
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h() {
        long j5 = -9223372036854775807L;
        for (q qVar : this.f11330h) {
            long jH = qVar.h();
            if (jH == -9223372036854775807L) {
                if (j5 != -9223372036854775807L && qVar.g(j5) != j5) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j5 == -9223372036854775807L) {
                for (q qVar2 : this.f11330h) {
                    if (qVar2 == qVar) {
                        break;
                    }
                    if (qVar2.g(jH) != jH) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j5 = jH;
            } else if (jH != j5) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j5;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long k(long j5, R0.r rVar) {
        q[] qVarArr = this.f11330h;
        return (qVarArr.length > 0 ? qVarArr[0] : this.f11323a[0]).k(j5, rVar);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5) {
        int[] iArr = new int[xVarArr.length];
        int[] iArr2 = new int[xVarArr.length];
        int i5 = 0;
        for (int i6 = 0; i6 < xVarArr.length; i6++) {
            Y0.q qVar = qVarArr[i6];
            Integer num = qVar == null ? null : this.f11324b.get(qVar);
            iArr[i6] = num == null ? -1 : num.intValue();
            p002a1.x xVar = xVarArr[i6];
            if (xVar != null) {
                String str = xVar.d().f1612b;
                iArr2[i6] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i6] = -1;
            }
        }
        this.f11324b.clear();
        int length = xVarArr.length;
        Y0.q[] qVarArr2 = new Y0.q[length];
        Y0.q[] qVarArr3 = new Y0.q[xVarArr.length];
        p002a1.x[] xVarArr2 = new p002a1.x[xVarArr.length];
        ArrayList arrayList = new ArrayList(this.f11323a.length);
        long j6 = j5;
        int i7 = 0;
        while (i7 < this.f11323a.length) {
            for (int i8 = i5; i8 < xVarArr.length; i8++) {
                qVarArr3[i8] = iArr[i8] == i7 ? qVarArr[i8] : null;
                if (iArr2[i8] == i7) {
                    p002a1.x xVar2 = (p002a1.x) C0574a.e(xVarArr[i8]);
                    xVarArr2[i8] = new a(xVar2, (K0.F) C0574a.e(this.f11327e.get(xVar2.d())));
                } else {
                    xVarArr2[i8] = null;
                }
            }
            int i9 = i7;
            long jL = this.f11323a[i7].l(xVarArr2, zArr, qVarArr3, zArr2, j6);
            if (i9 == 0) {
                j6 = jL;
            } else if (jL != j6) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z4 = false;
            for (int i10 = 0; i10 < xVarArr.length; i10++) {
                if (iArr2[i10] == i9) {
                    Y0.q qVar2 = (Y0.q) C0574a.e(qVarArr3[i10]);
                    qVarArr2[i10] = qVarArr3[i10];
                    this.f11324b.put(qVar2, Integer.valueOf(i9));
                    z4 = true;
                } else if (iArr[i10] == i9) {
                    C0574a.g(qVarArr3[i10] == null);
                }
            }
            if (z4) {
                arrayList.add(this.f11323a[i9]);
            }
            i7 = i9 + 1;
            i5 = 0;
        }
        int i11 = i5;
        System.arraycopy(qVarArr2, i11, qVarArr, i11, length);
        this.f11330h = (q[]) arrayList.toArray(new q[i11]);
        this.f11331i = this.f11325c.a(arrayList, v5.z.i(arrayList, new u5.g() { // from class: androidx.media3.exoplayer.source.u
            public final Object apply(Object obj) {
                return ((q) obj).p().c();
            }
        }));
        return j6;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        for (q qVar : this.f11323a) {
            qVar.m();
        }
    }

    public q n(int i5) {
        q qVar = this.f11323a[i5];
        return qVar instanceof K ? ((K) qVar).j() : qVar;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void o(q.a aVar, long j5) {
        this.f11328f = aVar;
        Collections.addAll(this.f11326d, this.f11323a);
        for (q qVar : this.f11323a) {
            qVar.o(this, j5);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public Y0.v p() {
        return (Y0.v) C0574a.e(this.f11329g);
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void i(q qVar) {
        ((q.a) C0574a.e(this.f11328f)).i(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j5, boolean z4) {
        for (q qVar : this.f11330h) {
            qVar.t(j5, z4);
        }
    }
}
