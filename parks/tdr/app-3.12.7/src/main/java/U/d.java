package U;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f11476r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f11477s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f11478t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f11479u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f11480v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f11481w = 1000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f11482x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f11483y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f11487d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    U.b[] f11490g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final c f11497n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f11500q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11484a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11485b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, i> f11486c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11488e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11489f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11491h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11492i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f11493j = new boolean[32];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f11494k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f11495l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11496m = 32;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i[] f11498o = new i[f11481w];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11499p = 0;

    /* JADX INFO: compiled from: LinearSystem.java */
    interface a {
        i a(d dVar, boolean[] zArr);

        void b(i iVar);

        void c(a aVar);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: LinearSystem.java */
    class b extends U.b {
        public b(c cVar) {
            this.f11470e = new j(this, cVar);
        }
    }

    public d() {
        this.f11490g = null;
        this.f11490g = new U.b[32];
        C();
        c cVar = new c();
        this.f11497n = cVar;
        this.f11487d = new h(cVar);
        if (f11480v) {
            this.f11500q = new b(cVar);
        } else {
            this.f11500q = new U.b(cVar);
        }
    }

    private final int B(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f11494k; i10++) {
            this.f11493j[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f11494k * 2) {
                if (aVar.getKey() != null) {
                    this.f11493j[aVar.getKey().f11517c] = true;
                }
                i iVarA = aVar.a(this, this.f11493j);
                if (iVarA != null) {
                    boolean[] zArr = this.f11493j;
                    int i12 = iVarA.f11517c;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (iVarA != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f11495l; i14++) {
                        U.b bVar = this.f11490g[i14];
                        if (bVar.f11466a.f11524j != i.a.UNRESTRICTED && !bVar.f11471f && bVar.t(iVarA)) {
                            float fE = bVar.f11470e.e(iVarA);
                            if (fE < 0.0f) {
                                float f11 = (-bVar.f11467b) / fE;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        U.b bVar2 = this.f11490g[i13];
                        bVar2.f11466a.f11518d = -1;
                        bVar2.x(iVarA);
                        i iVar = bVar2.f11466a;
                        iVar.f11518d = i13;
                        iVar.m(this, bVar2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    private void C() {
        int i10 = 0;
        if (f11480v) {
            while (i10 < this.f11495l) {
                U.b bVar = this.f11490g[i10];
                if (bVar != null) {
                    this.f11497n.f11472a.a(bVar);
                }
                this.f11490g[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f11495l) {
            U.b bVar2 = this.f11490g[i10];
            if (bVar2 != null) {
                this.f11497n.f11473b.a(bVar2);
            }
            this.f11490g[i10] = null;
            i10++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarB = this.f11497n.f11474c.b();
        if (iVarB == null) {
            iVarB = new i(aVar, str);
            iVarB.l(aVar, str);
        } else {
            iVarB.j();
            iVarB.l(aVar, str);
        }
        int i10 = this.f11499p;
        int i11 = f11481w;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f11481w = i12;
            this.f11498o = (i[]) Arrays.copyOf(this.f11498o, i12);
        }
        i[] iVarArr = this.f11498o;
        int i13 = this.f11499p;
        this.f11499p = i13 + 1;
        iVarArr[i13] = iVarB;
        return iVarB;
    }

    private final void l(U.b bVar) {
        int i10;
        if (f11478t && bVar.f11471f) {
            bVar.f11466a.k(this, bVar.f11467b);
        } else {
            U.b[] bVarArr = this.f11490g;
            int i11 = this.f11495l;
            bVarArr[i11] = bVar;
            i iVar = bVar.f11466a;
            iVar.f11518d = i11;
            this.f11495l = i11 + 1;
            iVar.m(this, bVar);
        }
        if (f11478t && this.f11484a) {
            int i12 = 0;
            while (i12 < this.f11495l) {
                if (this.f11490g[i12] == null) {
                    System.out.println("WTF");
                }
                U.b bVar2 = this.f11490g[i12];
                if (bVar2 != null && bVar2.f11471f) {
                    bVar2.f11466a.k(this, bVar2.f11467b);
                    if (f11480v) {
                        this.f11497n.f11472a.a(bVar2);
                    } else {
                        this.f11497n.f11473b.a(bVar2);
                    }
                    this.f11490g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f11495l;
                        if (i13 >= i10) {
                            break;
                        }
                        U.b[] bVarArr2 = this.f11490g;
                        int i15 = i13 - 1;
                        U.b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        i iVar2 = bVar3.f11466a;
                        if (iVar2.f11518d == i13) {
                            iVar2.f11518d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f11490g[i14] = null;
                    }
                    this.f11495l = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f11484a = false;
        }
    }

    private void n() {
        for (int i10 = 0; i10 < this.f11495l; i10++) {
            U.b bVar = this.f11490g[i10];
            bVar.f11466a.f11520f = bVar.f11467b;
        }
    }

    public static U.b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) throws Exception {
        float f10;
        for (int i10 = 0; i10 < this.f11495l; i10++) {
            U.b bVar = this.f11490g[i10];
            if (bVar.f11466a.f11524j != i.a.UNRESTRICTED) {
                float f11 = 0.0f;
                if (bVar.f11467b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f12 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f11495l) {
                                break;
                            }
                            U.b bVar2 = this.f11490g[i12];
                            if (bVar2.f11466a.f11524j == i.a.UNRESTRICTED || bVar2.f11471f || bVar2.f11467b >= f11) {
                                f10 = f11;
                            } else if (f11479u) {
                                int iF = bVar2.f11470e.f();
                                int i16 = 0;
                                while (i16 < iF) {
                                    i iVarB = bVar2.f11470e.b(i16);
                                    float fE = bVar2.f11470e.e(iVarB);
                                    if (fE > f11) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f13 = iVarB.f11522h[i17] / fE;
                                            if ((f13 < f12 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = iVarB.f11517c;
                                                i13 = i12;
                                                f12 = f13;
                                            }
                                        }
                                    }
                                    i16++;
                                    f11 = f11;
                                }
                                f10 = f11;
                            } else {
                                f10 = f11;
                                for (int i18 = 1; i18 < this.f11494k; i18++) {
                                    i iVar = this.f11497n.f11475d[i18];
                                    float fE2 = bVar2.f11470e.e(iVar);
                                    if (fE2 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f14 = iVar.f11522h[i19] / fE2;
                                            if ((f14 < f12 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                i13 = i12;
                                                i14 = i18;
                                                f12 = f14;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f11 = f10;
                        }
                        float f15 = f11;
                        if (i13 != -1) {
                            U.b bVar3 = this.f11490g[i13];
                            bVar3.f11466a.f11518d = -1;
                            bVar3.x(this.f11497n.f11475d[i14]);
                            i iVar2 = bVar3.f11466a;
                            iVar2.f11518d = i13;
                            iVar2.m(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f11494k / 2) {
                            z10 = true;
                        }
                        f11 = f15;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i10 = this.f11488e * 2;
        this.f11488e = i10;
        this.f11490g = (U.b[]) Arrays.copyOf(this.f11490g, i10);
        c cVar = this.f11497n;
        cVar.f11475d = (i[]) Arrays.copyOf(cVar.f11475d, this.f11488e);
        int i11 = this.f11488e;
        this.f11493j = new boolean[i11];
        this.f11489f = i11;
        this.f11496m = i11;
    }

    void A(a aVar) throws Exception {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f11497n;
            i[] iVarArr = cVar.f11475d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.j();
            }
            i10++;
        }
        cVar.f11474c.c(this.f11498o, this.f11499p);
        this.f11499p = 0;
        Arrays.fill(this.f11497n.f11475d, (Object) null);
        HashMap<String, i> map = this.f11486c;
        if (map != null) {
            map.clear();
        }
        this.f11485b = 0;
        this.f11487d.clear();
        this.f11494k = 1;
        for (int i11 = 0; i11 < this.f11495l; i11++) {
            U.b bVar = this.f11490g[i11];
            if (bVar != null) {
                bVar.f11468c = false;
            }
        }
        C();
        this.f11495l = 0;
        if (f11480v) {
            this.f11500q = new b(this.f11497n);
        } else {
            this.f11500q = new U.b(this.f11497n);
        }
    }

    public void b(X.e eVar, X.e eVar2, float f10, int i10) {
        X.d.b bVar = X.d.b.LEFT;
        i iVarQ = q(eVar.m(bVar));
        X.d.b bVar2 = X.d.b.TOP;
        i iVarQ2 = q(eVar.m(bVar2));
        X.d.b bVar3 = X.d.b.RIGHT;
        i iVarQ3 = q(eVar.m(bVar3));
        X.d.b bVar4 = X.d.b.BOTTOM;
        i iVarQ4 = q(eVar.m(bVar4));
        i iVarQ5 = q(eVar2.m(bVar));
        i iVarQ6 = q(eVar2.m(bVar2));
        i iVarQ7 = q(eVar2.m(bVar3));
        i iVarQ8 = q(eVar2.m(bVar4));
        U.b bVarR = r();
        double d10 = f10;
        double d11 = i10;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d10) * d11));
        d(bVarR);
        U.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d10) * d11));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        U.b bVarR = r();
        bVarR.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            bVarR.d(this, i12);
        }
        d(bVarR);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    public void d(U.b bVar) {
        i iVarV;
        if (bVar == null) {
            return;
        }
        boolean z10 = true;
        if (this.f11495l + 1 >= this.f11496m || this.f11494k + 1 >= this.f11489f) {
            y();
        }
        boolean z11 = false;
        if (!bVar.f11471f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f11466a = iVarP;
                int i10 = this.f11495l;
                l(bVar);
                if (this.f11495l == i10 + 1) {
                    this.f11500q.c(bVar);
                    B(this.f11500q, true);
                    if (iVarP.f11518d == -1) {
                        if (bVar.f11466a == iVarP && (iVarV = bVar.v(iVarP)) != null) {
                            bVar.x(iVarV);
                        }
                        if (!bVar.f11471f) {
                            bVar.f11466a.m(this, bVar);
                        }
                        if (f11480v) {
                            this.f11497n.f11472a.a(bVar);
                        } else {
                            this.f11497n.f11473b.a(bVar);
                        }
                        this.f11495l--;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        l(bVar);
    }

    public U.b e(i iVar, i iVar2, int i10, int i11) {
        if (f11477s && i11 == 8 && iVar2.f11521g && iVar.f11518d == -1) {
            iVar.k(this, iVar2.f11520f + i10);
            return null;
        }
        U.b bVarR = r();
        bVarR.n(iVar, iVar2, i10);
        if (i11 != 8) {
            bVarR.d(this, i11);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i10) {
        if (f11477s && iVar.f11518d == -1) {
            float f10 = i10;
            iVar.k(this, f10);
            for (int i11 = 0; i11 < this.f11485b + 1; i11++) {
                i iVar2 = this.f11497n.f11475d[i11];
                if (iVar2 != null && iVar2.f11528n && iVar2.f11529o == iVar.f11517c) {
                    iVar2.k(this, iVar2.f11530p + f10);
                }
            }
            return;
        }
        int i12 = iVar.f11518d;
        if (i12 == -1) {
            U.b bVarR = r();
            bVarR.i(iVar, i10);
            d(bVarR);
            return;
        }
        U.b bVar = this.f11490g[i12];
        if (bVar.f11471f) {
            bVar.f11467b = i10;
            return;
        }
        if (bVar.f11470e.f() == 0) {
            bVar.f11471f = true;
            bVar.f11467b = i10;
        } else {
            U.b bVarR2 = r();
            bVarR2.m(iVar, i10);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f11519e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f11519e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f11470e.e(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f11519e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f11519e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f11470e.e(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        U.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            bVarR.d(this, i10);
        }
        d(bVarR);
    }

    void m(U.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public i o(int i10, String str) {
        if (this.f11494k + 1 >= this.f11489f) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i11 = this.f11485b + 1;
        this.f11485b = i11;
        this.f11494k++;
        iVarA.f11517c = i11;
        iVarA.f11519e = i10;
        this.f11497n.f11475d[i11] = iVarA;
        this.f11487d.b(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f11494k + 1 >= this.f11489f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f11485b + 1;
        this.f11485b = i10;
        this.f11494k++;
        iVarA.f11517c = i10;
        this.f11497n.f11475d[i10] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarH = null;
        if (obj == null) {
            return null;
        }
        if (this.f11494k + 1 >= this.f11489f) {
            y();
        }
        if (obj instanceof X.d) {
            X.d dVar = (X.d) obj;
            iVarH = dVar.h();
            if (iVarH == null) {
                dVar.r(this.f11497n);
                iVarH = dVar.h();
            }
            int i10 = iVarH.f11517c;
            if (i10 != -1 && i10 <= this.f11485b && this.f11497n.f11475d[i10] != null) {
                return iVarH;
            }
            if (i10 != -1) {
                iVarH.j();
            }
            int i11 = this.f11485b + 1;
            this.f11485b = i11;
            this.f11494k++;
            iVarH.f11517c = i11;
            iVarH.f11524j = i.a.UNRESTRICTED;
            this.f11497n.f11475d[i11] = iVarH;
        }
        return iVarH;
    }

    public U.b r() {
        U.b bVarB;
        if (f11480v) {
            bVarB = this.f11497n.f11472a.b();
            if (bVarB == null) {
                bVarB = new b(this.f11497n);
                f11483y++;
            } else {
                bVarB.y();
            }
        } else {
            bVarB = this.f11497n.f11473b.b();
            if (bVarB == null) {
                bVarB = new U.b(this.f11497n);
                f11482x++;
            } else {
                bVarB.y();
            }
        }
        i.g();
        return bVarB;
    }

    public i t() {
        if (this.f11494k + 1 >= this.f11489f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f11485b + 1;
        this.f11485b = i10;
        this.f11494k++;
        iVarA.f11517c = i10;
        this.f11497n.f11475d[i10] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.f11497n;
    }

    public int x(Object obj) {
        i iVarH = ((X.d) obj).h();
        if (iVarH != null) {
            return (int) (iVarH.f11520f + 0.5f);
        }
        return 0;
    }

    public void z() throws Exception {
        if (this.f11487d.isEmpty()) {
            n();
            return;
        }
        if (!this.f11491h && !this.f11492i) {
            A(this.f11487d);
            return;
        }
        for (int i10 = 0; i10 < this.f11495l; i10++) {
            if (!this.f11490g[i10].f11471f) {
                A(this.f11487d);
                return;
            }
        }
        n();
    }
}
