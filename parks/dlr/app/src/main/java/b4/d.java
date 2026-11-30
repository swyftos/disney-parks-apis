package b4;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f8484r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f8485s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f8486t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f8487u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f8488v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f8489w = 1000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f8490x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f8491y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f8495d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    b4.b[] f8498g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final c f8505n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f8508q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8492a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8493b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, i> f8494c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8496e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8497f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8499h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8500i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f8501j = new boolean[32];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f8502k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8503l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8504m = 32;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i[] f8506o = new i[f8489w];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8507p = 0;

    interface a {
        i a(d dVar, boolean[] zArr);

        void b(i iVar);

        void c(a aVar);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    class b extends b4.b {
        public b(c cVar) {
            this.f8478e = new j(this, cVar);
        }
    }

    public d() {
        this.f8498g = null;
        this.f8498g = new b4.b[32];
        D();
        c cVar = new c();
        this.f8505n = cVar;
        this.f8495d = new h(cVar);
        if (f8488v) {
            this.f8508q = new b(cVar);
        } else {
            this.f8508q = new b4.b(cVar);
        }
    }

    private final int C(a aVar, boolean z5) {
        for (int i6 = 0; i6 < this.f8502k; i6++) {
            this.f8501j[i6] = false;
        }
        boolean z6 = false;
        int i7 = 0;
        while (!z6) {
            i7++;
            if (i7 < this.f8502k * 2) {
                if (aVar.getKey() != null) {
                    this.f8501j[aVar.getKey().f8525c] = true;
                }
                i iVarA = aVar.a(this, this.f8501j);
                if (iVarA != null) {
                    boolean[] zArr = this.f8501j;
                    int i8 = iVarA.f8525c;
                    if (!zArr[i8]) {
                        zArr[i8] = true;
                    }
                }
                if (iVarA != null) {
                    float f6 = Float.MAX_VALUE;
                    int i9 = -1;
                    for (int i10 = 0; i10 < this.f8503l; i10++) {
                        b4.b bVar = this.f8498g[i10];
                        if (bVar.f8474a.f8532j != i.a.UNRESTRICTED && !bVar.f8479f && bVar.t(iVarA)) {
                            float f7 = bVar.f8478e.f(iVarA);
                            if (f7 < 0.0f) {
                                float f8 = (-bVar.f8475b) / f7;
                                if (f8 < f6) {
                                    i9 = i10;
                                    f6 = f8;
                                }
                            }
                        }
                    }
                    if (i9 > -1) {
                        b4.b bVar2 = this.f8498g[i9];
                        bVar2.f8474a.f8526d = -1;
                        bVar2.x(iVarA);
                        i iVar = bVar2.f8474a;
                        iVar.f8526d = i9;
                        iVar.i(this, bVar2);
                    }
                } else {
                    z6 = true;
                }
            }
            return i7;
        }
        return i7;
    }

    private void D() {
        int i6 = 0;
        if (f8488v) {
            while (i6 < this.f8503l) {
                b4.b bVar = this.f8498g[i6];
                if (bVar != null) {
                    this.f8505n.f8480a.a(bVar);
                }
                this.f8498g[i6] = null;
                i6++;
            }
            return;
        }
        while (i6 < this.f8503l) {
            b4.b bVar2 = this.f8498g[i6];
            if (bVar2 != null) {
                this.f8505n.f8481b.a(bVar2);
            }
            this.f8498g[i6] = null;
            i6++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarAcquire = this.f8505n.f8482c.acquire();
        if (iVarAcquire == null) {
            iVarAcquire = new i(aVar, str);
            iVarAcquire.h(aVar, str);
        } else {
            iVarAcquire.f();
            iVarAcquire.h(aVar, str);
        }
        int i6 = this.f8507p;
        int i7 = f8489w;
        if (i6 >= i7) {
            int i8 = i7 * 2;
            f8489w = i8;
            this.f8506o = (i[]) Arrays.copyOf(this.f8506o, i8);
        }
        i[] iVarArr = this.f8506o;
        int i9 = this.f8507p;
        this.f8507p = i9 + 1;
        iVarArr[i9] = iVarAcquire;
        return iVarAcquire;
    }

    private final void l(b4.b bVar) {
        int i6;
        if (f8486t && bVar.f8479f) {
            bVar.f8474a.g(this, bVar.f8475b);
        } else {
            b4.b[] bVarArr = this.f8498g;
            int i7 = this.f8503l;
            bVarArr[i7] = bVar;
            i iVar = bVar.f8474a;
            iVar.f8526d = i7;
            this.f8503l = i7 + 1;
            iVar.i(this, bVar);
        }
        if (f8486t && this.f8492a) {
            int i8 = 0;
            while (i8 < this.f8503l) {
                if (this.f8498g[i8] == null) {
                    System.out.println("WTF");
                }
                b4.b bVar2 = this.f8498g[i8];
                if (bVar2 != null && bVar2.f8479f) {
                    bVar2.f8474a.g(this, bVar2.f8475b);
                    if (f8488v) {
                        this.f8505n.f8480a.a(bVar2);
                    } else {
                        this.f8505n.f8481b.a(bVar2);
                    }
                    this.f8498g[i8] = null;
                    int i9 = i8 + 1;
                    int i10 = i9;
                    while (true) {
                        i6 = this.f8503l;
                        if (i9 >= i6) {
                            break;
                        }
                        b4.b[] bVarArr2 = this.f8498g;
                        int i11 = i9 - 1;
                        b4.b bVar3 = bVarArr2[i9];
                        bVarArr2[i11] = bVar3;
                        i iVar2 = bVar3.f8474a;
                        if (iVar2.f8526d == i9) {
                            iVar2.f8526d = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i6) {
                        this.f8498g[i10] = null;
                    }
                    this.f8503l = i6 - 1;
                    i8--;
                }
                i8++;
            }
            this.f8492a = false;
        }
    }

    private void n() {
        for (int i6 = 0; i6 < this.f8503l; i6++) {
            b4.b bVar = this.f8498g[i6];
            bVar.f8474a.f8528f = bVar.f8475b;
        }
    }

    public static b4.b s(d dVar, i iVar, i iVar2, float f6) {
        return dVar.r().j(iVar, iVar2, f6);
    }

    private int u(a aVar) throws Exception {
        float f6;
        for (int i6 = 0; i6 < this.f8503l; i6++) {
            b4.b bVar = this.f8498g[i6];
            if (bVar.f8474a.f8532j != i.a.UNRESTRICTED) {
                float f7 = 0.0f;
                if (bVar.f8475b < 0.0f) {
                    boolean z5 = false;
                    int i7 = 0;
                    while (!z5) {
                        i7++;
                        float f8 = Float.MAX_VALUE;
                        int i8 = 0;
                        int i9 = -1;
                        int i10 = -1;
                        int i11 = 0;
                        while (true) {
                            if (i8 >= this.f8503l) {
                                break;
                            }
                            b4.b bVar2 = this.f8498g[i8];
                            if (bVar2.f8474a.f8532j == i.a.UNRESTRICTED || bVar2.f8479f || bVar2.f8475b >= f7) {
                                f6 = f7;
                            } else if (f8487u) {
                                int iG = bVar2.f8478e.g();
                                int i12 = 0;
                                while (i12 < iG) {
                                    i iVarB = bVar2.f8478e.b(i12);
                                    float f9 = bVar2.f8478e.f(iVarB);
                                    if (f9 > f7) {
                                        for (int i13 = 0; i13 < 9; i13++) {
                                            float f10 = iVarB.f8530h[i13] / f9;
                                            if ((f10 < f8 && i13 == i11) || i13 > i11) {
                                                i11 = i13;
                                                i10 = iVarB.f8525c;
                                                i9 = i8;
                                                f8 = f10;
                                            }
                                        }
                                    }
                                    i12++;
                                    f7 = f7;
                                }
                                f6 = f7;
                            } else {
                                f6 = f7;
                                for (int i14 = 1; i14 < this.f8502k; i14++) {
                                    i iVar = this.f8505n.f8483d[i14];
                                    float f11 = bVar2.f8478e.f(iVar);
                                    if (f11 > f6) {
                                        for (int i15 = 0; i15 < 9; i15++) {
                                            float f12 = iVar.f8530h[i15] / f11;
                                            if ((f12 < f8 && i15 == i11) || i15 > i11) {
                                                i11 = i15;
                                                i9 = i8;
                                                i10 = i14;
                                                f8 = f12;
                                            }
                                        }
                                    }
                                }
                            }
                            i8++;
                            f7 = f6;
                        }
                        float f13 = f7;
                        if (i9 != -1) {
                            b4.b bVar3 = this.f8498g[i9];
                            bVar3.f8474a.f8526d = -1;
                            bVar3.x(this.f8505n.f8483d[i10]);
                            i iVar2 = bVar3.f8474a;
                            iVar2.f8526d = i9;
                            iVar2.i(this, bVar3);
                        } else {
                            z5 = true;
                        }
                        if (i7 > this.f8502k / 2) {
                            z5 = true;
                        }
                        f7 = f13;
                    }
                    return i7;
                }
            }
        }
        return 0;
    }

    public static e x() {
        return null;
    }

    private void z() {
        int i6 = this.f8496e * 2;
        this.f8496e = i6;
        this.f8498g = (b4.b[]) Arrays.copyOf(this.f8498g, i6);
        c cVar = this.f8505n;
        cVar.f8483d = (i[]) Arrays.copyOf(cVar.f8483d, this.f8496e);
        int i7 = this.f8496e;
        this.f8501j = new boolean[i7];
        this.f8497f = i7;
        this.f8504m = i7;
    }

    public void A() throws Exception {
        if (this.f8495d.isEmpty()) {
            n();
            return;
        }
        if (!this.f8499h && !this.f8500i) {
            B(this.f8495d);
            return;
        }
        for (int i6 = 0; i6 < this.f8503l; i6++) {
            if (!this.f8498g[i6].f8479f) {
                B(this.f8495d);
                return;
            }
        }
        n();
    }

    void B(a aVar) throws Exception {
        u(aVar);
        C(aVar, false);
        n();
    }

    public void E() {
        c cVar;
        int i6 = 0;
        while (true) {
            cVar = this.f8505n;
            i[] iVarArr = cVar.f8483d;
            if (i6 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i6];
            if (iVar != null) {
                iVar.f();
            }
            i6++;
        }
        cVar.f8482c.b(this.f8506o, this.f8507p);
        this.f8507p = 0;
        Arrays.fill(this.f8505n.f8483d, (Object) null);
        HashMap<String, i> map = this.f8494c;
        if (map != null) {
            map.clear();
        }
        this.f8493b = 0;
        this.f8495d.clear();
        this.f8502k = 1;
        for (int i7 = 0; i7 < this.f8503l; i7++) {
            b4.b bVar = this.f8498g[i7];
            if (bVar != null) {
                bVar.f8476c = false;
            }
        }
        D();
        this.f8503l = 0;
        if (f8488v) {
            this.f8508q = new b(this.f8505n);
        } else {
            this.f8508q = new b4.b(this.f8505n);
        }
    }

    public void b(e4.e eVar, e4.e eVar2, float f6, int i6) {
        e4.d.b bVar = e4.d.b.LEFT;
        i iVarQ = q(eVar.q(bVar));
        e4.d.b bVar2 = e4.d.b.TOP;
        i iVarQ2 = q(eVar.q(bVar2));
        e4.d.b bVar3 = e4.d.b.RIGHT;
        i iVarQ3 = q(eVar.q(bVar3));
        e4.d.b bVar4 = e4.d.b.BOTTOM;
        i iVarQ4 = q(eVar.q(bVar4));
        i iVarQ5 = q(eVar2.q(bVar));
        i iVarQ6 = q(eVar2.q(bVar2));
        i iVarQ7 = q(eVar2.q(bVar3));
        i iVarQ8 = q(eVar2.q(bVar4));
        b4.b bVarR = r();
        double d6 = f6;
        double d7 = i6;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d6) * d7));
        d(bVarR);
        b4.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d6) * d7));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i6, float f6, i iVar3, i iVar4, int i7, int i8) {
        b4.b bVarR = r();
        bVarR.h(iVar, iVar2, i6, f6, iVar3, iVar4, i7);
        if (i8 != 8) {
            bVarR.d(this, i8);
        }
        d(bVarR);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    public void d(b4.b bVar) {
        i iVarV;
        if (bVar == null) {
            return;
        }
        boolean z5 = true;
        if (this.f8503l + 1 >= this.f8504m || this.f8502k + 1 >= this.f8497f) {
            z();
        }
        boolean z6 = false;
        if (!bVar.f8479f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f8474a = iVarP;
                int i6 = this.f8503l;
                l(bVar);
                if (this.f8503l == i6 + 1) {
                    this.f8508q.c(bVar);
                    C(this.f8508q, true);
                    if (iVarP.f8526d == -1) {
                        if (bVar.f8474a == iVarP && (iVarV = bVar.v(iVarP)) != null) {
                            bVar.x(iVarV);
                        }
                        if (!bVar.f8479f) {
                            bVar.f8474a.i(this, bVar);
                        }
                        if (f8488v) {
                            this.f8505n.f8480a.a(bVar);
                        } else {
                            this.f8505n.f8481b.a(bVar);
                        }
                        this.f8503l--;
                    }
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z6 = z5;
            }
        }
        if (z6) {
            return;
        }
        l(bVar);
    }

    public b4.b e(i iVar, i iVar2, int i6, int i7) {
        if (f8485s && i7 == 8 && iVar2.f8529g && iVar.f8526d == -1) {
            iVar.g(this, iVar2.f8528f + i6);
            return null;
        }
        b4.b bVarR = r();
        bVarR.n(iVar, iVar2, i6);
        if (i7 != 8) {
            bVarR.d(this, i7);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i6) {
        if (f8485s && iVar.f8526d == -1) {
            float f6 = i6;
            iVar.g(this, f6);
            for (int i7 = 0; i7 < this.f8493b + 1; i7++) {
                i iVar2 = this.f8505n.f8483d[i7];
                if (iVar2 != null && iVar2.f8536n && iVar2.f8537o == iVar.f8525c) {
                    iVar2.g(this, iVar2.f8538p + f6);
                }
            }
            return;
        }
        int i8 = iVar.f8526d;
        if (i8 == -1) {
            b4.b bVarR = r();
            bVarR.i(iVar, i6);
            d(bVarR);
            return;
        }
        b4.b bVar = this.f8498g[i8];
        if (bVar.f8479f) {
            bVar.f8475b = i6;
            return;
        }
        if (bVar.f8478e.g() == 0) {
            bVar.f8479f = true;
            bVar.f8475b = i6;
        } else {
            b4.b bVarR2 = r();
            bVarR2.m(iVar, i6);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i6, boolean z5) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8527e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i6, int i7) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8527e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f8478e.f(iVarT) * (-1.0f)), i7);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i6, boolean z5) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8527e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i6, int i7) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8527e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f8478e.f(iVarT) * (-1.0f)), i7);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f6, int i6) {
        b4.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f6);
        if (i6 != 8) {
            bVarR.d(this, i6);
        }
        d(bVarR);
    }

    void m(b4.b bVar, int i6, int i7) {
        bVar.e(o(i7, null), i6);
    }

    public i o(int i6, String str) {
        if (this.f8502k + 1 >= this.f8497f) {
            z();
        }
        i iVarA = a(i.a.ERROR, str);
        int i7 = this.f8493b + 1;
        this.f8493b = i7;
        this.f8502k++;
        iVarA.f8525c = i7;
        iVarA.f8527e = i6;
        this.f8505n.f8483d[i7] = iVarA;
        this.f8495d.b(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f8502k + 1 >= this.f8497f) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f8493b + 1;
        this.f8493b = i6;
        this.f8502k++;
        iVarA.f8525c = i6;
        this.f8505n.f8483d[i6] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarI = null;
        if (obj == null) {
            return null;
        }
        if (this.f8502k + 1 >= this.f8497f) {
            z();
        }
        if (obj instanceof e4.d) {
            e4.d dVar = (e4.d) obj;
            iVarI = dVar.i();
            if (iVarI == null) {
                dVar.s(this.f8505n);
                iVarI = dVar.i();
            }
            int i6 = iVarI.f8525c;
            if (i6 != -1 && i6 <= this.f8493b && this.f8505n.f8483d[i6] != null) {
                return iVarI;
            }
            if (i6 != -1) {
                iVarI.f();
            }
            int i7 = this.f8493b + 1;
            this.f8493b = i7;
            this.f8502k++;
            iVarI.f8525c = i7;
            iVarI.f8532j = i.a.UNRESTRICTED;
            this.f8505n.f8483d[i7] = iVarI;
        }
        return iVarI;
    }

    public b4.b r() {
        b4.b bVarAcquire;
        if (f8488v) {
            bVarAcquire = this.f8505n.f8480a.acquire();
            if (bVarAcquire == null) {
                bVarAcquire = new b(this.f8505n);
                f8491y++;
            } else {
                bVarAcquire.y();
            }
        } else {
            bVarAcquire = this.f8505n.f8481b.acquire();
            if (bVarAcquire == null) {
                bVarAcquire = new b4.b(this.f8505n);
                f8490x++;
            } else {
                bVarAcquire.y();
            }
        }
        i.d();
        return bVarAcquire;
    }

    public i t() {
        if (this.f8502k + 1 >= this.f8497f) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f8493b + 1;
        this.f8493b = i6;
        this.f8502k++;
        iVarA.f8525c = i6;
        this.f8505n.f8483d[i6] = iVarA;
        return iVarA;
    }

    public void v(e eVar) {
    }

    public c w() {
        return this.f8505n;
    }

    public int y(Object obj) {
        i iVarI = ((e4.d) obj).i();
        if (iVarI != null) {
            return (int) (iVarI.f8528f + 0.5f);
        }
        return 0;
    }
}
