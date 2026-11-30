package k7;

import com.google.common.base.p;
import e7.i0;
import e7.m0;
import e7.n0;
import e7.q;
import e7.r;
import e7.s;
import e7.v;
import java.io.IOException;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c implements q {
    public static final v q = new v() { // from class: k7.b
        @Override // e7.v
        public final q[] e() {
            return c.g();
        }
    };
    private s f;
    private boolean h;
    private long i;
    private int j;
    private int k;
    private int l;
    private long m;
    private boolean n;
    private a o;
    private f p;
    private final e0 a = new e0(4);
    private final e0 b = new e0(9);
    private final e0 c = new e0(11);
    private final e0 d = new e0();
    private final d e = new d();
    private int g = 1;

    public static /* synthetic */ q[] g() {
        return new q[]{new c()};
    }

    private void h() {
        if (this.n) {
            return;
        }
        this.f.k(new n0.b(-9223372036854775807L));
        this.n = true;
    }

    private long i() {
        if (this.h) {
            return this.i + this.m;
        }
        if (this.e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.m;
    }

    private e0 j(r rVar) throws IOException {
        if (this.l > this.d.b()) {
            e0 e0Var = this.d;
            e0Var.d0(new byte[Math.max(e0Var.b() * 2, this.l)], 0);
        } else {
            this.d.f0(0);
        }
        this.d.e0(this.l);
        rVar.readFully(this.d.f(), 0, this.l);
        return this.d;
    }

    private boolean k(r rVar) throws IOException {
        if (!rVar.d(this.b.f(), 0, 9, true)) {
            return false;
        }
        this.b.f0(0);
        this.b.g0(4);
        int iQ = this.b.Q();
        boolean z = (iQ & 4) != 0;
        boolean z2 = (iQ & 1) != 0;
        if (z && this.o == null) {
            this.o = new a(this.f.d(8, 1));
        }
        if (z2 && this.p == null) {
            this.p = new f(this.f.d(9, 2));
        }
        this.f.p();
        this.j = this.b.z() - 5;
        this.g = 2;
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    private boolean l(r rVar) throws w, IOException {
        boolean zA;
        boolean z;
        long j;
        long jI = i();
        int i = this.k;
        if (i == 8 && this.o != null) {
            h();
            zA = this.o.a(j(rVar), jI);
        } else {
            if (i != 9 || this.p == null) {
                if (i != 18 || this.n) {
                    rVar.o(this.l);
                    zA = false;
                    z = false;
                } else {
                    zA = this.e.a(j(rVar), jI);
                    long jD = this.e.d();
                    if (jD != -9223372036854775807L) {
                        this.f.k(new i0(this.e.e(), this.e.f(), jD));
                        this.n = true;
                    }
                }
                if (!this.h && zA) {
                    this.h = true;
                    if (this.e.d() == -9223372036854775807L) {
                        j = -this.m;
                    } else {
                        j = 0;
                    }
                    this.i = j;
                }
                this.j = 4;
                this.g = 2;
                return z;
            }
            h();
            zA = this.p.a(j(rVar), jI);
        }
        z = true;
        if (!this.h) {
            this.h = true;
            if (this.e.d() == -9223372036854775807L) {
                j = -this.m;
            } else {
                j = 0;
            }
            this.i = j;
        }
        this.j = 4;
        this.g = 2;
        return z;
    }

    private boolean m(r rVar) throws IOException {
        if (!rVar.d(this.c.f(), 0, 11, true)) {
            return false;
        }
        this.c.f0(0);
        this.k = this.c.Q();
        this.l = this.c.T();
        this.m = this.c.T();
        this.m = (((long) (this.c.Q() << 24)) | this.m) * 1000;
        this.c.g0(3);
        this.g = 4;
        return true;
    }

    private void n(r rVar) throws IOException {
        rVar.o(this.j);
        this.j = 0;
        this.g = 3;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // e7.q
    public void b(s sVar) {
        this.f = sVar;
    }

    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws IOException {
        p.s(this.f);
        while (true) {
            int i = this.g;
            if (i != 1) {
                if (i == 2) {
                    n(rVar);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (l(rVar)) {
                        return 0;
                    }
                } else if (!m(rVar)) {
                    return -1;
                }
            } else if (!k(rVar)) {
                return -1;
            }
        }
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        rVar.f(this.a.f(), 0, 3);
        this.a.f0(0);
        if (this.a.T() != 4607062) {
            return false;
        }
        rVar.f(this.a.f(), 0, 2);
        this.a.f0(0);
        if ((this.a.Y() & 250) != 0) {
            return false;
        }
        rVar.f(this.a.f(), 0, 4);
        this.a.f0(0);
        int iZ = this.a.z();
        rVar.i();
        rVar.n(iZ);
        rVar.f(this.a.f(), 0, 4);
        this.a.f0(0);
        return this.a.z() == 0;
    }

    @Override // e7.q
    public void release() {
    }
}
