package K1;

import N0.C0574a;
import androidx.media3.common.ParserException;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C1146a;
import p023e1.O;

/* JADX INFO: compiled from: LatmReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0.v f2549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final N0.u f2550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f2551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private K0.r f2553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f2558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f2564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f2566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f2568v;

    public s(String str, int i5) {
        this.f2547a = str;
        this.f2548b = i5;
        N0.v vVar = new N0.v(1024);
        this.f2549c = vVar;
        this.f2550d = new N0.u(vVar.e());
        this.f2558l = -9223372036854775807L;
    }

    private static long a(N0.u uVar) {
        return uVar.h((uVar.h(2) + 1) * 8);
    }

    @RequiresNonNull({"output"})
    private void g(N0.u uVar) throws ParserException {
        if (!uVar.g()) {
            this.f2559m = true;
            l(uVar);
        } else if (!this.f2559m) {
            return;
        }
        if (this.f2560n != 0) {
            throw ParserException.a(null, null);
        }
        if (this.f2561o != 0) {
            throw ParserException.a(null, null);
        }
        k(uVar, j(uVar));
        if (this.f2563q) {
            uVar.r((int) this.f2564r);
        }
    }

    private int h(N0.u uVar) throws ParserException {
        int iB = uVar.b();
        C1146a.b bVarD = C1146a.d(uVar, true);
        this.f2568v = bVarD.f17047c;
        this.f2565s = bVarD.f17045a;
        this.f2567u = bVarD.f17046b;
        return iB - uVar.b();
    }

    private void i(N0.u uVar) {
        int iH = uVar.h(3);
        this.f2562p = iH;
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

    private int j(N0.u uVar) throws ParserException {
        int iH;
        if (this.f2562p != 0) {
            throw ParserException.a(null, null);
        }
        int i5 = 0;
        do {
            iH = uVar.h(8);
            i5 += iH;
        } while (iH == 255);
        return i5;
    }

    @RequiresNonNull({"output"})
    private void k(N0.u uVar, int i5) {
        int iE = uVar.e();
        if ((iE & 7) == 0) {
            this.f2549c.U(iE >> 3);
        } else {
            uVar.i(this.f2549c.e(), 0, i5 * 8);
            this.f2549c.U(0);
        }
        this.f2551e.e(this.f2549c, i5);
        C0574a.g(this.f2558l != -9223372036854775807L);
        this.f2551e.b(this.f2558l, 1, i5, 0, null);
        this.f2558l += this.f2566t;
    }

    @RequiresNonNull({"output"})
    private void l(N0.u uVar) throws ParserException {
        boolean zG;
        int iH = uVar.h(1);
        int iH2 = iH == 1 ? uVar.h(1) : 0;
        this.f2560n = iH2;
        if (iH2 != 0) {
            throw ParserException.a(null, null);
        }
        if (iH == 1) {
            a(uVar);
        }
        if (!uVar.g()) {
            throw ParserException.a(null, null);
        }
        this.f2561o = uVar.h(6);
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
            K0.r rVarK = new K0.r.b().a0(this.f2552f).o0("audio/mp4a-latm").O(this.f2568v).N(this.f2567u).p0(this.f2565s).b0(Collections.singletonList(bArr)).e0(this.f2547a).m0(this.f2548b).K();
            if (!rVarK.equals(this.f2553g)) {
                this.f2553g = rVarK;
                this.f2566t = 1024000000 / ((long) rVarK.f1885C);
                this.f2551e.a(rVarK);
            }
        } else {
            uVar.r(((int) a(uVar)) - h(uVar));
        }
        i(uVar);
        boolean zG2 = uVar.g();
        this.f2563q = zG2;
        this.f2564r = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f2564r = a(uVar);
            } else {
                do {
                    zG = uVar.g();
                    this.f2564r = (this.f2564r << 8) + ((long) uVar.h(8));
                } while (zG);
            }
        }
        if (uVar.g()) {
            uVar.r(8);
        }
    }

    private void m(int i5) {
        this.f2549c.Q(i5);
        this.f2550d.n(this.f2549c.e());
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2554h = 0;
        this.f2558l = -9223372036854775807L;
        this.f2559m = false;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) throws ParserException {
        C0574a.i(this.f2551e);
        while (vVar.a() > 0) {
            int i5 = this.f2554h;
            if (i5 != 0) {
                if (i5 == 1) {
                    int iH = vVar.H();
                    if ((iH & 224) == 224) {
                        this.f2557k = iH;
                        this.f2554h = 2;
                    } else if (iH != 86) {
                        this.f2554h = 0;
                    }
                } else if (i5 == 2) {
                    int iH2 = ((this.f2557k & (-225)) << 8) | vVar.H();
                    this.f2556j = iH2;
                    if (iH2 > this.f2549c.e().length) {
                        m(this.f2556j);
                    }
                    this.f2555i = 0;
                    this.f2554h = 3;
                } else {
                    if (i5 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(vVar.a(), this.f2556j - this.f2555i);
                    vVar.l(this.f2550d.f3120a, this.f2555i, iMin);
                    int i6 = this.f2555i + iMin;
                    this.f2555i = i6;
                    if (i6 == this.f2556j) {
                        this.f2550d.p(0);
                        g(this.f2550d);
                        this.f2554h = 0;
                    }
                }
            } else if (vVar.H() == 86) {
                this.f2554h = 1;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2551e = rVar.s(dVar.c(), 1);
        this.f2552f = dVar.b();
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2558l = j5;
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
    }
}
