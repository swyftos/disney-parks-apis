package m7;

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
import java.util.Objects;
import x5.u;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b implements q {
    private s b;
    private int c;
    private int d;
    private int e;
    private n7.c g;
    private r h;
    private s0 i;
    private y7.q j;
    private final e0 a = new e0(2);
    private long f = -1;

    private void g() {
        ((s) p.s(this.b)).p();
        this.b.k(new n0.b(-9223372036854775807L));
        this.c = 6;
    }

    private static n7.c h(String str, long j) throws IOException {
        c cVarB;
        if (j == -1 || (cVarB = d.b(str)) == null) {
            return null;
        }
        return cVarB.a(j);
    }

    private boolean i(e0 e0Var) {
        if (Objects.equals(e0Var.K(), "http://ns.adobe.com/xap/1.0/")) {
            return d.a(e0Var.K());
        }
        return false;
    }

    private void j(n7.c cVar) {
        ((s) p.s(this.b)).d(BmLocated.HALF_TOP, 4).g(new androidx.media3.common.a.b().W("image/jpeg").r0(new u(new u.a[]{cVar})).P());
    }

    private int k(r rVar) throws IOException {
        this.a.b0(2);
        rVar.f(this.a.f(), 0, 2);
        return this.a.Y();
    }

    private int l(r rVar) throws IOException {
        this.a.b0(2);
        rVar.f(this.a.f(), 0, 2);
        return this.a.Y() - 2;
    }

    private void m(r rVar) throws IOException {
        this.a.b0(2);
        rVar.readFully(this.a.f(), 0, 2);
        int iY = this.a.Y();
        this.d = iY;
        if (iY == 65498) {
            if (this.f != -1) {
                this.c = 4;
                return;
            } else {
                g();
                return;
            }
        }
        if ((iY < 65488 || iY > 65497) && iY != 65281) {
            this.c = 1;
        }
    }

    private void n(r rVar) throws IOException {
        String strK;
        if (this.d == 65505) {
            e0 e0Var = new e0(this.e);
            rVar.readFully(e0Var.f(), 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(e0Var.K()) && (strK = e0Var.K()) != null) {
                n7.c cVarH = h(strK, rVar.getLength());
                this.g = cVarH;
                if (cVarH != null) {
                    this.f = cVarH.d;
                }
            }
        } else {
            rVar.o(this.e);
        }
        this.c = 0;
    }

    private void o(r rVar) throws IOException {
        this.e = l(rVar);
        rVar.o(2);
        this.c = 2;
    }

    private void p(r rVar) throws IOException {
        if (!rVar.h(this.a.f(), 0, 1, true)) {
            g();
            return;
        }
        rVar.i();
        if (this.j == null) {
            this.j = new y7.q(b8.s.a.a, 8);
        }
        s0 s0Var = new s0(rVar, this.f);
        this.i = s0Var;
        if (!this.j.f(s0Var)) {
            g();
        } else {
            this.j.b(new t0(this.f, (s) p.s(this.b)));
            q();
        }
    }

    private void q() {
        j((n7.c) p.s(this.g));
        this.c = 5;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            ((y7.q) p.s(this.j)).a(j, j2);
        }
    }

    @Override // e7.q
    public void b(s sVar) {
        this.b = sVar;
    }

    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws IOException {
        int i = this.c;
        if (i == 0) {
            m(rVar);
            return 0;
        }
        if (i == 1) {
            o(rVar);
            return 0;
        }
        if (i == 2) {
            n(rVar);
            return 0;
        }
        if (i == 4) {
            long position = rVar.getPosition();
            long j = this.f;
            if (position != j) {
                m0Var.a = j;
                return 1;
            }
            p(rVar);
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
        int iC = ((y7.q) p.s(this.j)).c(this.i, m0Var);
        if (iC == 1) {
            m0Var.a += this.f;
        }
        return iC;
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        int iL;
        if (k(rVar) != 65496) {
            return false;
        }
        while (true) {
            int iK = k(rVar);
            this.d = iK;
            if (iK == 65498 || (iL = l(rVar)) < 0) {
                break;
            }
            if (this.d != 65505) {
                rVar.n(iL);
            } else {
                this.a.b0(iL);
                rVar.f(this.a.f(), 0, iL);
                if (i(this.a)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // e7.q
    public void release() {
        y7.q qVar = this.j;
        if (qVar != null) {
            qVar.release();
        }
    }
}
