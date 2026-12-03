package U;

import java.util.ArrayList;

/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f4365e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f4361a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f4362b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f4363c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f4364d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f4366f = false;

    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        void a(i iVar, float f5);

        i b(int i5);

        void c();

        void clear();

        float d(i iVar, boolean z4);

        float e(i iVar);

        int f();

        float g(b bVar, boolean z4);

        boolean h(i iVar);

        float i(int i5);

        void j(i iVar, float f5, boolean z4);

        void k(float f5);
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.f4422m <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int iF = this.f4365e.f();
        i iVar2 = null;
        float f5 = 0.0f;
        for (int i5 = 0; i5 < iF; i5++) {
            float fI = this.f4365e.i(i5);
            if (fI < 0.0f) {
                i iVarB = this.f4365e.b(i5);
                if ((zArr == null || !zArr[iVarB.f4412c]) && iVarB != iVar && (((aVar = iVarB.f4419j) == i.a.SLACK || aVar == i.a.ERROR) && fI < f5)) {
                    f5 = fI;
                    iVar2 = iVarB;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z4) {
        if (iVar == null || !iVar.f4416g) {
            return;
        }
        this.f4362b += iVar.f4415f * this.f4365e.e(iVar);
        this.f4365e.d(iVar, z4);
        if (z4) {
            iVar.i(this);
        }
        if (d.f4373t && this.f4365e.f() == 0) {
            this.f4366f = true;
            dVar.f4379a = true;
        }
    }

    public void B(d dVar, b bVar, boolean z4) {
        this.f4362b += bVar.f4362b * this.f4365e.g(bVar, z4);
        if (z4) {
            bVar.f4361a.i(this);
        }
        if (d.f4373t && this.f4361a != null && this.f4365e.f() == 0) {
            this.f4366f = true;
            dVar.f4379a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z4) {
        if (iVar == null || !iVar.f4423n) {
            return;
        }
        float fE = this.f4365e.e(iVar);
        this.f4362b += iVar.f4425p * fE;
        this.f4365e.d(iVar, z4);
        if (z4) {
            iVar.i(this);
        }
        this.f4365e.j(dVar.f4392n.f4370d[iVar.f4424o], fE, z4);
        if (d.f4373t && this.f4365e.f() == 0) {
            this.f4366f = true;
            dVar.f4379a = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f4385g.length == 0) {
            return;
        }
        boolean z4 = false;
        while (!z4) {
            int iF = this.f4365e.f();
            for (int i5 = 0; i5 < iF; i5++) {
                i iVarB = this.f4365e.b(i5);
                if (iVarB.f4413d != -1 || iVarB.f4416g || iVarB.f4423n) {
                    this.f4364d.add(iVarB);
                }
            }
            int size = this.f4364d.size();
            if (size > 0) {
                for (int i6 = 0; i6 < size; i6++) {
                    i iVar = this.f4364d.get(i6);
                    if (iVar.f4416g) {
                        A(dVar, iVar, true);
                    } else if (iVar.f4423n) {
                        C(dVar, iVar, true);
                    } else {
                        B(dVar, dVar.f4385g[iVar.f4413d], true);
                    }
                }
                this.f4364d.clear();
            } else {
                z4 = true;
            }
        }
        if (d.f4373t && this.f4361a != null && this.f4365e.f() == 0) {
            this.f4366f = true;
            dVar.f4379a = true;
        }
    }

    @Override // U.d.a
    public i a(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // U.d.a
    public void b(i iVar) {
        int i5 = iVar.f4414e;
        float f5 = 1.0f;
        if (i5 != 1) {
            if (i5 == 2) {
                f5 = 1000.0f;
            } else if (i5 == 3) {
                f5 = 1000000.0f;
            } else if (i5 == 4) {
                f5 = 1.0E9f;
            } else if (i5 == 5) {
                f5 = 1.0E12f;
            }
        }
        this.f4365e.a(iVar, f5);
    }

    @Override // U.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f4361a = null;
            this.f4365e.clear();
            for (int i5 = 0; i5 < bVar.f4365e.f(); i5++) {
                this.f4365e.j(bVar.f4365e.b(i5), bVar.f4365e.i(i5), true);
            }
        }
    }

    @Override // U.d.a
    public void clear() {
        this.f4365e.clear();
        this.f4361a = null;
        this.f4362b = 0.0f;
    }

    public b d(d dVar, int i5) {
        this.f4365e.a(dVar.o(i5, "ep"), 1.0f);
        this.f4365e.a(dVar.o(i5, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i5) {
        this.f4365e.a(iVar, i5);
        return this;
    }

    boolean f(d dVar) {
        boolean z4;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z4 = true;
        } else {
            x(iVarG);
            z4 = false;
        }
        if (this.f4365e.f() == 0) {
            this.f4366f = true;
        }
        return z4;
    }

    i g(d dVar) {
        int iF = this.f4365e.f();
        i iVar = null;
        float f5 = 0.0f;
        float f6 = 0.0f;
        boolean z4 = false;
        boolean z5 = false;
        i iVar2 = null;
        for (int i5 = 0; i5 < iF; i5++) {
            float fI = this.f4365e.i(i5);
            i iVarB = this.f4365e.b(i5);
            if (iVarB.f4419j == i.a.UNRESTRICTED) {
                if (iVar == null || f5 > fI) {
                    boolean zU = u(iVarB, dVar);
                    z4 = zU;
                    f5 = fI;
                    iVar = iVarB;
                } else if (!z4 && u(iVarB, dVar)) {
                    f5 = fI;
                    iVar = iVarB;
                    z4 = true;
                }
            } else if (iVar == null && fI < 0.0f) {
                if (iVar2 == null || f6 > fI) {
                    boolean zU2 = u(iVarB, dVar);
                    z5 = zU2;
                    f6 = fI;
                    iVar2 = iVarB;
                } else if (!z5 && u(iVarB, dVar)) {
                    f6 = fI;
                    iVar2 = iVarB;
                    z5 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // U.d.a
    public i getKey() {
        return this.f4361a;
    }

    b h(i iVar, i iVar2, int i5, float f5, i iVar3, i iVar4, int i6) {
        if (iVar2 == iVar3) {
            this.f4365e.a(iVar, 1.0f);
            this.f4365e.a(iVar4, 1.0f);
            this.f4365e.a(iVar2, -2.0f);
            return this;
        }
        if (f5 == 0.5f) {
            this.f4365e.a(iVar, 1.0f);
            this.f4365e.a(iVar2, -1.0f);
            this.f4365e.a(iVar3, -1.0f);
            this.f4365e.a(iVar4, 1.0f);
            if (i5 > 0 || i6 > 0) {
                this.f4362b = (-i5) + i6;
                return this;
            }
        } else {
            if (f5 <= 0.0f) {
                this.f4365e.a(iVar, -1.0f);
                this.f4365e.a(iVar2, 1.0f);
                this.f4362b = i5;
                return this;
            }
            if (f5 >= 1.0f) {
                this.f4365e.a(iVar4, -1.0f);
                this.f4365e.a(iVar3, 1.0f);
                this.f4362b = -i6;
                return this;
            }
            float f6 = 1.0f - f5;
            this.f4365e.a(iVar, f6 * 1.0f);
            this.f4365e.a(iVar2, f6 * (-1.0f));
            this.f4365e.a(iVar3, (-1.0f) * f5);
            this.f4365e.a(iVar4, 1.0f * f5);
            if (i5 > 0 || i6 > 0) {
                this.f4362b = ((-i5) * f6) + (i6 * f5);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i5) {
        this.f4361a = iVar;
        float f5 = i5;
        iVar.f4415f = f5;
        this.f4362b = f5;
        this.f4366f = true;
        return this;
    }

    @Override // U.d.a
    public boolean isEmpty() {
        return this.f4361a == null && this.f4362b == 0.0f && this.f4365e.f() == 0;
    }

    b j(i iVar, i iVar2, float f5) {
        this.f4365e.a(iVar, -1.0f);
        this.f4365e.a(iVar2, f5);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f5) {
        this.f4365e.a(iVar, -1.0f);
        this.f4365e.a(iVar2, 1.0f);
        this.f4365e.a(iVar3, f5);
        this.f4365e.a(iVar4, -f5);
        return this;
    }

    public b l(float f5, float f6, float f7, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f4362b = 0.0f;
        if (f6 == 0.0f || f5 == f7) {
            this.f4365e.a(iVar, 1.0f);
            this.f4365e.a(iVar2, -1.0f);
            this.f4365e.a(iVar4, 1.0f);
            this.f4365e.a(iVar3, -1.0f);
            return this;
        }
        if (f5 == 0.0f) {
            this.f4365e.a(iVar, 1.0f);
            this.f4365e.a(iVar2, -1.0f);
            return this;
        }
        if (f7 == 0.0f) {
            this.f4365e.a(iVar3, 1.0f);
            this.f4365e.a(iVar4, -1.0f);
            return this;
        }
        float f8 = (f5 / f6) / (f7 / f6);
        this.f4365e.a(iVar, 1.0f);
        this.f4365e.a(iVar2, -1.0f);
        this.f4365e.a(iVar4, f8);
        this.f4365e.a(iVar3, -f8);
        return this;
    }

    public b m(i iVar, int i5) {
        if (i5 < 0) {
            this.f4362b = i5 * (-1);
            this.f4365e.a(iVar, 1.0f);
            return this;
        }
        this.f4362b = i5;
        this.f4365e.a(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i5) {
        boolean z4 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z4 = true;
            }
            this.f4362b = i5;
        }
        if (z4) {
            this.f4365e.a(iVar, 1.0f);
            this.f4365e.a(iVar2, -1.0f);
            return this;
        }
        this.f4365e.a(iVar, -1.0f);
        this.f4365e.a(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i5) {
        boolean z4 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z4 = true;
            }
            this.f4362b = i5;
        }
        if (z4) {
            this.f4365e.a(iVar, 1.0f);
            this.f4365e.a(iVar2, -1.0f);
            this.f4365e.a(iVar3, -1.0f);
            return this;
        }
        this.f4365e.a(iVar, -1.0f);
        this.f4365e.a(iVar2, 1.0f);
        this.f4365e.a(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i5) {
        boolean z4 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z4 = true;
            }
            this.f4362b = i5;
        }
        if (z4) {
            this.f4365e.a(iVar, 1.0f);
            this.f4365e.a(iVar2, -1.0f);
            this.f4365e.a(iVar3, 1.0f);
            return this;
        }
        this.f4365e.a(iVar, -1.0f);
        this.f4365e.a(iVar2, 1.0f);
        this.f4365e.a(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f5) {
        this.f4365e.a(iVar3, 0.5f);
        this.f4365e.a(iVar4, 0.5f);
        this.f4365e.a(iVar, -0.5f);
        this.f4365e.a(iVar2, -0.5f);
        this.f4362b = -f5;
        return this;
    }

    void r() {
        float f5 = this.f4362b;
        if (f5 < 0.0f) {
            this.f4362b = f5 * (-1.0f);
            this.f4365e.c();
        }
    }

    boolean s() {
        i iVar = this.f4361a;
        if (iVar != null) {
            return iVar.f4419j == i.a.UNRESTRICTED || this.f4362b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f4365e.h(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    void x(i iVar) {
        i iVar2 = this.f4361a;
        if (iVar2 != null) {
            this.f4365e.a(iVar2, -1.0f);
            this.f4361a.f4413d = -1;
            this.f4361a = null;
        }
        float fD = this.f4365e.d(iVar, true) * (-1.0f);
        this.f4361a = iVar;
        if (fD == 1.0f) {
            return;
        }
        this.f4362b /= fD;
        this.f4365e.k(fD);
    }

    public void y() {
        this.f4361a = null;
        this.f4365e.clear();
        this.f4362b = 0.0f;
        this.f4366f = false;
    }

    String z() {
        boolean z4;
        String str = (this.f4361a == null ? "0" : "" + this.f4361a) + " = ";
        if (this.f4362b != 0.0f) {
            str = str + this.f4362b;
            z4 = true;
        } else {
            z4 = false;
        }
        int iF = this.f4365e.f();
        for (int i5 = 0; i5 < iF; i5++) {
            i iVarB = this.f4365e.b(i5);
            if (iVarB != null) {
                float fI = this.f4365e.i(i5);
                if (fI != 0.0f) {
                    String string = iVarB.toString();
                    if (z4) {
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
                    z4 = true;
                }
            }
        }
        if (z4) {
            return str;
        }
        return str + "0.0";
    }

    public b(c cVar) {
        this.f4365e = new U.a(this, cVar);
    }
}
