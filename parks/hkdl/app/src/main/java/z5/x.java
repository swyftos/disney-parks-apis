package z5;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f24941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24942e;

    public x() {
        this(16);
    }

    private void c() {
        long[] jArr = this.f24941d;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i6 = this.f24938a;
        int i7 = length2 - i6;
        System.arraycopy(jArr, i6, jArr2, 0, i7);
        System.arraycopy(this.f24941d, 0, jArr2, i7, i6);
        this.f24938a = 0;
        this.f24939b = this.f24940c - 1;
        this.f24941d = jArr2;
        this.f24942e = jArr2.length - 1;
    }

    public void a(long j6) {
        if (this.f24940c == this.f24941d.length) {
            c();
        }
        int i6 = (this.f24939b + 1) & this.f24942e;
        this.f24939b = i6;
        this.f24941d[i6] = j6;
        this.f24940c++;
    }

    public void b() {
        this.f24938a = 0;
        this.f24939b = -1;
        this.f24940c = 0;
    }

    public long d() {
        if (this.f24940c != 0) {
            return this.f24941d[this.f24938a];
        }
        throw new NoSuchElementException();
    }

    public boolean e() {
        return this.f24940c == 0;
    }

    public long f() {
        int i6 = this.f24940c;
        if (i6 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f24941d;
        int i7 = this.f24938a;
        long j6 = jArr[i7];
        this.f24938a = this.f24942e & (i7 + 1);
        this.f24940c = i6 - 1;
        return j6;
    }

    public x(int i6) {
        com.google.common.base.p.d(i6 >= 0 && i6 <= 1073741824);
        i6 = i6 == 0 ? 1 : i6;
        i6 = Integer.bitCount(i6) != 1 ? Integer.highestOneBit(i6 - 1) << 1 : i6;
        this.f24938a = 0;
        this.f24939b = -1;
        this.f24940c = 0;
        long[] jArr = new long[i6];
        this.f24941d = jArr;
        this.f24942e = jArr.length - 1;
    }
}
