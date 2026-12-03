package N0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LongArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f3109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3110e;

    public o() {
        this(16);
    }

    public void a() {
        this.f3106a = 0;
        this.f3107b = -1;
        this.f3108c = 0;
    }

    public long b() {
        if (this.f3108c != 0) {
            return this.f3109d[this.f3106a];
        }
        throw new NoSuchElementException();
    }

    public boolean c() {
        return this.f3108c == 0;
    }

    public long d() {
        int i5 = this.f3108c;
        if (i5 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f3109d;
        int i6 = this.f3106a;
        long j5 = jArr[i6];
        this.f3106a = this.f3110e & (i6 + 1);
        this.f3108c = i5 - 1;
        return j5;
    }

    public o(int i5) {
        C0574a.a(i5 >= 0 && i5 <= 1073741824);
        i5 = i5 == 0 ? 1 : i5;
        i5 = Integer.bitCount(i5) != 1 ? Integer.highestOneBit(i5 - 1) << 1 : i5;
        this.f3106a = 0;
        this.f3107b = -1;
        this.f3108c = 0;
        long[] jArr = new long[i5];
        this.f3109d = jArr;
        this.f3110e = jArr.length - 1;
    }
}
