package b4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f8311n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8312a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8313b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8314c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f8315d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f8316e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f8317f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f8318g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f8319h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f8320i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f8321j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f8322k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f8323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f8324m;

    j(b bVar, c cVar) {
        this.f8323l = bVar;
        this.f8324m = cVar;
        clear();
    }

    private void k(i iVar, int i6) {
        int[] iArr;
        int i7 = iVar.f8296c % this.f8314c;
        int[] iArr2 = this.f8315d;
        int i8 = iArr2[i7];
        if (i8 == -1) {
            iArr2[i7] = i6;
        } else {
            while (true) {
                iArr = this.f8316e;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else {
                    i8 = i9;
                }
            }
            iArr[i8] = i6;
        }
        this.f8316e[i6] = -1;
    }

    private void l(int i6, i iVar, float f6) {
        this.f8317f[i6] = iVar.f8296c;
        this.f8318g[i6] = f6;
        this.f8319h[i6] = -1;
        this.f8320i[i6] = -1;
        iVar.a(this.f8323l);
        iVar.f8306m++;
        this.f8321j++;
    }

    private int m() {
        for (int i6 = 0; i6 < this.f8313b; i6++) {
            if (this.f8317f[i6] == -1) {
                return i6;
            }
        }
        return -1;
    }

    private void n() {
        int i6 = this.f8313b * 2;
        this.f8317f = Arrays.copyOf(this.f8317f, i6);
        this.f8318g = Arrays.copyOf(this.f8318g, i6);
        this.f8319h = Arrays.copyOf(this.f8319h, i6);
        this.f8320i = Arrays.copyOf(this.f8320i, i6);
        this.f8316e = Arrays.copyOf(this.f8316e, i6);
        for (int i7 = this.f8313b; i7 < i6; i7++) {
            this.f8317f[i7] = -1;
            this.f8316e[i7] = -1;
        }
        this.f8313b = i6;
    }

    private void p(int i6, i iVar, float f6) {
        int iM = m();
        l(iM, iVar, f6);
        if (i6 != -1) {
            this.f8319h[iM] = i6;
            int[] iArr = this.f8320i;
            iArr[iM] = iArr[i6];
            iArr[i6] = iM;
        } else {
            this.f8319h[iM] = -1;
            if (this.f8321j > 0) {
                this.f8320i[iM] = this.f8322k;
                this.f8322k = iM;
            } else {
                this.f8320i[iM] = -1;
            }
        }
        int i7 = this.f8320i[iM];
        if (i7 != -1) {
            this.f8319h[i7] = iM;
        }
        k(iVar, iM);
    }

    private void q(i iVar) {
        int[] iArr;
        int i6;
        int i7 = iVar.f8296c;
        int i8 = i7 % this.f8314c;
        int[] iArr2 = this.f8315d;
        int i9 = iArr2[i8];
        if (i9 == -1) {
            return;
        }
        if (this.f8317f[i9] == i7) {
            int[] iArr3 = this.f8316e;
            iArr2[i8] = iArr3[i9];
            iArr3[i9] = -1;
            return;
        }
        while (true) {
            iArr = this.f8316e;
            i6 = iArr[i9];
            if (i6 == -1 || this.f8317f[i6] == i7) {
                break;
            } else {
                i9 = i6;
            }
        }
        if (i6 == -1 || this.f8317f[i6] != i7) {
            return;
        }
        iArr[i9] = iArr[i6];
        iArr[i6] = -1;
    }

    @Override // b4.b.a
    public float a(b bVar, boolean z5) {
        float f6 = f(bVar.f8245a);
        d(bVar.f8245a, z5);
        j jVar = (j) bVar.f8249e;
        int iG = jVar.g();
        int i6 = 0;
        int i7 = 0;
        while (i6 < iG) {
            int i8 = jVar.f8317f[i7];
            if (i8 != -1) {
                j(this.f8324m.f8254d[i8], jVar.f8318g[i7] * f6, z5);
                i6++;
            }
            i7++;
        }
        return f6;
    }

    @Override // b4.b.a
    public i b(int i6) {
        int i7 = this.f8321j;
        if (i7 == 0) {
            return null;
        }
        int i8 = this.f8322k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6 && i8 != -1) {
                return this.f8324m.f8254d[this.f8317f[i8]];
            }
            i8 = this.f8320i[i8];
            if (i8 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // b4.b.a
    public boolean c(i iVar) {
        return o(iVar) != -1;
    }

    @Override // b4.b.a
    public void clear() {
        int i6 = this.f8321j;
        for (int i7 = 0; i7 < i6; i7++) {
            i iVarB = b(i7);
            if (iVarB != null) {
                iVarB.e(this.f8323l);
            }
        }
        for (int i8 = 0; i8 < this.f8313b; i8++) {
            this.f8317f[i8] = -1;
            this.f8316e[i8] = -1;
        }
        for (int i9 = 0; i9 < this.f8314c; i9++) {
            this.f8315d[i9] = -1;
        }
        this.f8321j = 0;
        this.f8322k = -1;
    }

    @Override // b4.b.a
    public float d(i iVar, boolean z5) {
        int iO = o(iVar);
        if (iO == -1) {
            return 0.0f;
        }
        q(iVar);
        float f6 = this.f8318g[iO];
        if (this.f8322k == iO) {
            this.f8322k = this.f8320i[iO];
        }
        this.f8317f[iO] = -1;
        int[] iArr = this.f8319h;
        int i6 = iArr[iO];
        if (i6 != -1) {
            int[] iArr2 = this.f8320i;
            iArr2[i6] = iArr2[iO];
        }
        int i7 = this.f8320i[iO];
        if (i7 != -1) {
            iArr[i7] = iArr[iO];
        }
        this.f8321j--;
        iVar.f8306m--;
        if (z5) {
            iVar.e(this.f8323l);
        }
        return f6;
    }

    @Override // b4.b.a
    public void e(float f6) {
        int i6 = this.f8321j;
        int i7 = this.f8322k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f8318g;
            fArr[i7] = fArr[i7] / f6;
            i7 = this.f8320i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    @Override // b4.b.a
    public float f(i iVar) {
        int iO = o(iVar);
        if (iO != -1) {
            return this.f8318g[iO];
        }
        return 0.0f;
    }

    @Override // b4.b.a
    public int g() {
        return this.f8321j;
    }

    @Override // b4.b.a
    public void h(i iVar, float f6) {
        float f7 = f8311n;
        if (f6 > (-f7) && f6 < f7) {
            d(iVar, true);
            return;
        }
        if (this.f8321j == 0) {
            l(0, iVar, f6);
            k(iVar, 0);
            this.f8322k = 0;
            return;
        }
        int iO = o(iVar);
        if (iO != -1) {
            this.f8318g[iO] = f6;
            return;
        }
        if (this.f8321j + 1 >= this.f8313b) {
            n();
        }
        int i6 = this.f8321j;
        int i7 = this.f8322k;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.f8317f[i7];
            int i11 = iVar.f8296c;
            if (i10 == i11) {
                this.f8318g[i7] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i7;
            }
            i7 = this.f8320i[i7];
            if (i7 == -1) {
                break;
            }
        }
        p(i8, iVar, f6);
    }

    @Override // b4.b.a
    public float i(int i6) {
        int i7 = this.f8321j;
        int i8 = this.f8322k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6) {
                return this.f8318g[i8];
            }
            i8 = this.f8320i[i8];
            if (i8 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // b4.b.a
    public void invert() {
        int i6 = this.f8321j;
        int i7 = this.f8322k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f8318g;
            fArr[i7] = fArr[i7] * (-1.0f);
            i7 = this.f8320i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    @Override // b4.b.a
    public void j(i iVar, float f6, boolean z5) {
        float f7 = f8311n;
        if (f6 <= (-f7) || f6 >= f7) {
            int iO = o(iVar);
            if (iO == -1) {
                h(iVar, f6);
                return;
            }
            float[] fArr = this.f8318g;
            float f8 = fArr[iO] + f6;
            fArr[iO] = f8;
            float f9 = f8311n;
            if (f8 <= (-f9) || f8 >= f9) {
                return;
            }
            fArr[iO] = 0.0f;
            d(iVar, z5);
        }
    }

    public int o(i iVar) {
        if (this.f8321j != 0 && iVar != null) {
            int i6 = iVar.f8296c;
            int i7 = this.f8315d[i6 % this.f8314c];
            if (i7 == -1) {
                return -1;
            }
            if (this.f8317f[i7] == i6) {
                return i7;
            }
            do {
                i7 = this.f8316e[i7];
                if (i7 == -1) {
                    break;
                }
            } while (this.f8317f[i7] != i6);
            if (i7 != -1 && this.f8317f[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i6 = this.f8321j;
        for (int i7 = 0; i7 < i6; i7++) {
            i iVarB = b(i7);
            if (iVarB != null) {
                String str2 = str + iVarB + " = " + i(i7) + " ";
                int iO = o(iVarB);
                String str3 = str2 + "[p: ";
                String str4 = (this.f8319h[iO] != -1 ? str3 + this.f8324m.f8254d[this.f8317f[this.f8319h[iO]]] : str3 + "none") + ", n: ";
                str = (this.f8320i[iO] != -1 ? str4 + this.f8324m.f8254d[this.f8317f[this.f8320i[iO]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
