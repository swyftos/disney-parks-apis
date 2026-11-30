package z5;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f24933b;

    public w(int i6) {
        this.f24933b = new long[i6];
    }

    public void a(long j6) {
        int i6 = this.f24932a;
        long[] jArr = this.f24933b;
        if (i6 == jArr.length) {
            this.f24933b = Arrays.copyOf(jArr, i6 * 2);
        }
        long[] jArr2 = this.f24933b;
        int i7 = this.f24932a;
        this.f24932a = i7 + 1;
        jArr2[i7] = j6;
    }

    public void b(long[] jArr) {
        int length = this.f24932a + jArr.length;
        long[] jArr2 = this.f24933b;
        if (length > jArr2.length) {
            this.f24933b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f24933b, this.f24932a, jArr.length);
        this.f24932a = length;
    }

    public long c(int i6) {
        if (i6 >= 0 && i6 < this.f24932a) {
            return this.f24933b[i6];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i6 + ", size is " + this.f24932a);
    }

    public int d() {
        return this.f24932a;
    }
}
