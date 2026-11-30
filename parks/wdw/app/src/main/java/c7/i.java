package c7;

import androidx.media3.exoplayer.k1;
import b7.a1;
import b7.b0;
import b7.b1;
import b7.c1;
import b7.l0;
import c7.j;
import com.google.common.base.s;
import e6.v;
import h6.q0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l6.f0;
import l6.y;
import q6.t;
import q6.u;

/* JADX INFO: loaded from: classes13.dex */
public class i<T extends j> implements b1, c1, f7.m.b<f>, f7.m.f {
    public final int a;
    private final int[] b;
    private final androidx.media3.common.a[] c;
    private final boolean[] d;
    private final T e;
    private final c1.a<i<T>> f;
    private final l0.a g;
    private final f7.k h;
    private final f7.m i;
    private final h j;
    private final ArrayList<c7.a> k;
    private final List<c7.a> l;
    private final a1 m;
    private final a1[] n;
    private final c o;
    private f p;
    private androidx.media3.common.a q;
    private b<T> r;
    private long s;
    private long t;
    private int u;
    private c7.a v;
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

        private void a() {
            if (this.d) {
                return;
            }
            i.this.g.j(i.this.b[this.c], i.this.c[this.c], 0, null, i.this.t);
            this.d = true;
        }

        public void b() {
            s.y(i.this.d[this.c]);
            i.this.d[this.c] = false;
        }

        @Override // b7.b1
        public int e(y yVar, k6.f fVar, int i) {
            if (i.this.y()) {
                return -3;
            }
            if (i.this.v != null && i.this.v.g(this.c + 1) <= this.b.F()) {
                return -3;
            }
            a();
            return this.b.U(yVar, fVar, i, i.this.y);
        }

        @Override // b7.b1
        public boolean isReady() {
            return !i.this.y() && this.b.N(i.this.y);
        }

        @Override // b7.b1
        public void maybeThrowError() {
        }

