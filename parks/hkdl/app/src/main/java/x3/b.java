package x3;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f22812e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f22808a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f22809b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f22810c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f22811d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f22813f = false;

    public interface a {
        i a(int i6);

        boolean b(i iVar);

        float c(b bVar, boolean z6);

        void clear();

        void d(float f6);

        float e(i iVar, boolean z6);

        void f();

        float g(i iVar);

        int h();

        void i(i iVar, float f6);

        float j(int i6);

        void k(i iVar, float f6, boolean z6);
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.f22869m <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int iH = this.f22812e.h();
        i iVar2 = null;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < iH; i6++) {
            float fJ = this.f22812e.j(i6);
            if (fJ < 0.0f) {
                i iVarA = this.f22812e.a(i6);
                if ((zArr == null || !zArr[iVarA.f22859c]) && iVarA != iVar && (((aVar = iVarA.f22866j) == i.a.SLACK || aVar == i.a.ERROR) && fJ < f6)) {
                    f6 = fJ;
                    iVar2 = iVarA;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z6) {
        if (iVar == null || !iVar.f22863g) {
            return;
        }
        this.f22809b += iVar.f22862f * this.f22812e.g(iVar);
        this.f22812e.e(iVar, z6);
        if (z6) {
            iVar.e(this);
        }
        if (d.f22820t && this.f22812e.h() == 0) {
            this.f22813f = true;
            dVar.f22826a = true;
        }
    }

    public void B(d dVar, b bVar, boolean z6) {
        this.f22809b += bVar.f22809b * this.f22812e.c(bVar, z6);
        if (z6) {
            bVar.f22808a.e(this);
        }
        if (d.f22820t && this.f22808a != null && this.f22812e.h() == 0) {
            this.f22813f = true;
            dVar.f22826a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z6) {
        if (iVar == null || !iVar.f22870n) {
            return;
        }
        float fG = this.f22812e.g(iVar);
        this.f22809b += iVar.f22872p * fG;
        this.f22812e.e(iVar, z6);
        if (z6) {
            iVar.e(this);
        }
        this.f22812e.k(dVar.f22839n.f22817d[iVar.f22871o], fG, z6);
        if (d.f22820t && this.f22812e.h() == 0) {
            this.f22813f = true;
            dVar.f22826a = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f22832g.length == 0) {
            return;
        }
        boolean z6 = false;
        while (!z6) {
            int iH = this.f22812e.h();
            for (int i6 = 0; i6 < iH; i6++) {
                i iVarA = this.f22812e.a(i6);
                if (iVarA.f22860d != -1 || iVarA.f22863g || iVarA.f22870n) {
                    this.f22811d.add(iVarA);
                }
            }
            int size = this.f22811d.size();
            if (size > 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    i iVar = this.f22811d.get(i7);
                    if (iVar.f22863g) {
                        A(dVar, iVar, true);
                    } else if (iVar.f22870n) {
                        C(dVar, iVar, true);
                    } else {
                        B(dVar, dVar.f22832g[iVar.f22860d], true);
                    }
                }
                this.f22811d.clear();
            } else {
                z6 = true;
            }
        }
        if (d.f22820t && this.f22808a != null && this.f22812e.h() == 0) {
            this.f22813f = true;
            dVar.f22826a = true;
        }
    }

    @Override // x3.d.a
    public void a(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f22808a = null;
            this.f22812e.clear();
            for (int i6 = 0; i6 < bVar.f22812e.h(); i6++) {
                this.f22812e.k(bVar.f22812e.a(i6), bVar.f22812e.j(i6), true);
            }
        }
    }

    @Override // x3.d.a
    public void b(i iVar) {
        int i6 = iVar.f22861e;
        float f6 = 1.0f;
        if (i6 != 1) {
            if (i6 == 2) {
                f6 = 1000.0f;
            } else if (i6 == 3) {
                f6 = 1000000.0f;
            } else if (i6 == 4) {
                f6 = 1.0E9f;
            } else if (i6 == 5) {
                f6 = 1.0E12f;
            }
        }
        this.f22812e.i(iVar, f6);
    }

    @Override // x3.d.a
    public i c(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // x3.d.a
    public void clear() {
        this.f22812e.clear();
        this.f22808a = null;
        this.f22809b = 0.0f;
    }

    public b d(d dVar, int i6) {
        this.f22812e.i(dVar.o(i6, "ep"), 1.0f);
        this.f22812e.i(dVar.o(i6, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i6) {
        this.f22812e.i(iVar, i6);
        return this;
    }

    boolean f(d dVar) {
        boolean z6;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z6 = true;
        } else {
            x(iVarG);
            z6 = false;
        }
        if (this.f22812e.h() == 0) {
            this.f22813f = true;
        }
        return z6;
    }

    i g(d dVar) {
        int iH = this.f22812e.h();
        i iVar = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        boolean z6 = false;
        boolean z7 = false;
        i iVar2 = null;
        for (int i6 = 0; i6 < iH; i6++) {
            float fJ = this.f22812e.j(i6);
            i iVarA = this.f22812e.a(i6);
            if (iVarA.f22866j == i.a.UNRESTRICTED) {
                if (iVar == null || f6 > fJ) {
                    boolean zU = u(iVarA, dVar);
                    z6 = zU;
                    f6 = fJ;
                    iVar = iVarA;
                } else if (!z6 && u(iVarA, dVar)) {
                    f6 = fJ;
                    iVar = iVarA;
                    z6 = true;
                }
            } else if (iVar == null && fJ < 0.0f) {
                if (iVar2 == null || f7 > fJ) {
                    boolean zU2 = u(iVarA, dVar);
                    z7 = zU2;
                    f7 = fJ;
                    iVar2 = iVarA;
                } else if (!z7 && u(iVarA, dVar)) {
                    f7 = fJ;
                    iVar2 = iVarA;
                    z7 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // x3.d.a
    public i getKey() {
        return this.f22808a;
    }

    b h(i iVar, i iVar2, int i6, float f6, i iVar3, i iVar4, int i7) {
        if (iVar2 == iVar3) {
            this.f22812e.i(iVar, 1.0f);
            this.f22812e.i(iVar4, 1.0f);
            this.f22812e.i(iVar2, -2.0f);
            return this;
        }
        if (f6 == 0.5f) {
            this.f22812e.i(iVar, 1.0f);
            this.f22812e.i(iVar2, -1.0f);
            this.f22812e.i(iVar3, -1.0f);
            this.f22812e.i(iVar4, 1.0f);
            if (i6 > 0 || i7 > 0) {
                this.f22809b = (-i6) + i7;
                return this;
            }
        } else {
            if (f6 <= 0.0f) {
                this.f22812e.i(iVar, -1.0f);
                this.f22812e.i(iVar2, 1.0f);
                this.f22809b = i6;
                return this;
            }
            if (f6 >= 1.0f) {
                this.f22812e.i(iVar4, -1.0f);
                this.f22812e.i(iVar3, 1.0f);
                this.f22809b = -i7;
                return this;
            }
            float f7 = 1.0f - f6;
            this.f22812e.i(iVar, f7 * 1.0f);
            this.f22812e.i(iVar2, f7 * (-1.0f));
            this.f22812e.i(iVar3, (-1.0f) * f6);
            this.f22812e.i(iVar4, 1.0f * f6);
            if (i6 > 0 || i7 > 0) {
                this.f22809b = ((-i6) * f7) + (i7 * f6);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i6) {
        this.f22808a = iVar;
        float f6 = i6;
        iVar.f22862f = f6;
        this.f22809b = f6;
        this.f22813f = true;
        return this;
    }

    @Override // x3.d.a
    public boolean isEmpty() {
        return this.f22808a == null && this.f22809b == 0.0f && this.f22812e.h() == 0;
    }

    b j(i iVar, i iVar2, float f6) {
        this.f22812e.i(iVar, -1.0f);
        this.f22812e.i(iVar2, f6);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f6) {
        this.f22812e.i(iVar, -1.0f);
        this.f22812e.i(iVar2, 1.0f);
        this.f22812e.i(iVar3, f6);
        this.f22812e.i(iVar4, -f6);
        return this;
    }

    public b l(float f6, float f7, float f8, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f22809b = 0.0f;
        if (f7 == 0.0f || f6 == f8) {
            this.f22812e.i(iVar, 1.0f);
            this.f22812e.i(iVar2, -1.0f);
            this.f22812e.i(iVar4, 1.0f);
            this.f22812e.i(iVar3, -1.0f);
            return this;
        }
        if (f6 == 0.0f) {
            this.f22812e.i(iVar, 1.0f);
            this.f22812e.i(iVar2, -1.0f);
            return this;
        }
        if (f8 == 0.0f) {
            this.f22812e.i(iVar3, 1.0f);
            this.f22812e.i(iVar4, -1.0f);
            return this;
        }
        float f9 = (f6 / f7) / (f8 / f7);
        this.f22812e.i(iVar, 1.0f);
        this.f22812e.i(iVar2, -1.0f);
        this.f22812e.i(iVar4, f9);
        this.f22812e.i(iVar3, -f9);
        return this;
    }

    public b m(i iVar, int i6) {
        if (i6 < 0) {
            this.f22809b = i6 * (-1);
            this.f22812e.i(iVar, 1.0f);
            return this;
        }
        this.f22809b = i6;
        this.f22812e.i(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i6) {
        boolean z6 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z6 = true;
            }
            this.f22809b = i6;
        }
        if (z6) {
            this.f22812e.i(iVar, 1.0f);
            this.f22812e.i(iVar2, -1.0f);
            return this;
        }
        this.f22812e.i(iVar, -1.0f);
        this.f22812e.i(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i6) {
        boolean z6 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z6 = true;
            }
            this.f22809b = i6;
        }
        if (z6) {
            this.f22812e.i(iVar, 1.0f);
            this.f22812e.i(iVar2, -1.0f);
            this.f22812e.i(iVar3, -1.0f);
            return this;
        }
        this.f22812e.i(iVar, -1.0f);
        this.f22812e.i(iVar2, 1.0f);
        this.f22812e.i(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i6) {
        boolean z6 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z6 = true;
            }
            this.f22809b = i6;
        }
        if (z6) {
            this.f22812e.i(iVar, 1.0f);
            this.f22812e.i(iVar2, -1.0f);
            this.f22812e.i(iVar3, 1.0f);
            return this;
        }
        this.f22812e.i(iVar, -1.0f);
        this.f22812e.i(iVar2, 1.0f);
        this.f22812e.i(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f6) {
        this.f22812e.i(iVar3, 0.5f);
        this.f22812e.i(iVar4, 0.5f);
        this.f22812e.i(iVar, -0.5f);
        this.f22812e.i(iVar2, -0.5f);
        this.f22809b = -f6;
        return this;
    }

    void r() {
        float f6 = this.f22809b;
        if (f6 < 0.0f) {
            this.f22809b = f6 * (-1.0f);
            this.f22812e.f();
        }
    }

    boolean s() {
        i iVar = this.f22808a;
        if (iVar != null) {
            return iVar.f22866j == i.a.UNRESTRICTED || this.f22809b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f22812e.b(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    void x(i iVar) {
        i iVar2 = this.f22808a;
        if (iVar2 != null) {
            this.f22812e.i(iVar2, -1.0f);
            this.f22808a.f22860d = -1;
            this.f22808a = null;
        }
        float fE = this.f22812e.e(iVar, true) * (-1.0f);
        this.f22808a = iVar;
        if (fE == 1.0f) {
            return;
        }
        this.f22809b /= fE;
        this.f22812e.d(fE);
    }

    public void y() {
        this.f22808a = null;
        this.f22812e.clear();
        this.f22809b = 0.0f;
        this.f22813f = false;
    }

    String z() {
        boolean z6;
        String str = (this.f22808a == null ? "0" : "" + this.f22808a) + " = ";
        if (this.f22809b != 0.0f) {
            str = str + this.f22809b;
            z6 = true;
        } else {
            z6 = false;
        }
        int iH = this.f22812e.h();
        for (int i6 = 0; i6 < iH; i6++) {
            i iVarA = this.f22812e.a(i6);
            if (iVarA != null) {
                float fJ = this.f22812e.j(i6);
                if (fJ != 0.0f) {
                    String string = iVarA.toString();
                    if (z6) {
                        if (fJ > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fJ *= -1.0f;
                        }
                    } else if (fJ < 0.0f) {
                        str = str + "- ";
                        fJ *= -1.0f;
                    }
                    str = fJ == 1.0f ? str + string : str + fJ + " " + string;
                    z6 = true;
                }
            }
        }
        if (z6) {
            return str;
        }
        return str + "0.0";
    }

    public b(c cVar) {
        this.f22812e = new x3.a(this, cVar);
    }
}
