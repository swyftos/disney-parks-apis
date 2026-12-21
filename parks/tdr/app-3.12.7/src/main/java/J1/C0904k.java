package J1;

import M0.C1466a;
import androidx.media3.common.ParserException;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3280o;
import p042d1.O;

/* JADX INFO: renamed from: J1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DtsReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0904k implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.v f3949a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f3954f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f3958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J0.r f3959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3961m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3955g = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f3964p = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f3950b = new AtomicInteger();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3962n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3963o = -1;

    public C0904k(String str, int i10, int i11) {
        this.f3949a = new M0.v(new byte[i11]);
        this.f3951c = str;
        this.f3952d = i10;
    }

    private boolean b(M0.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.a(), i10 - this.f3956h);
        vVar.l(bArr, this.f3956h, iMin);
        int i11 = this.f3956h + iMin;
        this.f3956h = i11;
        return i11 == i10;
    }

    @RequiresNonNull({"output"})
    private void g() {
        byte[] bArrE = this.f3949a.e();
        if (this.f3959k == null) {
            J0.r rVarH = C3280o.h(bArrE, this.f3953e, this.f3951c, this.f3952d, null);
            this.f3959k = rVarH;
            this.f3954f.f(rVarH);
        }
        this.f3960l = C3280o.b(bArrE);
        this.f3958j = p306x5.f.d(M0.G.T0(C3280o.g(bArrE), this.f3959k.f3440C));
    }

    @RequiresNonNull({"output"})
    private void h() throws ParserException {
        C3280o.b bVarI = C3280o.i(this.f3949a.e());
        k(bVarI);
        this.f3960l = bVarI.f32667d;
        long j10 = bVarI.f32668e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f3958j = j10;
    }

    @RequiresNonNull({"output"})
    private void i() throws ParserException {
        C3280o.b bVarK = C3280o.k(this.f3949a.e(), this.f3950b);
        if (this.f3961m == 3) {
            k(bVarK);
        }
        this.f3960l = bVarK.f32667d;
        long j10 = bVarK.f32668e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f3958j = j10;
    }

    private boolean j(M0.v vVar) {
        while (vVar.a() > 0) {
            int i10 = this.f3957i << 8;
            this.f3957i = i10;
            int iH = i10 | vVar.H();
            this.f3957i = iH;
            int iC = C3280o.c(iH);
            this.f3961m = iC;
            if (iC != 0) {
                byte[] bArrE = this.f3949a.e();
                int i11 = this.f3957i;
                bArrE[0] = (byte) ((i11 >> 24) & 255);
                bArrE[1] = (byte) ((i11 >> 16) & 255);
                bArrE[2] = (byte) ((i11 >> 8) & 255);
                bArrE[3] = (byte) (i11 & 255);
                this.f3956h = 4;
                this.f3957i = 0;
                return true;
            }
        }
        return false;
    }

    @RequiresNonNull({"output"})
    private void k(C3280o.b bVar) {
        int i10;
        int i11 = bVar.f32665b;
        if (i11 == -2147483647 || (i10 = bVar.f32666c) == -1) {
            return;
        }
        J0.r rVar = this.f3959k;
        if (rVar != null && i10 == rVar.f3439B && i11 == rVar.f3440C && M0.G.c(bVar.f32664a, rVar.f3463n)) {
            return;
        }
        J0.r rVar2 = this.f3959k;
        J0.r rVarK = (rVar2 == null ? new J0.r.b() : rVar2.a()).a0(this.f3953e).o0(bVar.f32664a).N(bVar.f32666c).p0(bVar.f32665b).e0(this.f3951c).m0(this.f3952d).K();
        this.f3959k = rVarK;
        this.f3954f.f(rVarK);
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) throws ParserException {
        C1466a.i(this.f3954f);
        while (vVar.a() > 0) {
            switch (this.f3955g) {
                case 0:
                    if (j(vVar)) {
                        int i10 = this.f3961m;
                        if (i10 == 3 || i10 == 4) {
                            this.f3955g = 4;
                        } else if (i10 != 1) {
                            this.f3955g = 2;
                        } else {
                            this.f3955g = 1;
                        }
                    }
                    break;
                case 1:
                    if (b(vVar, this.f3949a.e(), 18)) {
                        g();
                        this.f3949a.U(0);
                        this.f3954f.d(this.f3949a, 18);
                        this.f3955g = 6;
                    }
                    break;
                case 2:
                    if (b(vVar, this.f3949a.e(), 7)) {
                        this.f3962n = C3280o.j(this.f3949a.e());
                        this.f3955g = 3;
                    }
                    break;
                case 3:
                    if (b(vVar, this.f3949a.e(), this.f3962n)) {
                        h();
                        this.f3949a.U(0);
                        this.f3954f.d(this.f3949a, this.f3962n);
                        this.f3955g = 6;
                    }
                    break;
                case 4:
                    if (b(vVar, this.f3949a.e(), 6)) {
                        int iL = C3280o.l(this.f3949a.e());
                        this.f3963o = iL;
                        int i11 = this.f3956h;
                        if (i11 > iL) {
                            int i12 = i11 - iL;
                            this.f3956h = i11 - i12;
                            vVar.U(vVar.f() - i12);
                        }
                        this.f3955g = 5;
                    }
                    break;
                case 5:
                    if (b(vVar, this.f3949a.e(), this.f3963o)) {
                        i();
                        this.f3949a.U(0);
                        this.f3954f.d(this.f3949a, this.f3963o);
                        this.f3955g = 6;
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    int iMin = Math.min(vVar.a(), this.f3960l - this.f3956h);
                    this.f3954f.d(vVar, iMin);
                    int i13 = this.f3956h + iMin;
                    this.f3956h = i13;
                    if (i13 == this.f3960l) {
                        C1466a.g(this.f3964p != -9223372036854775807L);
                        this.f3954f.c(this.f3964p, this.f3961m == 4 ? 0 : 1, this.f3960l, 0, null);
                        this.f3964p += this.f3958j;
                        this.f3955g = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f3955g = 0;
        this.f3956h = 0;
        this.f3957i = 0;
        this.f3964p = -9223372036854775807L;
        this.f3950b.set(0);
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f3953e = dVar.b();
        this.f3954f = rVar.s(dVar.c(), 1);
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f3964p = j10;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
    }
}
