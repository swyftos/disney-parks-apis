package androidx.media3.exoplayer.source;

import M0.C1466a;
import androidx.media3.exoplayer.T;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p267u5.C5179z;

/* JADX INFO: compiled from: MergingMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class v implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q[] f20675a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X0.e f20677c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q.a f20680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private X0.v f20681g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private G f20683i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<q> f20678d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<J0.F, J0.F> f20679e = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap<X0.q, Integer> f20676b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q[] f20682h = new q[0];

    /* JADX INFO: compiled from: MergingMediaPeriod.java */
    private static final class a implements Z0.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z0.x f20684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final J0.F f20685b;

        public a(Z0.x xVar, J0.F f10) {
            this.f20684a = xVar;
            this.f20685b = f10;
        }

        @Override // Z0.A
        public J0.r a(int i10) {
            return this.f20685b.a(this.f20684a.b(i10));
        }

        @Override // Z0.A
        public int b(int i10) {
            return this.f20684a.b(i10);
        }

        @Override // Z0.A
        public int c(int i10) {
            return this.f20684a.c(i10);
        }

        @Override // Z0.A
        public J0.F d() {
            return this.f20685b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20684a.equals(aVar.f20684a) && this.f20685b.equals(aVar.f20685b);
        }

        @Override // Z0.x
        public void g() {
            this.f20684a.g();
        }

        public int hashCode() {
            return ((527 + this.f20685b.hashCode()) * 31) + this.f20684a.hashCode();
        }

        @Override // Z0.x
        public void i(float f10) {
            this.f20684a.i(f10);
        }

        @Override // Z0.x
        public void j() {
            this.f20684a.j();
        }

        @Override // Z0.x
        public void k(boolean z10) {
            this.f20684a.k(z10);
        }

        @Override // Z0.x
        public void l() {
            this.f20684a.l();
        }

        @Override // Z0.A
        public int length() {
            return this.f20684a.length();
        }

        @Override // Z0.x
        public int m() {
            return this.f20684a.m();
        }

        @Override // Z0.x
        public J0.r n() {
            return this.f20685b.a(this.f20684a.m());
        }

        @Override // Z0.x
        public void o() {
            this.f20684a.o();
        }
    }

    public v(X0.e eVar, long[] jArr, q... qVarArr) {
        this.f20677c = eVar;
        this.f20675a = qVarArr;
        this.f20683i = eVar.b();
        for (int i10 = 0; i10 < qVarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f20675a[i10] = new K(qVarArr[i10], j10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t10) {
        if (this.f20678d.isEmpty()) {
            return this.f20683i.a(t10);
        }
        int size = this.f20678d.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f20678d.get(i10).a(t10);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return this.f20683i.b();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f20683i.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return this.f20683i.d();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j10) {
        this.f20683i.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        this.f20678d.remove(qVar);
        if (!this.f20678d.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (q qVar2 : this.f20675a) {
            i10 += qVar2.q().f13083a;
        }
        J0.F[] fArr = new J0.F[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            q[] qVarArr = this.f20675a;
            if (i11 >= qVarArr.length) {
                this.f20681g = new X0.v(fArr);
                ((q.a) C1466a.e(this.f20680f)).f(this);
                return;
            }
            X0.v vVarQ = qVarArr[i11].q();
            int i13 = vVarQ.f13083a;
            int i14 = 0;
            while (i14 < i13) {
                J0.F fB = vVarQ.b(i14);
                J0.r[] rVarArr = new J0.r[fB.f3166a];
                for (int i15 = 0; i15 < fB.f3166a; i15++) {
                    J0.r rVarA = fB.a(i15);
                    J0.r.b bVarA = rVarA.a();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append(":");
                    String str = rVarA.f3450a;
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    rVarArr[i15] = bVarA.a0(sb2.toString()).K();
                }
                J0.F f10 = new J0.F(i11 + ":" + fB.f3167b, rVarArr);
                this.f20679e.put(f10, fB);
                fArr[i12] = f10;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h(long j10) {
        long jH = this.f20682h[0].h(j10);
        int i10 = 1;
        while (true) {
            q[] qVarArr = this.f20682h;
            if (i10 >= qVarArr.length) {
                return jH;
            }
            if (qVarArr[i10].h(jH) != jH) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long i(long j10, Q0.r rVar) {
        q[] qVarArr = this.f20682h;
        return (qVarArr.length > 0 ? qVarArr[0] : this.f20675a[0]).i(j10, rVar);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long j() {
        long j10 = -9223372036854775807L;
        for (q qVar : this.f20682h) {
            long j11 = qVar.j();
            if (j11 == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && qVar.h(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (q qVar2 : this.f20682h) {
                    if (qVar2 == qVar) {
                        break;
                    }
                    if (qVar2.h(j11) != j11) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = j11;
            } else if (j11 != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    public q l(int i10) {
        q qVar = this.f20675a[i10];
        return qVar instanceof K ? ((K) qVar).k() : qVar;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        for (q qVar : this.f20675a) {
            qVar.m();
        }
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void g(q qVar) {
        ((q.a) C1466a.e(this.f20680f)).g(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long o(Z0.x[] xVarArr, boolean[] zArr, X0.q[] qVarArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[xVarArr.length];
        int[] iArr2 = new int[xVarArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < xVarArr.length; i11++) {
            X0.q qVar = qVarArr[i11];
            Integer num = qVar == null ? null : this.f20676b.get(qVar);
            iArr[i11] = num == null ? -1 : num.intValue();
            Z0.x xVar = xVarArr[i11];
            if (xVar != null) {
                String str = xVar.d().f3167b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
        }
        this.f20676b.clear();
        int length = xVarArr.length;
        X0.q[] qVarArr2 = new X0.q[length];
        X0.q[] qVarArr3 = new X0.q[xVarArr.length];
        Z0.x[] xVarArr2 = new Z0.x[xVarArr.length];
        ArrayList arrayList = new ArrayList(this.f20675a.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f20675a.length) {
            for (int i13 = i10; i13 < xVarArr.length; i13++) {
                qVarArr3[i13] = iArr[i13] == i12 ? qVarArr[i13] : null;
                if (iArr2[i13] == i12) {
                    Z0.x xVar2 = (Z0.x) C1466a.e(xVarArr[i13]);
                    xVarArr2[i13] = new a(xVar2, (J0.F) C1466a.e(this.f20679e.get(xVar2.d())));
                } else {
                    xVarArr2[i13] = null;
                }
            }
            int i14 = i12;
            long jO = this.f20675a[i12].o(xVarArr2, zArr, qVarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jO;
            } else if (jO != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < xVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    X0.q qVar2 = (X0.q) C1466a.e(qVarArr3[i15]);
                    qVarArr2[i15] = qVarArr3[i15];
                    this.f20676b.put(qVar2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    C1466a.g(qVarArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(this.f20675a[i14]);
            }
            i12 = i14 + 1;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(qVarArr2, i16, qVarArr, i16, length);
        this.f20682h = (q[]) arrayList.toArray(new q[i16]);
        this.f20683i = this.f20677c.a(arrayList, C5179z.i(arrayList, new p254t5.g() { // from class: androidx.media3.exoplayer.source.u
            @Override // p254t5.g
            public final Object apply(Object obj) {
                return ((q) obj).q().c();
            }
        }));
        return j11;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void p(q.a aVar, long j10) {
        this.f20680f = aVar;
        Collections.addAll(this.f20678d, this.f20675a);
        for (q qVar : this.f20675a) {
            qVar.p(this, j10);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public X0.v q() {
        return (X0.v) C1466a.e(this.f20681g);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j10, boolean z10) {
        for (q qVar : this.f20682h) {
            qVar.t(j10, z10);
        }
    }
}
