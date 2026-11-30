package id0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class l {
    private static l a = new f();

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:55:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x007e A[SYNTHETIC] */
    protected static void a(b bVar, float[] fArr) throws com.google.zxing.m {
        int iL = bVar.l();
        int i = bVar.i();
        int length = fArr.length - 1;
        boolean z = true;
        for (int i2 = 0; i2 < length && z; i2 += 2) {
            int i3 = (int) fArr[i2];
            int i4 = i2 + 1;
            int i5 = (int) fArr[i4];
            if (i3 < -1 || i3 > iL || i5 < -1 || i5 > i) {
                throw com.google.zxing.m.a();
            }
            if (i3 == -1) {
                fArr[i2] = 0.0f;
            } else {
                if (i3 == iL) {
                    fArr[i2] = iL - 1;
                } else {
                    z = false;
                }
                if (i5 == -1) {
                    fArr[i4] = 0.0f;
                } else {
                    if (i5 == i) {
                        fArr[i4] = i - 1;
                    }
                }
                z = true;
            }
            z = true;
            if (i5 == -1) {
                fArr[i4] = 0.0f;
            } else {
                if (i5 == i) {
                    fArr[i4] = i - 1;
                }
            }
            z = true;
        }
        boolean z2 = true;
        for (int length2 = fArr.length - 2; length2 >= 0 && z2; length2 -= 2) {
            int i6 = (int) fArr[length2];
            int i7 = length2 + 1;
            int i8 = (int) fArr[i7];
            if (i6 < -1 || i6 > iL || i8 < -1 || i8 > i) {
                throw com.google.zxing.m.a();
            }
            if (i6 == -1) {
                fArr[length2] = 0.0f;
            } else {
                if (i6 == iL) {
                    fArr[length2] = iL - 1;
                } else {
                    z2 = false;
                }
                if (i8 == -1) {
                    fArr[i7] = 0.0f;
                } else {
                    if (i8 == i) {
                        fArr[i7] = i - 1;
                    }
                }
                z2 = true;
            }
            z2 = true;
            if (i8 == -1) {
                fArr[i7] = 0.0f;
            } else {
                if (i8 == i) {
                    fArr[i7] = i - 1;
                }
            }
            z2 = true;
        }
    }

    public static l b() {
        return a;
    }

    public abstract b c(b bVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws com.google.zxing.m;

    public abstract b d(b bVar, int i, int i2, o oVar) throws com.google.zxing.m;
}
