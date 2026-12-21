package p276v1;

import java.io.IOException;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: VarintReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f57193d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f57194a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57196c;

    public static long a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f57193d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int c(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f57193d;
            if (i11 >= jArr.length) {
                return -1;
            }
            if ((jArr[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
            i11++;
        }
    }

    public int b() {
        return this.f57196c;
    }

    public long d(InterfaceC3282q interfaceC3282q, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f57195b == 0) {
            if (!interfaceC3282q.g(this.f57194a, 0, 1, z10)) {
                return -1L;
            }
            int iC = c(this.f57194a[0] & 255);
            this.f57196c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f57195b = 1;
        }
        int i11 = this.f57196c;
        if (i11 > i10) {
            this.f57195b = 0;
            return -2L;
        }
        if (i11 != 1) {
            interfaceC3282q.readFully(this.f57194a, 1, i11 - 1);
        }
        this.f57195b = 0;
        return a(this.f57194a, this.f57196c, z11);
    }

    public void e() {
        this.f57195b = 0;
        this.f57196c = 0;
    }
}
