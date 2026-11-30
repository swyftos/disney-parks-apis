package l8;

import android.util.SparseArray;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c0 implements e7.q {
    public static final e7.v l = new e7.v() { // from class: l8.b0
        @Override // e7.v
        public final e7.q[] e() {
            return c0.g();
        }
    };
    private final z5.o0 a;
    private final SparseArray<a> b;
    private final z5.e0 c;
    private final a0 d;
    private boolean e;
    private boolean f;
    private boolean g;
    private long h;
    private z i;
    private e7.s j;
    private boolean k;

    private static final class a {
        private final m a;
        private final z5.o0 b;
        private final z5.d0 c = new z5.d0(new byte[64]);
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public a(m mVar, z5.o0 o0Var) {
            this.a = mVar;
            this.b = o0Var;
        }

        private void b() {
            this.c.r(8);
            this.d = this.c.g();
            this.e = this.c.g();
            this.c.r(6);
            this.g = this.c.h(8);
        }

        private void c() {
            this.h = 0L;
            if (this.d) {
                this.c.r(4);
                long jH = ((long) this.c.h(3)) << 30;
                this.c.r(1);
                long jH2 = jH | ((long) (this.c.h(15) << 15));
                this.c.r(1);
                long jH3 = jH2 | ((long) this.c.h(15));
                this.c.r(1);
                if (!this.f && this.e) {
                    this.c.r(4);
                    long jH4 = ((long) this.c.h(3)) << 30;
                    this.c.r(1);
                    long jH5 = jH4 | ((long) (this.c.h(15) << 15));
                    this.c.r(1);
                    long jH6 = jH5 | ((long) this.c.h(15));
                    this.c.r(1);
                    this.b.b(jH6);
                    this.f = true;
                }
                this.h = this.b.b(jH3);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public void a(z5.e0 e0Var) throws x5.w {
            e0Var.u(this.c.a, 0, 3);
            this.c.p(0);
            b();
            e0Var.u(this.c.a, 0, this.g);
            this.c.p(0);
            c();
            this.a.d(this.h, 4);
            this.a.b(e0Var);
            this.a.f(false);
        }

        public void d() {
            this.f = false;
            this.a.c();
        }
    }

    public c0() {
        this(new z5.o0(0L));
    }

    public static /* synthetic */ e7.q[] g() {
        return new e7.q[]{new c0()};
    }

    private void h(long j) {
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.d.c() == -9223372036854775807L) {
            this.j.k(new e7.n0.b(this.d.c()));
            return;
        }
        z zVar = new z(this.d.d(), this.d.c(), j);
        this.i = zVar;
        this.j.k(zVar.b());
    }

    @Override // e7.q
    public void a(long j, long j2) {
        boolean z = this.a.f() == -9223372036854775807L;
        if (!z) {
            long jD = this.a.d();
            z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
        }
        if (z) {
            this.a.i(j2);
        }
        z zVar = this.i;
        if (zVar != null) {
            zVar.h(j2);
        }
        for (int i = 0; i < this.b.size(); i++) {
            this.b.valueAt(i).d();
        }
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        this.j = sVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(e7.r rVar, e7.m0 m0Var) throws x5.w, IOException {
        m nVar;
        com.google.common.base.p.s(this.j);
        long length = rVar.getLength();
        if (length != -1 && !this.d.e()) {
            return this.d.g(rVar, m0Var);
        }
        h(length);
        z zVar = this.i;
        if (zVar != null && zVar.d()) {
            return this.i.c(rVar, m0Var);
        }
        rVar.i();
        long jL = length != -1 ? length - rVar.l() : -1L;
        if ((jL != -1 && jL < 4) || !rVar.h(this.c.f(), 0, 4, true)) {
            return -1;
        }
        this.c.f0(0);
        int iZ = this.c.z();
        if (iZ == 441) {
            return -1;
        }
        if (iZ == 442) {
            rVar.f(this.c.f(), 0, 10);
            this.c.f0(9);
            rVar.o((this.c.Q() & 7) + 14);
            return 0;
        }
        if (iZ == 443) {
            rVar.f(this.c.f(), 0, 2);
            this.c.f0(0);
            rVar.o(this.c.Y() + 6);
            return 0;
        }
        if (((iZ & (-256)) >> 8) != 1) {
            rVar.o(1);
            return 0;
        }
        int i = iZ & 255;
        a aVar = this.b.get(i);
        if (!this.e) {
            if (aVar == null) {
                if (i == 189) {
                    nVar = new c("video/mp2p");
                    this.f = true;
                    this.h = rVar.getPosition();
                } else if ((iZ & 224) == 192) {
                    nVar = new t("video/mp2p");
                    this.f = true;
                    this.h = rVar.getPosition();
                } else if ((iZ & 240) == 224) {
                    nVar = new n("video/mp2p");
                    this.g = true;
                    this.h = rVar.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.e(this.j, new l0.d(i, 256));
                    aVar = new a(nVar, this.a);
                    this.b.put(i, aVar);
                }
            }
            if (rVar.getPosition() > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = true;
                this.j.p();
            }
        }
        rVar.f(this.c.f(), 0, 2);
        this.c.f0(0);
        int iY = this.c.Y() + 6;
        if (aVar == null) {
            rVar.o(iY);
        } else {
            this.c.b0(iY);
            rVar.readFully(this.c.f(), 0, iY);
            this.c.f0(6);
            aVar.a(this.c);
            z5.e0 e0Var = this.c;
            e0Var.e0(e0Var.b());
        }
        return 0;
    }

    @Override // e7.q
    public boolean f(e7.r rVar) throws IOException {
        byte[] bArr = new byte[14];
        rVar.f(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        rVar.n(bArr[13] & 7);
        rVar.f(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // e7.q
    public void release() {
    }

    public c0(z5.o0 o0Var) {
        this.a = o0Var;
        this.c = new z5.e0(4096);
        this.b = new SparseArray<>();
        this.d = new a0();
    }
}
