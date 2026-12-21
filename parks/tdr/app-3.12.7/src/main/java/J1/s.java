package J1;

import M0.C1466a;
import androidx.media3.common.ParserException;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3266a;
import p042d1.O;

/* JADX INFO: compiled from: LatmReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0.v f4104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M0.u f4105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f4106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f4107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J0.r f4108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f4114m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f4115n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4116o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4117p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f4118q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f4119r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4120s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f4121t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4122u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f4123v;

    public s(String str, int i10) {
        this.f4102a = str;
        this.f4103b = i10;
        M0.v vVar = new M0.v(1024);
        this.f4104c = vVar;
        this.f4105d = new M0.u(vVar.e());
        this.f4113l = -9223372036854775807L;
    }

    private static long b(M0.u uVar) {
        return uVar.h((uVar.h(2) + 1) * 8);
    }

    @RequiresNonNull({"output"})
    private void g(M0.u uVar) throws ParserException {
        if (!uVar.g()) {
            this.f4114m = true;
            l(uVar);
        } else if (!this.f4114m) {
            return;
        }
        if (this.f4115n != 0) {
            throw ParserException.a(null, null);
        }
        if (this.f4116o != 0) {
            throw ParserException.a(null, null);
        }
        k(uVar, j(uVar));
        if (this.f4118q) {
            uVar.r((int) this.f4119r);
        }
    }

    private int h(M0.u uVar) throws ParserException {
        int iB = uVar.b();
        C3266a.b bVarD = C3266a.d(uVar, true);
        this.f4123v = bVarD.f32554c;
        this.f4120s = bVarD.f32552a;
        this.f4122u = bVarD.f32553b;
        return iB - uVar.b();
    }

    private void i(M0.u uVar) {
        int iH = uVar.h(3);
        this.f4117p = iH;
        if (iH == 0) {
            uVar.r(8);
            return;
        }
        if (iH == 1) {
            uVar.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            uVar.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            uVar.r(1);
        }
    }

    private int j(M0.u uVar) throws ParserException {
        int iH;
        if (this.f4117p != 0) {
            throw ParserException.a(null, null);
        }
        int i10 = 0;
        do {
            iH = uVar.h(8);
            i10 += iH;
        } while (iH == 255);
        return i10;
    }

    @RequiresNonNull({"output"})
    private void k(M0.u uVar, int i10) {
        int iE = uVar.e();
        if ((iE & 7) == 0) {
            this.f4104c.U(iE >> 3);
        } else {
            uVar.i(this.f4104c.e(), 0, i10 * 8);
            this.f4104c.U(0);
        }
        this.f4106e.d(this.f4104c, i10);
        C1466a.g(this.f4113l != -9223372036854775807L);
        this.f4106e.c(this.f4113l, 1, i10, 0, null);
        this.f4113l += this.f4121t;
    }

    @RequiresNonNull({"output"})
    private void l(M0.u uVar) throws ParserException {
        boolean zG;
        int iH = uVar.h(1);
        int iH2 = iH == 1 ? uVar.h(1) : 0;
        this.f4115n = iH2;
        if (iH2 != 0) {
            throw ParserException.a(null, null);
        }
        if (iH == 1) {
            b(uVar);
        }
        if (!uVar.g()) {
            throw ParserException.a(null, null);
        }
        this.f4116o = uVar.h(6);
        int iH3 = uVar.h(4);
        int iH4 = uVar.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw ParserException.a(null, null);
        }
        if (iH == 0) {
            int iE = uVar.e();
            int iH5 = h(uVar);
            uVar.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            uVar.i(bArr, 0, iH5);
            J0.r rVarK = new J0.r.b().a0(this.f4107f).o0("audio/mp4a-latm").O(this.f4123v).N(this.f4122u).p0(this.f4120s).b0(Collections.singletonList(bArr)).e0(this.f4102a).m0(this.f4103b).K();
            if (!rVarK.equals(this.f4108g)) {
                this.f4108g = rVarK;
                this.f4121t = 1024000000 / ((long) rVarK.f3440C);
                this.f4106e.f(rVarK);
            }
        } else {
            uVar.r(((int) b(uVar)) - h(uVar));
        }
        i(uVar);
        boolean zG2 = uVar.g();
        this.f4118q = zG2;
        this.f4119r = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f4119r = b(uVar);
            } else {
                do {
                    zG = uVar.g();
                    this.f4119r = (this.f4119r << 8) + ((long) uVar.h(8));
                } while (zG);
            }
        }
        if (uVar.g()) {
            uVar.r(8);
        }
    }

    private void m(int i10) {
        this.f4104c.Q(i10);
        this.f4105d.n(this.f4104c.e());
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) throws ParserException {
        C1466a.i(this.f4106e);
        while (vVar.a() > 0) {
            int i10 = this.f4109h;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iH = vVar.H();
                    if ((iH & 224) == 224) {
                        this.f4112k = iH;
                        this.f4109h = 2;
                    } else if (iH != 86) {
                        this.f4109h = 0;
                    }
                } else if (i10 == 2) {
                    int iH2 = ((this.f4112k & (-225)) << 8) | vVar.H();
                    this.f4111j = iH2;
                    if (iH2 > this.f4104c.e().length) {
                        m(this.f4111j);
                    }
                    this.f4110i = 0;
                    this.f4109h = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(vVar.a(), this.f4111j - this.f4110i);
                    vVar.l(this.f4105d.f7467a, this.f4110i, iMin);
                    int i11 = this.f4110i + iMin;
                    this.f4110i = i11;
                    if (i11 == this.f4111j) {
                        this.f4105d.p(0);
                        g(this.f4105d);
                        this.f4109h = 0;
                    }
                }
            } else if (vVar.H() == 86) {
                this.f4109h = 1;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f4109h = 0;
        this.f4113l = -9223372036854775807L;
        this.f4114m = false;
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f4106e = rVar.s(dVar.c(), 1);
        this.f4107f = dVar.b();
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f4113l = j10;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
    }
}
