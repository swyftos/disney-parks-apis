package a7;

import a7.j;
import androidx.media3.exoplayer.k1;
import f6.d0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l6.t;
import l6.u;
import z5.t0;
import z5.v;
import z6.a1;
import z6.b0;
import z6.b1;
import z6.c1;
import z6.l0;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class i<T extends j> implements b1, c1, androidx.media3.exoplayer.upstream.m.b<f>, androidx.media3.exoplayer.upstream.m.f {
    public final int a;
    private final int[] b;
    private final androidx.media3.common.a[] c;
    private final boolean[] d;
    private final T e;
    private final c1.a<i<T>> f;
    private final l0.a g;
    private final androidx.media3.exoplayer.upstream.k h;
    private final androidx.media3.exoplayer.upstream.m i;
    private final h j;
    private final ArrayList<a7.a> k;
    private final List<a7.a> l;
    private final a1 m;
    private final a1[] n;
    private final c o;
    private f p;
    private androidx.media3.common.a q;
    private b<T> r;
    private long s;
    private long t;
    private int u;
    private a7.a v;
    private boolean w;
    private boolean x;
    boolean y;

    public final class a implements b1 {
        public final i<T> a;
        private final a1 b;
        private final int c;
        private boolean d;

        public a(i<T> iVar, a1 a1Var, int i) {
            this.a = iVar;
            this.b = a1Var;
            this.c = i;
        }

        private void b() {
            if (this.d) {
                return;
            }
            i.this.g.j(i.this.b[this.c], i.this.c[this.c], 0, null, i.this.t);
            this.d = true;
        }

        @Override // z6.b1
        public void a() {
        }

        public void c() {
            com.google.common.base.p.y(i.this.d[this.c]);
            i.this.d[this.c] = false;
        }

        @Override // z6.b1
        public int d(d0 d0Var, e6.f fVar, int i) {
            if (i.this.L()) {
                return -3;
            }
            if (i.this.v != null && i.this.v.i(this.c + 1) <= this.b.F()) {
                return -3;
            }
            b();
            return this.b.U(d0Var, fVar, i, i.this.y);
        }

        @Override // z6.b1
        public boolean isReady() {
            return !i.this.L() && this.b.N(i.this.y);
        }

        @Override // z6.b1
        public int k(long j) throws Throwable {
            if (i.this.L()) {
                return 0;
            }
            int iH = this.b.H(j, i.this.y);
            if (i.this.v != null) {
                iH = Math.min(iH, i.this.v.i(this.c + 1) - this.b.F());
            }
            this.b.g0(iH);
            if (iH > 0) {
                b();
            }
            return iH;
        }
    }

    public interface b<T extends j> {
        void d(i<T> iVar);
    }

    public i(int i, int[] iArr, androidx.media3.common.a[] aVarArr, T t, c1.a<i<T>> aVar, androidx.media3.exoplayer.upstream.b bVar, long j, u uVar, t.a aVar2, androidx.media3.exoplayer.upstream.k kVar, l0.a aVar3, boolean z, androidx.media3.exoplayer.util.b bVar2) {
        this.a = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.b = iArr;
        this.c = aVarArr == null ? new androidx.media3.common.a[0] : aVarArr;
        this.e = t;
        this.f = aVar;
        this.g = aVar3;
        this.h = kVar;
        this.w = z;
        this.i = bVar2 != null ? new androidx.media3.exoplayer.upstream.m(bVar2) : new androidx.media3.exoplayer.upstream.m("ChunkSampleStream");
        this.j = new h();
        ArrayList<a7.a> arrayList = new ArrayList<>();
        this.k = arrayList;
        this.l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.n = new a1[length];
        this.d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        a1[] a1VarArr = new a1[i3];
        a1 a1VarL = a1.l(bVar, uVar, aVar2);
        this.m = a1VarL;
        iArr2[0] = i;
        a1VarArr[0] = a1VarL;
        while (i2 < length) {
            a1 a1VarM = a1.m(bVar);
            this.n[i2] = a1VarM;
            int i4 = i2 + 1;
            a1VarArr[i4] = a1VarM;
            iArr2[i4] = this.b[i2];
            i2 = i4;
        }
        this.o = new c(iArr2, a1VarArr);
        this.s = j;
        this.t = j;
    }

    private void D(int i) {
        int iMin = Math.min(S(i, 0), this.u);
        if (iMin > 0) {
            t0.i1(this.k, 0, iMin);
            this.u -= iMin;
        }
    }

    private void E(int i) {
        com.google.common.base.p.y(!this.i.j());
        int size = this.k.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!J(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = I().h;
        a7.a aVarF = F(i);
        if (this.k.isEmpty()) {
            this.s = this.t;
        }
        this.y = false;
        this.g.y(this.a, aVarF.g, j);
    }

    private a7.a F(int i) {
        a7.a aVar = this.k.get(i);
        ArrayList<a7.a> arrayList = this.k;
        t0.i1(arrayList, i, arrayList.size());
        this.u = Math.max(this.u, this.k.size());
        int i2 = 0;
        this.m.w(aVar.i(0));
        while (true) {
            a1[] a1VarArr = this.n;
            if (i2 >= a1VarArr.length) {
                return aVar;
            }
            a1 a1Var = a1VarArr[i2];
            i2++;
            a1Var.w(aVar.i(i2));
        }
    }

    private a7.a I() {
        ArrayList<a7.a> arrayList = this.k;
        return arrayList.get(arrayList.size() - 1);
    }

    private boolean J(int i) {
        int iF;
        a7.a aVar = this.k.get(i);
        if (this.m.F() > aVar.i(0)) {
            return true;
        }
        int i2 = 0;
        do {
            a1[] a1VarArr = this.n;
            if (i2 >= a1VarArr.length) {
                return false;
            }
            iF = a1VarArr[i2].F();
            i2++;
        } while (iF <= aVar.i(i2));
        return true;
    }

    private boolean K(f fVar) {
        return fVar instanceof a7.a;
    }

    private void M() {
        int iS = S(this.m.F(), this.u - 1);
        while (true) {
            int i = this.u;
            if (i > iS) {
                return;
            }
            this.u = i + 1;
            N(i);
        }
    }

    private void N(int i) {
        a7.a aVar = this.k.get(i);
        androidx.media3.common.a aVar2 = aVar.d;
        if (!aVar2.equals(this.q)) {
            this.g.j(this.a, aVar2, aVar.e, aVar.f, aVar.g);
        }
        this.q = aVar2;
    }

    private int S(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.k.size()) {
                return this.k.size() - 1;
            }
        } while (this.k.get(i2).i(0) <= i);
        return i2 - 1;
    }

    private void V() {
        this.m.X();
        for (a1 a1Var : this.n) {
            a1Var.X();
        }
    }

    public boolean C() {
        try {
            return this.x;
        } finally {
            this.x = false;
        }
    }

    public void G(long j) {
        com.google.common.base.p.y(!this.i.j());
        if (L() || j == -9223372036854775807L || this.k.isEmpty()) {
            return;
        }
        a7.a aVarI = I();
        long j2 = aVarI.l;
        if (j2 == -9223372036854775807L) {
            j2 = aVarI.h;
        }
        if (j2 <= j) {
            return;
        }
        long jC = this.m.C();
        if (jC <= j) {
            return;
        }
        this.m.u(Math.max(j, this.m.D() + 1));
        for (a1 a1Var : this.n) {
            a1Var.u(Math.max(j, a1Var.D() + 1));
        }
        this.g.y(this.a, j, jC);
    }

    public T H() {
        return this.e;
    }

    boolean L() {
        return this.s != -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void r(f fVar, long j, long j2, boolean z) {
        this.p = null;
        this.v = null;
        y yVar = new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, fVar.b());
        this.h.onLoadTaskConcluded(fVar.a);
        this.g.m(yVar, fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        if (z) {
            return;
        }
        if (L()) {
            V();
        } else if (K(fVar)) {
            F(this.k.size() - 1);
            if (this.k.isEmpty()) {
                this.s = this.t;
            }
        }
        this.f.k(this);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void v(f fVar, long j, long j2) {
        this.p = null;
        this.e.g(fVar);
        y yVar = new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, fVar.b());
        this.h.onLoadTaskConcluded(fVar.a);
        this.g.p(yVar, fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        this.f.k(this);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public androidx.media3.exoplayer.upstream.m.c i(f fVar, long j, long j2, IOException iOException, int i) {
        androidx.media3.exoplayer.upstream.m.c cVarH;
        long jB = fVar.b();
        boolean zK = K(fVar);
        int size = this.k.size() - 1;
        boolean z = (jB != 0 && zK && J(size)) ? false : true;
        y yVar = new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, jB);
        androidx.media3.exoplayer.upstream.k.c cVar = new androidx.media3.exoplayer.upstream.k.c(yVar, new b0(fVar.c, this.a, fVar.d, fVar.e, fVar.f, t0.F1(fVar.g), t0.F1(fVar.h)), iOException, i);
        if (!this.e.j(fVar, z, cVar, this.h)) {
            cVarH = null;
        } else if (z) {
            cVarH = androidx.media3.exoplayer.upstream.m.f;
            if (zK) {
                com.google.common.base.p.y(F(size) == fVar);
                if (this.k.isEmpty()) {
                    this.s = this.t;
                }
            }
        } else {
            v.h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarH = null;
        }
        if (cVarH == null) {
            long retryDelayMsFor = this.h.getRetryDelayMsFor(cVar);
            cVarH = retryDelayMsFor != -9223372036854775807L ? androidx.media3.exoplayer.upstream.m.h(false, retryDelayMsFor) : androidx.media3.exoplayer.upstream.m.g;
        }
        boolean zC = cVarH.c();
        this.g.r(yVar, fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, iOException, !zC);
        if (!zC) {
            this.p = null;
            this.h.onLoadTaskConcluded(fVar.a);
            this.f.k(this);
        }
        return cVarH;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void o(f fVar, long j, long j2, int i) {
        this.g.v(i == 0 ? new y(fVar.a, fVar.b, j) : new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, fVar.b()), fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, i);
    }

    public void T() {
        U(null);
    }

    public void U(b<T> bVar) {
        this.r = bVar;
        this.m.T();
        for (a1 a1Var : this.n) {
            a1Var.T();
        }
        this.i.m(this);
    }

    public void W(long j) throws Throwable {
        a7.a aVar;
        boolean zB0;
        this.t = j;
        int i = 0;
        this.w = false;
        if (L()) {
            this.s = j;
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 < this.k.size()) {
                aVar = this.k.get(i2);
                long j2 = aVar.g;
                if (j2 == j && aVar.k == -9223372036854775807L) {
                    break;
                } else if (j2 <= j) {
                    i2++;
                }
            }
            aVar = null;
            break;
        }
        if (aVar != null) {
            zB0 = this.m.a0(aVar.i(0));
        } else {
            long jH = h();
            zB0 = this.m.b0(j, jH == Long.MIN_VALUE || j < jH);
        }
        if (zB0) {
            this.u = S(this.m.F(), 0);
            a1[] a1VarArr = this.n;
            int length = a1VarArr.length;
            while (i < length) {
                a1VarArr[i].b0(j, true);
                i++;
            }
            return;
        }
        this.s = j;
        this.y = false;
        this.k.clear();
        this.u = 0;
        if (!this.i.j()) {
            this.i.g();
            V();
            return;
        }
        this.m.s();
        a1[] a1VarArr2 = this.n;
        int length2 = a1VarArr2.length;
        while (i < length2) {
            a1VarArr2[i].s();
            i++;
        }
        this.i.f();
    }

    public i<T>.a X(long j, int i) throws Throwable {
        for (int i2 = 0; i2 < this.n.length; i2++) {
            if (this.b[i2] == i) {
                com.google.common.base.p.y(!this.d[i2]);
                this.d[i2] = true;
                this.n[i2].b0(j, true);
                return new a(this, this.n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    @Override // z6.b1
    public void a() throws IOException {
        this.i.a();
        this.m.P();
        if (this.i.j()) {
            return;
        }
        this.e.a();
    }

    @Override // z6.c1
    public boolean b() {
        return this.i.j();
    }

    public long c(long j, f6.l0 l0Var) {
        return this.e.c(j, l0Var);
    }

    @Override // z6.b1
    public int d(d0 d0Var, e6.f fVar, int i) {
        if (L()) {
            return -3;
        }
        a7.a aVar = this.v;
        if (aVar != null && aVar.i(0) <= this.m.F()) {
            return -3;
        }
        M();
        return this.m.U(d0Var, fVar, i, this.y);
    }

    @Override // z6.c1
    public long e() {
        if (this.y) {
            return Long.MIN_VALUE;
        }
        if (L()) {
            return this.s;
        }
        long jMax = this.t;
        a7.a aVarI = I();
        if (!aVarI.h()) {
            if (this.k.size() > 1) {
                ArrayList<a7.a> arrayList = this.k;
                aVarI = arrayList.get(arrayList.size() - 2);
            } else {
                aVarI = null;
            }
        }
        if (aVarI != null) {
            jMax = Math.max(jMax, aVarI.h);
        }
        return Math.max(jMax, this.m.C());
    }

    @Override // z6.c1
    public void f(long j) {
        if (this.i.i() || L()) {
            return;
        }
        if (!this.i.j()) {
            int iH = this.e.h(j, this.l);
            if (iH < this.k.size()) {
                E(iH);
                return;
            }
            return;
        }
        f fVar = (f) com.google.common.base.p.s(this.p);
        if (!(K(fVar) && J(this.k.size() - 1)) && this.e.i(j, fVar, this.l)) {
            this.i.f();
            if (K(fVar)) {
                this.v = (a7.a) fVar;
            }
        }
    }

    @Override // z6.c1
    public boolean g(k1 k1Var) {
        List<a7.a> list;
        long j;
        if (this.y || this.i.j() || this.i.i()) {
            return false;
        }
        boolean zL = L();
        if (zL) {
            list = Collections.EMPTY_LIST;
            j = this.s;
        } else {
            list = this.l;
            j = I().h;
        }
        this.e.e(k1Var, j, list, this.j);
        h hVar = this.j;
        boolean z = hVar.b;
        f fVar = hVar.a;
        hVar.a();
        if (z) {
            this.s = -9223372036854775807L;
            this.y = true;
            return true;
        }
        if (fVar == null) {
            return false;
        }
        this.p = fVar;
        if (K(fVar)) {
            a7.a aVar = (a7.a) fVar;
            if (zL) {
                long j2 = aVar.g;
                long j3 = this.s;
                if (j2 < j3) {
                    this.m.d0(j3);
                    for (a1 a1Var : this.n) {
                        a1Var.d0(this.s);
                    }
                    if (this.w) {
                        androidx.media3.common.a aVar2 = aVar.d;
                        this.x = !x5.v.a(aVar2.o, aVar2.k);
                    }
                }
                this.w = false;
                this.s = -9223372036854775807L;
            }
            aVar.k(this.o);
            this.k.add(aVar);
        } else if (fVar instanceof m) {
            ((m) fVar).g(this.o);
        }
        this.i.n(fVar, this, this.h.getMinimumLoadableRetryCount(fVar.c));
        return true;
    }

    @Override // z6.c1
    public long h() {
        if (L()) {
            return this.s;
        }
        if (this.y) {
            return Long.MIN_VALUE;
        }
        return I().h;
    }

    @Override // z6.b1
    public boolean isReady() {
        return !L() && this.m.N(this.y);
    }

    @Override // z6.b1
    public int k(long j) throws Throwable {
        if (L()) {
            return 0;
        }
        int iH = this.m.H(j, this.y);
        a7.a aVar = this.v;
        if (aVar != null) {
            iH = Math.min(iH, aVar.i(0) - this.m.F());
        }
        this.m.g0(iH);
        M();
        return iH;
    }

    @Override // androidx.media3.exoplayer.upstream.m.f
    public void n() {
        this.m.V();
        for (a1 a1Var : this.n) {
            a1Var.V();
        }
        this.e.release();
        b<T> bVar = this.r;
        if (bVar != null) {
            bVar.d(this);
        }
    }

    public void x(long j, boolean z) {
        if (L()) {
            return;
        }
        int iA = this.m.A();
        this.m.r(j, z, true);
        int iA2 = this.m.A();
        if (iA2 > iA) {
            long jB = this.m.B();
            int i = 0;
            while (true) {
                a1[] a1VarArr = this.n;
                if (i >= a1VarArr.length) {
                    break;
                }
                a1VarArr[i].r(jB, z, this.d[i]);
                i++;
            }
        }
        D(iA2);
    }
}
