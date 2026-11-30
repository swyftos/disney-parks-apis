package q8;

import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e0 implements l0 {
    private final d0 a;
    private final h6.c0 b = new h6.c0(32);
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    public e0(d0 d0Var) {
        this.a = d0Var;
    }

    @Override // q8.l0
    public void a(h6.c0 c0Var, int i) {
        int iG;
        boolean z = (i & 1) != 0;
        if (z) {
            iG = c0Var.g() + c0Var.Q();
        } else {
            iG = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            c0Var.f0(iG);
            this.d = 0;
        }
        while (c0Var.a() > 0) {
            int i2 = this.d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iQ = c0Var.Q();
                    c0Var.f0(c0Var.g() - 1);
                    if (iQ == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(c0Var.a(), 3 - this.d);
                c0Var.u(this.b.f(), this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    this.b.f0(0);
                    this.b.e0(3);
                    this.b.g0(1);
                    int iQ2 = this.b.Q();
                    int iQ3 = this.b.Q();
                    this.e = (iQ2 & 128) != 0;
                    this.c = (((iQ2 & 15) << 8) | iQ3) + 3;
                    int iB = this.b.b();
                    int i4 = this.c;
                    if (iB < i4) {
                        this.b.d(Math.min(4098, Math.max(i4, this.b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c0Var.a(), this.c - this.d);
                c0Var.u(this.b.f(), this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i10 = this.c;
                if (i5 != i10) {
                    continue;
                } else {
                    if (!this.e) {
                        this.b.e0(i10);
                    } else {
                        if (q0.w(this.b.f(), 0, this.c, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.e0(this.c - 4);
                    }
                    this.b.f0(0);
                    this.a.a(this.b);
                    this.d = 0;
                }
            }
        }
    }

    @Override // q8.l0
    public void b(h6.l0 l0Var, j7.s sVar, l0.d dVar) {
        this.a.b(l0Var, sVar, dVar);
        this.f = true;
    }

    @Override // q8.l0
    public void seek() {
        this.f = true;
    }
}
