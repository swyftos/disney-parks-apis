package U;

import java.util.Arrays;

/* JADX INFO: compiled from: ArrayLinkedVariables.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f11454l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f11456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f11457c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f11455a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11458d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f11459e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f11460f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f11461g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f11462h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11463i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11464j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11465k = false;

    a(b bVar, c cVar) {
        this.f11456b = bVar;
        this.f11457c = cVar;
    }

    @Override // U.b.a
    public final void a(i iVar, float f10) {
        if (f10 == 0.0f) {
            d(iVar, true);
            return;
        }
        int i10 = this.f11463i;
        if (i10 == -1) {
            this.f11463i = 0;
            this.f11462h[0] = f10;
            this.f11460f[0] = iVar.f11517c;
            this.f11461g[0] = -1;
            iVar.f11527m++;
            iVar.a(this.f11456b);
            this.f11455a++;
            if (this.f11465k) {
                return;
            }
            int i11 = this.f11464j + 1;
            this.f11464j = i11;
            int[] iArr = this.f11460f;
            if (i11 >= iArr.length) {
                this.f11465k = true;
                this.f11464j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f11455a; i13++) {
            int i14 = this.f11460f[i10];
            int i15 = iVar.f11517c;
            if (i14 == i15) {
                this.f11462h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f11461g[i10];
        }
        int length = this.f11464j;
        int i16 = length + 1;
        if (this.f11465k) {
            int[] iArr2 = this.f11460f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f11460f;
        if (length >= iArr3.length && this.f11455a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f11460f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f11460f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f11458d * 2;
            this.f11458d = i18;
            this.f11465k = false;
            this.f11464j = length - 1;
            this.f11462h = Arrays.copyOf(this.f11462h, i18);
            this.f11460f = Arrays.copyOf(this.f11460f, this.f11458d);
            this.f11461g = Arrays.copyOf(this.f11461g, this.f11458d);
        }
        this.f11460f[length] = iVar.f11517c;
        this.f11462h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f11461g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f11461g[length] = this.f11463i;
            this.f11463i = length;
        }
        iVar.f11527m++;
        iVar.a(this.f11456b);
        int i19 = this.f11455a + 1;
        this.f11455a = i19;
        if (!this.f11465k) {
            this.f11464j++;
        }
        int[] iArr7 = this.f11460f;
        if (i19 >= iArr7.length) {
            this.f11465k = true;
        }
        if (this.f11464j >= iArr7.length) {
            this.f11465k = true;
            this.f11464j = iArr7.length - 1;
        }
    }

    @Override // U.b.a
    public i b(int i10) {
        int i11 = this.f11463i;
        for (int i12 = 0; i11 != -1 && i12 < this.f11455a; i12++) {
            if (i12 == i10) {
                return this.f11457c.f11475d[this.f11460f[i11]];
            }
            i11 = this.f11461g[i11];
        }
        return null;
    }

    @Override // U.b.a
    public void c() {
        int i10 = this.f11463i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11455a; i11++) {
            float[] fArr = this.f11462h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f11461g[i10];
        }
    }

    @Override // U.b.a
    public final void clear() {
        int i10 = this.f11463i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11455a; i11++) {
            i iVar = this.f11457c.f11475d[this.f11460f[i10]];
            if (iVar != null) {
                iVar.i(this.f11456b);
            }
            i10 = this.f11461g[i10];
        }
        this.f11463i = -1;
        this.f11464j = -1;
        this.f11465k = false;
        this.f11455a = 0;
    }

    @Override // U.b.a
    public final float d(i iVar, boolean z10) {
        if (this.f11459e == iVar) {
            this.f11459e = null;
        }
        int i10 = this.f11463i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f11455a) {
            if (this.f11460f[i10] == iVar.f11517c) {
                if (i10 == this.f11463i) {
                    this.f11463i = this.f11461g[i10];
                } else {
                    int[] iArr = this.f11461g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.i(this.f11456b);
                }
                iVar.f11527m--;
                this.f11455a--;
                this.f11460f[i10] = -1;
                if (this.f11465k) {
                    this.f11464j = i10;
                }
                return this.f11462h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f11461g[i10];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public final float e(i iVar) {
        int i10 = this.f11463i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11455a; i11++) {
            if (this.f11460f[i10] == iVar.f11517c) {
                return this.f11462h[i10];
            }
            i10 = this.f11461g[i10];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public int f() {
        return this.f11455a;
    }

    @Override // U.b.a
    public float g(b bVar, boolean z10) {
        float fE = e(bVar.f11466a);
        d(bVar.f11466a, z10);
        b.a aVar = bVar.f11470e;
        int iF = aVar.f();
        for (int i10 = 0; i10 < iF; i10++) {
            i iVarB = aVar.b(i10);
            j(iVarB, aVar.e(iVarB) * fE, z10);
        }
        return fE;
    }

    @Override // U.b.a
    public boolean h(i iVar) {
        int i10 = this.f11463i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f11455a; i11++) {
            if (this.f11460f[i10] == iVar.f11517c) {
                return true;
            }
            i10 = this.f11461g[i10];
        }
        return false;
    }

    @Override // U.b.a
    public float i(int i10) {
        int i11 = this.f11463i;
        for (int i12 = 0; i11 != -1 && i12 < this.f11455a; i12++) {
            if (i12 == i10) {
                return this.f11462h[i11];
            }
            i11 = this.f11461g[i11];
        }
        return 0.0f;
    }

    @Override // U.b.a
    public void j(i iVar, float f10, boolean z10) {
        float f11 = f11454l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f11463i;
            if (i10 == -1) {
                this.f11463i = 0;
                this.f11462h[0] = f10;
                this.f11460f[0] = iVar.f11517c;
                this.f11461g[0] = -1;
                iVar.f11527m++;
                iVar.a(this.f11456b);
                this.f11455a++;
                if (this.f11465k) {
                    return;
                }
                int i11 = this.f11464j + 1;
                this.f11464j = i11;
                int[] iArr = this.f11460f;
                if (i11 >= iArr.length) {
                    this.f11465k = true;
                    this.f11464j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f11455a; i13++) {
                int i14 = this.f11460f[i10];
                int i15 = iVar.f11517c;
                if (i14 == i15) {
                    float[] fArr = this.f11462h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f11454l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f11463i) {
                            this.f11463i = this.f11461g[i10];
                        } else {
                            int[] iArr2 = this.f11461g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.i(this.f11456b);
                        }
                        if (this.f11465k) {
                            this.f11464j = i10;
                        }
                        iVar.f11527m--;
                        this.f11455a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f11461g[i10];
            }
            int length = this.f11464j;
            int i16 = length + 1;
            if (this.f11465k) {
                int[] iArr3 = this.f11460f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f11460f;
            if (length >= iArr4.length && this.f11455a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f11460f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f11460f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f11458d * 2;
                this.f11458d = i18;
                this.f11465k = false;
                this.f11464j = length - 1;
                this.f11462h = Arrays.copyOf(this.f11462h, i18);
                this.f11460f = Arrays.copyOf(this.f11460f, this.f11458d);
                this.f11461g = Arrays.copyOf(this.f11461g, this.f11458d);
            }
            this.f11460f[length] = iVar.f11517c;
            this.f11462h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f11461g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f11461g[length] = this.f11463i;
                this.f11463i = length;
            }
            iVar.f11527m++;
            iVar.a(this.f11456b);
            this.f11455a++;
            if (!this.f11465k) {
                this.f11464j++;
            }
            int i19 = this.f11464j;
            int[] iArr8 = this.f11460f;
            if (i19 >= iArr8.length) {
                this.f11465k = true;
                this.f11464j = iArr8.length - 1;
            }
        }
    }

    @Override // U.b.a
    public void k(float f10) {
        int i10 = this.f11463i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11455a; i11++) {
            float[] fArr = this.f11462h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f11461g[i10];
        }
    }

    public String toString() {
        int i10 = this.f11463i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f11455a; i11++) {
            str = ((str + " -> ") + this.f11462h[i10] + " : ") + this.f11457c.f11475d[this.f11460f[i10]];
            i10 = this.f11461g[i10];
        }
        return str;
    }
}
