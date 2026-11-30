package z5;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class n0<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f24851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V[] f24852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24854d;

    public n0() {
        this(10);
    }

    private void b(long j6, V v6) {
        int i6 = this.f24853c;
        int i7 = this.f24854d;
        V[] vArr = this.f24852b;
        int length = (i6 + i7) % vArr.length;
        this.f24851a[length] = j6;
        vArr[length] = v6;
        this.f24854d = i7 + 1;
    }

    private void d(long j6) {
        int i6 = this.f24854d;
        if (i6 > 0) {
            if (j6 <= this.f24851a[((this.f24853c + i6) - 1) % this.f24852b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f24852b.length;
        if (this.f24854d < length) {
            return;
        }
        int i6 = length * 2;
        long[] jArr = new long[i6];
        V[] vArr = (V[]) f(i6);
        int i7 = this.f24853c;
        int i8 = length - i7;
        System.arraycopy(this.f24851a, i7, jArr, 0, i8);
        System.arraycopy(this.f24852b, this.f24853c, vArr, 0, i8);
        int i9 = this.f24853c;
        if (i9 > 0) {
            System.arraycopy(this.f24851a, 0, jArr, i8, i9);
            System.arraycopy(this.f24852b, 0, vArr, i8, this.f24853c);
        }
        this.f24851a = jArr;
        this.f24852b = vArr;
        this.f24853c = 0;
    }

    private static <V> V[] f(int i6) {
        return (V[]) new Object[i6];
    }

    private V h(long j6, boolean z6) {
        V vK = null;
        long j7 = Long.MAX_VALUE;
        while (this.f24854d > 0) {
            long j8 = j6 - this.f24851a[this.f24853c];
            if (j8 < 0 && (z6 || (-j8) >= j7)) {
                break;
            }
            vK = k();
            j7 = j8;
        }
        return vK;
    }

    private V k() {
        com.google.common.base.p.y(this.f24854d > 0);
        V[] vArr = this.f24852b;
        int i6 = this.f24853c;
        V v6 = vArr[i6];
        vArr[i6] = null;
        this.f24853c = (i6 + 1) % vArr.length;
        this.f24854d--;
        return v6;
    }

    public synchronized void a(long j6, V v6) {
        d(j6);
        e();
        b(j6, v6);
    }

    public synchronized void c() {
        this.f24853c = 0;
        this.f24854d = 0;
        Arrays.fill(this.f24852b, (Object) null);
    }

    public synchronized V g(long j6) {
        return h(j6, false);
    }

    public synchronized V i() {
        return this.f24854d == 0 ? null : k();
    }

    public synchronized V j(long j6) {
        return h(j6, true);
    }

    public synchronized int l() {
        return this.f24854d;
    }

    public n0(int i6) {
        this.f24851a = new long[i6];
        this.f24852b = (V[]) f(i6);
    }
}
