package b4;

import androidx.camera.core.processing.util.GLUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f8249e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f8245a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f8246b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f8247c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f8248d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f8250f = false;

    public interface a {
        float a(b bVar, boolean z5);

        i b(int i6);

        boolean c(i iVar);

        void clear();

        float d(i iVar, boolean z5);

        void e(float f6);

        float f(i iVar);

        int g();

        void h(i iVar, float f6);

        float i(int i6);

        void invert();

        void j(i iVar, float f6, boolean z5);
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.f8306m <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int iG = this.f8249e.g();
        i iVar2 = null;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < iG; i6++) {
            float fI = this.f8249e.i(i6);
            if (fI < 0.0f) {
                i iVarB = this.f8249e.b(i6);
                if ((zArr == null || !zArr[iVarB.f8296c]) && iVarB != iVar && (((aVar = iVarB.f8303j) == i.a.SLACK || aVar == i.a.ERROR) && fI < f6)) {
                    f6 = fI;
                    iVar2 = iVarB;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z5) {
        if (iVar == null || !iVar.f8300g) {
            return;
        }
        this.f8246b += iVar.f8299f * this.f8249e.f(iVar);
        this.f8249e.d(iVar, z5);
        if (z5) {
            iVar.e(this);
        }
        if (d.f8257t && this.f8249e.g() == 0) {
            this.f8250f = true;
            dVar.f8263a = true;
        }
    }

    public void B(d dVar, b bVar, boolean z5) {
        this.f8246b += bVar.f8246b * this.f8249e.a(bVar, z5);
        if (z5) {
            bVar.f8245a.e(this);
        }
        if (d.f8257t && this.f8245a != null && this.f8249e.g() == 0) {
            this.f8250f = true;
            dVar.f8263a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z5) {
        if (iVar == null || !iVar.f8307n) {
            return;
        }
        float f6 = this.f8249e.f(iVar);
        this.f8246b += iVar.f8309p * f6;
        this.f8249e.d(iVar, z5);
        if (z5) {
            iVar.e(this);
        }
        this.f8249e.j(dVar.f8276n.f8254d[iVar.f8308o], f6, z5);
        if (d.f8257t && this.f8249e.g() == 0) {
            this.f8250f = true;
            dVar.f8263a = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f8269g.length == 0) {
            return;
        }
        boolean z5 = false;
        while (!z5) {
            int iG = this.f8249e.g();
            for (int i6 = 0; i6 < iG; i6++) {
                i iVarB = this.f8249e.b(i6);
                if (iVarB.f8297d != -1 || iVarB.f8300g || iVarB.f8307n) {
                    this.f8248d.add(iVarB);
                }
            }
            int size = this.f8248d.size();
            if (size > 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    i iVar = this.f8248d.get(i7);
                    if (iVar.f8300g) {
                        A(dVar, iVar, true);
                    } else if (iVar.f8307n) {
                        C(dVar, iVar, true);
                    } else {
                        B(dVar, dVar.f8269g[iVar.f8297d], true);
                    }
                }
                this.f8248d.clear();
            } else {
                z5 = true;
            }
        }
        if (d.f8257t && this.f8245a != null && this.f8249e.g() == 0) {
            this.f8250f = true;
            dVar.f8263a = true;
        }
    }

    @Override // b4.d.a
    public i a(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // b4.d.a
    public void b(i iVar) {
        int i6 = iVar.f8298e;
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
        this.f8249e.h(iVar, f6);
    }

    @Override // b4.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f8245a = null;
            this.f8249e.clear();
            for (int i6 = 0; i6 < bVar.f8249e.g(); i6++) {
                this.f8249e.j(bVar.f8249e.b(i6), bVar.f8249e.i(i6), true);
            }
        }
    }

    @Override // b4.d.a
    public void clear() {
        this.f8249e.clear();
        this.f8245a = null;
        this.f8246b = 0.0f;
    }

    public b d(d dVar, int i6) {
        this.f8249e.h(dVar.o(i6, "ep"), 1.0f);
        this.f8249e.h(dVar.o(i6, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i6) {
        this.f8249e.h(iVar, i6);
        return this;
    }

    boolean f(d dVar) {
        boolean z5;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z5 = true;
        } else {
            x(iVarG);
            z5 = false;
        }
        if (this.f8249e.g() == 0) {
            this.f8250f = true;
        }
        return z5;
    }

    i g(d dVar) {
        int iG = this.f8249e.g();
        i iVar = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        boolean z5 = false;
        boolean z6 = false;
        i iVar2 = null;
        for (int i6 = 0; i6 < iG; i6++) {
            float fI = this.f8249e.i(i6);
            i iVarB = this.f8249e.b(i6);
            if (iVarB.f8303j == i.a.UNRESTRICTED) {
                if (iVar == null || f6 > fI) {
                    boolean zU = u(iVarB, dVar);
                    z5 = zU;
                    f6 = fI;
                    iVar = iVarB;
                } else if (!z5 && u(iVarB, dVar)) {
                    f6 = fI;
                    iVar = iVarB;
                    z5 = true;
                }
            } else if (iVar == null && fI < 0.0f) {
                if (iVar2 == null || f7 > fI) {
                    boolean zU2 = u(iVarB, dVar);
                    z6 = zU2;
                    f7 = fI;
                    iVar2 = iVarB;
                } else if (!z6 && u(iVarB, dVar)) {
                    f7 = fI;
                    iVar2 = iVarB;
                    z6 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // b4.d.a
    public i getKey() {
        return this.f8245a;
    }

    b h(i iVar, i iVar2, int i6, float f6, i iVar3, i iVar4, int i7) {
        if (iVar2 == iVar3) {
            this.f8249e.h(iVar, 1.0f);
            this.f8249e.h(iVar4, 1.0f);
            this.f8249e.h(iVar2, -2.0f);
            return this;
        }
        if (f6 == 0.5f) {
            this.f8249e.h(iVar, 1.0f);
            this.f8249e.h(iVar2, -1.0f);
            this.f8249e.h(iVar3, -1.0f);
            this.f8249e.h(iVar4, 1.0f);
            if (i6 > 0 || i7 > 0) {
                this.f8246b = (-i6) + i7;
                return this;
            }
        } else {
            if (f6 <= 0.0f) {
                this.f8249e.h(iVar, -1.0f);
                this.f8249e.h(iVar2, 1.0f);
                this.f8246b = i6;
                return this;
            }
            if (f6 >= 1.0f) {
                this.f8249e.h(iVar4, -1.0f);
                this.f8249e.h(iVar3, 1.0f);
                this.f8246b = -i7;
                return this;
            }
            float f7 = 1.0f - f6;
            this.f8249e.h(iVar, f7 * 1.0f);
            this.f8249e.h(iVar2, f7 * (-1.0f));
            this.f8249e.h(iVar3, (-1.0f) * f6);
            this.f8249e.h(iVar4, 1.0f * f6);
            if (i6 > 0 || i7 > 0) {
                this.f8246b = ((-i6) * f7) + (i7 * f6);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i6) {
        this.f8245a = iVar;
        float f6 = i6;
        iVar.f8299f = f6;
        this.f8246b = f6;
        this.f8250f = true;
        return this;
    }

    @Override // b4.d.a
    public boolean isEmpty() {
        return this.f8245a == null && this.f8246b == 0.0f && this.f8249e.g() == 0;
    }

    b j(i iVar, i iVar2, float f6) {
        this.f8249e.h(iVar, -1.0f);
        this.f8249e.h(iVar2, f6);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f6) {
        this.f8249e.h(iVar, -1.0f);
        this.f8249e.h(iVar2, 1.0f);
        this.f8249e.h(iVar3, f6);
        this.f8249e.h(iVar4, -f6);
        return this;
    }

    public b l(float f6, float f7, float f8, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f8246b = 0.0f;
        if (f7 == 0.0f || f6 == f8) {
            this.f8249e.h(iVar, 1.0f);
            this.f8249e.h(iVar2, -1.0f);
            this.f8249e.h(iVar4, 1.0f);
            this.f8249e.h(iVar3, -1.0f);
            return this;
        }
        if (f6 == 0.0f) {
            this.f8249e.h(iVar, 1.0f);
            this.f8249e.h(iVar2, -1.0f);
            return this;
        }
        if (f8 == 0.0f) {
            this.f8249e.h(iVar3, 1.0f);
            this.f8249e.h(iVar4, -1.0f);
            return this;
        }
        float f9 = (f6 / f7) / (f8 / f7);
        this.f8249e.h(iVar, 1.0f);
        this.f8249e.h(iVar2, -1.0f);
        this.f8249e.h(iVar4, f9);
        this.f8249e.h(iVar3, -f9);
        return this;
    }

    public b m(i iVar, int i6) {
        if (i6 < 0) {
            this.f8246b = i6 * (-1);
            this.f8249e.h(iVar, 1.0f);
            return this;
        }
        this.f8246b = i6;
        this.f8249e.h(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f8246b = i6;
        }
        if (z5) {
            this.f8249e.h(iVar, 1.0f);
            this.f8249e.h(iVar2, -1.0f);
            return this;
        }
        this.f8249e.h(iVar, -1.0f);
        this.f8249e.h(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f8246b = i6;
        }
        if (z5) {
            this.f8249e.h(iVar, 1.0f);
            this.f8249e.h(iVar2, -1.0f);
            this.f8249e.h(iVar3, -1.0f);
            return this;
        }
        this.f8249e.h(iVar, -1.0f);
        this.f8249e.h(iVar2, 1.0f);
        this.f8249e.h(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f8246b = i6;
        }
        if (z5) {
            this.f8249e.h(iVar, 1.0f);
            this.f8249e.h(iVar2, -1.0f);
            this.f8249e.h(iVar3, 1.0f);
            return this;
        }
        this.f8249e.h(iVar, -1.0f);
        this.f8249e.h(iVar2, 1.0f);
        this.f8249e.h(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f6) {
        this.f8249e.h(iVar3, 0.5f);
        this.f8249e.h(iVar4, 0.5f);
        this.f8249e.h(iVar, -0.5f);
        this.f8249e.h(iVar2, -0.5f);
        this.f8246b = -f6;
        return this;
    }

    void r() {
        float f6 = this.f8246b;
        if (f6 < 0.0f) {
            this.f8246b = f6 * (-1.0f);
            this.f8249e.invert();
        }
    }

    boolean s() {
        i iVar = this.f8245a;
        if (iVar != null) {
            return iVar.f8303j == i.a.UNRESTRICTED || this.f8246b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f8249e.c(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    void x(i iVar) {
        i iVar2 = this.f8245a;
        if (iVar2 != null) {
            this.f8249e.h(iVar2, -1.0f);
            this.f8245a.f8297d = -1;
            this.f8245a = null;
        }
        float fD = this.f8249e.d(iVar, true) * (-1.0f);
        this.f8245a = iVar;
        if (fD == 1.0f) {
            return;
        }
        this.f8246b /= fD;
        this.f8249e.e(fD);
    }

    public void y() {
        this.f8245a = null;
        this.f8249e.clear();
        this.f8246b = 0.0f;
        this.f8250f = false;
    }

    String z() {
        boolean z5;
        String str = (this.f8245a == null ? "0" : "" + this.f8245a) + " = ";
        if (this.f8246b != 0.0f) {
            str = str + this.f8246b;
            z5 = true;
        } else {
            z5 = false;
        }
        int iG = this.f8249e.g();
        for (int i6 = 0; i6 < iG; i6++) {
            i iVarB = this.f8249e.b(i6);
            if (iVarB != null) {
                float fI = this.f8249e.i(i6);
                if (fI != 0.0f) {
                    String string = iVarB.toString();
                    if (z5) {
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
                    z5 = true;
                }
            }
        }
        if (z5) {
            return str;
        }
        return str + GLUtils.VERSION_UNKNOWN;
    }

    public b(c cVar) {
        this.f8249e = new b4.a(this, cVar);
    }
}
