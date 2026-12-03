package K1;

import N0.C0574a;
import androidx.media3.common.ParserException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: PesReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0418m f2618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.u f2619b = new N0.u(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2620c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private N0.B f2622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f2629l;

    public y(InterfaceC0418m interfaceC0418m) {
        this.f2618a = interfaceC0418m;
    }

    private boolean e(N0.v vVar, byte[] bArr, int i5) {
        int iMin = Math.min(vVar.a(), i5 - this.f2621d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            vVar.V(iMin);
        } else {
            vVar.l(bArr, this.f2621d, iMin);
        }
        int i6 = this.f2621d + iMin;
        this.f2621d = i6;
        return i6 == i5;
    }

    private boolean f() {
        this.f2619b.p(0);
        int iH = this.f2619b.h(24);
        if (iH != 1) {
            N0.m.h("PesReader", "Unexpected start code prefix: " + iH);
            this.f2627j = -1;
            return false;
        }
        this.f2619b.r(8);
        int iH2 = this.f2619b.h(16);
        this.f2619b.r(5);
        this.f2628k = this.f2619b.g();
        this.f2619b.r(2);
        this.f2623f = this.f2619b.g();
        this.f2624g = this.f2619b.g();
        this.f2619b.r(6);
        int iH3 = this.f2619b.h(8);
        this.f2626i = iH3;
        if (iH2 == 0) {
            this.f2627j = -1;
        } else {
            int i5 = (iH2 - 3) - iH3;
            this.f2627j = i5;
            if (i5 < 0) {
                N0.m.h("PesReader", "Found negative packet payload size: " + this.f2627j);
                this.f2627j = -1;
            }
        }
        return true;
    }

    @RequiresNonNull({"timestampAdjuster"})
    private void g() {
        this.f2619b.p(0);
        this.f2629l = -9223372036854775807L;
        if (this.f2623f) {
            this.f2619b.r(4);
            long jH = ((long) this.f2619b.h(3)) << 30;
            this.f2619b.r(1);
            long jH2 = jH | ((long) (this.f2619b.h(15) << 15));
            this.f2619b.r(1);
            long jH3 = jH2 | ((long) this.f2619b.h(15));
            this.f2619b.r(1);
            if (!this.f2625h && this.f2624g) {
                this.f2619b.r(4);
                long jH4 = ((long) this.f2619b.h(3)) << 30;
                this.f2619b.r(1);
                long jH5 = jH4 | ((long) (this.f2619b.h(15) << 15));
                this.f2619b.r(1);
                long jH6 = jH5 | ((long) this.f2619b.h(15));
                this.f2619b.r(1);
                this.f2622e.b(jH6);
                this.f2625h = true;
            }
            this.f2629l = this.f2622e.b(jH3);
        }
    }

    private void h(int i5) {
        this.f2620c = i5;
        this.f2621d = 0;
    }

    @Override // K1.K
    public void a(N0.B b5, p023e1.r rVar, K.d dVar) {
        this.f2622e = b5;
        this.f2618a.d(rVar, dVar);
    }

    @Override // K1.K
    public void b() {
        this.f2620c = 0;
        this.f2621d = 0;
        this.f2625h = false;
        this.f2618a.b();
    }

    @Override // K1.K
    public void c(N0.v vVar, int i5) throws ParserException {
        C0574a.i(this.f2622e);
        if ((i5 & 1) != 0) {
            int i6 = this.f2620c;
            if (i6 != 0 && i6 != 1) {
                if (i6 == 2) {
                    N0.m.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i6 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f2627j != -1) {
                        N0.m.h("PesReader", "Unexpected start indicator: expected " + this.f2627j + " more bytes");
                    }
                    this.f2618a.e(vVar.g() == 0);
                }
            }
            h(1);
        }
        while (vVar.a() > 0) {
            int i7 = this.f2620c;
            if (i7 == 0) {
                vVar.V(vVar.a());
            } else if (i7 != 1) {
                if (i7 == 2) {
                    if (e(vVar, this.f2619b.f3120a, Math.min(10, this.f2626i)) && e(vVar, null, this.f2626i)) {
                        g();
                        i5 |= this.f2628k ? 4 : 0;
                        this.f2618a.f(this.f2629l, i5);
                        h(3);
                    }
                } else {
                    if (i7 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = vVar.a();
                    int i8 = this.f2627j;
                    int i9 = i8 == -1 ? 0 : iA - i8;
                    if (i9 > 0) {
                        iA -= i9;
                        vVar.T(vVar.f() + iA);
                    }
                    this.f2618a.c(vVar);
                    int i10 = this.f2627j;
                    if (i10 != -1) {
                        int i11 = i10 - iA;
                        this.f2627j = i11;
                        if (i11 == 0) {
                            this.f2618a.e(false);
                            h(1);
                        }
                    }
                }
            } else if (e(vVar, this.f2619b.f3120a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    public boolean d(boolean z4) {
        if (this.f2620c == 3 && this.f2627j == -1) {
            return (z4 && (this.f2618a instanceof n)) ? false : true;
        }
        return false;
    }
}
