package U;

import java.util.Arrays;

/* JADX INFO: compiled from: SolverVariableValues.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f4433n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4434a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4435b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4436c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f4437d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f4438e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f4439f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f4440g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f4441h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f4442i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f4443j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f4444k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f4445l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f4446m;

    j(b bVar, c cVar) {
        this.f4445l = bVar;
        this.f4446m = cVar;
        clear();
    }

    private void l(i iVar, int i5) {
        int[] iArr;
        int i6 = iVar.f4412c % this.f4436c;
        int[] iArr2 = this.f4437d;
        int i7 = iArr2[i6];
        if (i7 == -1) {
            iArr2[i6] = i5;
        } else {
            while (true) {
                iArr = this.f4438e;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    break;
                } else {
                    i7 = i8;
                }
            }
            iArr[i7] = i5;
        }
        this.f4438e[i5] = -1;
    }

    private void m(int i5, i iVar, float f5) {
        this.f4439f[i5] = iVar.f4412c;
        this.f4440g[i5] = f5;
        this.f4441h[i5] = -1;
        this.f4442i[i5] = -1;
        iVar.a(this.f4445l);
        iVar.f4422m++;
        this.f4443j++;
    }

    private int n() {
        for (int i5 = 0; i5 < this.f4435b; i5++) {
            if (this.f4439f[i5] == -1) {
                return i5;
            }
        }
        return -1;
    }

    private void o() {
        int i5 = this.f4435b * 2;
        this.f4439f = Arrays.copyOf(this.f4439f, i5);
        this.f4440g = Arrays.copyOf(this.f4440g, i5);
        this.f4441h = Arrays.copyOf(this.f4441h, i5);
        this.f4442i = Arrays.copyOf(this.f4442i, i5);
        this.f4438e = Arrays.copyOf(this.f4438e, i5);
        for (int i6 = this.f4435b; i6 < i5; i6++) {
            this.f4439f[i6] = -1;
            this.f4438e[i6] = -1;
        }
        this.f4435b = i5;
    }

    private void q(int i5, i iVar, float f5) {
        int iN = n();
        m(iN, iVar, f5);
        if (i5 != -1) {
            this.f4441h[iN] = i5;
            int[] iArr = this.f4442i;
            iArr[iN] = iArr[i5];
            iArr[i5] = iN;
        } else {
            this.f4441h[iN] = -1;
            if (this.f4443j > 0) {
                this.f4442i[iN] = this.f4444k;
                this.f4444k = iN;
            } else {
                this.f4442i[iN] = -1;
            }
        }
        int i6 = this.f4442i[iN];
        if (i6 != -1) {
            this.f4441h[i6] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i5;
        int i6 = iVar.f4412c;
        int i7 = i6 % this.f4436c;
        int[] iArr2 = this.f4437d;
        int i8 = iArr2[i7];
        if (i8 == -1) {
            return;
        }
        if (this.f4439f[i8] == i6) {
            int[] iArr3 = this.f4438e;
            iArr2[i7] = iArr3[i8];
            iArr3[i8] = -1;
            return;
        }
        while (true) {
            iArr = this.f4438e;
            i5 = iArr[i8];
            if (i5 == -1 || this.f4439f[i5] == i6) {
                break;
            } else {
                i8 = i5;
            }
        }
        if (i5 == -1 || this.f4439f[i5] != i6) {
            return;
        }
        iArr[i8] = iArr[i5];
        iArr[i5] = -1;
    }

    @Override // U.b.a
    public void a(i iVar, float f5) {
        float f6 = f4433n;
        if (f5 > (-f6) && f5 < f6) {
            d(iVar, true);
            return;
        }
        if (this.f4443j == 0) {
            m(0, iVar, f5);
            l(iVar, 0);
            this.f4444k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f4440g[iP] = f5;
            return;
        }
        if (this.f4443j + 1 >= this.f4435b) {
            o();
        }
        int i5 = this.f4443j;
        int i6 = this.f4444k;
        int i7 = -1;
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = this.f4439f[i6];
            int i10 = iVar.f4412c;
            if (i9 == i10) {
                this.f4440g[i6] = f5;
                return;
            }
            if (i9 < i10) {
                i7 = i6;
            }
            i6 = this.f4442i[i6];
            if (i6 == -1) {
                break;
            }
        }
        q(i7, iVar, f5);
    }

    @Override // U.b.a
    public i b(int i5) {
        int i6 = this.f4443j;
        if (i6 == 0) {
            return null;
        }
        int i7 = this.f4444k;
        for (int i8 = 0; i8 < i6; i8++) {
            if (i8 == i5 && i7 != -1) {
                return this.f4446m.f4370d[this.f4439f[i7]];
            }
            i7 = this.f4442i[i7];
            if (i7 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // U.b.a
    public void c() {
        int i5 = this.f4443j;
        int i6 = this.f4444k;
        for (int i7 = 0; i7 < i5; i7++) {
            float[] fArr = this.f4440g;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f4442i[i6];
            if (i6 == -1) {
                return;
            }
        }
    }

    @Override // U.b.a
    public void clear() {
        int i5 = this.f4443j;
        for (int i6 = 0; i6 < i5; i6++) {
            i iVarB = b(i6);
            if (iVarB != null) {
                iVarB.i(this.f4445l);
            }
        }
        for (int i7 = 0; i7 < this.f4435b; i7++) {
            this.f4439f[i7] = -1;
            this.f4438e[i7] = -1;
        }
        for (int i8 = 0; i8 < this.f4436c; i8++) {
            this.f4437d[i8] = -1;
        }
        this.f4443j = 0;
        this.f4444k = -1;
    }

    @Override // U.b.a
    public float d(i iVar, boolean z4) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f5 = this.f4440g[iP];
        if (this.f4444k == iP) {
            this.f4444k = this.f4442i[iP];
        }
        this.f4439f[iP] = -1;
        int[] iArr = this.f4441h;
        int i5 = iArr[iP];
        if (i5 != -1) {
            int[] iArr2 = this.f4442i;
            iArr2[i5] = iArr2[iP];
        }
        int i6 = this.f4442i[iP];
        if (i6 != -1) {
            iArr[i6] = iArr[iP];
        }
        this.f4443j--;
        iVar.f4422m--;
        if (z4) {
            iVar.i(this.f4445l);
        }
        return f5;
    }

    @Override // U.b.a
    public float e(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f4440g[iP];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public int f() {
        return this.f4443j;
    }

    @Override // U.b.a
    public float g(b bVar, boolean z4) {
        float fE = e(bVar.f4361a);
        d(bVar.f4361a, z4);
        j jVar = (j) bVar.f4365e;
        int iF = jVar.f();
        int i5 = 0;
        int i6 = 0;
        while (i5 < iF) {
            int i7 = jVar.f4439f[i6];
            if (i7 != -1) {
                j(this.f4446m.f4370d[i7], jVar.f4440g[i6] * fE, z4);
                i5++;
            }
            i6++;
        }
        return fE;
    }

    @Override // U.b.a
    public boolean h(i iVar) {
        return p(iVar) != -1;
    }

    @Override // U.b.a
    public float i(int i5) {
        int i6 = this.f4443j;
        int i7 = this.f4444k;
        for (int i8 = 0; i8 < i6; i8++) {
            if (i8 == i5) {
                return this.f4440g[i7];
            }
            i7 = this.f4442i[i7];
            if (i7 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // U.b.a
    public void j(i iVar, float f5, boolean z4) {
        float f6 = f4433n;
        if (f5 <= (-f6) || f5 >= f6) {
            int iP = p(iVar);
            if (iP == -1) {
                a(iVar, f5);
                return;
            }
            float[] fArr = this.f4440g;
            float f7 = fArr[iP] + f5;
            fArr[iP] = f7;
            float f8 = f4433n;
            if (f7 <= (-f8) || f7 >= f8) {
                return;
            }
            fArr[iP] = 0.0f;
            d(iVar, z4);
        }
    }

    @Override // U.b.a
    public void k(float f5) {
        int i5 = this.f4443j;
        int i6 = this.f4444k;
        for (int i7 = 0; i7 < i5; i7++) {
            float[] fArr = this.f4440g;
            fArr[i6] = fArr[i6] / f5;
            i6 = this.f4442i[i6];
            if (i6 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f4443j != 0 && iVar != null) {
            int i5 = iVar.f4412c;
            int i6 = this.f4437d[i5 % this.f4436c];
            if (i6 == -1) {
                return -1;
            }
            if (this.f4439f[i6] == i5) {
                return i6;
            }
            do {
                i6 = this.f4438e[i6];
                if (i6 == -1) {
                    break;
                }
            } while (this.f4439f[i6] != i5);
            if (i6 != -1 && this.f4439f[i6] == i5) {
                return i6;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i5 = this.f4443j;
        for (int i6 = 0; i6 < i5; i6++) {
            i iVarB = b(i6);
            if (iVarB != null) {
                String str2 = str + iVarB + " = " + i(i6) + " ";
                int iP = p(iVarB);
                String str3 = str2 + "[p: ";
                String str4 = (this.f4441h[iP] != -1 ? str3 + this.f4446m.f4370d[this.f4439f[this.f4441h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f4442i[iP] != -1 ? str4 + this.f4446m.f4370d[this.f4439f[this.f4442i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
