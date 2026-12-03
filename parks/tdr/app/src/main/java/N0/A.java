package N0;

import java.util.Arrays;

/* JADX INFO: compiled from: TimedValueQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class A<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V[] f3044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3046d;

    public A() {
        this(10);
    }

    private void b(long j5, V v4) {
        int i5 = this.f3045c;
        int i6 = this.f3046d;
        V[] vArr = this.f3044b;
        int length = (i5 + i6) % vArr.length;
        this.f3043a[length] = j5;
        vArr[length] = v4;
        this.f3046d = i6 + 1;
    }

    private void d(long j5) {
        int i5 = this.f3046d;
        if (i5 > 0) {
            if (j5 <= this.f3043a[((this.f3045c + i5) - 1) % this.f3044b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f3044b.length;
        if (this.f3046d < length) {
            return;
        }
        int i5 = length * 2;
        long[] jArr = new long[i5];
        V[] vArr = (V[]) f(i5);
        int i6 = this.f3045c;
        int i7 = length - i6;
        System.arraycopy(this.f3043a, i6, jArr, 0, i7);
        System.arraycopy(this.f3044b, this.f3045c, vArr, 0, i7);
        int i8 = this.f3045c;
        if (i8 > 0) {
            System.arraycopy(this.f3043a, 0, jArr, i7, i8);
            System.arraycopy(this.f3044b, 0, vArr, i7, this.f3045c);
        }
        this.f3043a = jArr;
        this.f3044b = vArr;
        this.f3045c = 0;
    }

    private static <V> V[] f(int i5) {
        return (V[]) new Object[i5];
    }

    private V h(long j5, boolean z4) {
        V vK = null;
        long j6 = Long.MAX_VALUE;
        while (this.f3046d > 0) {
            long j7 = j5 - this.f3043a[this.f3045c];
            if (j7 < 0 && (z4 || (-j7) >= j6)) {
                break;
            }
            vK = k();
            j6 = j7;
        }
        return vK;
    }

    private V k() {
        C0574a.g(this.f3046d > 0);
        V[] vArr = this.f3044b;
        int i5 = this.f3045c;
        V v4 = vArr[i5];
        vArr[i5] = null;
        this.f3045c = (i5 + 1) % vArr.length;
        this.f3046d--;
        return v4;
    }

    public synchronized void a(long j5, V v4) {
        d(j5);
        e();
        b(j5, v4);
    }

    public synchronized void c() {
        this.f3045c = 0;
        this.f3046d = 0;
        Arrays.fill(this.f3044b, (Object) null);
    }

    public synchronized V g(long j5) {
        return h(j5, false);
    }

    public synchronized V i() {
        return this.f3046d == 0 ? null : k();
    }

    public synchronized V j(long j5) {
        return h(j5, true);
    }

    public synchronized int l() {
        return this.f3046d;
    }

    public A(int i5) {
        this.f3043a = new long[i5];
        this.f3044b = (V[]) f(i5);
    }
}
