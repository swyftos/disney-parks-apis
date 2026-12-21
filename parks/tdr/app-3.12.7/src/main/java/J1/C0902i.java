package J1;

import M0.C1466a;
import androidx.media3.common.ParserException;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3266a;
import p042d1.C3278m;
import p042d1.O;

/* JADX INFO: renamed from: J1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdtsReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0902i implements InterfaceC0906m {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f3924w = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.u f3926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0.v f3927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f3931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private O f3932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3934j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3935k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3936l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3937m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3938n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3939o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3940p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3941q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f3942r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3943s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3944t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private O f3945u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f3946v;

    public C0902i(boolean z10) {
        this(z10, null, 0);
    }

    @EnsuresNonNull({"output", "currentOutput", "id3Output"})
    private void b() {
        C1466a.e(this.f3931g);
        M0.G.h(this.f3945u);
        M0.G.h(this.f3932h);
    }

    private void g(M0.v vVar) {
        if (vVar.a() == 0) {
            return;
        }
        this.f3926b.f7467a[0] = vVar.e()[vVar.f()];
        this.f3926b.p(2);
        int iH = this.f3926b.h(4);
        int i10 = this.f3939o;
        if (i10 != -1 && iH != i10) {
            q();
            return;
        }
        if (!this.f3937m) {
            this.f3937m = true;
            this.f3938n = this.f3940p;
            this.f3939o = iH;
        }
        t();
    }

    private boolean h(M0.v vVar, int i10) {
        vVar.U(i10 + 1);
        if (!w(vVar, this.f3926b.f7467a, 1)) {
            return false;
        }
        this.f3926b.p(4);
        int iH = this.f3926b.h(1);
        int i11 = this.f3938n;
        if (i11 != -1 && iH != i11) {
            return false;
        }
        if (this.f3939o != -1) {
            if (!w(vVar, this.f3926b.f7467a, 1)) {
                return true;
            }
            this.f3926b.p(2);
            if (this.f3926b.h(4) != this.f3939o) {
                return false;
            }
            vVar.U(i10 + 2);
        }
        if (!w(vVar, this.f3926b.f7467a, 4)) {
            return true;
        }
        this.f3926b.p(14);
        int iH2 = this.f3926b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrE = vVar.e();
        int iG = vVar.g();
        int i12 = i10 + iH2;
        if (i12 >= iG) {
            return true;
        }
        byte b10 = bArrE[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iG) {
                return true;
            }
            return l((byte) -1, bArrE[i13]) && ((bArrE[i13] & 8) >> 3) == iH;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iG) {
            return true;
        }
        if (bArrE[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iG || bArrE[i15] == 51;
    }

    private boolean i(M0.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.a(), i10 - this.f3934j);
        vVar.l(bArr, this.f3934j, iMin);
        int i11 = this.f3934j + iMin;
        this.f3934j = i11;
        return i11 == i10;
    }

    private void j(M0.v vVar) {
        byte[] bArrE = vVar.e();
        int iF = vVar.f();
        int iG = vVar.g();
        while (iF < iG) {
            int i10 = iF + 1;
            byte b10 = bArrE[iF];
            int i11 = b10 & 255;
            if (this.f3935k == 512 && l((byte) -1, (byte) i11) && (this.f3937m || h(vVar, iF - 1))) {
                this.f3940p = (b10 & 8) >> 3;
                this.f3936l = (b10 & 1) == 0;
                if (this.f3937m) {
                    t();
                } else {
                    r();
                }
                vVar.U(i10);
                return;
            }
            int i12 = this.f3935k;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f3935k = 768;
            } else if (i13 == 511) {
                this.f3935k = 512;
            } else if (i13 == 836) {
                this.f3935k = 1024;
            } else if (i13 == 1075) {
                u();
                vVar.U(i10);
                return;
            } else if (i12 != 256) {
                this.f3935k = 256;
            }
            iF = i10;
        }
        vVar.U(iF);
    }

    private boolean l(byte b10, byte b11) {
        return m(((b10 & 255) << 8) | (b11 & 255));
    }

    public static boolean m(int i10) {
        return (i10 & 65526) == 65520;
    }

    @RequiresNonNull({"output"})
    private void n() throws ParserException {
        this.f3926b.p(0);
        if (this.f3941q) {
            this.f3926b.r(10);
        } else {
            int i10 = 2;
            int iH = this.f3926b.h(2) + 1;
            if (iH != 2) {
                M0.m.h("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i10 = iH;
            }
            this.f3926b.r(5);
            byte[] bArrA = C3266a.a(i10, this.f3939o, this.f3926b.h(3));
            C3266a.b bVarE = C3266a.e(bArrA);
            J0.r rVarK = new J0.r.b().a0(this.f3930f).o0("audio/mp4a-latm").O(bVarE.f32554c).N(bVarE.f32553b).p0(bVarE.f32552a).b0(Collections.singletonList(bArrA)).e0(this.f3928d).m0(this.f3929e).K();
            this.f3942r = 1024000000 / ((long) rVarK.f3440C);
            this.f3931g.f(rVarK);
            this.f3941q = true;
        }
        this.f3926b.r(4);
        int iH2 = this.f3926b.h(13);
        int i11 = iH2 - 7;
        if (this.f3936l) {
            i11 = iH2 - 9;
        }
        v(this.f3931g, this.f3942r, 0, i11);
    }

    @RequiresNonNull({"id3Output"})
    private void o() {
        this.f3932h.d(this.f3927c, 10);
        this.f3927c.U(6);
        v(this.f3932h, 0L, 10, this.f3927c.G() + 10);
    }

    @RequiresNonNull({"currentOutput"})
    private void p(M0.v vVar) {
        int iMin = Math.min(vVar.a(), this.f3943s - this.f3934j);
        this.f3945u.d(vVar, iMin);
        int i10 = this.f3934j + iMin;
        this.f3934j = i10;
        if (i10 == this.f3943s) {
            C1466a.g(this.f3944t != -9223372036854775807L);
            this.f3945u.c(this.f3944t, 1, this.f3943s, 0, null);
            this.f3944t += this.f3946v;
            s();
        }
    }

    private void q() {
        this.f3937m = false;
        s();
    }

    private void r() {
        this.f3933i = 1;
        this.f3934j = 0;
    }

    private void s() {
        this.f3933i = 0;
        this.f3934j = 0;
        this.f3935k = 256;
    }

    private void t() {
        this.f3933i = 3;
        this.f3934j = 0;
    }

    private void u() {
        this.f3933i = 2;
        this.f3934j = f3924w.length;
        this.f3943s = 0;
        this.f3927c.U(0);
    }

    private void v(O o10, long j10, int i10, int i11) {
        this.f3933i = 4;
        this.f3934j = i10;
        this.f3945u = o10;
        this.f3946v = j10;
        this.f3943s = i11;
    }

    private boolean w(M0.v vVar, byte[] bArr, int i10) {
        if (vVar.a() < i10) {
            return false;
        }
        vVar.l(bArr, 0, i10);
        return true;
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) throws ParserException {
        b();
        while (vVar.a() > 0) {
            int i10 = this.f3933i;
            if (i10 == 0) {
                j(vVar);
            } else if (i10 == 1) {
                g(vVar);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (i(vVar, this.f3926b.f7467a, this.f3936l ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    p(vVar);
                }
            } else if (i(vVar, this.f3927c.e(), 10)) {
                o();
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f3944t = -9223372036854775807L;
        q();
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f3930f = dVar.b();
        O oS = rVar.s(dVar.c(), 1);
        this.f3931g = oS;
        this.f3945u = oS;
        if (!this.f3925a) {
            this.f3932h = new C3278m();
            return;
        }
        dVar.a();
        O oS2 = rVar.s(dVar.c(), 5);
        this.f3932h = oS2;
        oS2.f(new J0.r.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f3944t = j10;
    }

    public long k() {
        return this.f3942r;
    }

    public C0902i(boolean z10, String str, int i10) {
        this.f3926b = new M0.u(new byte[7]);
        this.f3927c = new M0.v(Arrays.copyOf(f3924w, 10));
        s();
        this.f3938n = -1;
        this.f3939o = -1;
        this.f3942r = -9223372036854775807L;
        this.f3944t = -9223372036854775807L;
        this.f3925a = z10;
        this.f3928d = str;
        this.f3929e = i10;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
    }
}
