package androidx.media3.exoplayer.upstream;

import java.util.Arrays;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g implements b {
    private final boolean a;
    private final int b;
    private final byte[] c;
    private int d;
    private int e;
    private int f;
    private a[] g;

    public g(boolean z, int i) {
        this(z, i, 0);
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized void a(b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.g;
                int i = this.f;
                this.f = i + 1;
                aVarArr[i] = aVar.a();
                this.e--;
                aVar = aVar.next();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notifyAll();
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized void b() {
        try {
            int i = 0;
            int iMax = Math.max(0, t0.k(this.d, this.b) - this.e);
            int i2 = this.f;
            if (iMax >= i2) {
                return;
            }
            if (this.c != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    a aVar = (a) com.google.common.base.p.s(this.g[i]);
                    if (aVar.a == this.c) {
                        i++;
                    } else {
                        a aVar2 = (a) com.google.common.base.p.s(this.g[i3]);
                        if (aVar2.a != this.c) {
                            i3--;
                        } else {
                            a[] aVarArr = this.g;
                            aVarArr[i] = aVar2;
                            aVarArr[i3] = aVar;
                            i3--;
                            i++;
                        }
                    }
                }
                iMax = Math.max(iMax, i);
                if (iMax >= this.f) {
                    return;
                }
            }
            Arrays.fill(this.g, iMax, this.f, (Object) null);
            this.f = iMax;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized a c() {
        a aVar;
        try {
            this.e++;
            int i = this.f;
            if (i > 0) {
                a[] aVarArr = this.g;
                int i2 = i - 1;
                this.f = i2;
                aVar = (a) com.google.common.base.p.s(aVarArr[i2]);
                this.g[this.f] = null;
            } else {
                aVar = new a(new byte[this.b], 0);
                int i3 = this.e;
                a[] aVarArr2 = this.g;
                if (i3 > aVarArr2.length) {
                    this.g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized void d(a aVar) {
        a[] aVarArr = this.g;
        int i = this.f;
        this.f = i + 1;
        aVarArr[i] = aVar;
        this.e--;
        notifyAll();
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public int e() {
        return this.b;
    }

    public synchronized void f() {
        if (this.a) {
            g(0);
        }
    }

    public synchronized void g(int i) {
        boolean z = i < this.d;
        this.d = i;
        if (z) {
            b();
        }
    }

    public g(boolean z, int i, int i2) {
        com.google.common.base.p.d(i > 0);
        com.google.common.base.p.d(i2 >= 0);
        this.a = z;
        this.b = i;
        this.f = i2;
        this.g = new a[i2 + 100];
        if (i2 <= 0) {
            this.c = null;
            return;
        }
        this.c = new byte[i2 * i];
        for (int i3 = 0; i3 < i2; i3++) {
            this.g[i3] = new a(this.c, i3 * i);
        }
    }
}
