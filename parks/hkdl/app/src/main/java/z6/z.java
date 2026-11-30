package z6;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z implements c0, c0.a {
    public final d0.b a;
    private final long b;
    private final androidx.media3.exoplayer.upstream.b c;
    private d0 d;
    private c0 e;
    private c0.a f;
    private a g;
    private boolean h;
    private long i = -9223372036854775807L;

    public interface a {
        void a(d0.b bVar);

        void b(d0.b bVar, IOException iOException);
    }

    public z(d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        this.a = bVar;
        this.c = bVar2;
        this.b = j;
    }

    private long r(long j) {
        long j2 = this.i;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        c0 c0Var = this.e;
        return c0Var != null && c0Var.b();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        return ((c0) z5.t0.i(this.e)).c(j, l0Var);
    }

    public void d(d0.b bVar) {
        long jR = r(this.b);
        c0 c0VarC = ((d0) com.google.common.base.p.s(this.d)).c(bVar, this.c, jR);
        this.e = c0VarC;
        if (this.f != null) {
            c0VarC.s(this, jR);
        }
    }

    @Override // z6.c0, z6.c1
    public long e() {
        return ((c0) z5.t0.i(this.e)).e();
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
        ((c0) z5.t0.i(this.e)).f(j);
    }

    @Override // z6.c0, z6.c1
    public boolean g(androidx.media3.exoplayer.k1 k1Var) {
        c0 c0Var = this.e;
        return c0Var != null && c0Var.g(k1Var);
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return ((c0) z5.t0.i(this.e)).h();
    }

    @Override // z6.c0.a
    public void i(c0 c0Var) {
        ((c0.a) z5.t0.i(this.f)).i(this);
        a aVar = this.g;
        if (aVar != null) {
            aVar.a(this.a);
        }
    }

    @Override // z6.c0
    public long l(long j) {
        return ((c0) z5.t0.i(this.e)).l(j);
    }

    @Override // z6.c0
    public long m() {
        return ((c0) z5.t0.i(this.e)).m();
    }

    public long o() {
        return this.i;
    }

    public long p() {
        return this.b;
    }

    @Override // z6.c0
    public l1 q() {
        return ((c0) z5.t0.i(this.e)).q();
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.f = aVar;
        c0 c0Var = this.e;
        if (c0Var != null) {
            c0Var.s(this, r(this.b));
        }
    }

    @Override // z6.c1.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void k(c0 c0Var) {
        ((c0.a) z5.t0.i(this.f)).k(this);
    }

    @Override // z6.c0
    public void u() throws IOException {
        try {
            c0 c0Var = this.e;
            if (c0Var != null) {
                c0Var.u();
                return;
            }
            d0 d0Var = this.d;
            if (d0Var != null) {
                d0Var.g();
            }
        } catch (IOException e) {
            a aVar = this.g;
            if (aVar == null) {
                throw e;
            }
            if (this.h) {
                return;
            }
            this.h = true;
            aVar.b(this.a, e);
        }
    }

    public void v(long j) {
        this.i = j;
    }

    @Override // z6.c0
    public long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.i = -9223372036854775807L;
        return ((c0) z5.t0.i(this.e)).w(rVarArr, zArr, b1VarArr, zArr2, j);
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        ((c0) z5.t0.i(this.e)).x(j, z);
    }

    public void y() {
        if (this.e != null) {
            ((d0) com.google.common.base.p.s(this.d)).b(this.e);
        }
    }

    public void z(d0 d0Var) {
        com.google.common.base.p.y(this.d == null);
        this.d = d0Var;
    }
}
