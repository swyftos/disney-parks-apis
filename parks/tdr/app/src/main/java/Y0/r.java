package Y0;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: ShuffleOrder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface r {

    /* JADX INFO: compiled from: ShuffleOrder.java */
    public static class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Random f5305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f5306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f5307c;

        public a(int i5) {
            this(i5, new Random());
        }

        private static int[] a(int i5, Random random) {
            int[] iArr = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int i7 = i6 + 1;
                int iNextInt = random.nextInt(i7);
                iArr[i6] = iArr[iNextInt];
                iArr[iNextInt] = i6;
                i6 = i7;
            }
            return iArr;
        }

        @Override // Y0.r
        public int b() {
            return this.f5306b.length;
        }

        @Override // Y0.r
        public r c(int i5, int i6) {
            int i7 = i6 - i5;
            int[] iArr = new int[this.f5306b.length - i7];
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int[] iArr2 = this.f5306b;
                if (i8 >= iArr2.length) {
                    return new a(iArr, new Random(this.f5305a.nextLong()));
                }
                int i10 = iArr2[i8];
                if (i10 < i5 || i10 >= i6) {
                    int i11 = i8 - i9;
                    if (i10 >= i5) {
                        i10 -= i7;
                    }
                    iArr[i11] = i10;
                } else {
                    i9++;
                }
                i8++;
            }
        }

        @Override // Y0.r
        public int d(int i5) {
            int i6 = this.f5307c[i5] - 1;
            if (i6 >= 0) {
                return this.f5306b[i6];
            }
            return -1;
        }

        @Override // Y0.r
        public int e(int i5) {
            int i6 = this.f5307c[i5] + 1;
            int[] iArr = this.f5306b;
            if (i6 < iArr.length) {
                return iArr[i6];
            }
            return -1;
        }

        @Override // Y0.r
        public int f() {
            int[] iArr = this.f5306b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // Y0.r
        public r g() {
            return new a(0, new Random(this.f5305a.nextLong()));
        }

        @Override // Y0.r
        public int h() {
            int[] iArr = this.f5306b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // Y0.r
        public r i(int i5, int i6) {
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            int i7 = 0;
            int i8 = 0;
            while (i8 < i6) {
                iArr[i8] = this.f5305a.nextInt(this.f5306b.length + 1);
                int i9 = i8 + 1;
                int iNextInt = this.f5305a.nextInt(i9);
                iArr2[i8] = iArr2[iNextInt];
                iArr2[iNextInt] = i8 + i5;
                i8 = i9;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f5306b.length + i6];
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr4 = this.f5306b;
                if (i7 >= iArr4.length + i6) {
                    return new a(iArr3, new Random(this.f5305a.nextLong()));
                }
                if (i10 >= i6 || i11 != iArr[i10]) {
                    int i12 = i11 + 1;
                    int i13 = iArr4[i11];
                    iArr3[i7] = i13;
                    if (i13 >= i5) {
                        iArr3[i7] = i13 + i6;
                    }
                    i11 = i12;
                } else {
                    iArr3[i7] = iArr2[i10];
                    i10++;
                }
                i7++;
            }
        }

        private a(int i5, Random random) {
            this(a(i5, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f5306b = iArr;
            this.f5305a = random;
            this.f5307c = new int[iArr.length];
            for (int i5 = 0; i5 < iArr.length; i5++) {
                this.f5307c[iArr[i5]] = i5;
            }
        }
    }

    int b();

    r c(int i5, int i6);

    int d(int i5);

    int e(int i5);

    int f();

    r g();

    int h();

    r i(int i5, int i6);
}
