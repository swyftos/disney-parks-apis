package M0;

import java.util.Arrays;

/* JADX INFO: compiled from: TimedValueQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class A<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f7390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V[] f7391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7393d;

    public A() {
        this(10);
    }

    private void b(long j10, V v10) {
        int i10 = this.f7392c;
        int i11 = this.f7393d;
        V[] vArr = this.f7391b;
        int length = (i10 + i11) % vArr.length;
        this.f7390a[length] = j10;
        vArr[length] = v10;
        this.f7393d = i11 + 1;
    }

    private void d(long j10) {
        int i10 = this.f7393d;
        if (i10 > 0) {
            if (j10 <= this.f7390a[((this.f7392c + i10) - 1) % this.f7391b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f7391b.length;
        if (this.f7393d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) f(i10);
        int i11 = this.f7392c;
        int i12 = length - i11;
        System.arraycopy(this.f7390a, i11, jArr, 0, i12);
        System.arraycopy(this.f7391b, this.f7392c, vArr, 0, i12);
        int i13 = this.f7392c;
        if (i13 > 0) {
            System.arraycopy(this.f7390a, 0, jArr, i12, i13);
            System.arraycopy(this.f7391b, 0, vArr, i12, this.f7392c);
        }
        this.f7390a = jArr;
        this.f7391b = vArr;
        this.f7392c = 0;
    }

    private static <V> V[] f(int i10) {
        return (V[]) new Object[i10];
    }

    private V h(long j10, boolean z10) {
        V vK = null;
        long j11 = Long.MAX_VALUE;
        while (this.f7393d > 0) {
            long j12 = j10 - this.f7390a[this.f7392c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vK = k();
            j11 = j12;
        }
        return vK;
    }

    private V k() {
        C1466a.g(this.f7393d > 0);
        V[] vArr = this.f7391b;
        int i10 = this.f7392c;
        V v10 = vArr[i10];
        vArr[i10] = null;
        this.f7392c = (i10 + 1) % vArr.length;
        this.f7393d--;
        return v10;
    }

    public synchronized void a(long j10, V v10) {
        d(j10);
        e();
        b(j10, v10);
    }

    public synchronized void c() {
        this.f7392c = 0;
        this.f7393d = 0;
        Arrays.fill(this.f7391b, (Object) null);
    }

    public synchronized V g(long j10) {
        return h(j10, false);
    }

    public synchronized V i() {
        return this.f7393d == 0 ? null : k();
    }

    public synchronized V j(long j10) {
        return h(j10, true);
    }

    public synchronized int l() {
        return this.f7393d;
    }

    public A(int i10) {
        this.f7390a = new long[i10];
        this.f7391b = (V[]) f(i10);
    }
}
