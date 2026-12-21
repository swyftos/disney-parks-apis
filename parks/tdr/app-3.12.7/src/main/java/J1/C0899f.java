package J1;

import M0.C1466a;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3268c;
import p042d1.O;

/* JADX INFO: renamed from: J1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0899f implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.u f3897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.v f3898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f3902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f3907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private J0.r f3908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f3910n;

    public C0899f() {
        this(null, 0);
    }

    private boolean b(M0.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.a(), i10 - this.f3904h);
        vVar.l(bArr, this.f3904h, iMin);
        int i11 = this.f3904h + iMin;
        this.f3904h = i11;
        return i11 == i10;
    }

    @RequiresNonNull({"output"})
    private void g() {
        this.f3897a.p(0);
        C3268c.b bVarD = C3268c.d(this.f3897a);
        J0.r rVar = this.f3908l;
        if (rVar == null || bVarD.f32571c != rVar.f3439B || bVarD.f32570b != rVar.f3440C || !"audio/ac4".equals(rVar.f3463n)) {
            J0.r rVarK = new J0.r.b().a0(this.f3901e).o0("audio/ac4").N(bVarD.f32571c).p0(bVarD.f32570b).e0(this.f3899c).m0(this.f3900d).K();
            this.f3908l = rVarK;
            this.f3902f.f(rVarK);
        }
        this.f3909m = bVarD.f32572d;
        this.f3907k = (((long) bVarD.f32573e) * 1000000) / ((long) this.f3908l.f3440C);
    }

    private boolean h(M0.v vVar) {
        while (true) {
            if (vVar.a() <= 0) {
                return false;
            }
            if (this.f3905i) {
                int iH = vVar.H();
                this.f3905i = iH == 172;
                if (iH == 64 || iH == 65) {
                    this.f3906j = iH == 65;
                    return true;
                }
            } else {
                this.f3905i = vVar.H() == 172;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        C1466a.i(this.f3902f);
        while (vVar.a() > 0) {
            int i10 = this.f3903g;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(vVar.a(), this.f3909m - this.f3904h);
                        this.f3902f.d(vVar, iMin);
                        int i11 = this.f3904h + iMin;
                        this.f3904h = i11;
                        if (i11 == this.f3909m) {
                            C1466a.g(this.f3910n != -9223372036854775807L);
                            this.f3902f.c(this.f3910n, 1, this.f3909m, 0, null);
                            this.f3910n += this.f3907k;
                            this.f3903g = 0;
                        }
                    }
                } else if (b(vVar, this.f3898b.e(), 16)) {
                    g();
                    this.f3898b.U(0);
                    this.f3902f.d(this.f3898b, 16);
                    this.f3903g = 2;
                }
            } else if (h(vVar)) {
                this.f3903g = 1;
                this.f3898b.e()[0] = -84;
                this.f3898b.e()[1] = (byte) (this.f3906j ? 65 : 64);
                this.f3904h = 2;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f3903g = 0;
        this.f3904h = 0;
        this.f3905i = false;
        this.f3906j = false;
        this.f3910n = -9223372036854775807L;
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f3901e = dVar.b();
        this.f3902f = rVar.s(dVar.c(), 1);
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f3910n = j10;
    }

    public C0899f(String str, int i10) {
        M0.u uVar = new M0.u(new byte[16]);
        this.f3897a = uVar;
        this.f3898b = new M0.v(uVar.f7467a);
        this.f3903g = 0;
        this.f3904h = 0;
        this.f3905i = false;
        this.f3906j = false;
        this.f3910n = -9223372036854775807L;
        this.f3899c = str;
        this.f3900d = i10;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
    }
}
