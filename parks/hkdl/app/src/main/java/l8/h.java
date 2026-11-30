package l8;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h implements e7.q {
    public static final e7.v m = new e7.v() { // from class: l8.g
        @Override // e7.v
        public final e7.q[] e() {
            return h.g();
        }
    };
    private final int a;
    private final i b;
    private final z5.e0 c;
    private final z5.e0 d;
    private final z5.d0 e;
    private e7.s f;
    private long g;
    private long h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;

    public h() {
        this(0);
    }

    public static /* synthetic */ e7.q[] g() {
        return new e7.q[]{new h()};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void h(e7.r rVar) throws x5.w, IOException {
        if (this.j) {
            return;
        }
        this.i = -1;
        rVar.i();
        long j = 0;
        if (rVar.getPosition() == 0) {
            l(rVar);
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (rVar.h(this.d.f(), 0, 2, true)) {
                    this.d.f0(0);
                    if (!i.m(this.d.Y())) {
                        break;
                    }
                    if (rVar.h(this.d.f(), 0, 4, true)) {
                        this.e.p(14);
                        int iH = this.e.h(13);
                        if (iH <= 6) {
                            this.j = true;
                            throw x5.w.a("Malformed ADTS stream", (Throwable) null);
                        }
                        j += (long) iH;
                        i2++;
                        if (i2 != 1000 && rVar.p(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i = i2;
            break;
        }
        rVar.i();
        if (i > 0) {
            this.i = (int) (j / ((long) i));
        } else {
            this.i = -1;
        }
        this.j = true;
    }

    private static int i(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    private e7.n0 j(long j, boolean z) {
        return new e7.j(j, this.h, i(this.i, this.b.k()), this.i, z);
    }

    private void k(long j, boolean z) {
        if (this.l) {
            return;
        }
        boolean z2 = (this.a & 1) != 0 && this.i > 0;
        if (z2 && this.b.k() == -9223372036854775807L && !z) {
            return;
        }
        if (!z2 || this.b.k() == -9223372036854775807L) {
            this.f.k(new e7.n0.b(-9223372036854775807L));
        } else {
            this.f.k(j(j, (this.a & 2) != 0));
        }
        this.l = true;
    }

    private int l(e7.r rVar) throws IOException {
        int i = 0;
        while (true) {
            rVar.f(this.d.f(), 0, 10);
            this.d.f0(0);
            if (this.d.T() != 4801587) {
                break;
            }
            this.d.g0(3);
            int iP = this.d.P();
            i += iP + 10;
            rVar.n(iP);
        }
        rVar.i();
        rVar.n(i);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        this.f = sVar;
        this.b.e(sVar, new l0.d(0, 1));
        sVar.p();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(e7.r rVar, e7.m0 m0Var) throws x5.w, IOException {
        com.google.common.base.p.s(this.f);
        long length = rVar.getLength();
        int i = this.a;
        if ((i & 2) != 0 || ((i & 1) != 0 && length != -1)) {
            h(rVar);
        }
        int i2 = rVar.read(this.c.f(), 0, 2048);
        boolean z = i2 == -1;
        k(length, z);
        if (z) {
            return -1;
        }
        this.c.f0(0);
        this.c.e0(i2);
        if (!this.k) {
            this.b.d(this.g, 4);
            this.k = true;
        }
        this.b.b(this.c);
        return 0;
    }

    @Override // e7.q
    public boolean f(e7.r rVar) throws IOException {
        int iL = l(rVar);
        int i = iL;
        int i2 = 0;
        int i3 = 0;
        do {
            rVar.f(this.d.f(), 0, 2);
            this.d.f0(0);
            if (i.m(this.d.Y())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                rVar.f(this.d.f(), 0, 4);
                this.e.p(14);
                int iH = this.e.h(13);
                if (iH <= 6) {
                    i++;
                    rVar.i();
                    rVar.n(i);
                } else {
                    rVar.n(iH - 6);
                    i3 += iH;
                }
            } else {
                i++;
                rVar.i();
                rVar.n(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iL < 8192);
        return false;
    }

    @Override // e7.q
    public void release() {
    }

    public h(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new i(true, "audio/mp4a-latm");
        this.c = new z5.e0(2048);
        this.i = -1;
        this.h = -1L;
        z5.e0 e0Var = new z5.e0(10);
        this.d = e0Var;
        this.e = new z5.d0(e0Var.f());
    }
}
