package K1;

import N0.C0574a;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C1148c;
import p023e1.O;

/* JADX INFO: renamed from: K1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0411f implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.u f2342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.v f2343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f2347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private K0.r f2353l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2354m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f2355n;

    public C0411f() {
        this(null, 0);
    }

    private boolean a(N0.v vVar, byte[] bArr, int i5) {
        int iMin = Math.min(vVar.a(), i5 - this.f2349h);
        vVar.l(bArr, this.f2349h, iMin);
        int i6 = this.f2349h + iMin;
        this.f2349h = i6;
        return i6 == i5;
    }

    @RequiresNonNull({"output"})
    private void g() {
        this.f2342a.p(0);
        C1148c.b bVarD = C1148c.d(this.f2342a);
        K0.r rVar = this.f2353l;
        if (rVar == null || bVarD.f17064c != rVar.f1884B || bVarD.f17063b != rVar.f1885C || !"audio/ac4".equals(rVar.f1908n)) {
            K0.r rVarK = new K0.r.b().a0(this.f2346e).o0("audio/ac4").N(bVarD.f17064c).p0(bVarD.f17063b).e0(this.f2344c).m0(this.f2345d).K();
            this.f2353l = rVarK;
            this.f2347f.a(rVarK);
        }
        this.f2354m = bVarD.f17065d;
        this.f2352k = (((long) bVarD.f17066e) * 1000000) / ((long) this.f2353l.f1885C);
    }

    private boolean h(N0.v vVar) {
        while (true) {
            if (vVar.a() <= 0) {
                return false;
            }
            if (this.f2350i) {
                int iH = vVar.H();
                this.f2350i = iH == 172;
                if (iH == 64 || iH == 65) {
                    this.f2351j = iH == 65;
                    return true;
                }
            } else {
                this.f2350i = vVar.H() == 172;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2348g = 0;
        this.f2349h = 0;
        this.f2350i = false;
        this.f2351j = false;
        this.f2355n = -9223372036854775807L;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        C0574a.i(this.f2347f);
        while (vVar.a() > 0) {
            int i5 = this.f2348g;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int iMin = Math.min(vVar.a(), this.f2354m - this.f2349h);
                        this.f2347f.e(vVar, iMin);
                        int i6 = this.f2349h + iMin;
                        this.f2349h = i6;
                        if (i6 == this.f2354m) {
                            C0574a.g(this.f2355n != -9223372036854775807L);
                            this.f2347f.b(this.f2355n, 1, this.f2354m, 0, null);
                            this.f2355n += this.f2352k;
                            this.f2348g = 0;
                        }
                    }
                } else if (a(vVar, this.f2343b.e(), 16)) {
                    g();
                    this.f2343b.U(0);
                    this.f2347f.e(this.f2343b, 16);
                    this.f2348g = 2;
                }
            } else if (h(vVar)) {
                this.f2348g = 1;
                this.f2343b.e()[0] = -84;
                this.f2343b.e()[1] = (byte) (this.f2351j ? 65 : 64);
                this.f2349h = 2;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2346e = dVar.b();
        this.f2347f = rVar.s(dVar.c(), 1);
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2355n = j5;
    }

    public C0411f(String str, int i5) {
        N0.u uVar = new N0.u(new byte[16]);
        this.f2342a = uVar;
        this.f2343b = new N0.v(uVar.f3120a);
        this.f2348g = 0;
        this.f2349h = 0;
        this.f2350i = false;
        this.f2351j = false;
        this.f2355n = -9223372036854775807L;
        this.f2344c = str;
        this.f2345d = i5;
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
    }
}
