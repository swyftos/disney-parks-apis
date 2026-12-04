package K1;

import N0.C0574a;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C1147b;
import p023e1.O;

/* JADX INFO: renamed from: K1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0408c implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.u f2325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.v f2326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f2330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f2334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private K0.r f2335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f2337m;

    public C0408c() {
        this(null, 0);
    }

    private boolean a(N0.v vVar, byte[] bArr, int i5) {
        int iMin = Math.min(vVar.a(), i5 - this.f2332h);
        vVar.l(bArr, this.f2332h, iMin);
        int i6 = this.f2332h + iMin;
        this.f2332h = i6;
        return i6 == i5;
    }

    @RequiresNonNull({"output"})
    private void g() {
        this.f2325a.p(0);
        C1147b.C0170b c0170bF = C1147b.f(this.f2325a);
        K0.r rVar = this.f2335k;
        if (rVar == null || c0170bF.f17057d != rVar.f1884B || c0170bF.f17056c != rVar.f1885C || !N0.G.c(c0170bF.f17054a, rVar.f1908n)) {
            K0.r.b bVarJ0 = new K0.r.b().a0(this.f2329e).o0(c0170bF.f17054a).N(c0170bF.f17057d).p0(c0170bF.f17056c).e0(this.f2327c).m0(this.f2328d).j0(c0170bF.f17060g);
            if ("audio/ac3".equals(c0170bF.f17054a)) {
                bVarJ0.M(c0170bF.f17060g);
            }
            K0.r rVarK = bVarJ0.K();
            this.f2335k = rVarK;
            this.f2330f.a(rVarK);
        }
        this.f2336l = c0170bF.f17058e;
        this.f2334j = (((long) c0170bF.f17059f) * 1000000) / ((long) this.f2335k.f1885C);
    }

    private boolean h(N0.v vVar) {
        while (true) {
            if (vVar.a() <= 0) {
                return false;
            }
            if (this.f2333i) {
                int iH = vVar.H();
                if (iH == 119) {
                    this.f2333i = false;
                    return true;
                }
                this.f2333i = iH == 11;
            } else {
                this.f2333i = vVar.H() == 11;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2331g = 0;
        this.f2332h = 0;
        this.f2333i = false;
        this.f2337m = -9223372036854775807L;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        C0574a.i(this.f2330f);
        while (vVar.a() > 0) {
            int i5 = this.f2331g;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int iMin = Math.min(vVar.a(), this.f2336l - this.f2332h);
                        this.f2330f.e(vVar, iMin);
                        int i6 = this.f2332h + iMin;
                        this.f2332h = i6;
                        if (i6 == this.f2336l) {
                            C0574a.g(this.f2337m != -9223372036854775807L);
                            this.f2330f.b(this.f2337m, 1, this.f2336l, 0, null);
                            this.f2337m += this.f2334j;
                            this.f2331g = 0;
                        }
                    }
                } else if (a(vVar, this.f2326b.e(), 128)) {
                    g();
                    this.f2326b.U(0);
                    this.f2330f.e(this.f2326b, 128);
                    this.f2331g = 2;
                }
            } else if (h(vVar)) {
                this.f2331g = 1;
                this.f2326b.e()[0] = 11;
                this.f2326b.e()[1] = 119;
                this.f2332h = 2;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2329e = dVar.b();
        this.f2330f = rVar.s(dVar.c(), 1);
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2337m = j5;
    }

    public C0408c(String str, int i5) {
        N0.u uVar = new N0.u(new byte[128]);
        this.f2325a = uVar;
        this.f2326b = new N0.v(uVar.f3120a);
        this.f2331g = 0;
        this.f2337m = -9223372036854775807L;
        this.f2327c = str;
        this.f2328d = i5;
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
    }
}
