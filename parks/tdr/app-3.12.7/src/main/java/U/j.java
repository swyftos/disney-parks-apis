package U;

import java.util.Arrays;

/* JADX INFO: compiled from: SolverVariableValues.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f11538n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11539a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11540b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11541c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f11542d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f11543e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f11544f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f11545g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f11546h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f11547i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f11548j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f11549k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f11550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f11551m;

    j(b bVar, c cVar) {
        this.f11550l = bVar;
        this.f11551m = cVar;
        clear();
    }

    private void l(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f11517c % this.f11541c;
        int[] iArr2 = this.f11542d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f11543e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f11543e[i10] = -1;
    }

    private void m(int i10, i iVar, float f10) {
        this.f11544f[i10] = iVar.f11517c;
        this.f11545g[i10] = f10;
        this.f11546h[i10] = -1;
        this.f11547i[i10] = -1;
        iVar.a(this.f11550l);
        iVar.f11527m++;
        this.f11548j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f11540b; i10++) {
            if (this.f11544f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f11540b * 2;
        this.f11544f = Arrays.copyOf(this.f11544f, i10);
        this.f11545g = Arrays.copyOf(this.f11545g, i10);
        this.f11546h = Arrays.copyOf(this.f11546h, i10);
        this.f11547i = Arrays.copyOf(this.f11547i, i10);
        this.f11543e = Arrays.copyOf(this.f11543e, i10);
        for (int i11 = this.f11540b; i11 < i10; i11++) {
            this.f11544f[i11] = -1;
            this.f11543e[i11] = -1;
        }
        this.f11540b = i10;
    }

    private void q(int i10, i iVar, float f10) {
        int iN = n();
        m(iN, iVar, f10);
        if (i10 != -1) {
            this.f11546h[iN] = i10;
            int[] iArr = this.f11547i;
            iArr[iN] = iArr[i10];
            iArr[i10] = iN;
        } else {
            this.f11546h[iN] = -1;
            if (this.f11548j > 0) {
                this.f11547i[iN] = this.f11549k;
                this.f11549k = iN;
            } else {
                this.f11547i[iN] = -1;
            }
        }
        int i11 = this.f11547i[iN];
        if (i11 != -1) {
            this.f11546h[i11] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f11517c;
        int i12 = i11 % this.f11541c;
        int[] iArr2 = this.f11542d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f11544f[i13] == i11) {
            int[] iArr3 = this.f11543e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f11543e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f11544f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f11544f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // U.b.a
    public void a(i iVar, float f10) {
        float f11 = f11538n;
        if (f10 > (-f11) && f10 < f11) {
            d(iVar, true);
            return;
        }
        if (this.f11548j == 0) {
            m(0, iVar, f10);
            l(iVar, 0);
            this.f11549k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f11545g[iP] = f10;
            return;
        }
        if (this.f11548j + 1 >= this.f11540b) {
            o();
        }
        int i10 = this.f11548j;
        int i11 = this.f11549k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f11544f[i11];
            int i15 = iVar.f11517c;
            if (i14 == i15) {
                this.f11545g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f11547i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, iVar, f10);
    }

    @Override // U.b.a
    public i b(int i10) {
        int i11 = this.f11548j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f11549k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f11551m.f11475d[this.f11544f[i12]];
            }
            i12 = this.f11547i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // U.b.a
    public void c() {
        int i10 = this.f11548j;
        int i11 = this.f11549k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f11545g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f11547i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // U.b.a
    public void clear() {
        int i10 = this.f11548j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarB = b(i11);
            if (iVarB != null) {
                iVarB.i(this.f11550l);
            }
        }
        for (int i12 = 0; i12 < this.f11540b; i12++) {
            this.f11544f[i12] = -1;
            this.f11543e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f11541c; i13++) {
            this.f11542d[i13] = -1;
        }
        this.f11548j = 0;
        this.f11549k = -1;
    }

    @Override // U.b.a
    public float d(i iVar, boolean z10) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f10 = this.f11545g[iP];
        if (this.f11549k == iP) {
            this.f11549k = this.f11547i[iP];
        }
        this.f11544f[iP] = -1;
        int[] iArr = this.f11546h;
        int i10 = iArr[iP];
        if (i10 != -1) {
            int[] iArr2 = this.f11547i;
            iArr2[i10] = iArr2[iP];
        }
        int i11 = this.f11547i[iP];
        if (i11 != -1) {
            iArr[i11] = iArr[iP];
        }
        this.f11548j--;
        iVar.f11527m--;
        if (z10) {
            iVar.i(this.f11550l);
        }
        return f10;
    }

    @Override // U.b.a
    public float e(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f11545g[iP];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public int f() {
        return this.f11548j;
    }

    @Override // U.b.a
    public float g(b bVar, boolean z10) {
        float fE = e(bVar.f11466a);
        d(bVar.f11466a, z10);
        j jVar = (j) bVar.f11470e;
        int iF = jVar.f();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iF) {
            int i12 = jVar.f11544f[i11];
            if (i12 != -1) {
                j(this.f11551m.f11475d[i12], jVar.f11545g[i11] * fE, z10);
                i10++;
            }
            i11++;
        }
        return fE;
    }

    @Override // U.b.a
    public boolean h(i iVar) {
        return p(iVar) != -1;
    }

    @Override // U.b.a
    public float i(int i10) {
        int i11 = this.f11548j;
        int i12 = this.f11549k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f11545g[i12];
            }
            i12 = this.f11547i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // U.b.a
    public void j(i iVar, float f10, boolean z10) {
        float f11 = f11538n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iP = p(iVar);
            if (iP == -1) {
                a(iVar, f10);
                return;
            }
            float[] fArr = this.f11545g;
            float f12 = fArr[iP] + f10;
            fArr[iP] = f12;
            float f13 = f11538n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iP] = 0.0f;
            d(iVar, z10);
        }
    }

    @Override // U.b.a
    public void k(float f10) {
        int i10 = this.f11548j;
        int i11 = this.f11549k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f11545g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f11547i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f11548j != 0 && iVar != null) {
            int i10 = iVar.f11517c;
            int i11 = this.f11542d[i10 % this.f11541c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f11544f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f11543e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f11544f[i11] != i10);
            if (i11 != -1 && this.f11544f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f11548j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarB = b(i11);
            if (iVarB != null) {
                String str2 = str + iVarB + " = " + i(i11) + " ";
                int iP = p(iVarB);
                String str3 = str2 + "[p: ";
                String str4 = (this.f11546h[iP] != -1 ? str3 + this.f11551m.f11475d[this.f11544f[this.f11546h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f11547i[iP] != -1 ? str4 + this.f11551m.f11475d[this.f11544f[this.f11547i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
