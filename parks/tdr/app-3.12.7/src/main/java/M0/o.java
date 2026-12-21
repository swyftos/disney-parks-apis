package M0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LongArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f7456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7457e;

    public o() {
        this(16);
    }

    public void a() {
        this.f7453a = 0;
        this.f7454b = -1;
        this.f7455c = 0;
    }

    public long b() {
        if (this.f7455c != 0) {
            return this.f7456d[this.f7453a];
        }
        throw new NoSuchElementException();
    }

    public boolean c() {
        return this.f7455c == 0;
    }

    public long d() {
        int i10 = this.f7455c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f7456d;
        int i11 = this.f7453a;
        long j10 = jArr[i11];
        this.f7453a = this.f7457e & (i11 + 1);
        this.f7455c = i10 - 1;
        return j10;
    }

    public o(int i10) {
        C1466a.a(i10 >= 0 && i10 <= 1073741824);
        i10 = i10 == 0 ? 1 : i10;
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f7453a = 0;
        this.f7454b = -1;
        this.f7455c = 0;
        long[] jArr = new long[i10];
        this.f7456d = jArr;
        this.f7457e = jArr.length - 1;
    }
}
