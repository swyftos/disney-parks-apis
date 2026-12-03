package K1;

import N0.C0574a;
import androidx.media3.common.ParserException;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C1146a;
import p023e1.C1158m;
import p023e1.O;

/* JADX INFO: renamed from: K1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdtsReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0414i implements InterfaceC0418m {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f2369w = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.u f2371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0.v f2372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f2376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private O f2377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2383n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2384o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2385p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f2387r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f2389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private O f2390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f2391v;

    public C0414i(boolean z4) {
        this(z4, null, 0);
    }

    @EnsuresNonNull({"output", "currentOutput", "id3Output"})
    private void a() {
        C0574a.e(this.f2376g);
        N0.G.h(this.f2390u);
        N0.G.h(this.f2377h);
    }

    private void g(N0.v vVar) {
        if (vVar.a() == 0) {
            return;
        }
        this.f2371b.f3120a[0] = vVar.e()[vVar.f()];
        this.f2371b.p(2);
        int iH = this.f2371b.h(4);
        int i5 = this.f2384o;
        if (i5 != -1 && iH != i5) {
            q();
            return;
        }
        if (!this.f2382m) {
            this.f2382m = true;
            this.f2383n = this.f2385p;
            this.f2384o = iH;
        }
        t();
    }

    private boolean h(N0.v vVar, int i5) {
        vVar.U(i5 + 1);
        if (!w(vVar, this.f2371b.f3120a, 1)) {
            return false;
        }
        this.f2371b.p(4);
        int iH = this.f2371b.h(1);
        int i6 = this.f2383n;
        if (i6 != -1 && iH != i6) {
            return false;
        }
        if (this.f2384o != -1) {
            if (!w(vVar, this.f2371b.f3120a, 1)) {
                return true;
            }
            this.f2371b.p(2);
            if (this.f2371b.h(4) != this.f2384o) {
                return false;
            }
            vVar.U(i5 + 2);
        }
        if (!w(vVar, this.f2371b.f3120a, 4)) {
            return true;
        }
        this.f2371b.p(14);
        int iH2 = this.f2371b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrE = vVar.e();
        int iG = vVar.g();
        int i7 = i5 + iH2;
        if (i7 >= iG) {
            return true;
        }
        byte b5 = bArrE[i7];
        if (b5 == -1) {
            int i8 = i7 + 1;
            if (i8 == iG) {
                return true;
            }
            return l((byte) -1, bArrE[i8]) && ((bArrE[i8] & 8) >> 3) == iH;
        }
        if (b5 != 73) {
            return false;
        }
        int i9 = i7 + 1;
        if (i9 == iG) {
            return true;
        }
        if (bArrE[i9] != 68) {
            return false;
        }
        int i10 = i7 + 2;
        return i10 == iG || bArrE[i10] == 51;
    }

    private boolean i(N0.v vVar, byte[] bArr, int i5) {
        int iMin = Math.min(vVar.a(), i5 - this.f2379j);
        vVar.l(bArr, this.f2379j, iMin);
        int i6 = this.f2379j + iMin;
        this.f2379j = i6;
        return i6 == i5;
    }

    private void j(N0.v vVar) {
        byte[] bArrE = vVar.e();
        int iF = vVar.f();
        int iG = vVar.g();
        while (iF < iG) {
            int i5 = iF + 1;
            byte b5 = bArrE[iF];
            int i6 = b5 & 255;
            if (this.f2380k == 512 && l((byte) -1, (byte) i6) && (this.f2382m || h(vVar, iF - 1))) {
                this.f2385p = (b5 & 8) >> 3;
                this.f2381l = (b5 & 1) == 0;
                if (this.f2382m) {
                    t();
                } else {
                    r();
                }
                vVar.U(i5);
                return;
            }
            int i7 = this.f2380k;
            int i8 = i6 | i7;
            if (i8 == 329) {
                this.f2380k = 768;
            } else if (i8 == 511) {
                this.f2380k = 512;
            } else if (i8 == 836) {
                this.f2380k = 1024;
            } else if (i8 == 1075) {
                u();
                vVar.U(i5);
                return;
            } else if (i7 != 256) {
                this.f2380k = 256;
            }
            iF = i5;
        }
        vVar.U(iF);
    }

    private boolean l(byte b5, byte b6) {
        return m(((b5 & 255) << 8) | (b6 & 255));
    }

    public static boolean m(int i5) {
        return (i5 & 65526) == 65520;
    }

    @RequiresNonNull({"output"})
    private void n() throws ParserException {
        this.f2371b.p(0);
        if (this.f2386q) {
            this.f2371b.r(10);
        } else {
            int i5 = 2;
            int iH = this.f2371b.h(2) + 1;
            if (iH != 2) {
                N0.m.h("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i5 = iH;
            }
            this.f2371b.r(5);
            byte[] bArrA = C1146a.a(i5, this.f2384o, this.f2371b.h(3));
            C1146a.b bVarE = C1146a.e(bArrA);
            K0.r rVarK = new K0.r.b().a0(this.f2375f).o0("audio/mp4a-latm").O(bVarE.f17047c).N(bVarE.f17046b).p0(bVarE.f17045a).b0(Collections.singletonList(bArrA)).e0(this.f2373d).m0(this.f2374e).K();
            this.f2387r = 1024000000 / ((long) rVarK.f1885C);
            this.f2376g.a(rVarK);
            this.f2386q = true;
        }
        this.f2371b.r(4);
        int iH2 = this.f2371b.h(13);
        int i6 = iH2 - 7;
        if (this.f2381l) {
            i6 = iH2 - 9;
        }
        v(this.f2376g, this.f2387r, 0, i6);
    }

    @RequiresNonNull({"id3Output"})
    private void o() {
        this.f2377h.e(this.f2372c, 10);
        this.f2372c.U(6);
        v(this.f2377h, 0L, 10, this.f2372c.G() + 10);
    }

    @RequiresNonNull({"currentOutput"})
    private void p(N0.v vVar) {
        int iMin = Math.min(vVar.a(), this.f2388s - this.f2379j);
        this.f2390u.e(vVar, iMin);
        int i5 = this.f2379j + iMin;
        this.f2379j = i5;
        if (i5 == this.f2388s) {
            C0574a.g(this.f2389t != -9223372036854775807L);
            this.f2390u.b(this.f2389t, 1, this.f2388s, 0, null);
            this.f2389t += this.f2391v;
            s();
        }
    }

    private void q() {
        this.f2382m = false;
        s();
    }

    private void r() {
        this.f2378i = 1;
        this.f2379j = 0;
    }

    private void s() {
        this.f2378i = 0;
        this.f2379j = 0;
        this.f2380k = 256;
    }

    private void t() {
        this.f2378i = 3;
        this.f2379j = 0;
    }

    private void u() {
        this.f2378i = 2;
        this.f2379j = f2369w.length;
        this.f2388s = 0;
        this.f2372c.U(0);
    }

    private void v(O o5, long j5, int i5, int i6) {
        this.f2378i = 4;
        this.f2379j = i5;
        this.f2390u = o5;
        this.f2391v = j5;
        this.f2388s = i6;
    }

    private boolean w(N0.v vVar, byte[] bArr, int i5) {
        if (vVar.a() < i5) {
            return false;
        }
        vVar.l(bArr, 0, i5);
        return true;
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2389t = -9223372036854775807L;
        q();
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) throws ParserException {
        a();
        while (vVar.a() > 0) {
            int i5 = this.f2378i;
            if (i5 == 0) {
                j(vVar);
            } else if (i5 == 1) {
                g(vVar);
            } else if (i5 != 2) {
                if (i5 == 3) {
                    if (i(vVar, this.f2371b.f3120a, this.f2381l ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i5 != 4) {
                        throw new IllegalStateException();
                    }
                    p(vVar);
                }
            } else if (i(vVar, this.f2372c.e(), 10)) {
                o();
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2375f = dVar.b();
        O oS = rVar.s(dVar.c(), 1);
        this.f2376g = oS;
        this.f2390u = oS;
        if (!this.f2370a) {
            this.f2377h = new C1158m();
            return;
        }
        dVar.a();
        O oS2 = rVar.s(dVar.c(), 5);
        this.f2377h = oS2;
        oS2.a(new K0.r.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2389t = j5;
    }

    public long k() {
        return this.f2387r;
    }

    public C0414i(boolean z4, String str, int i5) {
        this.f2371b = new N0.u(new byte[7]);
        this.f2372c = new N0.v(Arrays.copyOf(f2369w, 10));
        s();
        this.f2383n = -1;
        this.f2384o = -1;
        this.f2387r = -9223372036854775807L;
        this.f2389t = -9223372036854775807L;
        this.f2370a = z4;
        this.f2373d = str;
        this.f2374e = i5;
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
    }
}
