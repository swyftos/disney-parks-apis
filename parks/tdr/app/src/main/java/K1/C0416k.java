package K1;

import N0.C0574a;
import androidx.media3.common.ParserException;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C1160o;
import p023e1.O;

/* JADX INFO: renamed from: K1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DtsReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0416k implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.v f2394a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f2399f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f2403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private K0.r f2404k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2405l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2406m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2400g = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f2409p = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f2395b = new AtomicInteger();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2407n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2408o = -1;

    public C0416k(String str, int i5, int i6) {
        this.f2394a = new N0.v(new byte[i6]);
        this.f2396c = str;
        this.f2397d = i5;
    }

    private boolean a(N0.v vVar, byte[] bArr, int i5) {
        int iMin = Math.min(vVar.a(), i5 - this.f2401h);
        vVar.l(bArr, this.f2401h, iMin);
        int i6 = this.f2401h + iMin;
        this.f2401h = i6;
        return i6 == i5;
    }

    @RequiresNonNull({"output"})
    private void g() {
        byte[] bArrE = this.f2394a.e();
        if (this.f2404k == null) {
            K0.r rVarH = C1160o.h(bArrE, this.f2398e, this.f2396c, this.f2397d, null);
            this.f2404k = rVarH;
            this.f2399f.a(rVarH);
        }
        this.f2405l = C1160o.b(bArrE);
        this.f2403j = y5.f.d(N0.G.T0(C1160o.g(bArrE), this.f2404k.f1885C));
    }

    @RequiresNonNull({"output"})
    private void h() throws ParserException {
        C1160o.b bVarI = C1160o.i(this.f2394a.e());
        k(bVarI);
        this.f2405l = bVarI.f17160d;
        long j5 = bVarI.f17161e;
        if (j5 == -9223372036854775807L) {
            j5 = 0;
        }
        this.f2403j = j5;
    }

    @RequiresNonNull({"output"})
    private void i() throws ParserException {
        C1160o.b bVarK = C1160o.k(this.f2394a.e(), this.f2395b);
        if (this.f2406m == 3) {
            k(bVarK);
        }
        this.f2405l = bVarK.f17160d;
        long j5 = bVarK.f17161e;
        if (j5 == -9223372036854775807L) {
            j5 = 0;
        }
        this.f2403j = j5;
    }

    private boolean j(N0.v vVar) {
        while (vVar.a() > 0) {
            int i5 = this.f2402i << 8;
            this.f2402i = i5;
            int iH = i5 | vVar.H();
            this.f2402i = iH;
            int iC = C1160o.c(iH);
            this.f2406m = iC;
            if (iC != 0) {
                byte[] bArrE = this.f2394a.e();
                int i6 = this.f2402i;
                bArrE[0] = (byte) ((i6 >> 24) & 255);
                bArrE[1] = (byte) ((i6 >> 16) & 255);
                bArrE[2] = (byte) ((i6 >> 8) & 255);
                bArrE[3] = (byte) (i6 & 255);
                this.f2401h = 4;
                this.f2402i = 0;
                return true;
            }
        }
        return false;
    }

    @RequiresNonNull({"output"})
    private void k(C1160o.b bVar) {
        int i5;
        int i6 = bVar.f17158b;
        if (i6 == -2147483647 || (i5 = bVar.f17159c) == -1) {
            return;
        }
        K0.r rVar = this.f2404k;
        if (rVar != null && i5 == rVar.f1884B && i6 == rVar.f1885C && N0.G.c(bVar.f17157a, rVar.f1908n)) {
            return;
        }
        K0.r rVar2 = this.f2404k;
        K0.r rVarK = (rVar2 == null ? new K0.r.b() : rVar2.a()).a0(this.f2398e).o0(bVar.f17157a).N(bVar.f17159c).p0(bVar.f17158b).e0(this.f2396c).m0(this.f2397d).K();
        this.f2404k = rVarK;
        this.f2399f.a(rVarK);
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2400g = 0;
        this.f2401h = 0;
        this.f2402i = 0;
        this.f2409p = -9223372036854775807L;
        this.f2395b.set(0);
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) throws ParserException {
        C0574a.i(this.f2399f);
        while (vVar.a() > 0) {
            switch (this.f2400g) {
                case 0:
                    if (j(vVar)) {
                        int i5 = this.f2406m;
                        if (i5 == 3 || i5 == 4) {
                            this.f2400g = 4;
                        } else if (i5 != 1) {
                            this.f2400g = 2;
                        } else {
                            this.f2400g = 1;
                        }
                    }
                    break;
                case 1:
                    if (a(vVar, this.f2394a.e(), 18)) {
                        g();
                        this.f2394a.U(0);
                        this.f2399f.e(this.f2394a, 18);
                        this.f2400g = 6;
                    }
                    break;
                case 2:
                    if (a(vVar, this.f2394a.e(), 7)) {
                        this.f2407n = C1160o.j(this.f2394a.e());
                        this.f2400g = 3;
                    }
                    break;
                case 3:
                    if (a(vVar, this.f2394a.e(), this.f2407n)) {
                        h();
                        this.f2394a.U(0);
                        this.f2399f.e(this.f2394a, this.f2407n);
                        this.f2400g = 6;
                    }
                    break;
                case 4:
                    if (a(vVar, this.f2394a.e(), 6)) {
                        int iL = C1160o.l(this.f2394a.e());
                        this.f2408o = iL;
                        int i6 = this.f2401h;
                        if (i6 > iL) {
                            int i7 = i6 - iL;
                            this.f2401h = i6 - i7;
                            vVar.U(vVar.f() - i7);
                        }
                        this.f2400g = 5;
                    }
                    break;
                case 5:
                    if (a(vVar, this.f2394a.e(), this.f2408o)) {
                        i();
                        this.f2394a.U(0);
                        this.f2399f.e(this.f2394a, this.f2408o);
                        this.f2400g = 6;
                    }
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    int iMin = Math.min(vVar.a(), this.f2405l - this.f2401h);
                    this.f2399f.e(vVar, iMin);
                    int i8 = this.f2401h + iMin;
                    this.f2401h = i8;
                    if (i8 == this.f2405l) {
                        C0574a.g(this.f2409p != -9223372036854775807L);
                        this.f2399f.b(this.f2409p, this.f2406m == 4 ? 0 : 1, this.f2405l, 0, null);
                        this.f2409p += this.f2403j;
                        this.f2400g = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2398e = dVar.b();
        this.f2399f = rVar.s(dVar.c(), 1);
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2409p = j5;
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
    }
}
