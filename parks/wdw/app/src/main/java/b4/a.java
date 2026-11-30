package b4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f8233l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f8235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f8236c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f8234a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8237d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f8238e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f8239f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f8240g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f8241h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8242i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8243j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8244k = false;

    a(b bVar, c cVar) {
        this.f8235b = bVar;
        this.f8236c = cVar;
    }

    @Override // b4.b.a
    public float a(b bVar, boolean z5) {
        float f6 = f(bVar.f8245a);
        d(bVar.f8245a, z5);
        b.a aVar = bVar.f8249e;
        int iG = aVar.g();
        for (int i6 = 0; i6 < iG; i6++) {
            i iVarB = aVar.b(i6);
            j(iVarB, aVar.f(iVarB) * f6, z5);
        }
        return f6;
    }

    @Override // b4.b.a
    public i b(int i6) {
        int i7 = this.f8242i;
        for (int i8 = 0; i7 != -1 && i8 < this.f8234a; i8++) {
            if (i8 == i6) {
                return this.f8236c.f8254d[this.f8239f[i7]];
            }
            i7 = this.f8240g[i7];
        }
        return null;
    }

    @Override // b4.b.a
    public boolean c(i iVar) {
        int i6 = this.f8242i;
        if (i6 == -1) {
            return false;
        }
        for (int i7 = 0; i6 != -1 && i7 < this.f8234a; i7++) {
            if (this.f8239f[i6] == iVar.f8296c) {
                return true;
            }
            i6 = this.f8240g[i6];
        }
        return false;
    }

    @Override // b4.b.a
    public final void clear() {
        int i6 = this.f8242i;
        for (int i7 = 0; i6 != -1 && i7 < this.f8234a; i7++) {
            i iVar = this.f8236c.f8254d[this.f8239f[i6]];
            if (iVar != null) {
                iVar.e(this.f8235b);
            }
            i6 = this.f8240g[i6];
        }
        this.f8242i = -1;
        this.f8243j = -1;
        this.f8244k = false;
        this.f8234a = 0;
    }

    @Override // b4.b.a
    public final float d(i iVar, boolean z5) {
        if (this.f8238e == iVar) {
            this.f8238e = null;
        }
        int i6 = this.f8242i;
        if (i6 == -1) {
            return 0.0f;
        }
        int i7 = 0;
        int i8 = -1;
        while (i6 != -1 && i7 < this.f8234a) {
            if (this.f8239f[i6] == iVar.f8296c) {
                if (i6 == this.f8242i) {
                    this.f8242i = this.f8240g[i6];
                } else {
                    int[] iArr = this.f8240g;
                    iArr[i8] = iArr[i6];
                }
                if (z5) {
                    iVar.e(this.f8235b);
                }
                iVar.f8306m--;
                this.f8234a--;
                this.f8239f[i6] = -1;
                if (this.f8244k) {
                    this.f8243j = i6;
                }
                return this.f8241h[i6];
            }
            i7++;
            i8 = i6;
            i6 = this.f8240g[i6];
        }
        return 0.0f;
    }

    @Override // b4.b.a
    public void e(float f6) {
        int i6 = this.f8242i;
        for (int i7 = 0; i6 != -1 && i7 < this.f8234a; i7++) {
            float[] fArr = this.f8241h;
            fArr[i6] = fArr[i6] / f6;
            i6 = this.f8240g[i6];
        }
    }

    @Override // b4.b.a
    public final float f(i iVar) {
        int i6 = this.f8242i;
        for (int i7 = 0; i6 != -1 && i7 < this.f8234a; i7++) {
            if (this.f8239f[i6] == iVar.f8296c) {
                return this.f8241h[i6];
            }
            i6 = this.f8240g[i6];
        }
        return 0.0f;
    }

    @Override // b4.b.a
    public int g() {
        return this.f8234a;
    }

    @Override // b4.b.a
    public final void h(i iVar, float f6) {
        if (f6 == 0.0f) {
            d(iVar, true);
            return;
        }
        int i6 = this.f8242i;
        if (i6 == -1) {
            this.f8242i = 0;
            this.f8241h[0] = f6;
            this.f8239f[0] = iVar.f8296c;
            this.f8240g[0] = -1;
            iVar.f8306m++;
            iVar.a(this.f8235b);
            this.f8234a++;
            if (this.f8244k) {
                return;
            }
            int i7 = this.f8243j + 1;
            this.f8243j = i7;
            int[] iArr = this.f8239f;
            if (i7 >= iArr.length) {
                this.f8244k = true;
                this.f8243j = iArr.length - 1;
                return;
            }
            return;
        }
        int i8 = -1;
        for (int i9 = 0; i6 != -1 && i9 < this.f8234a; i9++) {
            int i10 = this.f8239f[i6];
            int i11 = iVar.f8296c;
            if (i10 == i11) {
                this.f8241h[i6] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i6;
            }
            i6 = this.f8240g[i6];
        }
        int length = this.f8243j;
        int i12 = length + 1;
        if (this.f8244k) {
            int[] iArr2 = this.f8239f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i12;
        }
        int[] iArr3 = this.f8239f;
        if (length >= iArr3.length && this.f8234a < iArr3.length) {
            int i13 = 0;
            while (true) {
                int[] iArr4 = this.f8239f;
                if (i13 >= iArr4.length) {
                    break;
                }
                if (iArr4[i13] == -1) {
                    length = i13;
                    break;
                }
                i13++;
            }
        }
        int[] iArr5 = this.f8239f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i14 = this.f8237d * 2;
            this.f8237d = i14;
            this.f8244k = false;
            this.f8243j = length - 1;
            this.f8241h = Arrays.copyOf(this.f8241h, i14);
            this.f8239f = Arrays.copyOf(this.f8239f, this.f8237d);
            this.f8240g = Arrays.copyOf(this.f8240g, this.f8237d);
        }
        this.f8239f[length] = iVar.f8296c;
        this.f8241h[length] = f6;
        if (i8 != -1) {
            int[] iArr6 = this.f8240g;
            iArr6[length] = iArr6[i8];
            iArr6[i8] = length;
        } else {
            this.f8240g[length] = this.f8242i;
            this.f8242i = length;
        }
        iVar.f8306m++;
        iVar.a(this.f8235b);
        int i15 = this.f8234a + 1;
        this.f8234a = i15;
        if (!this.f8244k) {
            this.f8243j++;
        }
        int[] iArr7 = this.f8239f;
        if (i15 >= iArr7.length) {
            this.f8244k = true;
        }
        if (this.f8243j >= iArr7.length) {
            this.f8244k = true;
            this.f8243j = iArr7.length - 1;
        }
    }

    @Override // b4.b.a
    public float i(int i6) {
        int i7 = this.f8242i;
        for (int i8 = 0; i7 != -1 && i8 < this.f8234a; i8++) {
            if (i8 == i6) {
                return this.f8241h[i7];
            }
            i7 = this.f8240g[i7];
        }
        return 0.0f;
    }

    @Override // b4.b.a
    public void invert() {
        int i6 = this.f8242i;
        for (int i7 = 0; i6 != -1 && i7 < this.f8234a; i7++) {
            float[] fArr = this.f8241h;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f8240g[i6];
        }
    }

    @Override // b4.b.a
    public void j(i iVar, float f6, boolean z5) {
        float f7 = f8233l;
        if (f6 <= (-f7) || f6 >= f7) {
            int i6 = this.f8242i;
            if (i6 == -1) {
                this.f8242i = 0;
                this.f8241h[0] = f6;
                this.f8239f[0] = iVar.f8296c;
                this.f8240g[0] = -1;
                iVar.f8306m++;
                iVar.a(this.f8235b);
                this.f8234a++;
                if (this.f8244k) {
                    return;
                }
                int i7 = this.f8243j + 1;
                this.f8243j = i7;
                int[] iArr = this.f8239f;
                if (i7 >= iArr.length) {
                    this.f8244k = true;
                    this.f8243j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i8 = -1;
            for (int i9 = 0; i6 != -1 && i9 < this.f8234a; i9++) {
                int i10 = this.f8239f[i6];
                int i11 = iVar.f8296c;
                if (i10 == i11) {
                    float[] fArr = this.f8241h;
                    float f8 = fArr[i6] + f6;
                    float f9 = f8233l;
                    if (f8 > (-f9) && f8 < f9) {
                        f8 = 0.0f;
                    }
                    fArr[i6] = f8;
                    if (f8 == 0.0f) {
                        if (i6 == this.f8242i) {
                            this.f8242i = this.f8240g[i6];
                        } else {
                            int[] iArr2 = this.f8240g;
                            iArr2[i8] = iArr2[i6];
                        }
                        if (z5) {
                            iVar.e(this.f8235b);
                        }
                        if (this.f8244k) {
                            this.f8243j = i6;
                        }
                        iVar.f8306m--;
                        this.f8234a--;
                        return;
                    }
                    return;
                }
                if (i10 < i11) {
                    i8 = i6;
                }
                i6 = this.f8240g[i6];
            }
            int length = this.f8243j;
            int i12 = length + 1;
            if (this.f8244k) {
                int[] iArr3 = this.f8239f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i12;
            }
            int[] iArr4 = this.f8239f;
            if (length >= iArr4.length && this.f8234a < iArr4.length) {
                int i13 = 0;
                while (true) {
                    int[] iArr5 = this.f8239f;
                    if (i13 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i13] == -1) {
                        length = i13;
                        break;
                    }
                    i13++;
                }
            }
            int[] iArr6 = this.f8239f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i14 = this.f8237d * 2;
                this.f8237d = i14;
                this.f8244k = false;
                this.f8243j = length - 1;
                this.f8241h = Arrays.copyOf(this.f8241h, i14);
                this.f8239f = Arrays.copyOf(this.f8239f, this.f8237d);
                this.f8240g = Arrays.copyOf(this.f8240g, this.f8237d);
            }
            this.f8239f[length] = iVar.f8296c;
            this.f8241h[length] = f6;
            if (i8 != -1) {
                int[] iArr7 = this.f8240g;
                iArr7[length] = iArr7[i8];
                iArr7[i8] = length;
            } else {
                this.f8240g[length] = this.f8242i;
                this.f8242i = length;
            }
            iVar.f8306m++;
            iVar.a(this.f8235b);
            this.f8234a++;
            if (!this.f8244k) {
                this.f8243j++;
            }
            int i15 = this.f8243j;
            int[] iArr8 = this.f8239f;
            if (i15 >= iArr8.length) {
                this.f8244k = true;
                this.f8243j = iArr8.length - 1;
            }
        }
    }

    public String toString() {
        int i6 = this.f8242i;
        String str = "";
        for (int i7 = 0; i6 != -1 && i7 < this.f8234a; i7++) {
            str = ((str + " -> ") + this.f8241h[i6] + " : ") + this.f8236c.f8254d[this.f8239f[i6]];
            i6 = this.f8240g[i6];
        }
        return str;
    }
}
