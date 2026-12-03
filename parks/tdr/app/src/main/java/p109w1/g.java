package p109w1;

import java.io.IOException;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: VarintReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f20963d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f20964a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20966c;

    public static long a(byte[] bArr, int i5, boolean z4) {
        long j5 = ((long) bArr[0]) & 255;
        if (z4) {
            j5 &= ~f20963d[i5 - 1];
        }
        for (int i6 = 1; i6 < i5; i6++) {
            j5 = (j5 << 8) | (((long) bArr[i6]) & 255);
        }
        return j5;
    }

    public static int c(int i5) {
        int i6 = 0;
        while (true) {
            long[] jArr = f20963d;
            if (i6 >= jArr.length) {
                return -1;
            }
            if ((jArr[i6] & ((long) i5)) != 0) {
                return i6 + 1;
            }
            i6++;
        }
    }

    public int b() {
        return this.f20966c;
    }

    public long d(InterfaceC1162q interfaceC1162q, boolean z4, boolean z5, int i5) throws IOException {
        if (this.f20965b == 0) {
            if (!interfaceC1162q.i(this.f20964a, 0, 1, z4)) {
                return -1L;
            }
            int iC = c(this.f20964a[0] & 255);
            this.f20966c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f20965b = 1;
        }
        int i6 = this.f20966c;
        if (i6 > i5) {
            this.f20965b = 0;
            return -2L;
        }
        if (i6 != 1) {
            interfaceC1162q.readFully(this.f20964a, 1, i6 - 1);
        }
        this.f20965b = 0;
        return a(this.f20964a, this.f20966c, z5);
    }

    public void e() {
        this.f20965b = 0;
        this.f20966c = 0;
    }
}
