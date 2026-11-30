package androidx.transition;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class z {
    private long[] a;
    private float[] b = new float[20];
    private int c = 0;

    z() {
        long[] jArr = new long[20];
        this.a = jArr;
        Arrays.fill(jArr, Long.MIN_VALUE);
    }

    private float c(float f) {
        return (float) (((double) Math.signum(f)) * Math.sqrt(Math.abs(f) * 2.0f));
    }

    public void a(long j, float f) {
        int i = (this.c + 1) % 20;
        this.c = i;
        this.a[i] = j;
        this.b[i] = f;
    }

    float b() {
        int i = this.c;
        if (i == 0 && this.a[i] == Long.MIN_VALUE) {
            return 0.0f;
        }
        long j = this.a[i];
        int i2 = 0;
        long j2 = j;
        while (true) {
            long j3 = this.a[i];
            if (j3 == Long.MIN_VALUE) {
                break;
            }
            float f = j - j3;
            float fAbs = Math.abs(j3 - j2);
            if (f > 100.0f || fAbs > 40.0f) {
                break;
            }
            if (i == 0) {
                i = 20;
            }
            i--;
            i2++;
            if (i2 >= 20) {
                break;
            }
            j2 = j3;
        }
        if (i2 < 2) {
            return 0.0f;
        }
        if (i2 == 2) {
            int i3 = this.c;
            int i4 = i3 == 0 ? 19 : i3 - 1;
            long[] jArr = this.a;
            float f2 = jArr[i3] - jArr[i4];
            if (f2 == 0.0f) {
                return 0.0f;
            }
            float[] fArr = this.b;
            return ((fArr[i3] - fArr[i4]) / f2) * 1000.0f;
        }
        int i5 = this.c;
        int i10 = ((i5 - i2) + 21) % 20;
        int i11 = (i5 + 21) % 20;
        long j4 = this.a[i10];
        float f3 = this.b[i10];
        int i12 = i10 + 1;
        float fC = 0.0f;
        for (int i13 = i12 % 20; i13 != i11; i13 = (i13 + 1) % 20) {
            long j5 = this.a[i13];
            float f4 = j5 - j4;
            if (f4 != 0.0f) {
                float f5 = this.b[i13];
                float f10 = (f5 - f3) / f4;
                fC += (f10 - c(fC)) * Math.abs(f10);
                if (i13 == i12) {
                    fC *= 0.5f;
                }
                f3 = f5;
                j4 = j5;
            }
        }
        return c(fC) * 1000.0f;
    }
}
