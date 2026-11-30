package b4;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f8255r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f8256s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f8257t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f8258u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f8259v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f8260w = 1000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f8261x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f8262y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f8266d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    b4.b[] f8269g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final c f8276n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f8279q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8263a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8264b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, i> f8265c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8267e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8268f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8270h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8271i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f8272j = new boolean[32];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f8273k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8274l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8275m = 32;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i[] f8277o = new i[f8260w];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8278p = 0;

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
            this.f8249e = new j(this, cVar);
        }
    }

    public d() {
        this.f8269g = null;
        this.f8269g = new b4.b[32];
        D();
        c cVar = new c();
        this.f8276n = cVar;
        this.f8266d = new h(cVar);
        if (f8259v) {
            this.f8279q = new b(cVar);
        } else {
            this.f8279q = new b4.b(cVar);
        }
    }

    private final int C(a aVar, boolean z5) {
        for (int i6 = 0; i6 < this.f8273k; i6++) {
            this.f8272j[i6] = false;
        }
        boolean z6 = false;
        int i7 = 0;
        while (!z6) {
            i7++;
            if (i7 < this.f8273k * 2) {
                if (aVar.getKey() != null) {
                    this.f8272j[aVar.getKey().f8296c] = true;
                }
                i iVarA = aVar.a(this, this.f8272j);
                if (iVarA != null) {
                    boolean[] zArr = this.f8272j;
                    int i8 = iVarA.f8296c;
                    if (!zArr[i8]) {
                        zArr[i8] = true;
                    }
                }
                if (iVarA != null) {
                    float f6 = Float.MAX_VALUE;
                    int i9 = -1;
                    for (int i10 = 0; i10 < this.f8274l; i10++) {
                        b4.b bVar = this.f8269g[i10];
                        if (bVar.f8245a.f8303j != i.a.UNRESTRICTED && !bVar.f8250f && bVar.t(iVarA)) {
                            float f7 = bVar.f8249e.f(iVarA);
                            if (f7 < 0.0f) {
                                float f8 = (-bVar.f8246b) / f7;
                                if (f8 < f6) {
                                    i9 = i10;
                                    f6 = f8;
                                }
                            }
                        }
                    }
                    if (i9 > -1) {
                        b4.b bVar2 = this.f8269g[i9];
                        bVar2.f8245a.f8297d = -1;
                        bVar2.x(iVarA);
                        i iVar = bVar2.f8245a;
                        iVar.f8297d = i9;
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
        if (f8259v) {
            while (i6 < this.f8274l) {
                b4.b bVar = this.f8269g[i6];
                if (bVar != null) {
                    this.f8276n.f8251a.a(bVar);
                }
                this.f8269g[i6] = null;
                i6++;
            }
            return;
        }
        while (i6 < this.f8274l) {
            b4.b bVar2 = this.f8269g[i6];
            if (bVar2 != null) {
                this.f8276n.f8252b.a(bVar2);
            }
            this.f8269g[i6] = null;
            i6++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarAcquire = this.f8276n.f8253c.acquire();
        if (iVarAcquire == null) {
            iVarAcquire = new i(aVar, str);
            iVarAcquire.h(aVar, str);
        } else {
            iVarAcquire.f();
            iVarAcquire.h(aVar, str);
        }
        int i6 = this.f8278p;
        int i7 = f8260w;
        if (i6 >= i7) {
            int i8 = i7 * 2;
            f8260w = i8;
            this.f8277o = (i[]) Arrays.copyOf(this.f8277o, i8);
        }
        i[] iVarArr = this.f8277o;
        int i9 = this.f8278p;
        this.f8278p = i9 + 1;
        iVarArr[i9] = iVarAcquire;
        return iVarAcquire;
    }

    private final void l(b4.b bVar) {
        int i6;
        if (f8257t && bVar.f8250f) {
            bVar.f8245a.g(this, bVar.f8246b);
        } else {
            b4.b[] bVarArr = this.f8269g;
            int i7 = this.f8274l;
            bVarArr[i7] = bVar;
            i iVar = bVar.f8245a;
            iVar.f8297d = i7;
            this.f8274l = i7 + 1;
            iVar.i(this, bVar);
        }
        if (f8257t && this.f8263a) {
            int i8 = 0;
            while (i8 < this.f8274l) {
                if (this.f8269g[i8] == null) {
                    System.out.println("WTF");
                }
                b4.b bVar2 = this.f8269g[i8];
                if (bVar2 != null && bVar2.f8250f) {
                    bVar2.f8245a.g(this, bVar2.f8246b);
                    if (f8259v) {
                        this.f8276n.f8251a.a(bVar2);
                    } else {
                        this.f8276n.f8252b.a(bVar2);
                    }
                    this.f8269g[i8] = null;
                    int i9 = i8 + 1;
                    int i10 = i9;
                    while (true) {
                        i6 = this.f8274l;
                        if (i9 >= i6) {
                            break;
                        }
                        b4.b[] bVarArr2 = this.f8269g;
                        int i11 = i9 - 1;
                        b4.b bVar3 = bVarArr2[i9];
                        bVarArr2[i11] = bVar3;
                        i iVar2 = bVar3.f8245a;
                        if (iVar2.f8297d == i9) {
                            iVar2.f8297d = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i6) {
                        this.f8269g[i10] = null;
                    }
                    this.f8274l = i6 - 1;
                    i8--;
                }
                i8++;
            }
            this.f8263a = false;
        }
    }

    private void n() {
        for (int i6 = 0; i6 < this.f8274l; i6++) {
            b4.b bVar = this.f8269g[i6];
            bVar.f8245a.f8299f = bVar.f8246b;
        }
    }

    public static b4.b s(d dVar, i iVar, i iVar2, float f6) {
        return dVar.r().j(iVar, iVar2, f6);
    }

    private int u(a aVar) throws Exception {
        float f6;
        for (int i6 = 0; i6 < this.f8274l; i6++) {
            b4.b bVar = this.f8269g[i6];
            if (bVar.f8245a.f8303j != i.a.UNRESTRICTED) {
                float f7 = 0.0f;
                if (bVar.f8246b < 0.0f) {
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
                            if (i8 >= this.f8274l) {
                                break;
                            }
                            b4.b bVar2 = this.f8269g[i8];
                            if (bVar2.f8245a.f8303j == i.a.UNRESTRICTED || bVar2.f8250f || bVar2.f8246b >= f7) {
                                f6 = f7;
                            } else if (f8258u) {
                                int iG = bVar2.f8249e.g();
                                int i12 = 0;
                                while (i12 < iG) {
                                    i iVarB = bVar2.f8249e.b(i12);
                                    float f9 = bVar2.f8249e.f(iVarB);
                                    if (f9 > f7) {
                                        for (int i13 = 0; i13 < 9; i13++) {
                                            float f10 = iVarB.f8301h[i13] / f9;
                                            if ((f10 < f8 && i13 == i11) || i13 > i11) {
                                                i11 = i13;
                                                i10 = iVarB.f8296c;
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
                                for (int i14 = 1; i14 < this.f8273k; i14++) {
                                    i iVar = this.f8276n.f8254d[i14];
                                    float f11 = bVar2.f8249e.f(iVar);
                                    if (f11 > f6) {
                                        for (int i15 = 0; i15 < 9; i15++) {
                                            float f12 = iVar.f8301h[i15] / f11;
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
                            b4.b bVar3 = this.f8269g[i9];
                            bVar3.f8245a.f8297d = -1;
                            bVar3.x(this.f8276n.f8254d[i10]);
                            i iVar2 = bVar3.f8245a;
                            iVar2.f8297d = i9;
                            iVar2.i(this, bVar3);
                        } else {
                            z5 = true;
                        }
                        if (i7 > this.f8273k / 2) {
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
        int i6 = this.f8267e * 2;
        this.f8267e = i6;
        this.f8269g = (b4.b[]) Arrays.copyOf(this.f8269g, i6);
        c cVar = this.f8276n;
        cVar.f8254d = (i[]) Arrays.copyOf(cVar.f8254d, this.f8267e);
        int i7 = this.f8267e;
        this.f8272j = new boolean[i7];
        this.f8268f = i7;
        this.f8275m = i7;
    }

    public void A() throws Exception {
        if (this.f8266d.isEmpty()) {
            n();
            return;
        }
        if (!this.f8270h && !this.f8271i) {
            B(this.f8266d);
            return;
        }
        for (int i6 = 0; i6 < this.f8274l; i6++) {
            if (!this.f8269g[i6].f8250f) {
                B(this.f8266d);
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
            cVar = this.f8276n;
            i[] iVarArr = cVar.f8254d;
            if (i6 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i6];
            if (iVar != null) {
                iVar.f();
            }
            i6++;
        }
        cVar.f8253c.b(this.f8277o, this.f8278p);
        this.f8278p = 0;
        Arrays.fill(this.f8276n.f8254d, (Object) null);
        HashMap<String, i> map = this.f8265c;
        if (map != null) {
            map.clear();
        }
        this.f8264b = 0;
        this.f8266d.clear();
        this.f8273k = 1;
        for (int i7 = 0; i7 < this.f8274l; i7++) {
            b4.b bVar = this.f8269g[i7];
            if (bVar != null) {
                bVar.f8247c = false;
            }
        }
        D();
        this.f8274l = 0;
        if (f8259v) {
            this.f8279q = new b(this.f8276n);
        } else {
            this.f8279q = new b4.b(this.f8276n);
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
        if (this.f8274l + 1 >= this.f8275m || this.f8273k + 1 >= this.f8268f) {
            z();
        }
        boolean z6 = false;
        if (!bVar.f8250f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f8245a = iVarP;
                int i6 = this.f8274l;
                l(bVar);
                if (this.f8274l == i6 + 1) {
                    this.f8279q.c(bVar);
                    C(this.f8279q, true);
                    if (iVarP.f8297d == -1) {
                        if (bVar.f8245a == iVarP && (iVarV = bVar.v(iVarP)) != null) {
                            bVar.x(iVarV);
                        }
                        if (!bVar.f8250f) {
                            bVar.f8245a.i(this, bVar);
                        }
                        if (f8259v) {
                            this.f8276n.f8251a.a(bVar);
                        } else {
                            this.f8276n.f8252b.a(bVar);
                        }
                        this.f8274l--;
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
        if (f8256s && i7 == 8 && iVar2.f8300g && iVar.f8297d == -1) {
            iVar.g(this, iVar2.f8299f + i6);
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
        if (f8256s && iVar.f8297d == -1) {
            float f6 = i6;
            iVar.g(this, f6);
            for (int i7 = 0; i7 < this.f8264b + 1; i7++) {
                i iVar2 = this.f8276n.f8254d[i7];
                if (iVar2 != null && iVar2.f8307n && iVar2.f8308o == iVar.f8296c) {
                    iVar2.g(this, iVar2.f8309p + f6);
                }
            }
            return;
        }
        int i8 = iVar.f8297d;
        if (i8 == -1) {
            b4.b bVarR = r();
            bVarR.i(iVar, i6);
            d(bVarR);
            return;
        }
        b4.b bVar = this.f8269g[i8];
        if (bVar.f8250f) {
            bVar.f8246b = i6;
            return;
        }
        if (bVar.f8249e.g() == 0) {
            bVar.f8250f = true;
            bVar.f8246b = i6;
        } else {
            b4.b bVarR2 = r();
            bVarR2.m(iVar, i6);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i6, boolean z5) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8298e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i6, int i7) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8298e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f8249e.f(iVarT) * (-1.0f)), i7);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i6, boolean z5) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8298e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i6, int i7) {
        b4.b bVarR = r();
        i iVarT = t();
        iVarT.f8298e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f8249e.f(iVarT) * (-1.0f)), i7);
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
        if (this.f8273k + 1 >= this.f8268f) {
            z();
        }
        i iVarA = a(i.a.ERROR, str);
        int i7 = this.f8264b + 1;
        this.f8264b = i7;
        this.f8273k++;
        iVarA.f8296c = i7;
        iVarA.f8298e = i6;
        this.f8276n.f8254d[i7] = iVarA;
        this.f8266d.b(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f8273k + 1 >= this.f8268f) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f8264b + 1;
        this.f8264b = i6;
        this.f8273k++;
        iVarA.f8296c = i6;
        this.f8276n.f8254d[i6] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarI = null;
        if (obj == null) {
            return null;
        }
        if (this.f8273k + 1 >= this.f8268f) {
            z();
        }
        if (obj instanceof e4.d) {
            e4.d dVar = (e4.d) obj;
            iVarI = dVar.i();
            if (iVarI == null) {
                dVar.s(this.f8276n);
                iVarI = dVar.i();
            }
            int i6 = iVarI.f8296c;
            if (i6 != -1 && i6 <= this.f8264b && this.f8276n.f8254d[i6] != null) {
                return iVarI;
            }
            if (i6 != -1) {
                iVarI.f();
            }
            int i7 = this.f8264b + 1;
            this.f8264b = i7;
            this.f8273k++;
            iVarI.f8296c = i7;
            iVarI.f8303j = i.a.UNRESTRICTED;
            this.f8276n.f8254d[i7] = iVarI;
        }
        return iVarI;
    }

    public b4.b r() {
        b4.b bVarAcquire;
        if (f8259v) {
            bVarAcquire = this.f8276n.f8251a.acquire();
            if (bVarAcquire == null) {
                bVarAcquire = new b(this.f8276n);
                f8262y++;
            } else {
                bVarAcquire.y();
            }
        } else {
            bVarAcquire = this.f8276n.f8252b.acquire();
            if (bVarAcquire == null) {
                bVarAcquire = new b4.b(this.f8276n);
                f8261x++;
            } else {
                bVarAcquire.y();
            }
        }
        i.d();
        return bVarAcquire;
    }

    public i t() {
        if (this.f8273k + 1 >= this.f8268f) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f8264b + 1;
        this.f8264b = i6;
        this.f8273k++;
        iVarA.f8296c = i6;
        this.f8276n.f8254d[i6] = iVarA;
        return iVarA;
    }

    public void v(e eVar) {
    }

    public c w() {
        return this.f8276n;
    }

    public int y(Object obj) {
        i iVarI = ((e4.d) obj).i();
        if (iVarI != null) {
            return (int) (iVarI.f8299f + 0.5f);
        }
        return 0;
    }
}
