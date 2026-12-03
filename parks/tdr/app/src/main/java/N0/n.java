package N0;

import java.util.Arrays;

/* JADX INFO: compiled from: LongArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f3105b;

    public n() {
        this(32);
    }

    public void a(long j5) {
        int i5 = this.f3104a;
        long[] jArr = this.f3105b;
        if (i5 == jArr.length) {
            this.f3105b = Arrays.copyOf(jArr, i5 * 2);
        }
        long[] jArr2 = this.f3105b;
        int i6 = this.f3104a;
        this.f3104a = i6 + 1;
        jArr2[i6] = j5;
    }

    public long b(int i5) {
        if (i5 >= 0 && i5 < this.f3104a) {
            return this.f3105b[i5];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i5 + ", size is " + this.f3104a);
    }

    public int c() {
        return this.f3104a;
    }

    public n(int i5) {
        this.f3105b = new long[i5];
    }
}
