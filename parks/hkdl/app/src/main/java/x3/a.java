package x3;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f22796l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f22798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f22799c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f22797a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22800d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f22801e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f22802f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f22803g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f22804h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22805i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22806j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22807k = false;

    a(b bVar, c cVar) {
        this.f22798b = bVar;
        this.f22799c = cVar;
    }

    @Override // x3.b.a
    public i a(int i6) {
        int i7 = this.f22805i;
        for (int i8 = 0; i7 != -1 && i8 < this.f22797a; i8++) {
            if (i8 == i6) {
                return this.f22799c.f22817d[this.f22802f[i7]];
            }
            i7 = this.f22803g[i7];
        }
        return null;
    }

    @Override // x3.b.a
    public boolean b(i iVar) {
        int i6 = this.f22805i;
        if (i6 == -1) {
            return false;
        }
        for (int i7 = 0; i6 != -1 && i7 < this.f22797a; i7++) {
            if (this.f22802f[i6] == iVar.f22859c) {
                return true;
            }
            i6 = this.f22803g[i6];
        }
        return false;
    }

    @Override // x3.b.a
    public float c(b bVar, boolean z6) {
        float fG = g(bVar.f22808a);
        e(bVar.f22808a, z6);
        b.a aVar = bVar.f22812e;
        int iH = aVar.h();
        for (int i6 = 0; i6 < iH; i6++) {
            i iVarA = aVar.a(i6);
            k(iVarA, aVar.g(iVarA) * fG, z6);
        }
        return fG;
    }

    @Override // x3.b.a
    public final void clear() {
        int i6 = this.f22805i;
        for (int i7 = 0; i6 != -1 && i7 < this.f22797a; i7++) {
            i iVar = this.f22799c.f22817d[this.f22802f[i6]];
            if (iVar != null) {
                iVar.e(this.f22798b);
            }
            i6 = this.f22803g[i6];
        }
        this.f22805i = -1;
        this.f22806j = -1;
        this.f22807k = false;
        this.f22797a = 0;
    }

    @Override // x3.b.a
    public void d(float f6) {
        int i6 = this.f22805i;
        for (int i7 = 0; i6 != -1 && i7 < this.f22797a; i7++) {
            float[] fArr = this.f22804h;
            fArr[i6] = fArr[i6] / f6;
            i6 = this.f22803g[i6];
        }
    }

    @Override // x3.b.a
    public final float e(i iVar, boolean z6) {
        if (this.f22801e == iVar) {
            this.f22801e = null;
        }
        int i6 = this.f22805i;
        if (i6 == -1) {
            return 0.0f;
        }
        int i7 = 0;
        int i8 = -1;
        while (i6 != -1 && i7 < this.f22797a) {
            if (this.f22802f[i6] == iVar.f22859c) {
                if (i6 == this.f22805i) {
                    this.f22805i = this.f22803g[i6];
                } else {
                    int[] iArr = this.f22803g;
                    iArr[i8] = iArr[i6];
                }
                if (z6) {
                    iVar.e(this.f22798b);
                }
                iVar.f22869m--;
                this.f22797a--;
                this.f22802f[i6] = -1;
                if (this.f22807k) {
                    this.f22806j = i6;
                }
                return this.f22804h[i6];
            }
            i7++;
            i8 = i6;
            i6 = this.f22803g[i6];
        }
        return 0.0f;
    }

    @Override // x3.b.a
    public void f() {
        int i6 = this.f22805i;
        for (int i7 = 0; i6 != -1 && i7 < this.f22797a; i7++) {
            float[] fArr = this.f22804h;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f22803g[i6];
        }
    }

    @Override // x3.b.a
    public final float g(i iVar) {
        int i6 = this.f22805i;
        for (int i7 = 0; i6 != -1 && i7 < this.f22797a; i7++) {
            if (this.f22802f[i6] == iVar.f22859c) {
                return this.f22804h[i6];
            }
            i6 = this.f22803g[i6];
        }
        return 0.0f;
    }

    @Override // x3.b.a
    public int h() {
        return this.f22797a;
    }

    @Override // x3.b.a
    public final void i(i iVar, float f6) {
        if (f6 == 0.0f) {
            e(iVar, true);
            return;
        }
        int i6 = this.f22805i;
        if (i6 == -1) {
            this.f22805i = 0;
            this.f22804h[0] = f6;
            this.f22802f[0] = iVar.f22859c;
            this.f22803g[0] = -1;
            iVar.f22869m++;
            iVar.b(this.f22798b);
            this.f22797a++;
            if (this.f22807k) {
                return;
            }
            int i7 = this.f22806j + 1;
            this.f22806j = i7;
            int[] iArr = this.f22802f;
            if (i7 >= iArr.length) {
                this.f22807k = true;
                this.f22806j = iArr.length - 1;
                return;
            }
            return;
        }
        int i8 = -1;
        for (int i9 = 0; i6 != -1 && i9 < this.f22797a; i9++) {
            int i10 = this.f22802f[i6];
            int i11 = iVar.f22859c;
            if (i10 == i11) {
                this.f22804h[i6] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i6;
            }
            i6 = this.f22803g[i6];
        }
        int length = this.f22806j;
        int i12 = length + 1;
        if (this.f22807k) {
            int[] iArr2 = this.f22802f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i12;
        }
        int[] iArr3 = this.f22802f;
        if (length >= iArr3.length && this.f22797a < iArr3.length) {
            int i13 = 0;
            while (true) {
                int[] iArr4 = this.f22802f;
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
        int[] iArr5 = this.f22802f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i14 = this.f22800d * 2;
            this.f22800d = i14;
            this.f22807k = false;
            this.f22806j = length - 1;
            this.f22804h = Arrays.copyOf(this.f22804h, i14);
            this.f22802f = Arrays.copyOf(this.f22802f, this.f22800d);
            this.f22803g = Arrays.copyOf(this.f22803g, this.f22800d);
        }
        this.f22802f[length] = iVar.f22859c;
        this.f22804h[length] = f6;
        if (i8 != -1) {
            int[] iArr6 = this.f22803g;
            iArr6[length] = iArr6[i8];
            iArr6[i8] = length;
        } else {
            this.f22803g[length] = this.f22805i;
            this.f22805i = length;
        }
        iVar.f22869m++;
        iVar.b(this.f22798b);
        int i15 = this.f22797a + 1;
        this.f22797a = i15;
        if (!this.f22807k) {
            this.f22806j++;
        }
        int[] iArr7 = this.f22802f;
        if (i15 >= iArr7.length) {
            this.f22807k = true;
        }
        if (this.f22806j >= iArr7.length) {
            this.f22807k = true;
            this.f22806j = iArr7.length - 1;
        }
    }

    @Override // x3.b.a
    public float j(int i6) {
        int i7 = this.f22805i;
        for (int i8 = 0; i7 != -1 && i8 < this.f22797a; i8++) {
            if (i8 == i6) {
                return this.f22804h[i7];
            }
            i7 = this.f22803g[i7];
        }
        return 0.0f;
    }

    @Override // x3.b.a
    public void k(i iVar, float f6, boolean z6) {
        float f7 = f22796l;
        if (f6 <= (-f7) || f6 >= f7) {
            int i6 = this.f22805i;
            if (i6 == -1) {
                this.f22805i = 0;
                this.f22804h[0] = f6;
                this.f22802f[0] = iVar.f22859c;
                this.f22803g[0] = -1;
                iVar.f22869m++;
                iVar.b(this.f22798b);
                this.f22797a++;
                if (this.f22807k) {
                    return;
                }
                int i7 = this.f22806j + 1;
                this.f22806j = i7;
                int[] iArr = this.f22802f;
                if (i7 >= iArr.length) {
                    this.f22807k = true;
                    this.f22806j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i8 = -1;
            for (int i9 = 0; i6 != -1 && i9 < this.f22797a; i9++) {
                int i10 = this.f22802f[i6];
                int i11 = iVar.f22859c;
                if (i10 == i11) {
                    float[] fArr = this.f22804h;
                    float f8 = fArr[i6] + f6;
                    float f9 = f22796l;
                    if (f8 > (-f9) && f8 < f9) {
                        f8 = 0.0f;
                    }
                    fArr[i6] = f8;
                    if (f8 == 0.0f) {
                        if (i6 == this.f22805i) {
                            this.f22805i = this.f22803g[i6];
                        } else {
                            int[] iArr2 = this.f22803g;
                            iArr2[i8] = iArr2[i6];
                        }
                        if (z6) {
                            iVar.e(this.f22798b);
                        }
                        if (this.f22807k) {
                            this.f22806j = i6;
                        }
                        iVar.f22869m--;
                        this.f22797a--;
                        return;
                    }
                    return;
                }
                if (i10 < i11) {
                    i8 = i6;
                }
                i6 = this.f22803g[i6];
            }
            int length = this.f22806j;
            int i12 = length + 1;
            if (this.f22807k) {
                int[] iArr3 = this.f22802f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i12;
            }
            int[] iArr4 = this.f22802f;
            if (length >= iArr4.length && this.f22797a < iArr4.length) {
                int i13 = 0;
                while (true) {
                    int[] iArr5 = this.f22802f;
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
            int[] iArr6 = this.f22802f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i14 = this.f22800d * 2;
                this.f22800d = i14;
                this.f22807k = false;
                this.f22806j = length - 1;
                this.f22804h = Arrays.copyOf(this.f22804h, i14);
                this.f22802f = Arrays.copyOf(this.f22802f, this.f22800d);
                this.f22803g = Arrays.copyOf(this.f22803g, this.f22800d);
            }
            this.f22802f[length] = iVar.f22859c;
            this.f22804h[length] = f6;
            if (i8 != -1) {
                int[] iArr7 = this.f22803g;
                iArr7[length] = iArr7[i8];
                iArr7[i8] = length;
            } else {
                this.f22803g[length] = this.f22805i;
                this.f22805i = length;
            }
            iVar.f22869m++;
            iVar.b(this.f22798b);
            this.f22797a++;
            if (!this.f22807k) {
                this.f22806j++;
            }
            int i15 = this.f22806j;
            int[] iArr8 = this.f22802f;
            if (i15 >= iArr8.length) {
                this.f22807k = true;
                this.f22806j = iArr8.length - 1;
            }
        }
    }

    public String toString() {
        int i6 = this.f22805i;
        String str = "";
        for (int i7 = 0; i6 != -1 && i7 < this.f22797a; i7++) {
            str = ((str + " -> ") + this.f22804h[i6] + " : ") + this.f22799c.f22817d[this.f22802f[i6]];
            i6 = this.f22803g[i6];
        }
        return str;
    }
}
