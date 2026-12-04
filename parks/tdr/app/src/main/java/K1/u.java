package K1;

import N0.C0574a;
import androidx.media3.common.ParserException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.O;

/* JADX INFO: compiled from: MpeghReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u implements InterfaceC0418m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f2587f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2590i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2593l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2595n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2596o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2600s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2602u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2585d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.v f2582a = new N0.v(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.u f2583b = new N0.u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0.v f2584c = new N0.v();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private v.b f2597p = new v.b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2598q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2599r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f2601t = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2591j = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2594m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f2588g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f2589h = -9.223372036854776E18d;

    private void a(N0.v vVar, N0.v vVar2, boolean z4) {
        int iF = vVar.f();
        int iMin = Math.min(vVar.a(), vVar2.a());
        vVar.l(vVar2.e(), vVar2.f(), iMin);
        vVar2.V(iMin);
        if (z4) {
            vVar.U(iF);
        }
    }

    @RequiresNonNull({"output"})
    private void g() {
        int i5;
        if (this.f2602u) {
            this.f2591j = false;
            i5 = 1;
        } else {
            i5 = 0;
        }
        double d5 = (((double) (this.f2599r - this.f2600s)) * 1000000.0d) / ((double) this.f2598q);
        long jRound = Math.round(this.f2588g);
        if (this.f2590i) {
            this.f2590i = false;
            this.f2588g = this.f2589h;
        } else {
            this.f2588g += d5;
        }
        this.f2587f.b(jRound, i5, this.f2596o, 0, null);
        this.f2602u = false;
        this.f2600s = 0;
        this.f2596o = 0;
    }

    @RequiresNonNull({"output"})
    private void h(N0.u uVar) throws ParserException {
        v.c cVarH = v.h(uVar);
        this.f2598q = cVarH.f2607b;
        this.f2599r = cVarH.f2608c;
        long j5 = this.f2601t;
        long j6 = this.f2597p.f2604b;
        if (j5 != j6) {
            this.f2601t = j6;
            String str = "mhm1";
            if (cVarH.f2606a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(cVarH.f2606a));
            }
            byte[] bArr = cVarH.f2609d;
            this.f2587f.a(new K0.r.b().a0(this.f2586e).o0("audio/mhm1").p0(this.f2598q).O(str).b0((bArr == null || bArr.length <= 0) ? null : v5.t.D(N0.G.f3057f, bArr)).K());
        }
        this.f2602u = true;
    }

    private boolean i() throws ParserException {
        int iG = this.f2582a.g();
        this.f2583b.o(this.f2582a.e(), iG);
        boolean zG = v.g(this.f2583b, this.f2597p);
        if (zG) {
            this.f2595n = 0;
            this.f2596o += this.f2597p.f2605c + iG;
        }
        return zG;
    }

    private boolean j(int i5) {
        return i5 == 1 || i5 == 17;
    }

    private boolean k(N0.v vVar) {
        int i5 = this.f2592k;
        if ((i5 & 2) == 0) {
            vVar.U(vVar.g());
            return false;
        }
        if ((i5 & 4) != 0) {
            return true;
        }
        while (vVar.a() > 0) {
            int i6 = this.f2593l << 8;
            this.f2593l = i6;
            int iH = i6 | vVar.H();
            this.f2593l = iH;
            if (v.e(iH)) {
                vVar.U(vVar.f() - 3);
                this.f2593l = 0;
                return true;
            }
        }
        return false;
    }

    @RequiresNonNull({"output"})
    private void l(N0.v vVar) {
        int iMin = Math.min(vVar.a(), this.f2597p.f2605c - this.f2595n);
        this.f2587f.e(vVar, iMin);
        this.f2595n += iMin;
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2585d = 0;
        this.f2593l = 0;
        this.f2582a.Q(2);
        this.f2595n = 0;
        this.f2596o = 0;
        this.f2598q = -2147483647;
        this.f2599r = -1;
        this.f2600s = 0;
        this.f2601t = -1L;
        this.f2602u = false;
        this.f2590i = false;
        this.f2594m = true;
        this.f2591j = true;
        this.f2588g = -9.223372036854776E18d;
        this.f2589h = -9.223372036854776E18d;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) throws ParserException {
        C0574a.i(this.f2587f);
        while (vVar.a() > 0) {
            int i5 = this.f2585d;
            if (i5 != 0) {
                if (i5 == 1) {
                    a(vVar, this.f2582a, false);
                    if (this.f2582a.a() != 0) {
                        this.f2594m = false;
                    } else if (i()) {
                        this.f2582a.U(0);
                        O o5 = this.f2587f;
                        N0.v vVar2 = this.f2582a;
                        o5.e(vVar2, vVar2.g());
                        this.f2582a.Q(2);
                        this.f2584c.Q(this.f2597p.f2605c);
                        this.f2594m = true;
                        this.f2585d = 2;
                    } else if (this.f2582a.g() < 15) {
                        N0.v vVar3 = this.f2582a;
                        vVar3.T(vVar3.g() + 1);
                        this.f2594m = false;
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.f2597p.f2603a)) {
                        a(vVar, this.f2584c, true);
                    }
                    l(vVar);
                    int i6 = this.f2595n;
                    v.b bVar = this.f2597p;
                    if (i6 == bVar.f2605c) {
                        int i7 = bVar.f2603a;
                        if (i7 == 1) {
                            h(new N0.u(this.f2584c.e()));
                        } else if (i7 == 17) {
                            this.f2600s = v.f(new N0.u(this.f2584c.e()));
                        } else if (i7 == 2) {
                            g();
                        }
                        this.f2585d = 1;
                    }
                }
            } else if (k(vVar)) {
                this.f2585d = 1;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2586e = dVar.b();
        this.f2587f = rVar.s(dVar.c(), 1);
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2592k = i5;
        if (!this.f2591j && (this.f2596o != 0 || !this.f2594m)) {
            this.f2590i = true;
        }
        if (j5 != -9223372036854775807L) {
            if (this.f2590i) {
                this.f2589h = j5;
            } else {
                this.f2588g = j5;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
    }
}
