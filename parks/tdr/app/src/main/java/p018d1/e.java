package p018d1;

import N0.C0574a;

/* JADX INFO: compiled from: Projection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16799d;

    /* JADX INFO: compiled from: Projection.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b[] f16800a;

        public a(b... bVarArr) {
            this.f16800a = bVarArr;
        }

        public b a(int i5) {
            return this.f16800a[i5];
        }

        public int b() {
            return this.f16800a.length;
        }
    }

    /* JADX INFO: compiled from: Projection.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f16803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f16804d;

        public b(int i5, float[] fArr, float[] fArr2, int i6) {
            this.f16801a = i5;
            C0574a.a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f16803c = fArr;
            this.f16804d = fArr2;
            this.f16802b = i6;
        }

        public int a() {
            return this.f16803c.length / 3;
        }
    }

    public e(a aVar, int i5) {
        this(aVar, aVar, i5);
    }

    public static e a(float f5, int i5, int i6, float f6, float f7, int i7) {
        int i8 = i5;
        C0574a.a(f5 > 0.0f);
        C0574a.a(i8 >= 1);
        C0574a.a(i6 >= 1);
        C0574a.a(f6 > 0.0f && f6 <= 180.0f);
        C0574a.a(f7 > 0.0f && f7 <= 360.0f);
        float radians = (float) Math.toRadians(f6);
        float radians2 = (float) Math.toRadians(f7);
        float f8 = radians / i8;
        float f9 = radians2 / i6;
        int i9 = i6 + 1;
        int i10 = ((i9 * 2) + 2) * i8;
        float[] fArr = new float[i10 * 3];
        float[] fArr2 = new float[i10 * 2];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < i8) {
            float f10 = radians / 2.0f;
            float f11 = (i11 * f8) - f10;
            int i14 = i11 + 1;
            float f12 = (i14 * f8) - f10;
            int i15 = 0;
            while (i15 < i9) {
                float f13 = radians;
                float f14 = radians2;
                int i16 = 2;
                int i17 = 0;
                while (i17 < i16) {
                    float f15 = i17 == 0 ? f11 : f12;
                    float f16 = f8;
                    float f17 = i15 * f9;
                    float f18 = f9;
                    float f19 = f11;
                    double d5 = f5;
                    double d6 = (f17 + 3.1415927f) - (f14 / 2.0f);
                    double dSin = Math.sin(d6) * d5;
                    double d7 = f15;
                    fArr[i12] = -((float) (dSin * Math.cos(d7)));
                    fArr[i12 + 1] = (float) (d5 * Math.sin(d7));
                    int i18 = i12 + 3;
                    fArr[i12 + 2] = (float) (Math.cos(d6) * d5 * Math.cos(d7));
                    fArr2[i13] = f17 / f14;
                    int i19 = i13 + 2;
                    fArr2[i13 + 1] = ((i11 + i17) * f16) / f13;
                    if ((i15 == 0 && i17 == 0) || (i15 == i6 && i17 == 1)) {
                        System.arraycopy(fArr, i12, fArr, i18, 3);
                        i12 += 6;
                        i16 = 2;
                        System.arraycopy(fArr2, i13, fArr2, i19, 2);
                        i13 += 4;
                    } else {
                        i16 = 2;
                        i12 = i18;
                        i13 = i19;
                    }
                    i17++;
                    f8 = f16;
                    f9 = f18;
                    f11 = f19;
                }
                i15++;
                radians2 = f14;
                radians = f13;
            }
            i8 = i5;
            i11 = i14;
        }
        return new e(new a(new b(0, fArr, fArr2, 1)), i7);
    }

    public static e b(int i5) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, i5);
    }

    public e(a aVar, a aVar2, int i5) {
        this.f16796a = aVar;
        this.f16797b = aVar2;
        this.f16798c = i5;
        this.f16799d = aVar == aVar2;
    }
}
