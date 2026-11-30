package j7;

import com.google.common.base.p;
import e7.m0;
import e7.n0;
import e7.q;
import e7.r;
import e7.s;
import e7.u0;
import e7.v;
import e7.w;
import e7.x;
import e7.y;
import e7.z;
import java.io.IOException;
import x5.u;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d implements q {
    public static final v o = new v() { // from class: j7.c
        @Override // e7.v
        public final q[] e() {
            return d.g();
        }
    };
    private final byte[] a;
    private final e0 b;
    private final boolean c;
    private final w.a d;
    private s e;
    private u0 f;
    private int g;
    private u h;
    private z i;
    private int j;
    private int k;
    private b l;
    private int m;
    private long n;

    public d() {
        this(0);
    }

    public static /* synthetic */ q[] g() {
        return new q[]{new d()};
    }

    private long h(e0 e0Var, boolean z) {
        boolean zD;
        p.s(this.i);
        int iG = e0Var.g();
        while (iG <= e0Var.j() - 16) {
            e0Var.f0(iG);
            if (w.d(e0Var, this.i, this.k, this.d)) {
                e0Var.f0(iG);
                return this.d.a;
            }
            iG++;
        }
        if (!z) {
            e0Var.f0(iG);
            return -1L;
        }
        while (iG <= e0Var.j() - this.j) {
            e0Var.f0(iG);
            try {
                zD = w.d(e0Var, this.i, this.k, this.d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (e0Var.g() <= e0Var.j() ? zD : false) {
                e0Var.f0(iG);
                return this.d.a;
            }
            iG++;
        }
        e0Var.f0(e0Var.j());
        return -1L;
    }

    private void i(r rVar) throws IOException {
        this.k = x.b(rVar);
        ((s) t0.i(this.e)).k(j(rVar.getPosition(), rVar.getLength()));
        this.g = 5;
    }

    private n0 j(long j, long j2) {
        p.s(this.i);
        z zVar = this.i;
        z.a aVar = zVar.k;
        if (aVar != null && aVar.a.length > 0) {
            return new y(zVar, j);
        }
        if (j2 == -1 || zVar.j <= 0) {
            return new n0.b(zVar.f());
        }
        b bVar = new b(zVar, this.k, j, j2);
        this.l = bVar;
        return bVar.b();
    }

    private void k(r rVar) throws IOException {
        byte[] bArr = this.a;
        rVar.f(bArr, 0, bArr.length);
        rVar.i();
        this.g = 2;
    }

    private void l() {
        ((u0) t0.i(this.f)).b((this.n * 1000000) / ((long) ((z) t0.i(this.i)).e), 1, this.m, 0, null);
    }

    private int m(r rVar, m0 m0Var) throws IOException {
        boolean z;
        p.s(this.f);
        p.s(this.i);
        b bVar = this.l;
        if (bVar != null && bVar.d()) {
            return this.l.c(rVar, m0Var);
        }
        if (this.n == -1) {
            this.n = w.j(rVar, this.i);
            return 0;
        }
        int iJ = this.b.j();
        if (iJ < 32768) {
            int i = rVar.read(this.b.f(), iJ, 32768 - iJ);
            z = i == -1;
            if (!z) {
                this.b.e0(iJ + i);
            } else if (this.b.a() == 0) {
                l();
                return -1;
            }
        } else {
            z = false;
        }
        int iG = this.b.g();
        int i2 = this.m;
        int i3 = this.j;
        if (i2 < i3) {
            e0 e0Var = this.b;
            e0Var.g0(Math.min(i3 - i2, e0Var.a()));
        }
        long jH = h(this.b, z);
        int iG2 = this.b.g() - iG;
        this.b.f0(iG);
        this.f.a(this.b, iG2);
        this.m += iG2;
        if (jH != -1) {
            l();
            this.m = 0;
            this.n = jH;
        }
        int length = this.b.f().length - this.b.j();
        if (this.b.a() < 16 && length < 16) {
            int iA = this.b.a();
            System.arraycopy(this.b.f(), this.b.g(), this.b.f(), 0, iA);
            this.b.f0(0);
            this.b.e0(iA);
        }
        return 0;
    }

    private void n(r rVar) throws IOException {
        this.h = x.d(rVar, !this.c);
        this.g = 1;
    }

    private void o(r rVar) throws IOException {
        x.a aVar = new x.a(this.i);
        boolean zE = false;
        while (!zE) {
            zE = x.e(rVar, aVar);
            this.i = (z) t0.i(aVar.a);
        }
        p.s(this.i);
        this.j = Math.max(this.i.c, 6);
        ((u0) t0.i(this.f)).g(this.i.g(this.a, this.h).b().W("audio/flac").P());
        ((u0) t0.i(this.f)).e(this.i.f());
        this.g = 4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void p(r rVar) throws x5.w, IOException {
        x.i(rVar);
        this.g = 3;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            b bVar = this.l;
            if (bVar != null) {
                bVar.h(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.b0(0);
    }

    @Override // e7.q
    public void b(s sVar) {
        this.e = sVar;
        this.f = sVar.d(0, 1);
        sVar.p();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws x5.w, IOException {
        int i = this.g;
        if (i == 0) {
            n(rVar);
            return 0;
        }
        if (i == 1) {
            k(rVar);
            return 0;
        }
        if (i == 2) {
            p(rVar);
            return 0;
        }
        if (i == 3) {
            o(rVar);
            return 0;
        }
        if (i == 4) {
            i(rVar);
            return 0;
        }
        if (i == 5) {
            return m(rVar, m0Var);
        }
        throw new IllegalStateException();
    }

    @Override // e7.q
    public boolean f(r rVar) throws Throwable {
        x.c(rVar, false);
        return x.a(rVar);
    }

    @Override // e7.q
    public void release() {
    }

    public d(int i) {
        this.a = new byte[42];
        this.b = new e0(new byte[32768], 0);
        this.c = (i & 1) != 0;
        this.d = new w.a();
        this.g = 0;
    }
}
