package p119y1;

import N0.G;

/* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e {

    /* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f21522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f21523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f21525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f21526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f21527f;

        private b(long[] jArr, int[] iArr, int i5, long[] jArr2, int[] iArr2, long j5) {
            this.f21522a = jArr;
            this.f21523b = iArr;
            this.f21524c = i5;
            this.f21525d = jArr2;
            this.f21526e = iArr2;
            this.f21527f = j5;
        }
    }

    public static b a(int i5, long[] jArr, int[] iArr, long j5) {
        int i6 = 8192 / i5;
        int iJ = 0;
        for (int i7 : iArr) {
            iJ += G.j(i7, i6);
        }
        long[] jArr2 = new long[iJ];
        int[] iArr2 = new int[iJ];
        long[] jArr3 = new long[iJ];
        int[] iArr3 = new int[iJ];
        int i8 = 0;
        int i9 = 0;
        int iMax = 0;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int i11 = iArr[i10];
            long j6 = jArr[i10];
            while (i11 > 0) {
                int iMin = Math.min(i6, i11);
                jArr2[i9] = j6;
                int i12 = i5 * iMin;
                iArr2[i9] = i12;
                iMax = Math.max(iMax, i12);
                jArr3[i9] = ((long) i8) * j5;
                iArr3[i9] = 1;
                j6 += (long) iArr2[i9];
                i8 += iMin;
                i11 -= iMin;
                i9++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j5 * ((long) i8));
    }
}
