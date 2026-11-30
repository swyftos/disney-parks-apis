package q7;

import e6.u;
import h6.c0;
import j7.m0;
import j7.n0;
import j7.q;
import j7.r;
import j7.s;
import j7.s0;
import j7.t0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class a implements q {
    private s b;
    private s7.c c;
    private r d;
    private s0 e;
    private d8.q f;
    private int h;
    private long i;
    private int j;
    private final c0 a = new c0(16);
    private long k = -1;
    private int g = 0;

    private void a() {
        ((s) com.google.common.base.s.s(this.b)).endTracks();
        this.b.e(new n0.b(-9223372036854775807L));
        this.g = 4;
    }

    private void g(s7.c cVar) {
        ((s) com.google.common.base.s.s(this.b)).track(1024, 4).d(new androidx.media3.common.a.b().W("image/heic").r0(new u(cVar)).P());
    }

    private boolean h(r rVar) throws IOException {
        if (this.j == 0) {
            if (!rVar.readFully(this.a.f(), 0, 8, true)) {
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
            s7.c cVar = new s7.c(0L, position - ((long) i), -9223372036854775807L, position, this.i - ((long) i));
            this.c = cVar;
            g(cVar);
            this.g = 2;
        } else {
            this.g = 1;
        }
        return true;
    }

    private void i(r rVar) throws IOException {
        rVar.skipFully((int) (this.i - ((long) this.j)));
        this.j = 0;
        this.g = 0;
    }

    private int j(r rVar, m0 m0Var) throws IOException {
        if (this.e == null || rVar != this.d) {
            this.d = rVar;
            this.e = new s0(rVar, this.k);
        }
        int iE = ((d8.q) com.google.common.base.s.s(this.f)).e(this.e, m0Var);
        if (iE == 1) {
            m0Var.a += this.k;
        }
        return iE;
    }

    private void k(r rVar) throws IOException {
        if (this.f == null) {
            this.f = new d8.q(g8.s.a.a, 8);
        }
        s0 s0Var = new s0(rVar, this.k);
        this.e = s0Var;
        if (!this.f.f(s0Var)) {
            a();
        } else {
            this.f.b(new t0(this.k, (s) com.google.common.base.s.s(this.b)));
            this.g = 3;
        }
    }

    @Override // j7.q
    public void b(s sVar) {
        this.b = sVar;
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        while (true) {
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    i(rVar);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            return j(rVar, m0Var);
                        }
                        if (i == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    k(rVar);
                }
            } else if (!h(rVar)) {
                a();
                return -1;
            }
        }
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        return c.a(rVar, true);
    }

    @Override // j7.q
    public void release() {
        d8.q qVar = this.f;
        if (qVar != null) {
            qVar.release();
            this.f = null;
        }
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        if (j != 0) {
            if (this.g == 3) {
                ((d8.q) com.google.common.base.s.s(this.f)).seek(j, j2);
                return;
            }
            return;
        }
        this.g = 0;
        this.j = 0;
        this.k = -1L;
        d8.q qVar = this.f;
        if (qVar != null) {
            qVar.release();
            this.f = null;
        }
    }
}
