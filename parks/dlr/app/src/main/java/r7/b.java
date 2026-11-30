package r7;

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
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class b implements q {
    private s b;
    private int c;
    private int d;
    private int e;
    private s7.c g;
    private r h;
    private s0 i;
    private d8.q j;
    private final c0 a = new c0(2);
    private long f = -1;

    private void a() {
        ((s) com.google.common.base.s.s(this.b)).endTracks();
        this.b.e(new n0.b(-9223372036854775807L));
        this.c = 6;
    }

    private static s7.c g(String str, long j) throws IOException {
        c cVarB;
        if (j == -1 || (cVarB = d.b(str)) == null) {
            return null;
        }
        return cVarB.a(j);
    }

    private boolean h(c0 c0Var) {
        if (Objects.equals(c0Var.K(), "http://ns.adobe.com/xap/1.0/")) {
            return d.a(c0Var.K());
        }
        return false;
    }

    private void i(s7.c cVar) {
        ((s) com.google.common.base.s.s(this.b)).track(1024, 4).d(new androidx.media3.common.a.b().W("image/jpeg").r0(new u(cVar)).P());
    }

    private int j(r rVar) throws IOException {
        this.a.b0(2);
        rVar.peekFully(this.a.f(), 0, 2);
        return this.a.Y();
    }

    private int k(r rVar) throws IOException {
        this.a.b0(2);
        rVar.peekFully(this.a.f(), 0, 2);
        return this.a.Y() - 2;
    }

    private void l(r rVar) throws IOException {
        this.a.b0(2);
        rVar.readFully(this.a.f(), 0, 2);
        int iY = this.a.Y();
        this.d = iY;
        if (iY == 65498) {
            if (this.f != -1) {
                this.c = 4;
                return;
            } else {
                a();
                return;
            }
        }
        if ((iY < 65488 || iY > 65497) && iY != 65281) {
            this.c = 1;
        }
    }

    private void m(r rVar) throws IOException {
        String strK;
        if (this.d == 65505) {
            c0 c0Var = new c0(this.e);
            rVar.readFully(c0Var.f(), 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(c0Var.K()) && (strK = c0Var.K()) != null) {
                s7.c cVarG = g(strK, rVar.getLength());
                this.g = cVarG;
                if (cVarG != null) {
                    this.f = cVarG.d;
                }
            }
        } else {
            rVar.skipFully(this.e);
        }
        this.c = 0;
    }

    private void n(r rVar) throws IOException {
        this.e = k(rVar);
        rVar.skipFully(2);
        this.c = 2;
    }

    private void o(r rVar) throws IOException {
        if (!rVar.peekFully(this.a.f(), 0, 1, true)) {
            a();
            return;
        }
        rVar.resetPeekPosition();
        if (this.j == null) {
            this.j = new d8.q(g8.s.a.a, 8);
        }
        s0 s0Var = new s0(rVar, this.f);
        this.i = s0Var;
        if (!this.j.f(s0Var)) {
            a();
        } else {
            this.j.b(new t0(this.f, (s) com.google.common.base.s.s(this.b)));
            p();
        }
    }

    private void p() {
        i((s7.c) com.google.common.base.s.s(this.g));
        this.c = 5;
    }

    @Override // j7.q
    public void b(s sVar) {
        this.b = sVar;
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        int i = this.c;
        if (i == 0) {
            l(rVar);
            return 0;
        }
        if (i == 1) {
            n(rVar);
            return 0;
        }
        if (i == 2) {
            m(rVar);
            return 0;
        }
        if (i == 4) {
            long position = rVar.getPosition();
            long j = this.f;
            if (position != j) {
                m0Var.a = j;
                return 1;
            }
            o(rVar);
            return 0;
        }
        if (i != 5) {
            if (i == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.i == null || rVar != this.h) {
            this.h = rVar;
            this.i = new s0(rVar, this.f);
        }
        int iE = ((d8.q) com.google.common.base.s.s(this.j)).e(this.i, m0Var);
        if (iE == 1) {
            m0Var.a += this.f;
        }
        return iE;
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        int iK;
        if (j(rVar) != 65496) {
            return false;
        }
        while (true) {
            int iJ = j(rVar);
            this.d = iJ;
            if (iJ == 65498 || (iK = k(rVar)) < 0) {
                break;
            }
            if (this.d != 65505) {
                rVar.advancePeekPosition(iK);
            } else {
                this.a.b0(iK);
                rVar.peekFully(this.a.f(), 0, iK);
                if (h(this.a)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // j7.q
    public void release() {
        d8.q qVar = this.j;
        if (qVar != null) {
            qVar.release();
        }
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            ((d8.q) com.google.common.base.s.s(this.j)).seek(j, j2);
        }
    }
}
