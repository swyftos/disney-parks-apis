package J1;

import M0.C1466a;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.O;

/* JADX INFO: compiled from: MpegAudioReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.v f4124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d1.F.a f4125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f4128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f4129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4136m;

    public t() {
        this(null, 0);
    }

    private void b(M0.v vVar) {
        byte[] bArrE = vVar.e();
        int iG = vVar.g();
        for (int iF = vVar.f(); iF < iG; iF++) {
            byte b10 = bArrE[iF];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f4133j && (b10 & 224) == 224;
            this.f4133j = z10;
            if (z11) {
                vVar.U(iF + 1);
                this.f4133j = false;
                this.f4124a.e()[1] = bArrE[iF];
                this.f4131h = 2;
                this.f4130g = 1;
                return;
            }
        }
        vVar.U(iG);
    }

    @RequiresNonNull({"output"})
    private void g(M0.v vVar) {
        int iMin = Math.min(vVar.a(), this.f4135l - this.f4131h);
        this.f4128e.d(vVar, iMin);
        int i10 = this.f4131h + iMin;
        this.f4131h = i10;
        if (i10 < this.f4135l) {
            return;
        }
        C1466a.g(this.f4136m != -9223372036854775807L);
        this.f4128e.c(this.f4136m, 1, this.f4135l, 0, null);
        this.f4136m += this.f4134k;
        this.f4131h = 0;
        this.f4130g = 0;
    }

    @RequiresNonNull({"output"})
    private void h(M0.v vVar) {
        int iMin = Math.min(vVar.a(), 4 - this.f4131h);
        vVar.l(this.f4124a.e(), this.f4131h, iMin);
        int i10 = this.f4131h + iMin;
        this.f4131h = i10;
        if (i10 < 4) {
            return;
        }
        this.f4124a.U(0);
        if (!this.f4125b.a(this.f4124a.q())) {
            this.f4131h = 0;
            this.f4130g = 1;
            return;
        }
        d1.F.a aVar = this.f4125b;
        this.f4135l = aVar.f32496c;
        if (!this.f4132i) {
            this.f4134k = (((long) aVar.f32500g) * 1000000) / ((long) aVar.f32497d);
            this.f4128e.f(new J0.r.b().a0(this.f4129f).o0(this.f4125b.f32495b).f0(4096).N(this.f4125b.f32498e).p0(this.f4125b.f32497d).e0(this.f4126c).m0(this.f4127d).K());
            this.f4132i = true;
        }
        this.f4124a.U(0);
        this.f4128e.d(this.f4124a, 4);
        this.f4130g = 2;
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        C1466a.i(this.f4128e);
        while (vVar.a() > 0) {
            int i10 = this.f4130g;
            if (i10 == 0) {
                b(vVar);
            } else if (i10 == 1) {
                h(vVar);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                g(vVar);
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f4130g = 0;
        this.f4131h = 0;
        this.f4133j = false;
        this.f4136m = -9223372036854775807L;
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f4129f = dVar.b();
        this.f4128e = rVar.s(dVar.c(), 1);
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f4136m = j10;
    }

    public t(String str, int i10) {
        this.f4130g = 0;
        M0.v vVar = new M0.v(4);
        this.f4124a = vVar;
        vVar.e()[0] = -1;
        this.f4125b = new d1.F.a();
        this.f4136m = -9223372036854775807L;
        this.f4126c = str;
        this.f4127d = i10;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
    }
}
