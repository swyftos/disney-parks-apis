package o7;

import e6.u;
import h6.c0;
import h6.q0;
import j7.m0;
import j7.n0;
import j7.q;
import j7.r;
import j7.s;
import j7.u0;
import j7.v;
import j7.w;
import j7.x;
import j7.y;
import j7.z;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d implements q {
    public static final v o = new v() { // from class: o7.c
        @Override // j7.v
        public final q[] createExtractors() {
            return d.a();
        }
    };
    private final byte[] a;
    private final c0 b;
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

    public static /* synthetic */ q[] a() {
        return new q[]{new d()};
    }

    private long g(c0 c0Var, boolean z) {
        boolean zD;
        com.google.common.base.s.s(this.i);
        int iG = c0Var.g();
        while (iG <= c0Var.j() - 16) {
            c0Var.f0(iG);
            if (w.d(c0Var, this.i, this.k, this.d)) {
                c0Var.f0(iG);
                return this.d.a;
            }
            iG++;
        }
        if (!z) {
            c0Var.f0(iG);
            return -1L;
        }
        while (iG <= c0Var.j() - this.j) {
            c0Var.f0(iG);
            try {
                zD = w.d(c0Var, this.i, this.k, this.d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (c0Var.g() <= c0Var.j() ? zD : false) {
                c0Var.f0(iG);
                return this.d.a;
            }
            iG++;
        }
        c0Var.f0(c0Var.j());
        return -1L;
    }

    private void h(r rVar) throws IOException {
        this.k = x.b(rVar);
        ((s) q0.i(this.e)).e(i(rVar.getPosition(), rVar.getLength()));
        this.g = 5;
    }

    private n0 i(long j, long j2) {
        com.google.common.base.s.s(this.i);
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

    private void j(r rVar) throws IOException {
        byte[] bArr = this.a;
        rVar.peekFully(bArr, 0, bArr.length);
        rVar.resetPeekPosition();
        this.g = 2;
    }

    private void k() {
        ((u0) q0.i(this.f)).c((this.n * 1000000) / ((long) ((z) q0.i(this.i)).e), 1, this.m, 0, null);
    }

    private int l(r rVar, m0 m0Var) throws IOException {
        boolean z;
        com.google.common.base.s.s(this.f);
        com.google.common.base.s.s(this.i);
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
                k();
                return -1;
            }
        } else {
            z = false;
        }
        int iG = this.b.g();
        int i2 = this.m;
        int i3 = this.j;
        if (i2 < i3) {
            c0 c0Var = this.b;
            c0Var.g0(Math.min(i3 - i2, c0Var.a()));
        }
        long jG = g(this.b, z);
        int iG2 = this.b.g() - iG;
        this.b.f0(iG);
        this.f.e(this.b, iG2);
        this.m += iG2;
        if (jG != -1) {
            k();
            this.m = 0;
            this.n = jG;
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

    private void m(r rVar) throws IOException {
        this.h = x.d(rVar, !this.c);
        this.g = 1;
    }

    private void n(r rVar) throws IOException {
        x.a aVar = new x.a(this.i);
        boolean zE = false;
        while (!zE) {
            zE = x.e(rVar, aVar);
            this.i = (z) q0.i(aVar.a);
        }
        com.google.common.base.s.s(this.i);
        this.j = Math.max(this.i.c, 6);
        ((u0) q0.i(this.f)).d(this.i.g(this.a, this.h).b().W("audio/flac").P());
        ((u0) q0.i(this.f)).b(this.i.f());
        this.g = 4;
    }

    private void o(r rVar) throws IOException {
        x.i(rVar);
        this.g = 3;
    }

    @Override // j7.q
    public void b(s sVar) {
        this.e = sVar;
        this.f = sVar.track(0, 1);
        sVar.endTracks();
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        int i = this.g;
        if (i == 0) {
            m(rVar);
            return 0;
        }
        if (i == 1) {
            j(rVar);
            return 0;
        }
        if (i == 2) {
            o(rVar);
            return 0;
        }
        if (i == 3) {
            n(rVar);
            return 0;
        }
        if (i == 4) {
            h(rVar);
            return 0;
        }
        if (i == 5) {
            return l(rVar, m0Var);
        }
        throw new IllegalStateException();
    }

    @Override // j7.q
    public boolean f(r rVar) throws Throwable {
        x.c(rVar, false);
        return x.a(rVar);
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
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

    public d(int i) {
        this.a = new byte[42];
        this.b = new c0(new byte[32768], 0);
        this.c = (i & 1) != 0;
        this.d = new w.a();
        this.g = 0;
    }
}
