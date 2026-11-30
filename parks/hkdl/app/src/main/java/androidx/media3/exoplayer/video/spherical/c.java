package androidx.media3.exoplayer.video.spherical;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c {
    public final a a;
    public final a b;
    public final int c;
    public final boolean d;

    public static final class a {
        private final b[] a;

        public a(b... bVarArr) {
            this.a = bVarArr;
        }

        public b a(int i) {
            return this.a[i];
        }

        public int b() {
            return this.a.length;
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final float[] c;
        public final float[] d;

        public b(int i, float[] fArr, float[] fArr2, int i2) {
            this.a = i;
            p.d(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.c = fArr;
            this.d = fArr2;
            this.b = i2;
        }

        public int a() {
            return this.c.length / 3;
        }
    }

    public c(a aVar, int i) {
        this(aVar, aVar, i);
    }

    public static c a(float f, int i, int i2, float f2, float f3, int i3) {
        int i4;
        int i5 = i;
        p.d(f > 0.0f);
        p.d(i5 >= 1);
        p.d(i2 >= 1);
        p.d(f2 > 0.0f && f2 <= 180.0f);
        p.d(f3 > 0.0f && f3 <= 360.0f);
        float radians = (float) Math.toRadians(f2);
        float radians2 = (float) Math.toRadians(f3);
        float f4 = radians / i5;
        float f5 = radians2 / i2;
        int i10 = i2 + 1;
        int i11 = ((i10 * 2) + 2) * i5;
        float[] fArr = new float[i11 * 3];
        float[] fArr2 = new float[i11 * 2];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < i5) {
            float f10 = radians / 2.0f;
            float f11 = (i12 * f4) - f10;
            int i15 = i12 + 1;
            float f12 = (i15 * f4) - f10;
            int i16 = 0;
            while (i16 < i10) {
                float f13 = radians;
                float f14 = radians2;
                int i17 = 0;
                int i18 = 2;
                while (i17 < i18) {
                    float f15 = f4;
                    float f16 = i16 * f5;
                    float f17 = f5;
                    float f18 = f11;
                    double d = f;
                    double d2 = (f16 + 3.1415927f) - (f14 / 2.0f);
                    double d3 = i17 == 0 ? f11 : f12;
                    fArr[i13] = -((float) (Math.cos(d3) * Math.sin(d2) * d));
                    fArr[i13 + 1] = (float) (d * Math.sin(d3));
                    int i19 = i13 + 3;
                    fArr[i13 + 2] = (float) (d * Math.cos(d2) * Math.cos(d3));
                    fArr2[i14] = f16 / f14;
                    int i20 = i14 + 2;
                    fArr2[i14 + 1] = ((i12 + i17) * f15) / f13;
                    if ((i16 == 0 && i17 == 0) || (i16 == i2 && i17 == 1)) {
                        System.arraycopy(fArr, i13, fArr, i19, 3);
                        i13 += 6;
                        i4 = 2;
                        System.arraycopy(fArr2, i14, fArr2, i20, 2);
                        i14 += 4;
                    } else {
                        i4 = 2;
                        i13 = i19;
                        i14 = i20;
                    }
                    i17++;
                    i18 = i4;
                    f4 = f15;
                    f5 = f17;
                    f11 = f18;
                }
                i16++;
                radians2 = f14;
                radians = f13;
                f4 = f4;
            }
            i5 = i;
            i12 = i15;
        }
        return new c(new a(new b(0, fArr, fArr2, 1)), i3);
    }

    public static c b(int i) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, i);
    }

    public c(a aVar, a aVar2, int i) {
        this.a = aVar;
        this.b = aVar2;
        this.c = i;
        this.d = aVar == aVar2;
    }
}
