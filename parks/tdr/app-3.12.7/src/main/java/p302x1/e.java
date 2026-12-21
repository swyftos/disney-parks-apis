package p302x1;

import M0.G;

/* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e {

    /* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f60166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f60167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f60168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f60169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f60170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f60171f;

        private b(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
            this.f60166a = jArr;
            this.f60167b = iArr;
            this.f60168c = i10;
            this.f60169d = jArr2;
            this.f60170e = iArr2;
            this.f60171f = j10;
        }
    }

    public static b a(int i10, long[] jArr, int[] iArr, long j10) {
        int i11 = 8192 / i10;
        int iJ = 0;
        for (int i12 : iArr) {
            iJ += G.j(i12, i11);
        }
        long[] jArr2 = new long[iJ];
        int[] iArr2 = new int[iJ];
        long[] jArr3 = new long[iJ];
        int[] iArr3 = new int[iJ];
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            long j11 = jArr[i15];
            while (i16 > 0) {
                int iMin = Math.min(i11, i16);
                jArr2[i14] = j11;
                int i17 = i10 * iMin;
                iArr2[i14] = i17;
                iMax = Math.max(iMax, i17);
                jArr3[i14] = ((long) i13) * j10;
                iArr3[i14] = 1;
                j11 += (long) iArr2[i14];
                i13 += iMin;
                i16 -= iMin;
                i14++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j10 * ((long) i13));
    }
}
