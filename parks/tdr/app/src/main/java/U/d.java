package U;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f4371r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f4372s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f4373t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f4374u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f4375v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f4376w = 1000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f4377x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f4378y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f4382d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    U.b[] f4385g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final c f4392n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f4395q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4379a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4380b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, i> f4381c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4383e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4384f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4386h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4387i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f4388j = new boolean[32];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f4389k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4390l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4391m = 32;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i[] f4393o = new i[f4376w];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4394p = 0;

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
            this.f4365e = new j(this, cVar);
        }
    }

    public d() {
        this.f4385g = null;
        this.f4385g = new U.b[32];
        C();
        c cVar = new c();
        this.f4392n = cVar;
        this.f4382d = new h(cVar);
        if (f4375v) {
            this.f4395q = new b(cVar);
        } else {
            this.f4395q = new U.b(cVar);
        }
    }

    private final int B(a aVar, boolean z4) {
        for (int i5 = 0; i5 < this.f4389k; i5++) {
            this.f4388j[i5] = false;
        }
        boolean z5 = false;
        int i6 = 0;
        while (!z5) {
            i6++;
            if (i6 < this.f4389k * 2) {
                if (aVar.getKey() != null) {
                    this.f4388j[aVar.getKey().f4412c] = true;
                }
                i iVarA = aVar.a(this, this.f4388j);
                if (iVarA != null) {
                    boolean[] zArr = this.f4388j;
                    int i7 = iVarA.f4412c;
                    if (!zArr[i7]) {
                        zArr[i7] = true;
                    }
                }
                if (iVarA != null) {
                    float f5 = Float.MAX_VALUE;
                    int i8 = -1;
                    for (int i9 = 0; i9 < this.f4390l; i9++) {
                        U.b bVar = this.f4385g[i9];
                        if (bVar.f4361a.f4419j != i.a.UNRESTRICTED && !bVar.f4366f && bVar.t(iVarA)) {
                            float fE = bVar.f4365e.e(iVarA);
                            if (fE < 0.0f) {
                                float f6 = (-bVar.f4362b) / fE;
                                if (f6 < f5) {
                                    i8 = i9;
                                    f5 = f6;
                                }
                            }
                        }
                    }
                    if (i8 > -1) {
                        U.b bVar2 = this.f4385g[i8];
                        bVar2.f4361a.f4413d = -1;
                        bVar2.x(iVarA);
                        i iVar = bVar2.f4361a;
                        iVar.f4413d = i8;
                        iVar.m(this, bVar2);
                    }
                } else {
                    z5 = true;
                }
            }
            return i6;
        }
        return i6;
    }

    private void C() {
        int i5 = 0;
        if (f4375v) {
            while (i5 < this.f4390l) {
                U.b bVar = this.f4385g[i5];
                if (bVar != null) {
                    this.f4392n.f4367a.a(bVar);
                }
                this.f4385g[i5] = null;
                i5++;
            }
            return;
        }
        while (i5 < this.f4390l) {
            U.b bVar2 = this.f4385g[i5];
            if (bVar2 != null) {
                this.f4392n.f4368b.a(bVar2);
            }
            this.f4385g[i5] = null;
            i5++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarB = this.f4392n.f4369c.b();
        if (iVarB == null) {
            iVarB = new i(aVar, str);
            iVarB.l(aVar, str);
        } else {
            iVarB.j();
            iVarB.l(aVar, str);
        }
        int i5 = this.f4394p;
        int i6 = f4376w;
        if (i5 >= i6) {
            int i7 = i6 * 2;
            f4376w = i7;
            this.f4393o = (i[]) Arrays.copyOf(this.f4393o, i7);
        }
        i[] iVarArr = this.f4393o;
        int i8 = this.f4394p;
        this.f4394p = i8 + 1;
        iVarArr[i8] = iVarB;
        return iVarB;
    }

    private final void l(U.b bVar) {
        int i5;
        if (f4373t && bVar.f4366f) {
            bVar.f4361a.k(this, bVar.f4362b);
        } else {
            U.b[] bVarArr = this.f4385g;
            int i6 = this.f4390l;
            bVarArr[i6] = bVar;
            i iVar = bVar.f4361a;
            iVar.f4413d = i6;
            this.f4390l = i6 + 1;
            iVar.m(this, bVar);
        }
        if (f4373t && this.f4379a) {
            int i7 = 0;
            while (i7 < this.f4390l) {
                if (this.f4385g[i7] == null) {
                    System.out.println("WTF");
                }
                U.b bVar2 = this.f4385g[i7];
                if (bVar2 != null && bVar2.f4366f) {
                    bVar2.f4361a.k(this, bVar2.f4362b);
                    if (f4375v) {
                        this.f4392n.f4367a.a(bVar2);
                    } else {
                        this.f4392n.f4368b.a(bVar2);
                    }
                    this.f4385g[i7] = null;
                    int i8 = i7 + 1;
                    int i9 = i8;
                    while (true) {
                        i5 = this.f4390l;
                        if (i8 >= i5) {
                            break;
                        }
                        U.b[] bVarArr2 = this.f4385g;
                        int i10 = i8 - 1;
                        U.b bVar3 = bVarArr2[i8];
                        bVarArr2[i10] = bVar3;
                        i iVar2 = bVar3.f4361a;
                        if (iVar2.f4413d == i8) {
                            iVar2.f4413d = i10;
                        }
                        i9 = i8;
                        i8++;
                    }
                    if (i9 < i5) {
                        this.f4385g[i9] = null;
                    }
                    this.f4390l = i5 - 1;
                    i7--;
                }
                i7++;
            }
            this.f4379a = false;
        }
    }

    private void n() {
        for (int i5 = 0; i5 < this.f4390l; i5++) {
            U.b bVar = this.f4385g[i5];
            bVar.f4361a.f4415f = bVar.f4362b;
        }
    }

    public static U.b s(d dVar, i iVar, i iVar2, float f5) {
        return dVar.r().j(iVar, iVar2, f5);
    }

    private int u(a aVar) throws Exception {
        float f5;
        for (int i5 = 0; i5 < this.f4390l; i5++) {
            U.b bVar = this.f4385g[i5];
            if (bVar.f4361a.f4419j != i.a.UNRESTRICTED) {
                float f6 = 0.0f;
                if (bVar.f4362b < 0.0f) {
                    boolean z4 = false;
                    int i6 = 0;
                    while (!z4) {
                        i6++;
                        float f7 = Float.MAX_VALUE;
                        int i7 = 0;
                        int i8 = -1;
                        int i9 = -1;
                        int i10 = 0;
                        while (true) {
                            if (i7 >= this.f4390l) {
                                break;
                            }
                            U.b bVar2 = this.f4385g[i7];
                            if (bVar2.f4361a.f4419j == i.a.UNRESTRICTED || bVar2.f4366f || bVar2.f4362b >= f6) {
                                f5 = f6;
                            } else if (f4374u) {
                                int iF = bVar2.f4365e.f();
                                int i11 = 0;
                                while (i11 < iF) {
                                    i iVarB = bVar2.f4365e.b(i11);
                                    float fE = bVar2.f4365e.e(iVarB);
                                    if (fE > f6) {
                                        for (int i12 = 0; i12 < 9; i12++) {
                                            float f8 = iVarB.f4417h[i12] / fE;
                                            if ((f8 < f7 && i12 == i10) || i12 > i10) {
                                                i10 = i12;
                                                i9 = iVarB.f4412c;
                                                i8 = i7;
                                                f7 = f8;
                                            }
                                        }
                                    }
                                    i11++;
                                    f6 = f6;
                                }
                                f5 = f6;
                            } else {
                                f5 = f6;
                                for (int i13 = 1; i13 < this.f4389k; i13++) {
                                    i iVar = this.f4392n.f4370d[i13];
                                    float fE2 = bVar2.f4365e.e(iVar);
                                    if (fE2 > f5) {
                                        for (int i14 = 0; i14 < 9; i14++) {
                                            float f9 = iVar.f4417h[i14] / fE2;
                                            if ((f9 < f7 && i14 == i10) || i14 > i10) {
                                                i10 = i14;
                                                i8 = i7;
                                                i9 = i13;
                                                f7 = f9;
                                            }
                                        }
                                    }
                                }
                            }
                            i7++;
                            f6 = f5;
                        }
                        float f10 = f6;
                        if (i8 != -1) {
                            U.b bVar3 = this.f4385g[i8];
                            bVar3.f4361a.f4413d = -1;
                            bVar3.x(this.f4392n.f4370d[i9]);
                            i iVar2 = bVar3.f4361a;
                            iVar2.f4413d = i8;
                            iVar2.m(this, bVar3);
                        } else {
                            z4 = true;
                        }
                        if (i6 > this.f4389k / 2) {
                            z4 = true;
                        }
                        f6 = f10;
                    }
                    return i6;
                }
            }
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i5 = this.f4383e * 2;
        this.f4383e = i5;
        this.f4385g = (U.b[]) Arrays.copyOf(this.f4385g, i5);
        c cVar = this.f4392n;
        cVar.f4370d = (i[]) Arrays.copyOf(cVar.f4370d, this.f4383e);
        int i6 = this.f4383e;
        this.f4388j = new boolean[i6];
        this.f4384f = i6;
        this.f4391m = i6;
    }

    void A(a aVar) throws Exception {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i5 = 0;
        while (true) {
            cVar = this.f4392n;
            i[] iVarArr = cVar.f4370d;
            if (i5 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i5];
            if (iVar != null) {
                iVar.j();
            }
            i5++;
        }
        cVar.f4369c.c(this.f4393o, this.f4394p);
        this.f4394p = 0;
        Arrays.fill(this.f4392n.f4370d, (Object) null);
        HashMap<String, i> map = this.f4381c;
        if (map != null) {
            map.clear();
        }
        this.f4380b = 0;
        this.f4382d.clear();
        this.f4389k = 1;
        for (int i6 = 0; i6 < this.f4390l; i6++) {
            U.b bVar = this.f4385g[i6];
            if (bVar != null) {
                bVar.f4363c = false;
            }
        }
        C();
        this.f4390l = 0;
        if (f4375v) {
            this.f4395q = new b(this.f4392n);
        } else {
            this.f4395q = new U.b(this.f4392n);
        }
    }

    public void b(X.e eVar, X.e eVar2, float f5, int i5) {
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
        double d5 = f5;
        double d6 = i5;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d5) * d6));
        d(bVarR);
        U.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d5) * d6));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i5, float f5, i iVar3, i iVar4, int i6, int i7) {
        U.b bVarR = r();
        bVarR.h(iVar, iVar2, i5, f5, iVar3, iVar4, i6);
        if (i7 != 8) {
            bVarR.d(this, i7);
        }
        d(bVarR);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    public void d(U.b bVar) {
        i iVarV;
        if (bVar == null) {
            return;
        }
        boolean z4 = true;
        if (this.f4390l + 1 >= this.f4391m || this.f4389k + 1 >= this.f4384f) {
            y();
        }
        boolean z5 = false;
        if (!bVar.f4366f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f4361a = iVarP;
                int i5 = this.f4390l;
                l(bVar);
                if (this.f4390l == i5 + 1) {
                    this.f4395q.c(bVar);
                    B(this.f4395q, true);
                    if (iVarP.f4413d == -1) {
                        if (bVar.f4361a == iVarP && (iVarV = bVar.v(iVarP)) != null) {
                            bVar.x(iVarV);
                        }
                        if (!bVar.f4366f) {
                            bVar.f4361a.m(this, bVar);
                        }
                        if (f4375v) {
                            this.f4392n.f4367a.a(bVar);
                        } else {
                            this.f4392n.f4368b.a(bVar);
                        }
                        this.f4390l--;
                    }
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z5 = z4;
            }
        }
        if (z5) {
            return;
        }
        l(bVar);
    }

    public U.b e(i iVar, i iVar2, int i5, int i6) {
        if (f4372s && i6 == 8 && iVar2.f4416g && iVar.f4413d == -1) {
            iVar.k(this, iVar2.f4415f + i5);
            return null;
        }
        U.b bVarR = r();
        bVarR.n(iVar, iVar2, i5);
        if (i6 != 8) {
            bVarR.d(this, i6);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i5) {
        if (f4372s && iVar.f4413d == -1) {
            float f5 = i5;
            iVar.k(this, f5);
            for (int i6 = 0; i6 < this.f4380b + 1; i6++) {
                i iVar2 = this.f4392n.f4370d[i6];
                if (iVar2 != null && iVar2.f4423n && iVar2.f4424o == iVar.f4412c) {
                    iVar2.k(this, iVar2.f4425p + f5);
                }
            }
            return;
        }
        int i7 = iVar.f4413d;
        if (i7 == -1) {
            U.b bVarR = r();
            bVarR.i(iVar, i5);
            d(bVarR);
            return;
        }
        U.b bVar = this.f4385g[i7];
        if (bVar.f4366f) {
            bVar.f4362b = i5;
            return;
        }
        if (bVar.f4365e.f() == 0) {
            bVar.f4366f = true;
            bVar.f4362b = i5;
        } else {
            U.b bVarR2 = r();
            bVarR2.m(iVar, i5);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i5, boolean z4) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f4414e = 0;
        bVarR.o(iVar, iVar2, iVarT, i5);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i5, int i6) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f4414e = 0;
        bVarR.o(iVar, iVar2, iVarT, i5);
        if (i6 != 8) {
            m(bVarR, (int) (bVarR.f4365e.e(iVarT) * (-1.0f)), i6);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i5, boolean z4) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f4414e = 0;
        bVarR.p(iVar, iVar2, iVarT, i5);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i5, int i6) {
        U.b bVarR = r();
        i iVarT = t();
        iVarT.f4414e = 0;
        bVarR.p(iVar, iVar2, iVarT, i5);
        if (i6 != 8) {
            m(bVarR, (int) (bVarR.f4365e.e(iVarT) * (-1.0f)), i6);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f5, int i5) {
        U.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f5);
        if (i5 != 8) {
            bVarR.d(this, i5);
        }
        d(bVarR);
    }

    void m(U.b bVar, int i5, int i6) {
        bVar.e(o(i6, null), i5);
    }

    public i o(int i5, String str) {
        if (this.f4389k + 1 >= this.f4384f) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i6 = this.f4380b + 1;
        this.f4380b = i6;
        this.f4389k++;
        iVarA.f4412c = i6;
        iVarA.f4414e = i5;
        this.f4392n.f4370d[i6] = iVarA;
        this.f4382d.b(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f4389k + 1 >= this.f4384f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i5 = this.f4380b + 1;
        this.f4380b = i5;
        this.f4389k++;
        iVarA.f4412c = i5;
        this.f4392n.f4370d[i5] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarH = null;
        if (obj == null) {
            return null;
        }
        if (this.f4389k + 1 >= this.f4384f) {
            y();
        }
        if (obj instanceof X.d) {
            X.d dVar = (X.d) obj;
            iVarH = dVar.h();
            if (iVarH == null) {
                dVar.r(this.f4392n);
                iVarH = dVar.h();
            }
            int i5 = iVarH.f4412c;
            if (i5 != -1 && i5 <= this.f4380b && this.f4392n.f4370d[i5] != null) {
                return iVarH;
            }
            if (i5 != -1) {
                iVarH.j();
            }
            int i6 = this.f4380b + 1;
            this.f4380b = i6;
            this.f4389k++;
            iVarH.f4412c = i6;
            iVarH.f4419j = i.a.UNRESTRICTED;
            this.f4392n.f4370d[i6] = iVarH;
        }
        return iVarH;
    }

    public U.b r() {
        U.b bVarB;
        if (f4375v) {
            bVarB = this.f4392n.f4367a.b();
            if (bVarB == null) {
                bVarB = new b(this.f4392n);
                f4378y++;
            } else {
                bVarB.y();
            }
        } else {
            bVarB = this.f4392n.f4368b.b();
            if (bVarB == null) {
                bVarB = new U.b(this.f4392n);
                f4377x++;
            } else {
                bVarB.y();
            }
        }
        i.g();
        return bVarB;
    }

    public i t() {
        if (this.f4389k + 1 >= this.f4384f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i5 = this.f4380b + 1;
        this.f4380b = i5;
        this.f4389k++;
        iVarA.f4412c = i5;
        this.f4392n.f4370d[i5] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.f4392n;
    }

    public int x(Object obj) {
        i iVarH = ((X.d) obj).h();
        if (iVarH != null) {
            return (int) (iVarH.f4415f + 0.5f);
        }
        return 0;
    }

    public void z() throws Exception {
        if (this.f4382d.isEmpty()) {
            n();
            return;
        }
        if (!this.f4386h && !this.f4387i) {
            A(this.f4382d);
            return;
        }
        for (int i5 = 0; i5 < this.f4390l; i5++) {
            if (!this.f4385g[i5].f4366f) {
                A(this.f4382d);
                return;
            }
        }
        n();
    }
}
