package l8;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y implements l0 {
    private final m a;
    private final z5.d0 b = new z5.d0(new byte[10]);
    private int c = 0;
    private int d;
    private z5.o0 e;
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

    private boolean e(z5.e0 e0Var, byte[] bArr, int i) {
        int iMin = Math.min(e0Var.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            e0Var.g0(iMin);
        } else {
            e0Var.u(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    private boolean f() {
        this.b.p(0);
        int iH = this.b.h(24);
        if (iH != 1) {
            z5.v.h("PesReader", "Unexpected start code prefix: " + iH);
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
                z5.v.h("PesReader", "Found negative packet payload size: " + this.j);
                this.j = -1;
            }
        }
        return true;
    }

    private void g() {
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

    private void h(int i) {
        this.c = i;
        this.d = 0;
    }

    @Override // l8.l0
    public void a(z5.o0 o0Var, e7.s sVar, l0.d dVar) {
        this.e = o0Var;
        this.a.e(sVar, dVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // l8.l0
    public void b(z5.e0 e0Var, int i) throws x5.w {
        com.google.common.base.p.s(this.e);
        if ((i & 1) != 0) {
            int i2 = this.c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    z5.v.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.j != -1) {
                        z5.v.h("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    this.a.f(e0Var.j() == 0);
                }
            }
            h(1);
        }
        while (e0Var.a() > 0) {
            int i3 = this.c;
            if (i3 == 0) {
                e0Var.g0(e0Var.a());
            } else if (i3 != 1) {
                if (i3 == 2) {
                    if (e(e0Var, this.b.a, Math.min(10, this.i)) && e(e0Var, null, this.i)) {
                        g();
                        i |= this.k ? 4 : 0;
                        this.a.d(this.l, i);
                        h(3);
                    }
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = e0Var.a();
                    int i4 = this.j;
                    int i5 = i4 == -1 ? 0 : iA - i4;
                    if (i5 > 0) {
                        iA -= i5;
                        e0Var.e0(e0Var.g() + iA);
                    }
                    this.a.b(e0Var);
                    int i10 = this.j;
                    if (i10 != -1) {
                        int i11 = i10 - iA;
                        this.j = i11;
                        if (i11 == 0) {
                            this.a.f(false);
                            h(1);
                        }
                    }
                }
            } else if (e(e0Var, this.b.a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // l8.l0
    public void c() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }

    public boolean d(boolean z) {
        return this.c == 3 && this.j == -1 && !(z && (this.a instanceof n)) && (!z || f());
    }
}
