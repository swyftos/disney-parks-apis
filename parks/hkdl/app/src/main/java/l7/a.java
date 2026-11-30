package l7;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.common.base.p;
import e7.m0;
import e7.n0;
import e7.q;
import e7.r;
import e7.s;
import e7.s0;
import e7.t0;
import java.io.IOException;
import x5.u;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class a implements q {
    private s b;
    private n7.c c;
    private r d;
    private s0 e;
    private y7.q f;
    private int h;
    private long i;
    private int j;
    private final e0 a = new e0(16);
    private long k = -1;
    private int g = 0;

    private void g() {
        ((s) p.s(this.b)).p();
        this.b.k(new n0.b(-9223372036854775807L));
        this.g = 4;
    }

    private void h(n7.c cVar) {
        ((s) p.s(this.b)).d(BmLocated.HALF_TOP, 4).g(new androidx.media3.common.a.b().W("image/heic").r0(new u(new u.a[]{cVar})).P());
    }

    private boolean i(r rVar) throws IOException {
        if (this.j == 0) {
            if (!rVar.d(this.a.f(), 0, 8, true)) {
                return false;
            }
            this.j = 8;
            this.a.f0(0);
            this.i = this.a.S();
            this.h = this.a.z();
        }
        if (this.i == 1) {
            rVar.readFully(this.a.f(), 8, 8);
            this.j += 8;
            this.i = this.a.X();
        }
        if (this.h == 1836086884) {
            long position = rVar.getPosition();
            this.k = position;
            int i = this.j;
            n7.c cVar = new n7.c(0L, position - ((long) i), -9223372036854775807L, position, this.i - ((long) i));
            this.c = cVar;
            h(cVar);
            this.g = 2;
        } else {
            this.g = 1;
        }
        return true;
    }

    private void j(r rVar) throws IOException {
        rVar.o((int) (this.i - ((long) this.j)));
        this.j = 0;
        this.g = 0;
    }

    private int k(r rVar, m0 m0Var) throws IOException {
        if (this.e == null || rVar != this.d) {
            this.d = rVar;
            this.e = new s0(rVar, this.k);
        }
        int iC = ((y7.q) p.s(this.f)).c(this.e, m0Var);
        if (iC == 1) {
            m0Var.a += this.k;
        }
        return iC;
    }

    private void l(r rVar) throws IOException {
        if (this.f == null) {
            this.f = new y7.q(b8.s.a.a, 8);
        }
        s0 s0Var = new s0(rVar, this.k);
        this.e = s0Var;
        if (!this.f.f(s0Var)) {
            g();
        } else {
            this.f.b(new t0(this.k, (s) p.s(this.b)));
            this.g = 3;
        }
    }

    @Override // e7.q
    public void a(long j, long j2) {
        if (j != 0) {
            if (this.g == 3) {
                ((y7.q) p.s(this.f)).a(j, j2);
                return;
            }
            return;
        }
        this.g = 0;
        this.j = 0;
        this.k = -1L;
        y7.q qVar = this.f;
        if (qVar != null) {
            qVar.release();
            this.f = null;
        }
    }

    @Override // e7.q
    public void b(s sVar) {
        this.b = sVar;
    }

    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws IOException {
        while (true) {
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    j(rVar);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            return k(rVar, m0Var);
                        }
                        if (i == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    l(rVar);
                }
            } else if (!i(rVar)) {
                g();
                return -1;
            }
        }
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        return c.a(rVar, true);
    }

    @Override // e7.q
    public void release() {
        y7.q qVar = this.f;
        if (qVar != null) {
            qVar.release();
            this.f = null;
        }
    }
}
