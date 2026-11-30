package l8;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e implements e7.q {
    public static final e7.v d = new e7.v() { // from class: l8.d
        @Override // e7.v
        public final e7.q[] e() {
            return e.g();
        }
    };
    private final f a = new f("audio/ac4");
    private final z5.e0 b = new z5.e0(16384);
    private boolean c;

    public static /* synthetic */ e7.q[] g() {
        return new e7.q[]{new e()};
    }

    @Override // e7.q
    public void a(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        this.a.e(sVar, new l0.d(0, 1));
        sVar.p();
        sVar.k(new e7.n0.b(-9223372036854775807L));
    }

    @Override // e7.q
    public int c(e7.r rVar, e7.m0 m0Var) throws IOException {
        int i = rVar.read(this.b.f(), 0, 16384);
        if (i == -1) {
            return -1;
        }
        this.b.f0(0);
        this.b.e0(i);
        if (!this.c) {
            this.a.d(0L, 4);
            this.c = true;
        }
        this.a.b(this.b);
        return 0;
    }

    @Override // e7.q
    public boolean f(e7.r rVar) throws IOException {
        z5.e0 e0Var = new z5.e0(10);
        int i = 0;
        while (true) {
            rVar.f(e0Var.f(), 0, 10);
            e0Var.f0(0);
            if (e0Var.T() != 4801587) {
                break;
            }
            e0Var.g0(3);
            int iP = e0Var.P();
            i += iP + 10;
            rVar.n(iP);
        }
        rVar.i();
        rVar.n(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            rVar.f(e0Var.f(), 0, 7);
            e0Var.f0(0);
            int iY = e0Var.Y();
            if (iY == 44096 || iY == 44097) {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iH = e7.c.h(e0Var.f(), iY);
                if (iH == -1) {
                    return false;
                }
                rVar.n(iH - 7);
            } else {
                rVar.i();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                rVar.n(i3);
                i2 = 0;
            }
        }
    }

    @Override // e7.q
    public void release() {
    }
}
