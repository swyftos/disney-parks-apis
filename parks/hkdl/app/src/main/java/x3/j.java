package x3;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f22874n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22875a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22876b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22877c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f22878d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f22879e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f22880f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f22881g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f22882h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f22883i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f22884j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f22885k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f22886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f22887m;

    j(b bVar, c cVar) {
        this.f22886l = bVar;
        this.f22887m = cVar;
        clear();
    }

    private void l(i iVar, int i6) {
        int[] iArr;
        int i7 = iVar.f22859c % this.f22877c;
        int[] iArr2 = this.f22878d;
        int i8 = iArr2[i7];
        if (i8 == -1) {
            iArr2[i7] = i6;
        } else {
            while (true) {
                iArr = this.f22879e;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else {
                    i8 = i9;
                }
            }
            iArr[i8] = i6;
        }
        this.f22879e[i6] = -1;
    }

    private void m(int i6, i iVar, float f6) {
        this.f22880f[i6] = iVar.f22859c;
        this.f22881g[i6] = f6;
        this.f22882h[i6] = -1;
        this.f22883i[i6] = -1;
        iVar.b(this.f22886l);
        iVar.f22869m++;
        this.f22884j++;
    }

    private int n() {
        for (int i6 = 0; i6 < this.f22876b; i6++) {
            if (this.f22880f[i6] == -1) {
                return i6;
            }
        }
        return -1;
    }

    private void o() {
        int i6 = this.f22876b * 2;
        this.f22880f = Arrays.copyOf(this.f22880f, i6);
        this.f22881g = Arrays.copyOf(this.f22881g, i6);
        this.f22882h = Arrays.copyOf(this.f22882h, i6);
        this.f22883i = Arrays.copyOf(this.f22883i, i6);
        this.f22879e = Arrays.copyOf(this.f22879e, i6);
        for (int i7 = this.f22876b; i7 < i6; i7++) {
            this.f22880f[i7] = -1;
            this.f22879e[i7] = -1;
        }
        this.f22876b = i6;
    }

    private void q(int i6, i iVar, float f6) {
        int iN = n();
        m(iN, iVar, f6);
        if (i6 != -1) {
            this.f22882h[iN] = i6;
            int[] iArr = this.f22883i;
            iArr[iN] = iArr[i6];
            iArr[i6] = iN;
        } else {
            this.f22882h[iN] = -1;
            if (this.f22884j > 0) {
                this.f22883i[iN] = this.f22885k;
                this.f22885k = iN;
            } else {
                this.f22883i[iN] = -1;
            }
        }
        int i7 = this.f22883i[iN];
        if (i7 != -1) {
            this.f22882h[i7] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i6;
        int i7 = iVar.f22859c;
        int i8 = i7 % this.f22877c;
        int[] iArr2 = this.f22878d;
        int i9 = iArr2[i8];
        if (i9 == -1) {
            return;
        }
        if (this.f22880f[i9] == i7) {
            int[] iArr3 = this.f22879e;
            iArr2[i8] = iArr3[i9];
            iArr3[i9] = -1;
            return;
        }
        while (true) {
            iArr = this.f22879e;
            i6 = iArr[i9];
            if (i6 == -1 || this.f22880f[i6] == i7) {
                break;
            } else {
                i9 = i6;
            }
        }
        if (i6 == -1 || this.f22880f[i6] != i7) {
            return;
        }
        iArr[i9] = iArr[i6];
        iArr[i6] = -1;
    }

    @Override // x3.b.a
    public i a(int i6) {
        int i7 = this.f22884j;
        if (i7 == 0) {
            return null;
        }
        int i8 = this.f22885k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6 && i8 != -1) {
                return this.f22887m.f22817d[this.f22880f[i8]];
            }
            i8 = this.f22883i[i8];
            if (i8 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // x3.b.a
    public boolean b(i iVar) {
        return p(iVar) != -1;
    }

    @Override // x3.b.a
    public float c(b bVar, boolean z6) {
        float fG = g(bVar.f22808a);
        e(bVar.f22808a, z6);
        j jVar = (j) bVar.f22812e;
        int iH = jVar.h();
        int i6 = 0;
        int i7 = 0;
        while (i6 < iH) {
            int i8 = jVar.f22880f[i7];
            if (i8 != -1) {
                k(this.f22887m.f22817d[i8], jVar.f22881g[i7] * fG, z6);
                i6++;
            }
            i7++;
        }
        return fG;
    }

    @Override // x3.b.a
    public void clear() {
        int i6 = this.f22884j;
        for (int i7 = 0; i7 < i6; i7++) {
            i iVarA = a(i7);
            if (iVarA != null) {
                iVarA.e(this.f22886l);
            }
        }
        for (int i8 = 0; i8 < this.f22876b; i8++) {
            this.f22880f[i8] = -1;
            this.f22879e[i8] = -1;
        }
        for (int i9 = 0; i9 < this.f22877c; i9++) {
            this.f22878d[i9] = -1;
        }
        this.f22884j = 0;
        this.f22885k = -1;
    }

    @Override // x3.b.a
    public void d(float f6) {
        int i6 = this.f22884j;
        int i7 = this.f22885k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f22881g;
            fArr[i7] = fArr[i7] / f6;
            i7 = this.f22883i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    @Override // x3.b.a
    public float e(i iVar, boolean z6) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f6 = this.f22881g[iP];
        if (this.f22885k == iP) {
            this.f22885k = this.f22883i[iP];
        }
        this.f22880f[iP] = -1;
        int[] iArr = this.f22882h;
        int i6 = iArr[iP];
        if (i6 != -1) {
            int[] iArr2 = this.f22883i;
            iArr2[i6] = iArr2[iP];
        }
        int i7 = this.f22883i[iP];
        if (i7 != -1) {
            iArr[i7] = iArr[iP];
        }
        this.f22884j--;
        iVar.f22869m--;
        if (z6) {
            iVar.e(this.f22886l);
        }
        return f6;
    }

    @Override // x3.b.a
    public void f() {
        int i6 = this.f22884j;
        int i7 = this.f22885k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f22881g;
            fArr[i7] = fArr[i7] * (-1.0f);
            i7 = this.f22883i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    @Override // x3.b.a
    public float g(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f22881g[iP];
        }
        return 0.0f;
    }

    @Override // x3.b.a
    public int h() {
        return this.f22884j;
    }

    @Override // x3.b.a
    public void i(i iVar, float f6) {
        float f7 = f22874n;
        if (f6 > (-f7) && f6 < f7) {
            e(iVar, true);
            return;
        }
        if (this.f22884j == 0) {
            m(0, iVar, f6);
            l(iVar, 0);
            this.f22885k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f22881g[iP] = f6;
            return;
        }
        if (this.f22884j + 1 >= this.f22876b) {
            o();
        }
        int i6 = this.f22884j;
        int i7 = this.f22885k;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.f22880f[i7];
            int i11 = iVar.f22859c;
            if (i10 == i11) {
                this.f22881g[i7] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i7;
            }
            i7 = this.f22883i[i7];
            if (i7 == -1) {
                break;
            }
        }
        q(i8, iVar, f6);
    }

    @Override // x3.b.a
    public float j(int i6) {
        int i7 = this.f22884j;
        int i8 = this.f22885k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6) {
                return this.f22881g[i8];
            }
            i8 = this.f22883i[i8];
            if (i8 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // x3.b.a
    public void k(i iVar, float f6, boolean z6) {
        float f7 = f22874n;
        if (f6 <= (-f7) || f6 >= f7) {
            int iP = p(iVar);
            if (iP == -1) {
                i(iVar, f6);
                return;
            }
            float[] fArr = this.f22881g;
            float f8 = fArr[iP] + f6;
            fArr[iP] = f8;
            float f9 = f22874n;
            if (f8 <= (-f9) || f8 >= f9) {
                return;
            }
            fArr[iP] = 0.0f;
            e(iVar, z6);
        }
    }

    public int p(i iVar) {
        if (this.f22884j != 0 && iVar != null) {
            int i6 = iVar.f22859c;
            int i7 = this.f22878d[i6 % this.f22877c];
            if (i7 == -1) {
                return -1;
            }
            if (this.f22880f[i7] == i6) {
                return i7;
            }
            do {
                i7 = this.f22879e[i7];
                if (i7 == -1) {
                    break;
                }
            } while (this.f22880f[i7] != i6);
            if (i7 != -1 && this.f22880f[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i6 = this.f22884j;
        for (int i7 = 0; i7 < i6; i7++) {
            i iVarA = a(i7);
            if (iVarA != null) {
                String str2 = str + iVarA + " = " + j(i7) + " ";
                int iP = p(iVarA);
                String str3 = str2 + "[p: ";
                String str4 = (this.f22882h[iP] != -1 ? str3 + this.f22887m.f22817d[this.f22880f[this.f22882h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f22883i[iP] != -1 ? str4 + this.f22887m.f22817d[this.f22880f[this.f22883i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
