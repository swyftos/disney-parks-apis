package U;

import java.util.Arrays;

/* JADX INFO: compiled from: ArrayLinkedVariables.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f4349l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f4351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f4352c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f4350a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4353d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f4354e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f4355f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f4356g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f4357h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4358i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4359j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4360k = false;

    a(b bVar, c cVar) {
        this.f4351b = bVar;
        this.f4352c = cVar;
    }

    @Override // U.b.a
    public final void a(i iVar, float f5) {
        if (f5 == 0.0f) {
            d(iVar, true);
            return;
        }
        int i5 = this.f4358i;
        if (i5 == -1) {
            this.f4358i = 0;
            this.f4357h[0] = f5;
            this.f4355f[0] = iVar.f4412c;
            this.f4356g[0] = -1;
            iVar.f4422m++;
            iVar.a(this.f4351b);
            this.f4350a++;
            if (this.f4360k) {
                return;
            }
            int i6 = this.f4359j + 1;
            this.f4359j = i6;
            int[] iArr = this.f4355f;
            if (i6 >= iArr.length) {
                this.f4360k = true;
                this.f4359j = iArr.length - 1;
                return;
            }
            return;
        }
        int i7 = -1;
        for (int i8 = 0; i5 != -1 && i8 < this.f4350a; i8++) {
            int i9 = this.f4355f[i5];
            int i10 = iVar.f4412c;
            if (i9 == i10) {
                this.f4357h[i5] = f5;
                return;
            }
            if (i9 < i10) {
                i7 = i5;
            }
            i5 = this.f4356g[i5];
        }
        int length = this.f4359j;
        int i11 = length + 1;
        if (this.f4360k) {
            int[] iArr2 = this.f4355f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i11;
        }
        int[] iArr3 = this.f4355f;
        if (length >= iArr3.length && this.f4350a < iArr3.length) {
            int i12 = 0;
            while (true) {
                int[] iArr4 = this.f4355f;
                if (i12 >= iArr4.length) {
                    break;
                }
                if (iArr4[i12] == -1) {
                    length = i12;
                    break;
                }
                i12++;
            }
        }
        int[] iArr5 = this.f4355f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i13 = this.f4353d * 2;
            this.f4353d = i13;
            this.f4360k = false;
            this.f4359j = length - 1;
            this.f4357h = Arrays.copyOf(this.f4357h, i13);
            this.f4355f = Arrays.copyOf(this.f4355f, this.f4353d);
            this.f4356g = Arrays.copyOf(this.f4356g, this.f4353d);
        }
        this.f4355f[length] = iVar.f4412c;
        this.f4357h[length] = f5;
        if (i7 != -1) {
            int[] iArr6 = this.f4356g;
            iArr6[length] = iArr6[i7];
            iArr6[i7] = length;
        } else {
            this.f4356g[length] = this.f4358i;
            this.f4358i = length;
        }
        iVar.f4422m++;
        iVar.a(this.f4351b);
        int i14 = this.f4350a + 1;
        this.f4350a = i14;
        if (!this.f4360k) {
            this.f4359j++;
        }
        int[] iArr7 = this.f4355f;
        if (i14 >= iArr7.length) {
            this.f4360k = true;
        }
        if (this.f4359j >= iArr7.length) {
            this.f4360k = true;
            this.f4359j = iArr7.length - 1;
        }
    }

    @Override // U.b.a
    public i b(int i5) {
        int i6 = this.f4358i;
        for (int i7 = 0; i6 != -1 && i7 < this.f4350a; i7++) {
            if (i7 == i5) {
                return this.f4352c.f4370d[this.f4355f[i6]];
            }
            i6 = this.f4356g[i6];
        }
        return null;
    }

    @Override // U.b.a
    public void c() {
        int i5 = this.f4358i;
        for (int i6 = 0; i5 != -1 && i6 < this.f4350a; i6++) {
            float[] fArr = this.f4357h;
            fArr[i5] = fArr[i5] * (-1.0f);
            i5 = this.f4356g[i5];
        }
    }

    @Override // U.b.a
    public final void clear() {
        int i5 = this.f4358i;
        for (int i6 = 0; i5 != -1 && i6 < this.f4350a; i6++) {
            i iVar = this.f4352c.f4370d[this.f4355f[i5]];
            if (iVar != null) {
                iVar.i(this.f4351b);
            }
            i5 = this.f4356g[i5];
        }
        this.f4358i = -1;
        this.f4359j = -1;
        this.f4360k = false;
        this.f4350a = 0;
    }

    @Override // U.b.a
    public final float d(i iVar, boolean z4) {
        if (this.f4354e == iVar) {
            this.f4354e = null;
        }
        int i5 = this.f4358i;
        if (i5 == -1) {
            return 0.0f;
        }
        int i6 = 0;
        int i7 = -1;
        while (i5 != -1 && i6 < this.f4350a) {
            if (this.f4355f[i5] == iVar.f4412c) {
                if (i5 == this.f4358i) {
                    this.f4358i = this.f4356g[i5];
                } else {
                    int[] iArr = this.f4356g;
                    iArr[i7] = iArr[i5];
                }
                if (z4) {
                    iVar.i(this.f4351b);
                }
                iVar.f4422m--;
                this.f4350a--;
                this.f4355f[i5] = -1;
                if (this.f4360k) {
                    this.f4359j = i5;
                }
                return this.f4357h[i5];
            }
            i6++;
            i7 = i5;
            i5 = this.f4356g[i5];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public final float e(i iVar) {
        int i5 = this.f4358i;
        for (int i6 = 0; i5 != -1 && i6 < this.f4350a; i6++) {
            if (this.f4355f[i5] == iVar.f4412c) {
                return this.f4357h[i5];
            }
            i5 = this.f4356g[i5];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public int f() {
        return this.f4350a;
    }

    @Override // U.b.a
    public float g(b bVar, boolean z4) {
        float fE = e(bVar.f4361a);
        d(bVar.f4361a, z4);
        b.a aVar = bVar.f4365e;
        int iF = aVar.f();
        for (int i5 = 0; i5 < iF; i5++) {
            i iVarB = aVar.b(i5);
            j(iVarB, aVar.e(iVarB) * fE, z4);
        }
        return fE;
    }

    @Override // U.b.a
    public boolean h(i iVar) {
        int i5 = this.f4358i;
        if (i5 == -1) {
            return false;
        }
        for (int i6 = 0; i5 != -1 && i6 < this.f4350a; i6++) {
            if (this.f4355f[i5] == iVar.f4412c) {
                return true;
            }
            i5 = this.f4356g[i5];
        }
        return false;
    }

    @Override // U.b.a
    public float i(int i5) {
        int i6 = this.f4358i;
        for (int i7 = 0; i6 != -1 && i7 < this.f4350a; i7++) {
            if (i7 == i5) {
                return this.f4357h[i6];
            }
            i6 = this.f4356g[i6];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public void j(i iVar, float f5, boolean z4) {
        float f6 = f4349l;
        if (f5 <= (-f6) || f5 >= f6) {
            int i5 = this.f4358i;
            if (i5 == -1) {
                this.f4358i = 0;
                this.f4357h[0] = f5;
                this.f4355f[0] = iVar.f4412c;
                this.f4356g[0] = -1;
                iVar.f4422m++;
                iVar.a(this.f4351b);
                this.f4350a++;
                if (this.f4360k) {
                    return;
                }
                int i6 = this.f4359j + 1;
                this.f4359j = i6;
                int[] iArr = this.f4355f;
                if (i6 >= iArr.length) {
                    this.f4360k = true;
                    this.f4359j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i7 = -1;
            for (int i8 = 0; i5 != -1 && i8 < this.f4350a; i8++) {
                int i9 = this.f4355f[i5];
                int i10 = iVar.f4412c;
                if (i9 == i10) {
                    float[] fArr = this.f4357h;
                    float f7 = fArr[i5] + f5;
                    float f8 = f4349l;
                    if (f7 > (-f8) && f7 < f8) {
                        f7 = 0.0f;
                    }
                    fArr[i5] = f7;
                    if (f7 == 0.0f) {
                        if (i5 == this.f4358i) {
                            this.f4358i = this.f4356g[i5];
                        } else {
                            int[] iArr2 = this.f4356g;
                            iArr2[i7] = iArr2[i5];
                        }
                        if (z4) {
                            iVar.i(this.f4351b);
                        }
                        if (this.f4360k) {
                            this.f4359j = i5;
                        }
                        iVar.f4422m--;
                        this.f4350a--;
                        return;
                    }
                    return;
                }
                if (i9 < i10) {
                    i7 = i5;
                }
                i5 = this.f4356g[i5];
            }
            int length = this.f4359j;
            int i11 = length + 1;
            if (this.f4360k) {
                int[] iArr3 = this.f4355f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i11;
            }
            int[] iArr4 = this.f4355f;
            if (length >= iArr4.length && this.f4350a < iArr4.length) {
                int i12 = 0;
                while (true) {
                    int[] iArr5 = this.f4355f;
                    if (i12 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i12] == -1) {
                        length = i12;
                        break;
                    }
                    i12++;
                }
            }
            int[] iArr6 = this.f4355f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i13 = this.f4353d * 2;
                this.f4353d = i13;
                this.f4360k = false;
                this.f4359j = length - 1;
                this.f4357h = Arrays.copyOf(this.f4357h, i13);
                this.f4355f = Arrays.copyOf(this.f4355f, this.f4353d);
                this.f4356g = Arrays.copyOf(this.f4356g, this.f4353d);
            }
            this.f4355f[length] = iVar.f4412c;
            this.f4357h[length] = f5;
            if (i7 != -1) {
                int[] iArr7 = this.f4356g;
                iArr7[length] = iArr7[i7];
                iArr7[i7] = length;
            } else {
                this.f4356g[length] = this.f4358i;
                this.f4358i = length;
            }
            iVar.f4422m++;
            iVar.a(this.f4351b);
            this.f4350a++;
            if (!this.f4360k) {
                this.f4359j++;
            }
            int i14 = this.f4359j;
            int[] iArr8 = this.f4355f;
            if (i14 >= iArr8.length) {
                this.f4360k = true;
                this.f4359j = iArr8.length - 1;
            }
        }
    }

    @Override // U.b.a
    public void k(float f5) {
        int i5 = this.f4358i;
        for (int i6 = 0; i5 != -1 && i6 < this.f4350a; i6++) {
            float[] fArr = this.f4357h;
            fArr[i5] = fArr[i5] / f5;
            i5 = this.f4356g[i5];
        }
    }

    public String toString() {
        int i5 = this.f4358i;
        String str = "";
        for (int i6 = 0; i5 != -1 && i6 < this.f4350a; i6++) {
            str = ((str + " -> ") + this.f4357h[i5] + " : ") + this.f4352c.f4370d[this.f4355f[i5]];
            i5 = this.f4356g[i5];
        }
        return str;
    }
}
