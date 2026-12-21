package U;

import java.util.ArrayList;

/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f11470e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f11466a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f11467b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f11468c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f11469d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f11471f = false;

    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        void a(i iVar, float f10);

        i b(int i10);

        void c();

        void clear();

        float d(i iVar, boolean z10);

        float e(i iVar);

        int f();

        float g(b bVar, boolean z10);

        boolean h(i iVar);

        float i(int i10);

        void j(i iVar, float f10, boolean z10);

        void k(float f10);
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.f11527m <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int iF = this.f11470e.f();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iF; i10++) {
            float fI = this.f11470e.i(i10);
            if (fI < 0.0f) {
                i iVarB = this.f11470e.b(i10);
                if ((zArr == null || !zArr[iVarB.f11517c]) && iVarB != iVar && (((aVar = iVarB.f11524j) == i.a.SLACK || aVar == i.a.ERROR) && fI < f10)) {
                    f10 = fI;
                    iVar2 = iVarB;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z10) {
        if (iVar == null || !iVar.f11521g) {
            return;
        }
        this.f11467b += iVar.f11520f * this.f11470e.e(iVar);
        this.f11470e.d(iVar, z10);
        if (z10) {
            iVar.i(this);
        }
        if (d.f11478t && this.f11470e.f() == 0) {
            this.f11471f = true;
            dVar.f11484a = true;
        }
    }

    public void B(d dVar, b bVar, boolean z10) {
        this.f11467b += bVar.f11467b * this.f11470e.g(bVar, z10);
        if (z10) {
            bVar.f11466a.i(this);
        }
        if (d.f11478t && this.f11466a != null && this.f11470e.f() == 0) {
            this.f11471f = true;
            dVar.f11484a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z10) {
        if (iVar == null || !iVar.f11528n) {
            return;
        }
        float fE = this.f11470e.e(iVar);
        this.f11467b += iVar.f11530p * fE;
        this.f11470e.d(iVar, z10);
        if (z10) {
            iVar.i(this);
        }
        this.f11470e.j(dVar.f11497n.f11475d[iVar.f11529o], fE, z10);
        if (d.f11478t && this.f11470e.f() == 0) {
            this.f11471f = true;
            dVar.f11484a = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f11490g.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iF = this.f11470e.f();
            for (int i10 = 0; i10 < iF; i10++) {
                i iVarB = this.f11470e.b(i10);
                if (iVarB.f11518d != -1 || iVarB.f11521g || iVarB.f11528n) {
                    this.f11469d.add(iVarB);
                }
            }
            int size = this.f11469d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    i iVar = this.f11469d.get(i11);
                    if (iVar.f11521g) {
                        A(dVar, iVar, true);
                    } else if (iVar.f11528n) {
                        C(dVar, iVar, true);
                    } else {
                        B(dVar, dVar.f11490g[iVar.f11518d], true);
                    }
                }
                this.f11469d.clear();
            } else {
                z10 = true;
            }
        }
        if (d.f11478t && this.f11466a != null && this.f11470e.f() == 0) {
            this.f11471f = true;
            dVar.f11484a = true;
        }
    }

    @Override // U.d.a
    public i a(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // U.d.a
    public void b(i iVar) {
        int i10 = iVar.f11519e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f11470e.a(iVar, f10);
    }

    @Override // U.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f11466a = null;
            this.f11470e.clear();
            for (int i10 = 0; i10 < bVar.f11470e.f(); i10++) {
                this.f11470e.j(bVar.f11470e.b(i10), bVar.f11470e.i(i10), true);
            }
        }
    }

    @Override // U.d.a
    public void clear() {
        this.f11470e.clear();
        this.f11466a = null;
        this.f11467b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f11470e.a(dVar.o(i10, "ep"), 1.0f);
        this.f11470e.a(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i10) {
        this.f11470e.a(iVar, i10);
        return this;
    }

    boolean f(d dVar) {
        boolean z10;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z10 = true;
        } else {
            x(iVarG);
            z10 = false;
        }
        if (this.f11470e.f() == 0) {
            this.f11471f = true;
        }
        return z10;
    }

    i g(d dVar) {
        int iF = this.f11470e.f();
        i iVar = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        i iVar2 = null;
        for (int i10 = 0; i10 < iF; i10++) {
            float fI = this.f11470e.i(i10);
            i iVarB = this.f11470e.b(i10);
            if (iVarB.f11524j == i.a.UNRESTRICTED) {
                if (iVar == null || f10 > fI) {
                    boolean zU = u(iVarB, dVar);
                    z10 = zU;
                    f10 = fI;
                    iVar = iVarB;
                } else if (!z10 && u(iVarB, dVar)) {
                    f10 = fI;
                    iVar = iVarB;
                    z10 = true;
                }
            } else if (iVar == null && fI < 0.0f) {
                if (iVar2 == null || f11 > fI) {
                    boolean zU2 = u(iVarB, dVar);
                    z11 = zU2;
                    f11 = fI;
                    iVar2 = iVarB;
                } else if (!z11 && u(iVarB, dVar)) {
                    f11 = fI;
                    iVar2 = iVarB;
                    z11 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // U.d.a
    public i getKey() {
        return this.f11466a;
    }

    b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        if (iVar2 == iVar3) {
            this.f11470e.a(iVar, 1.0f);
            this.f11470e.a(iVar4, 1.0f);
            this.f11470e.a(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f11470e.a(iVar, 1.0f);
            this.f11470e.a(iVar2, -1.0f);
            this.f11470e.a(iVar3, -1.0f);
            this.f11470e.a(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f11467b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f11470e.a(iVar, -1.0f);
                this.f11470e.a(iVar2, 1.0f);
                this.f11467b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f11470e.a(iVar4, -1.0f);
                this.f11470e.a(iVar3, 1.0f);
                this.f11467b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f11470e.a(iVar, f11 * 1.0f);
            this.f11470e.a(iVar2, f11 * (-1.0f));
            this.f11470e.a(iVar3, (-1.0f) * f10);
            this.f11470e.a(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f11467b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i10) {
        this.f11466a = iVar;
        float f10 = i10;
        iVar.f11520f = f10;
        this.f11467b = f10;
        this.f11471f = true;
        return this;
    }

    @Override // U.d.a
    public boolean isEmpty() {
        return this.f11466a == null && this.f11467b == 0.0f && this.f11470e.f() == 0;
    }

    b j(i iVar, i iVar2, float f10) {
        this.f11470e.a(iVar, -1.0f);
        this.f11470e.a(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f11470e.a(iVar, -1.0f);
        this.f11470e.a(iVar2, 1.0f);
        this.f11470e.a(iVar3, f10);
        this.f11470e.a(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f11467b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f11470e.a(iVar, 1.0f);
            this.f11470e.a(iVar2, -1.0f);
            this.f11470e.a(iVar4, 1.0f);
            this.f11470e.a(iVar3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f11470e.a(iVar, 1.0f);
            this.f11470e.a(iVar2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f11470e.a(iVar3, 1.0f);
            this.f11470e.a(iVar4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f11470e.a(iVar, 1.0f);
        this.f11470e.a(iVar2, -1.0f);
        this.f11470e.a(iVar4, f13);
        this.f11470e.a(iVar3, -f13);
        return this;
    }

    public b m(i iVar, int i10) {
        if (i10 < 0) {
            this.f11467b = i10 * (-1);
            this.f11470e.a(iVar, 1.0f);
            return this;
        }
        this.f11467b = i10;
        this.f11470e.a(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f11467b = i10;
        }
        if (z10) {
            this.f11470e.a(iVar, 1.0f);
            this.f11470e.a(iVar2, -1.0f);
            return this;
        }
        this.f11470e.a(iVar, -1.0f);
        this.f11470e.a(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f11467b = i10;
        }
        if (z10) {
            this.f11470e.a(iVar, 1.0f);
            this.f11470e.a(iVar2, -1.0f);
            this.f11470e.a(iVar3, -1.0f);
            return this;
        }
        this.f11470e.a(iVar, -1.0f);
        this.f11470e.a(iVar2, 1.0f);
        this.f11470e.a(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f11467b = i10;
        }
        if (z10) {
            this.f11470e.a(iVar, 1.0f);
            this.f11470e.a(iVar2, -1.0f);
            this.f11470e.a(iVar3, 1.0f);
            return this;
        }
        this.f11470e.a(iVar, -1.0f);
        this.f11470e.a(iVar2, 1.0f);
        this.f11470e.a(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f11470e.a(iVar3, 0.5f);
        this.f11470e.a(iVar4, 0.5f);
        this.f11470e.a(iVar, -0.5f);
        this.f11470e.a(iVar2, -0.5f);
        this.f11467b = -f10;
        return this;
    }

    void r() {
        float f10 = this.f11467b;
        if (f10 < 0.0f) {
            this.f11467b = f10 * (-1.0f);
            this.f11470e.c();
        }
    }

    boolean s() {
        i iVar = this.f11466a;
        if (iVar != null) {
            return iVar.f11524j == i.a.UNRESTRICTED || this.f11467b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f11470e.h(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    void x(i iVar) {
        i iVar2 = this.f11466a;
        if (iVar2 != null) {
            this.f11470e.a(iVar2, -1.0f);
            this.f11466a.f11518d = -1;
            this.f11466a = null;
        }
        float fD = this.f11470e.d(iVar, true) * (-1.0f);
        this.f11466a = iVar;
        if (fD == 1.0f) {
            return;
        }
        this.f11467b /= fD;
        this.f11470e.k(fD);
    }

    public void y() {
        this.f11466a = null;
        this.f11470e.clear();
        this.f11467b = 0.0f;
        this.f11471f = false;
    }

    String z() {
        boolean z10;
        String str = (this.f11466a == null ? "0" : "" + this.f11466a) + " = ";
        if (this.f11467b != 0.0f) {
            str = str + this.f11467b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iF = this.f11470e.f();
        for (int i10 = 0; i10 < iF; i10++) {
            i iVarB = this.f11470e.b(i10);
            if (iVarB != null) {
                float fI = this.f11470e.i(i10);
                if (fI != 0.0f) {
                    String string = iVarB.toString();
                    if (z10) {
                        if (fI > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fI *= -1.0f;
                        }
                    } else if (fI < 0.0f) {
                        str = str + "- ";
                        fI *= -1.0f;
                    }
                    str = fI == 1.0f ? str + string : str + fI + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + "0.0";
    }

    public b(c cVar) {
        this.f11470e = new U.a(this, cVar);
    }
}
