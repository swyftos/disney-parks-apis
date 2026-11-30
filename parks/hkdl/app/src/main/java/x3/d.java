package x3;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f22818r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f22819s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f22820t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f22821u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f22822v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f22823w = 1000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f22824x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f22825y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f22829d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    x3.b[] f22832g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final c f22839n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f22842q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22826a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f22827b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, i> f22828c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22830e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22831f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22833h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22834i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f22835j = new boolean[32];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f22836k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f22837l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22838m = 32;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i[] f22840o = new i[f22823w];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22841p = 0;

    interface a {
        void a(a aVar);

        void b(i iVar);

        i c(d dVar, boolean[] zArr);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    class b extends x3.b {
        public b(c cVar) {
            this.f22812e = new j(this, cVar);
        }
    }

    public d() {
        this.f22832g = null;
        this.f22832g = new x3.b[32];
        D();
        c cVar = new c();
        this.f22839n = cVar;
        this.f22829d = new h(cVar);
        if (f22822v) {
            this.f22842q = new b(cVar);
        } else {
            this.f22842q = new x3.b(cVar);
        }
    }

    private final int C(a aVar, boolean z6) {
        for (int i6 = 0; i6 < this.f22836k; i6++) {
            this.f22835j[i6] = false;
        }
        boolean z7 = false;
        int i7 = 0;
        while (!z7) {
            i7++;
            if (i7 < this.f22836k * 2) {
                if (aVar.getKey() != null) {
                    this.f22835j[aVar.getKey().f22859c] = true;
                }
                i iVarC = aVar.c(this, this.f22835j);
                if (iVarC != null) {
                    boolean[] zArr = this.f22835j;
                    int i8 = iVarC.f22859c;
                    if (!zArr[i8]) {
                        zArr[i8] = true;
                    }
                }
                if (iVarC != null) {
                    float f6 = Float.MAX_VALUE;
                    int i9 = -1;
                    for (int i10 = 0; i10 < this.f22837l; i10++) {
                        x3.b bVar = this.f22832g[i10];
                        if (bVar.f22808a.f22866j != i.a.UNRESTRICTED && !bVar.f22813f && bVar.t(iVarC)) {
                            float fG = bVar.f22812e.g(iVarC);
                            if (fG < 0.0f) {
                                float f7 = (-bVar.f22809b) / fG;
                                if (f7 < f6) {
                                    i9 = i10;
                                    f6 = f7;
                                }
                            }
                        }
                    }
                    if (i9 > -1) {
                        x3.b bVar2 = this.f22832g[i9];
                        bVar2.f22808a.f22860d = -1;
                        bVar2.x(iVarC);
                        i iVar = bVar2.f22808a;
                        iVar.f22860d = i9;
                        iVar.j(this, bVar2);
                    }
                } else {
                    z7 = true;
                }
            }
            return i7;
        }
        return i7;
    }

    private void D() {
        int i6 = 0;
        if (f22822v) {
            while (i6 < this.f22837l) {
                x3.b bVar = this.f22832g[i6];
                if (bVar != null) {
                    this.f22839n.f22814a.b(bVar);
                }
                this.f22832g[i6] = null;
                i6++;
            }
            return;
        }
        while (i6 < this.f22837l) {
            x3.b bVar2 = this.f22832g[i6];
            if (bVar2 != null) {
                this.f22839n.f22815b.b(bVar2);
            }
            this.f22832g[i6] = null;
            i6++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarA = this.f22839n.f22816c.a();
        if (iVarA == null) {
            iVarA = new i(aVar, str);
            iVarA.h(aVar, str);
        } else {
            iVarA.f();
            iVarA.h(aVar, str);
        }
        int i6 = this.f22841p;
        int i7 = f22823w;
        if (i6 >= i7) {
            int i8 = i7 * 2;
            f22823w = i8;
            this.f22840o = (i[]) Arrays.copyOf(this.f22840o, i8);
        }
        i[] iVarArr = this.f22840o;
        int i9 = this.f22841p;
        this.f22841p = i9 + 1;
        iVarArr[i9] = iVarA;
        return iVarA;
    }

    private final void l(x3.b bVar) {
        int i6;
        if (f22820t && bVar.f22813f) {
            bVar.f22808a.g(this, bVar.f22809b);
        } else {
            x3.b[] bVarArr = this.f22832g;
            int i7 = this.f22837l;
            bVarArr[i7] = bVar;
            i iVar = bVar.f22808a;
            iVar.f22860d = i7;
            this.f22837l = i7 + 1;
            iVar.j(this, bVar);
        }
        if (f22820t && this.f22826a) {
            int i8 = 0;
            while (i8 < this.f22837l) {
                if (this.f22832g[i8] == null) {
                    System.out.println("WTF");
                }
                x3.b bVar2 = this.f22832g[i8];
                if (bVar2 != null && bVar2.f22813f) {
                    bVar2.f22808a.g(this, bVar2.f22809b);
                    if (f22822v) {
                        this.f22839n.f22814a.b(bVar2);
                    } else {
                        this.f22839n.f22815b.b(bVar2);
                    }
                    this.f22832g[i8] = null;
                    int i9 = i8 + 1;
                    int i10 = i9;
                    while (true) {
                        i6 = this.f22837l;
                        if (i9 >= i6) {
                            break;
                        }
                        x3.b[] bVarArr2 = this.f22832g;
                        int i11 = i9 - 1;
                        x3.b bVar3 = bVarArr2[i9];
                        bVarArr2[i11] = bVar3;
                        i iVar2 = bVar3.f22808a;
                        if (iVar2.f22860d == i9) {
                            iVar2.f22860d = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i6) {
                        this.f22832g[i10] = null;
                    }
                    this.f22837l = i6 - 1;
                    i8--;
                }
                i8++;
            }
            this.f22826a = false;
        }
    }

    private void n() {
        for (int i6 = 0; i6 < this.f22837l; i6++) {
            x3.b bVar = this.f22832g[i6];
            bVar.f22808a.f22862f = bVar.f22809b;
        }
    }

    public static x3.b s(d dVar, i iVar, i iVar2, float f6) {
        return dVar.r().j(iVar, iVar2, f6);
    }

    private int u(a aVar) throws Exception {
        float f6;
        for (int i6 = 0; i6 < this.f22837l; i6++) {
            x3.b bVar = this.f22832g[i6];
            if (bVar.f22808a.f22866j != i.a.UNRESTRICTED) {
                float f7 = 0.0f;
                if (bVar.f22809b < 0.0f) {
                    boolean z6 = false;
                    int i7 = 0;
                    while (!z6) {
                        i7++;
                        float f8 = Float.MAX_VALUE;
                        int i8 = 0;
                        int i9 = -1;
                        int i10 = -1;
                        int i11 = 0;
                        while (true) {
                            if (i8 >= this.f22837l) {
                                break;
                            }
                            x3.b bVar2 = this.f22832g[i8];
                            if (bVar2.f22808a.f22866j == i.a.UNRESTRICTED || bVar2.f22813f || bVar2.f22809b >= f7) {
                                f6 = f7;
                            } else if (f22821u) {
                                int iH = bVar2.f22812e.h();
                                int i12 = 0;
                                while (i12 < iH) {
                                    i iVarA = bVar2.f22812e.a(i12);
                                    float fG = bVar2.f22812e.g(iVarA);
                                    if (fG > f7) {
                                        for (int i13 = 0; i13 < 9; i13++) {
                                            float f9 = iVarA.f22864h[i13] / fG;
                                            if ((f9 < f8 && i13 == i11) || i13 > i11) {
                                                i11 = i13;
                                                i10 = iVarA.f22859c;
                                                i9 = i8;
                                                f8 = f9;
                                            }
                                        }
                                    }
                                    i12++;
                                    f7 = f7;
                                }
                                f6 = f7;
                            } else {
                                f6 = f7;
                                for (int i14 = 1; i14 < this.f22836k; i14++) {
                                    i iVar = this.f22839n.f22817d[i14];
                                    float fG2 = bVar2.f22812e.g(iVar);
                                    if (fG2 > f6) {
                                        for (int i15 = 0; i15 < 9; i15++) {
                                            float f10 = iVar.f22864h[i15] / fG2;
                                            if ((f10 < f8 && i15 == i11) || i15 > i11) {
                                                i11 = i15;
                                                i9 = i8;
                                                i10 = i14;
                                                f8 = f10;
                                            }
                                        }
                                    }
                                }
                            }
                            i8++;
                            f7 = f6;
                        }
                        float f11 = f7;
                        if (i9 != -1) {
                            x3.b bVar3 = this.f22832g[i9];
                            bVar3.f22808a.f22860d = -1;
                            bVar3.x(this.f22839n.f22817d[i10]);
                            i iVar2 = bVar3.f22808a;
                            iVar2.f22860d = i9;
                            iVar2.j(this, bVar3);
                        } else {
                            z6 = true;
                        }
                        if (i7 > this.f22836k / 2) {
                            z6 = true;
                        }
                        f7 = f11;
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
        int i6 = this.f22830e * 2;
        this.f22830e = i6;
        this.f22832g = (x3.b[]) Arrays.copyOf(this.f22832g, i6);
        c cVar = this.f22839n;
        cVar.f22817d = (i[]) Arrays.copyOf(cVar.f22817d, this.f22830e);
        int i7 = this.f22830e;
        this.f22835j = new boolean[i7];
        this.f22831f = i7;
        this.f22838m = i7;
    }

    public void A() throws Exception {
        if (this.f22829d.isEmpty()) {
            n();
            return;
        }
        if (!this.f22833h && !this.f22834i) {
            B(this.f22829d);
            return;
        }
        for (int i6 = 0; i6 < this.f22837l; i6++) {
            if (!this.f22832g[i6].f22813f) {
                B(this.f22829d);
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
            cVar = this.f22839n;
            i[] iVarArr = cVar.f22817d;
            if (i6 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i6];
            if (iVar != null) {
                iVar.f();
            }
            i6++;
        }
        cVar.f22816c.c(this.f22840o, this.f22841p);
        this.f22841p = 0;
        Arrays.fill(this.f22839n.f22817d, (Object) null);
        HashMap<String, i> map = this.f22828c;
        if (map != null) {
            map.clear();
        }
        this.f22827b = 0;
        this.f22829d.clear();
        this.f22836k = 1;
        for (int i7 = 0; i7 < this.f22837l; i7++) {
            x3.b bVar = this.f22832g[i7];
            if (bVar != null) {
                bVar.f22810c = false;
            }
        }
        D();
        this.f22837l = 0;
        if (f22822v) {
            this.f22842q = new b(this.f22839n);
        } else {
            this.f22842q = new x3.b(this.f22839n);
        }
    }

    public void b(a4.e eVar, a4.e eVar2, float f6, int i6) {
        a4.d.b bVar = a4.d.b.LEFT;
        i iVarQ = q(eVar.q(bVar));
        a4.d.b bVar2 = a4.d.b.TOP;
        i iVarQ2 = q(eVar.q(bVar2));
        a4.d.b bVar3 = a4.d.b.RIGHT;
        i iVarQ3 = q(eVar.q(bVar3));
        a4.d.b bVar4 = a4.d.b.BOTTOM;
        i iVarQ4 = q(eVar.q(bVar4));
        i iVarQ5 = q(eVar2.q(bVar));
        i iVarQ6 = q(eVar2.q(bVar2));
        i iVarQ7 = q(eVar2.q(bVar3));
        i iVarQ8 = q(eVar2.q(bVar4));
        x3.b bVarR = r();
        double d7 = f6;
        double d8 = i6;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d7) * d8));
        d(bVarR);
        x3.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d7) * d8));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i6, float f6, i iVar3, i iVar4, int i7, int i8) {
        x3.b bVarR = r();
        bVarR.h(iVar, iVar2, i6, f6, iVar3, iVar4, i7);
        if (i8 != 8) {
            bVarR.d(this, i8);
        }
        d(bVarR);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    public void d(x3.b bVar) {
        i iVarV;
        if (bVar == null) {
            return;
        }
        boolean z6 = true;
        if (this.f22837l + 1 >= this.f22838m || this.f22836k + 1 >= this.f22831f) {
            z();
        }
        boolean z7 = false;
        if (!bVar.f22813f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f22808a = iVarP;
                int i6 = this.f22837l;
                l(bVar);
                if (this.f22837l == i6 + 1) {
                    this.f22842q.a(bVar);
                    C(this.f22842q, true);
                    if (iVarP.f22860d == -1) {
                        if (bVar.f22808a == iVarP && (iVarV = bVar.v(iVarP)) != null) {
                            bVar.x(iVarV);
                        }
                        if (!bVar.f22813f) {
                            bVar.f22808a.j(this, bVar);
                        }
                        if (f22822v) {
                            this.f22839n.f22814a.b(bVar);
                        } else {
                            this.f22839n.f22815b.b(bVar);
                        }
                        this.f22837l--;
                    }
                } else {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z7 = z6;
            }
        }
        if (z7) {
            return;
        }
        l(bVar);
    }

    public x3.b e(i iVar, i iVar2, int i6, int i7) {
        if (f22819s && i7 == 8 && iVar2.f22863g && iVar.f22860d == -1) {
            iVar.g(this, iVar2.f22862f + i6);
            return null;
        }
        x3.b bVarR = r();
        bVarR.n(iVar, iVar2, i6);
        if (i7 != 8) {
            bVarR.d(this, i7);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i6) {
        if (f22819s && iVar.f22860d == -1) {
            float f6 = i6;
            iVar.g(this, f6);
            for (int i7 = 0; i7 < this.f22827b + 1; i7++) {
                i iVar2 = this.f22839n.f22817d[i7];
                if (iVar2 != null && iVar2.f22870n && iVar2.f22871o == iVar.f22859c) {
                    iVar2.g(this, iVar2.f22872p + f6);
                }
            }
            return;
        }
        int i8 = iVar.f22860d;
        if (i8 == -1) {
            x3.b bVarR = r();
            bVarR.i(iVar, i6);
            d(bVarR);
            return;
        }
        x3.b bVar = this.f22832g[i8];
        if (bVar.f22813f) {
            bVar.f22809b = i6;
            return;
        }
        if (bVar.f22812e.h() == 0) {
            bVar.f22813f = true;
            bVar.f22809b = i6;
        } else {
            x3.b bVarR2 = r();
            bVarR2.m(iVar, i6);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i6, boolean z6) {
        x3.b bVarR = r();
        i iVarT = t();
        iVarT.f22861e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i6, int i7) {
        x3.b bVarR = r();
        i iVarT = t();
        iVarT.f22861e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f22812e.g(iVarT) * (-1.0f)), i7);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i6, boolean z6) {
        x3.b bVarR = r();
        i iVarT = t();
        iVarT.f22861e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i6, int i7) {
        x3.b bVarR = r();
        i iVarT = t();
        iVarT.f22861e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f22812e.g(iVarT) * (-1.0f)), i7);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f6, int i6) {
        x3.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f6);
        if (i6 != 8) {
            bVarR.d(this, i6);
        }
        d(bVarR);
    }

    void m(x3.b bVar, int i6, int i7) {
        bVar.e(o(i7, null), i6);
    }

    public i o(int i6, String str) {
        if (this.f22836k + 1 >= this.f22831f) {
            z();
        }
        i iVarA = a(i.a.ERROR, str);
        int i7 = this.f22827b + 1;
        this.f22827b = i7;
        this.f22836k++;
        iVarA.f22859c = i7;
        iVarA.f22861e = i6;
        this.f22839n.f22817d[i7] = iVarA;
        this.f22829d.b(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f22836k + 1 >= this.f22831f) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f22827b + 1;
        this.f22827b = i6;
        this.f22836k++;
        iVarA.f22859c = i6;
        this.f22839n.f22817d[i6] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarI = null;
        if (obj == null) {
            return null;
        }
        if (this.f22836k + 1 >= this.f22831f) {
            z();
        }
        if (obj instanceof a4.d) {
            a4.d dVar = (a4.d) obj;
            iVarI = dVar.i();
            if (iVarI == null) {
                dVar.s(this.f22839n);
                iVarI = dVar.i();
            }
            int i6 = iVarI.f22859c;
            if (i6 != -1 && i6 <= this.f22827b && this.f22839n.f22817d[i6] != null) {
                return iVarI;
            }
            if (i6 != -1) {
                iVarI.f();
            }
            int i7 = this.f22827b + 1;
            this.f22827b = i7;
            this.f22836k++;
            iVarI.f22859c = i7;
            iVarI.f22866j = i.a.UNRESTRICTED;
            this.f22839n.f22817d[i7] = iVarI;
        }
        return iVarI;
    }

    public x3.b r() {
        x3.b bVarA;
        if (f22822v) {
            bVarA = this.f22839n.f22814a.a();
            if (bVarA == null) {
                bVarA = new b(this.f22839n);
                f22825y++;
            } else {
                bVarA.y();
            }
        } else {
            bVarA = this.f22839n.f22815b.a();
            if (bVarA == null) {
                bVarA = new x3.b(this.f22839n);
                f22824x++;
            } else {
                bVarA.y();
            }
        }
        i.d();
        return bVarA;
    }

    public i t() {
        if (this.f22836k + 1 >= this.f22831f) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f22827b + 1;
        this.f22827b = i6;
        this.f22836k++;
        iVarA.f22859c = i6;
        this.f22839n.f22817d[i6] = iVarA;
        return iVarA;
    }

    public void v(e eVar) {
    }

    public c w() {
        return this.f22839n;
    }

    public int y(Object obj) {
        i iVarI = ((a4.d) obj).i();
        if (iVarI != null) {
            return (int) (iVarI.f22862f + 0.5f);
        }
        return 0;
    }
}
