package J1;

import M0.C1466a;
import androidx.media3.common.ParserException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.O;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: MpeghReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u implements InterfaceC0906m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f4141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f4142f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4145i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4148l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f4150n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4151o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4155s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4157u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4140d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.v f4137a = new M0.v(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.u f4138b = new M0.u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0.v f4139c = new M0.v();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private v.b f4152p = new v.b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4153q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4154r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f4156t = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4146j = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f4149m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f4143g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f4144h = -9.223372036854776E18d;

    private void b(M0.v vVar, M0.v vVar2, boolean z10) {
        int iF = vVar.f();
        int iMin = Math.min(vVar.a(), vVar2.a());
        vVar.l(vVar2.e(), vVar2.f(), iMin);
        vVar2.V(iMin);
        if (z10) {
            vVar.U(iF);
        }
    }

    @RequiresNonNull({"output"})
    private void g() {
        int i10;
        if (this.f4157u) {
            this.f4146j = false;
            i10 = 1;
        } else {
            i10 = 0;
        }
        double d10 = (((double) (this.f4154r - this.f4155s)) * 1000000.0d) / ((double) this.f4153q);
        long jRound = Math.round(this.f4143g);
        if (this.f4145i) {
            this.f4145i = false;
            this.f4143g = this.f4144h;
        } else {
            this.f4143g += d10;
        }
        this.f4142f.c(jRound, i10, this.f4151o, 0, null);
        this.f4157u = false;
        this.f4155s = 0;
        this.f4151o = 0;
    }

    @RequiresNonNull({"output"})
    private void h(M0.u uVar) throws ParserException {
        v.c cVarH = v.h(uVar);
        this.f4153q = cVarH.f4162b;
        this.f4154r = cVarH.f4163c;
        long j10 = this.f4156t;
        long j11 = this.f4152p.f4159b;
        if (j10 != j11) {
            this.f4156t = j11;
            String str = "mhm1";
            if (cVarH.f4161a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(cVarH.f4161a));
            }
            byte[] bArr = cVarH.f4164d;
            this.f4142f.f(new J0.r.b().a0(this.f4141e).o0("audio/mhm1").p0(this.f4153q).O(str).b0((bArr == null || bArr.length <= 0) ? null : AbstractC5173t.D(M0.G.f7404f, bArr)).K());
        }
        this.f4157u = true;
    }

    private boolean i() throws ParserException {
        int iG = this.f4137a.g();
        this.f4138b.o(this.f4137a.e(), iG);
        boolean zG = v.g(this.f4138b, this.f4152p);
        if (zG) {
            this.f4150n = 0;
            this.f4151o += this.f4152p.f4160c + iG;
        }
        return zG;
    }

    private boolean j(int i10) {
        return i10 == 1 || i10 == 17;
    }

    private boolean k(M0.v vVar) {
        int i10 = this.f4147k;
        if ((i10 & 2) == 0) {
            vVar.U(vVar.g());
            return false;
        }
        if ((i10 & 4) != 0) {
            return true;
        }
        while (vVar.a() > 0) {
            int i11 = this.f4148l << 8;
            this.f4148l = i11;
            int iH = i11 | vVar.H();
            this.f4148l = iH;
            if (v.e(iH)) {
                vVar.U(vVar.f() - 3);
                this.f4148l = 0;
                return true;
            }
        }
        return false;
    }

    @RequiresNonNull({"output"})
    private void l(M0.v vVar) {
        int iMin = Math.min(vVar.a(), this.f4152p.f4160c - this.f4150n);
        this.f4142f.d(vVar, iMin);
        this.f4150n += iMin;
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) throws ParserException {
        C1466a.i(this.f4142f);
        while (vVar.a() > 0) {
            int i10 = this.f4140d;
            if (i10 != 0) {
                if (i10 == 1) {
                    b(vVar, this.f4137a, false);
                    if (this.f4137a.a() != 0) {
                        this.f4149m = false;
                    } else if (i()) {
                        this.f4137a.U(0);
                        O o10 = this.f4142f;
                        M0.v vVar2 = this.f4137a;
                        o10.d(vVar2, vVar2.g());
                        this.f4137a.Q(2);
                        this.f4139c.Q(this.f4152p.f4160c);
                        this.f4149m = true;
                        this.f4140d = 2;
                    } else if (this.f4137a.g() < 15) {
                        M0.v vVar3 = this.f4137a;
                        vVar3.T(vVar3.g() + 1);
                        this.f4149m = false;
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.f4152p.f4158a)) {
                        b(vVar, this.f4139c, true);
                    }
                    l(vVar);
                    int i11 = this.f4150n;
                    v.b bVar = this.f4152p;
                    if (i11 == bVar.f4160c) {
                        int i12 = bVar.f4158a;
                        if (i12 == 1) {
                            h(new M0.u(this.f4139c.e()));
                        } else if (i12 == 17) {
                            this.f4155s = v.f(new M0.u(this.f4139c.e()));
                        } else if (i12 == 2) {
                            g();
                        }
                        this.f4140d = 1;
                    }
                }
            } else if (k(vVar)) {
                this.f4140d = 1;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f4140d = 0;
        this.f4148l = 0;
        this.f4137a.Q(2);
        this.f4150n = 0;
        this.f4151o = 0;
        this.f4153q = -2147483647;
        this.f4154r = -1;
        this.f4155s = 0;
        this.f4156t = -1L;
        this.f4157u = false;
        this.f4145i = false;
        this.f4149m = true;
        this.f4146j = true;
        this.f4143g = -9.223372036854776E18d;
        this.f4144h = -9.223372036854776E18d;
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f4141e = dVar.b();
        this.f4142f = rVar.s(dVar.c(), 1);
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f4147k = i10;
        if (!this.f4146j && (this.f4151o != 0 || !this.f4149m)) {
            this.f4145i = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f4145i) {
                this.f4144h = j10;
            } else {
                this.f4143g = j10;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
    }
}
