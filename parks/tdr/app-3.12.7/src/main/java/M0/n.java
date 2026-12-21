package M0;

import java.util.Arrays;

/* JADX INFO: compiled from: LongArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f7452b;

    public n() {
        this(32);
    }

    public void a(long j10) {
        int i10 = this.f7451a;
        long[] jArr = this.f7452b;
        if (i10 == jArr.length) {
            this.f7452b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f7452b;
        int i11 = this.f7451a;
        this.f7451a = i11 + 1;
        jArr2[i11] = j10;
    }

    public long b(int i10) {
        if (i10 >= 0 && i10 < this.f7451a) {
            return this.f7452b[i10];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f7451a);
    }

    public int c() {
        return this.f7451a;
    }

    public n(int i10) {
        this.f7452b = new long[i10];
    }
}
