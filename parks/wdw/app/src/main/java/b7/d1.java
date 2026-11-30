package b7;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public interface d1 {

    public static class a implements d1 {
        private final Random a;
        private final int[] b;
        private final int[] c;

        public a(int i) {
            this(i, new Random());
        }

        private static int[] b(int i, Random random) {
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                int iNextInt = random.nextInt(i3);
                iArr[i2] = iArr[iNextInt];
                iArr[iNextInt] = i2;
                i2 = i3;
            }
            return iArr;
        }

        @Override // b7.d1
        public d1 cloneAndClear() {
            return new a(0, new Random(this.a.nextLong()));
        }

        @Override // b7.d1
        public d1 cloneAndInsert(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.a.nextInt(this.b.length + 1);
                int i5 = i4 + 1;
                int iNextInt = this.a.nextInt(i5);
                iArr2[i4] = iArr2[iNextInt];
                iArr2[iNextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.b.length + i2];
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr4 = this.b;
                if (i3 >= iArr4.length + i2) {
                    return new a(iArr3, new Random(this.a.nextLong()));
                }
                if (i10 >= i2 || i11 != iArr[i10]) {
                    int i12 = i11 + 1;
                    int i13 = iArr4[i11];
                    iArr3[i3] = i13;
                    if (i13 >= i) {
                        iArr3[i3] = i13 + i2;
                    }
                    i11 = i12;
                } else {
                    iArr3[i3] = iArr2[i10];
                    i10++;
                }
                i3++;
            }
        }

        @Override // b7.d1
        public d1 cloneAndRemove(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.b.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.b;
                if (i4 >= iArr2.length) {
                    return new a(iArr, new Random(this.a.nextLong()));
                }
                int i10 = iArr2[i4];
                if (i10 < i || i10 >= i2) {
                    int i11 = i4 - i5;
                    if (i10 >= i) {
                        i10 -= i3;
                    }
                    iArr[i11] = i10;
                } else {
                    i5++;
                }
                i4++;
            }
        }

        @Override // b7.d1
        public int getFirstIndex() {
            int[] iArr = this.b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // b7.d1
        public int getLastIndex() {
            int[] iArr = this.b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // b7.d1
        public int getLength() {
            return this.b.length;
        }

        @Override // b7.d1
        public int getNextIndex(int i) {
            int i2 = this.c[i] + 1;
            int[] iArr = this.b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // b7.d1
        public int getPreviousIndex(int i) {
            int i2 = this.c[i] - 1;
            if (i2 >= 0) {
                return this.b[i2];
            }
            return -1;
        }

        private a(int i, Random random) {
            this(b(i, random), random);
        }

        private a(int[] iArr, Random random) {
            this.b = iArr;
            this.a = random;
            this.c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.c[iArr[i]] = i;
            }
        }
    }

    default d1 a(int i, int i2) {
        return cloneAndClear().cloneAndInsert(0, i);
    }

    d1 cloneAndClear();

    d1 cloneAndInsert(int i, int i2);

    d1 cloneAndRemove(int i, int i2);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i);

    int getPreviousIndex(int i);
}
