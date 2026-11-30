package y7;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d {

    public static final class b {
        public final long[] a;
        public final int[] b;
        public final int c;
        public final long[] d;
        public final int[] e;
        public final long f;
        public final long g;

        private b(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j, long j2) {
            this.a = jArr;
            this.b = iArr;
            this.c = i;
            this.d = jArr2;
            this.e = iArr2;
            this.f = j;
            this.g = j2;
        }
    }

    public static b a(int i, long[] jArr, int[] iArr, long j) {
        int[] iArr2 = iArr;
        int i2 = BmLocated.HALF_RIGHT / i;
        int i3 = 0;
        int iK = 0;
        for (int i4 : iArr2) {
            iK += t0.k(i4, i2);
        }
        long[] jArr2 = new long[iK];
        int[] iArr3 = new int[iK];
        long[] jArr3 = new long[iK];
        int[] iArr4 = new int[iK];
        int i5 = 0;
        int i10 = 0;
        int i11 = 0;
        int iMax = 0;
        while (i3 < iArr2.length) {
            int i12 = iArr2[i3];
            long j2 = jArr[i3];
            while (i12 > 0) {
                int iMin = Math.min(i2, i12);
                jArr2[i11] = j2;
                int i13 = i * iMin;
                iArr3[i11] = i13;
                i10 += i13;
                iMax = Math.max(iMax, i13);
                jArr3[i11] = ((long) i5) * j;
                iArr4[i11] = 1;
                j2 += (long) iArr3[i11];
                i5 += iMin;
                i12 -= iMin;
                i11++;
                i2 = i2;
            }
            i3++;
            iArr2 = iArr;
        }
        return new b(jArr2, iArr3, iMax, jArr3, iArr4, j * ((long) i5), i10);
    }
}