        @Override // b7.b1
        public int skipData(long j) throws Throwable {
            if (i.this.y()) {
                return 0;
            }
            int iH = this.b.H(j, i.this.y);
            if (i.this.v != null) {
                iH = Math.min(iH, i.this.v.g(this.c + 1) - this.b.F());
            }
            this.b.g0(iH);
            if (iH > 0) {
                a();
            }
            return iH;
        }
    }

    public interface b<T extends j> {
        void e(i<T> iVar);
    }

    public i(int i, int[] iArr, androidx.media3.common.a[] aVarArr, T t, c1.a<i<T>> aVar, f7.b bVar, long j, u uVar, t.a aVar2, f7.k kVar, l0.a aVar3, boolean z, g7.a aVar4) {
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
        this.i = aVar4 != null ? new f7.m(aVar4) : new f7.m("ChunkSampleStream");
        this.j = new h();
        ArrayList<c7.a> arrayList = new ArrayList<>();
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

    private void A(int i) {
        c7.a aVar = this.k.get(i);
        androidx.media3.common.a aVar2 = aVar.d;
        if (!aVar2.equals(this.q)) {
            this.g.j(this.a, aVar2, aVar.e, aVar.f, aVar.g);
        }
        this.q = aVar2;
    }

    private int F(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.k.size()) {
                return this.k.size() - 1;
            }
        } while (this.k.get(i2).g(0) <= i);
        return i2 - 1;
    }

    private void I() {
        this.m.X();
        for (a1 a1Var : this.n) {
            a1Var.X();
        }
    }

    private void q(int i) {
        int iMin = Math.min(F(i, 0), this.u);
        if (iMin > 0) {
            q0.h1(this.k, 0, iMin);
            this.u -= iMin;
        }
    }

    private void r(int i) {
        s.y(!this.i.i());
        int size = this.k.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!w(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = v().h;
        c7.a aVarS = s(i);
        if (this.k.isEmpty()) {
            this.s = this.t;
        }
        this.y = false;
        this.g.y(this.a, aVarS.g, j);
    }

    private c7.a s(int i) {
        c7.a aVar = this.k.get(i);
        ArrayList<c7.a> arrayList = this.k;
        q0.h1(arrayList, i, arrayList.size());
        this.u = Math.max(this.u, this.k.size());
        int i2 = 0;
        this.m.w(aVar.g(0));
        while (true) {
            a1[] a1VarArr = this.n;
            if (i2 >= a1VarArr.length) {
                return aVar;
            }
            a1 a1Var = a1VarArr[i2];
            i2++;
            a1Var.w(aVar.g(i2));
        }
    }

    private c7.a v() {
        ArrayList<c7.a> arrayList = this.k;
        return arrayList.get(arrayList.size() - 1);
    }

    private boolean w(int i) {
        int iF;
        c7.a aVar = this.k.get(i);
        if (this.m.F() > aVar.g(0)) {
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
        } while (iF <= aVar.g(i2));
        return true;
    }

    private boolean x(f fVar) {
        return fVar instanceof c7.a;
    }

    private void z() {
        int iF = F(this.m.F(), this.u - 1);
        while (true) {
            int i = this.u;
            if (i > iF) {
                return;
            }
            this.u = i + 1;
            A(i);
        }
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void f(f fVar, long j, long j2, boolean z) {
        this.p = null;
        this.v = null;
        b7.y yVar = new b7.y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, fVar.a());
        this.h.onLoadTaskConcluded(fVar.a);
        this.g.m(yVar, fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        if (z) {
            return;
        }
        if (y()) {
            I();
        } else if (x(fVar)) {
            s(this.k.size() - 1);
            if (this.k.isEmpty()) {
                this.s = this.t;
            }
        }
        this.f.d(this);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void n(f fVar, long j, long j2) {
        this.p = null;
        this.e.f(fVar);
        b7.y yVar = new b7.y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, fVar.a());
        this.h.onLoadTaskConcluded(fVar.a);
        this.g.p(yVar, fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        this.f.d(this);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public f7.m.c d(f fVar, long j, long j2, IOException iOException, int i) {
        f7.m.c cVarG;
        long jA = fVar.a();
        boolean zX = x(fVar);
        int size = this.k.size() - 1;
        boolean z = (jA != 0 && zX && w(size)) ? false : true;
        b7.y yVar = new b7.y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, jA);
        f7.k.c cVar = new f7.k.c(yVar, new b0(fVar.c, this.a, fVar.d, fVar.e, fVar.f, q0.A1(fVar.g), q0.A1(fVar.h)), iOException, i);
        if (!this.e.h(fVar, z, cVar, this.h)) {
            cVarG = null;
        } else if (z) {
            cVarG = f7.m.f;
            if (zX) {
                s.y(s(size) == fVar);
                if (this.k.isEmpty()) {
                    this.s = this.t;
                }
            }
        } else {
            h6.t.h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarG = null;
        }
        if (cVarG == null) {
            long jB = this.h.b(cVar);
            cVarG = jB != -9223372036854775807L ? f7.m.g(false, jB) : f7.m.g;
        }
        boolean zC = cVarG.c();
        this.g.r(yVar, fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, iOException, !zC);
        if (!zC) {
            this.p = null;
            this.h.onLoadTaskConcluded(fVar.a);
            this.f.d(this);
        }
        return cVarG;
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void l(f fVar, long j, long j2, int i) {
        this.g.v(i == 0 ? new b7.y(fVar.a, fVar.b, j) : new b7.y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, fVar.a()), fVar.c, this.a, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, i);
    }

    public void G() {
        H(null);
    }

    public void H(b<T> bVar) {
        this.r = bVar;
        this.m.T();
        for (a1 a1Var : this.n) {
            a1Var.T();
        }
        this.i.l(this);
    }

    public void J(long j) throws Throwable {
        c7.a aVar;
        boolean zB0;
        this.t = j;
        int i = 0;
        this.w = false;
        if (y()) {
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
            zB0 = this.m.a0(aVar.g(0));
        } else {
            long nextLoadPositionUs = getNextLoadPositionUs();
            zB0 = this.m.b0(j, nextLoadPositionUs == Long.MIN_VALUE || j < nextLoadPositionUs);
        }
        if (zB0) {
            this.u = F(this.m.F(), 0);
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
        if (!this.i.i()) {
            this.i.f();
            I();
            return;
        }
        this.m.s();
        a1[] a1VarArr2 = this.n;
        int length2 = a1VarArr2.length;
        while (i < length2) {
            a1VarArr2[i].s();
            i++;
        }
        this.i.e();
    }

    public i<T>.a K(long j, int i) throws Throwable {
        for (int i2 = 0; i2 < this.n.length; i2++) {
            if (this.b[i2] == i) {
                s.y(!this.d[i2]);
                this.d[i2] = true;
                this.n[i2].b0(j, true);
                return new a(this, this.n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    public long a(long j, f0 f0Var) {
        return this.e.a(j, f0Var);
    }

    @Override // b7.c1
    public boolean b(k1 k1Var) {
        List<c7.a> list;
        long j;
        if (this.y || this.i.i() || this.i.h()) {
            return false;
        }
        boolean zY = y();
        if (zY) {
            list = Collections.EMPTY_LIST;
            j = this.s;
        } else {
            list = this.l;
            j = v().h;
        }
        this.e.g(k1Var, j, list, this.j);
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
        if (x(fVar)) {
            c7.a aVar = (c7.a) fVar;
            if (zY) {
                long j2 = aVar.g;
                long j3 = this.s;
                if (j2 < j3) {
                    this.m.d0(j3);
                    for (a1 a1Var : this.n) {
                        a1Var.d0(this.s);
                    }
                    if (this.w) {
                        androidx.media3.common.a aVar2 = aVar.d;
                        this.x = !v.a(aVar2.o, aVar2.k);
                    }
                }
                this.w = false;
                this.s = -9223372036854775807L;
            }
            aVar.i(this.o);
            this.k.add(aVar);
        } else if (fVar instanceof m) {
            ((m) fVar).e(this.o);
        }
        this.i.m(fVar, this, this.h.getMinimumLoadableRetryCount(fVar.c));
        return true;
    }

    public void discardBuffer(long j, boolean z) {
        if (y()) {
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
        q(iA2);
    }

    @Override // b7.b1
    public int e(y yVar, k6.f fVar, int i) {
        if (y()) {
            return -3;
        }
        c7.a aVar = this.v;
        if (aVar != null && aVar.g(0) <= this.m.F()) {
            return -3;
        }
        z();
        return this.m.U(yVar, fVar, i, this.y);
    }

    @Override // b7.c1
    public long getBufferedPositionUs() {
        if (this.y) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.s;
        }
        long jMax = this.t;
        c7.a aVarV = v();
        if (!aVarV.f()) {
            if (this.k.size() > 1) {
                ArrayList<c7.a> arrayList = this.k;
                aVarV = arrayList.get(arrayList.size() - 2);
            } else {
                aVarV = null;
            }
        }
        if (aVarV != null) {
            jMax = Math.max(jMax, aVarV.h);
        }
        return Math.max(jMax, this.m.C());
    }

    @Override // b7.c1
    public long getNextLoadPositionUs() {
        if (y()) {
            return this.s;
        }
        if (this.y) {
            return Long.MIN_VALUE;
        }
        return v().h;
    }

    @Override // b7.c1
    public boolean isLoading() {
        return this.i.i();
    }

    @Override // b7.b1
    public boolean isReady() {
        return !y() && this.m.N(this.y);
    }

    @Override // b7.b1
    public void maybeThrowError() throws IOException {
        this.i.maybeThrowError();
        this.m.P();
        if (this.i.i()) {
            return;
        }
        this.e.maybeThrowError();
    }

    @Override // f7.m.f
    public void onLoaderReleased() {
        this.m.V();
        for (a1 a1Var : this.n) {
            a1Var.V();
        }
        this.e.release();
        b<T> bVar = this.r;
        if (bVar != null) {
            bVar.e(this);
        }
    }

    public boolean p() {
        try {
            return this.x;
        } finally {
            this.x = false;
        }
    }

    @Override // b7.c1
    public void reevaluateBuffer(long j) {
        if (this.i.h() || y()) {
            return;
        }
        if (!this.i.i()) {
            int preferredQueueSize = this.e.getPreferredQueueSize(j, this.l);
            if (preferredQueueSize < this.k.size()) {
                r(preferredQueueSize);
                return;
            }
            return;
        }
        f fVar = (f) s.s(this.p);
        if (!(x(fVar) && w(this.k.size() - 1)) && this.e.e(j, fVar, this.l)) {
            this.i.e();
            if (x(fVar)) {
                this.v = (c7.a) fVar;
            }
        }
    }

    @Override // b7.b1
    public int skipData(long j) throws Throwable {
        if (y()) {
            return 0;
        }
        int iH = this.m.H(j, this.y);
        c7.a aVar = this.v;
        if (aVar != null) {
            iH = Math.min(iH, aVar.g(0) - this.m.F());
        }
        this.m.g0(iH);
        z();
        return iH;
    }

    public void t(long j) {
        s.y(!this.i.i());
        if (y() || j == -9223372036854775807L || this.k.isEmpty()) {
            return;
        }
        c7.a aVarV = v();
        long j2 = aVarV.l;
        if (j2 == -9223372036854775807L) {
            j2 = aVarV.h;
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

    public T u() {
        return this.e;
    }

    boolean y() {
        return this.s != -9223372036854775807L;
    }
}
