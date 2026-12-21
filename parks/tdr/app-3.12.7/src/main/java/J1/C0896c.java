package J1;

import M0.C1466a;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3267b;
import p042d1.O;

/* JADX INFO: renamed from: J1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0896c implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.u f3880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.v f3881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f3885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f3889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J0.r f3890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f3892m;

    public C0896c() {
        this(null, 0);
    }

    private boolean b(M0.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.a(), i10 - this.f3887h);
        vVar.l(bArr, this.f3887h, iMin);
        int i11 = this.f3887h + iMin;
        this.f3887h = i11;
        return i11 == i10;
    }

    @RequiresNonNull({"output"})
    private void g() {
        this.f3880a.p(0);
        C3267b.C0316b c0316bF = C3267b.f(this.f3880a);
        J0.r rVar = this.f3890k;
        if (rVar == null || c0316bF.f32564d != rVar.f3439B || c0316bF.f32563c != rVar.f3440C || !M0.G.c(c0316bF.f32561a, rVar.f3463n)) {
            J0.r.b bVarJ0 = new J0.r.b().a0(this.f3884e).o0(c0316bF.f32561a).N(c0316bF.f32564d).p0(c0316bF.f32563c).e0(this.f3882c).m0(this.f3883d).j0(c0316bF.f32567g);
            if ("audio/ac3".equals(c0316bF.f32561a)) {
                bVarJ0.M(c0316bF.f32567g);
            }
            J0.r rVarK = bVarJ0.K();
            this.f3890k = rVarK;
            this.f3885f.f(rVarK);
        }
        this.f3891l = c0316bF.f32565e;
        this.f3889j = (((long) c0316bF.f32566f) * 1000000) / ((long) this.f3890k.f3440C);
    }

    private boolean h(M0.v vVar) {
        while (true) {
            if (vVar.a() <= 0) {
                return false;
            }
            if (this.f3888i) {
                int iH = vVar.H();
                if (iH == 119) {
                    this.f3888i = false;
                    return true;
                }
                this.f3888i = iH == 11;
            } else {
                this.f3888i = vVar.H() == 11;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        C1466a.i(this.f3885f);
        while (vVar.a() > 0) {
            int i10 = this.f3886g;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(vVar.a(), this.f3891l - this.f3887h);
                        this.f3885f.d(vVar, iMin);
                        int i11 = this.f3887h + iMin;
                        this.f3887h = i11;
                        if (i11 == this.f3891l) {
                            C1466a.g(this.f3892m != -9223372036854775807L);
                            this.f3885f.c(this.f3892m, 1, this.f3891l, 0, null);
                            this.f3892m += this.f3889j;
                            this.f3886g = 0;
                        }
                    }
                } else if (b(vVar, this.f3881b.e(), 128)) {
                    g();
                    this.f3881b.U(0);
                    this.f3885f.d(this.f3881b, 128);
                    this.f3886g = 2;
                }
            } else if (h(vVar)) {
                this.f3886g = 1;
                this.f3881b.e()[0] = 11;
                this.f3881b.e()[1] = 119;
                this.f3887h = 2;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f3886g = 0;
        this.f3887h = 0;
        this.f3888i = false;
        this.f3892m = -9223372036854775807L;
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f3884e = dVar.b();
        this.f3885f = rVar.s(dVar.c(), 1);
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f3892m = j10;
    }

    public C0896c(String str, int i10) {
        M0.u uVar = new M0.u(new byte[128]);
        this.f3880a = uVar;
        this.f3881b = new M0.v(uVar.f7467a);
        this.f3886g = 0;
        this.f3892m = -9223372036854775807L;
        this.f3882c = str;
        this.f3883d = i10;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
    }
}
