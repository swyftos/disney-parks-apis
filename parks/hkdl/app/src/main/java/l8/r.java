package l8;

import e7.u0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r implements m {
    private final String a;
    private u0 c;
    private boolean d;
    private int f;
    private int g;
    private final z5.e0 b = new z5.e0(10);
    private long e = -9223372036854775807L;

    public r(String str) {
        this.a = str;
    }

    @Override // l8.m
    public void b(z5.e0 e0Var) {
        com.google.common.base.p.s(this.c);
        if (this.d) {
            int iA = e0Var.a();
            int i = this.g;
            if (i < 10) {
                int iMin = Math.min(iA, 10 - i);
                System.arraycopy(e0Var.f(), e0Var.g(), this.b.f(), this.g, iMin);
                if (this.g + iMin == 10) {
                    this.b.f0(0);
                    if (73 != this.b.Q() || 68 != this.b.Q() || 51 != this.b.Q()) {
                        z5.v.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.d = false;
                        return;
                    } else {
                        this.b.g0(3);
                        this.f = this.b.P() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f - this.g);
            this.c.a(e0Var, iMin2);
            this.g += iMin2;
        }
    }

    @Override // l8.m
    public void c() {
        this.d = false;
        this.e = -9223372036854775807L;
    }

    @Override // l8.m
    public void d(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.e = j;
        this.f = 0;
        this.g = 0;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        u0 u0VarD = sVar.d(dVar.c(), 5);
        this.c = u0VarD;
        u0VarD.g(new androidx.media3.common.a.b().j0(dVar.b()).W(this.a).y0("application/id3").P());
    }

    @Override // l8.m
    public void f(boolean z) {
        int i;
        com.google.common.base.p.s(this.c);
        if (this.d && (i = this.f) != 0 && this.g == i) {
            com.google.common.base.p.y(this.e != -9223372036854775807L);
            this.c.b(this.e, 1, this.f, 0, null);
            this.d = false;
        }
    }
}
