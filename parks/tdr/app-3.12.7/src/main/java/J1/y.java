package J1;

import M0.C1466a;
import androidx.media3.common.ParserException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: PesReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0906m f4173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.u f4174b = new M0.u(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4175c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private M0.B f4177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4184l;

    public y(InterfaceC0906m interfaceC0906m) {
        this.f4173a = interfaceC0906m;
    }

    private boolean e(M0.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.a(), i10 - this.f4176d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            vVar.V(iMin);
        } else {
            vVar.l(bArr, this.f4176d, iMin);
        }
        int i11 = this.f4176d + iMin;
        this.f4176d = i11;
        return i11 == i10;
    }

    private boolean f() {
        this.f4174b.p(0);
        int iH = this.f4174b.h(24);
        if (iH != 1) {
            M0.m.h("PesReader", "Unexpected start code prefix: " + iH);
            this.f4182j = -1;
            return false;
        }
        this.f4174b.r(8);
        int iH2 = this.f4174b.h(16);
        this.f4174b.r(5);
        this.f4183k = this.f4174b.g();
        this.f4174b.r(2);
        this.f4178f = this.f4174b.g();
        this.f4179g = this.f4174b.g();
        this.f4174b.r(6);
        int iH3 = this.f4174b.h(8);
        this.f4181i = iH3;
        if (iH2 == 0) {
            this.f4182j = -1;
        } else {
            int i10 = (iH2 - 3) - iH3;
            this.f4182j = i10;
            if (i10 < 0) {
                M0.m.h("PesReader", "Found negative packet payload size: " + this.f4182j);
                this.f4182j = -1;
            }
        }
        return true;
    }

    @RequiresNonNull({"timestampAdjuster"})
    private void g() {
        this.f4174b.p(0);
        this.f4184l = -9223372036854775807L;
        if (this.f4178f) {
            this.f4174b.r(4);
            long jH = ((long) this.f4174b.h(3)) << 30;
            this.f4174b.r(1);
            long jH2 = jH | ((long) (this.f4174b.h(15) << 15));
            this.f4174b.r(1);
            long jH3 = jH2 | ((long) this.f4174b.h(15));
            this.f4174b.r(1);
            if (!this.f4180h && this.f4179g) {
                this.f4174b.r(4);
                long jH4 = ((long) this.f4174b.h(3)) << 30;
                this.f4174b.r(1);
                long jH5 = jH4 | ((long) (this.f4174b.h(15) << 15));
                this.f4174b.r(1);
                long jH6 = jH5 | ((long) this.f4174b.h(15));
                this.f4174b.r(1);
                this.f4177e.b(jH6);
                this.f4180h = true;
            }
            this.f4184l = this.f4177e.b(jH3);
        }
    }

    private void h(int i10) {
        this.f4175c = i10;
        this.f4176d = 0;
    }

    @Override // J1.K
    public void a(M0.v vVar, int i10) throws ParserException {
        C1466a.i(this.f4177e);
        if ((i10 & 1) != 0) {
            int i11 = this.f4175c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    M0.m.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f4182j != -1) {
                        M0.m.h("PesReader", "Unexpected start indicator: expected " + this.f4182j + " more bytes");
                    }
                    this.f4173a.d(vVar.g() == 0);
                }
            }
            h(1);
        }
        while (vVar.a() > 0) {
            int i12 = this.f4175c;
            if (i12 == 0) {
                vVar.V(vVar.a());
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (e(vVar, this.f4174b.f7467a, Math.min(10, this.f4181i)) && e(vVar, null, this.f4181i)) {
                        g();
                        i10 |= this.f4183k ? 4 : 0;
                        this.f4173a.f(this.f4184l, i10);
                        h(3);
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = vVar.a();
                    int i13 = this.f4182j;
                    int i14 = i13 == -1 ? 0 : iA - i13;
                    if (i14 > 0) {
                        iA -= i14;
                        vVar.T(vVar.f() + iA);
                    }
                    this.f4173a.a(vVar);
                    int i15 = this.f4182j;
                    if (i15 != -1) {
                        int i16 = i15 - iA;
                        this.f4182j = i16;
                        if (i16 == 0) {
                            this.f4173a.d(false);
                            h(1);
                        }
                    }
                }
            } else if (e(vVar, this.f4174b.f7467a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // J1.K
    public void b(M0.B b10, p042d1.r rVar, K.d dVar) {
        this.f4177e = b10;
        this.f4173a.e(rVar, dVar);
    }

    @Override // J1.K
    public void c() {
        this.f4175c = 0;
        this.f4176d = 0;
        this.f4180h = false;
        this.f4173a.c();
    }

    public boolean d(boolean z10) {
        if (this.f4175c == 3 && this.f4182j == -1) {
            return (z10 && (this.f4173a instanceof n)) ? false : true;
        }
        return false;
    }
}
