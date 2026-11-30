package q8;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class y implements l0 {
    private final m a;
    private final h6.b0 b = new h6.b0(new byte[10]);
    private int c = 0;
    private int d;
    private h6.l0 e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public y(m mVar) {
        this.a = mVar;
    }

    private boolean d(h6.c0 c0Var, byte[] bArr, int i) {
        int iMin = Math.min(c0Var.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c0Var.g0(iMin);
        } else {
            c0Var.u(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    private boolean e() {
        this.b.p(0);
        int iH = this.b.h(24);
        if (iH != 1) {
            h6.t.h("PesReader", "Unexpected start code prefix: " + iH);
            this.j = -1;
            return false;
        }
        this.b.r(8);
        int iH2 = this.b.h(16);
        this.b.r(5);
        this.k = this.b.g();
        this.b.r(2);
        this.f = this.b.g();
        this.g = this.b.g();
        this.b.r(6);
        int iH3 = this.b.h(8);
        this.i = iH3;
        if (iH2 == 0) {
            this.j = -1;
        } else {
            int i = (iH2 - 3) - iH3;
            this.j = i;
            if (i < 0) {
                h6.t.h("PesReader", "Found negative packet payload size: " + this.j);
                this.j = -1;
            }
        }
        return true;
    }

    private void f() {
        this.b.p(0);
        this.l = -9223372036854775807L;
        if (this.f) {
            this.b.r(4);
            long jH = ((long) this.b.h(3)) << 30;
            this.b.r(1);
            long jH2 = jH | ((long) (this.b.h(15) << 15));
            this.b.r(1);
            long jH3 = jH2 | ((long) this.b.h(15));
            this.b.r(1);
            if (!this.h && this.g) {
                this.b.r(4);
                long jH4 = ((long) this.b.h(3)) << 30;
                this.b.r(1);
                long jH5 = jH4 | ((long) (this.b.h(15) << 15));
                this.b.r(1);
                long jH6 = jH5 | ((long) this.b.h(15));
                this.b.r(1);
                this.e.b(jH6);
                this.h = true;
            }
            this.l = this.e.b(jH3);
        }
    }

    private void g(int i) {
        this.c = i;
        this.d = 0;
    }

    @Override // q8.l0
    public void a(h6.c0 c0Var, int i) throws e6.w {
        com.google.common.base.s.s(this.e);
        if ((i & 1) != 0) {
            int i2 = this.c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    h6.t.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.j != -1) {
                        h6.t.h("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    this.a.c(c0Var.j() == 0);
                }
            }
            g(1);
        }
        while (c0Var.a() > 0) {
            int i3 = this.c;
            if (i3 == 0) {
                c0Var.g0(c0Var.a());
            } else if (i3 != 1) {
                if (i3 == 2) {
                    if (d(c0Var, this.b.a, Math.min(10, this.i)) && d(c0Var, null, this.i)) {
                        f();
                        i |= this.k ? 4 : 0;
                        this.a.packetStarted(this.l, i);
                        g(3);
                    }
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = c0Var.a();
                    int i4 = this.j;
                    int i5 = i4 == -1 ? 0 : iA - i4;
                    if (i5 > 0) {
                        iA -= i5;
                        c0Var.e0(c0Var.g() + iA);
                    }
                    this.a.a(c0Var);
                    int i10 = this.j;
                    if (i10 != -1) {
                        int i11 = i10 - iA;
                        this.j = i11;
                        if (i11 == 0) {
                            this.a.c(false);
                            g(1);
                        }
                    }
                }
            } else if (d(c0Var, this.b.a, 9)) {
                g(e() ? 2 : 0);
            }
        }
    }

    @Override // q8.l0
    public void b(h6.l0 l0Var, j7.s sVar, l0.d dVar) {
        this.e = l0Var;
        this.a.b(sVar, dVar);
    }

    public boolean c(boolean z) {
        return this.c == 3 && this.j == -1 && !(z && (this.a instanceof n)) && (!z || e());
    }

    @Override // q8.l0
    public void seek() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.seek();
    }
}
