package p002a1;

import M0.C1466a;
import M0.G;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultAllocator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f14378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f14382g;

    public f(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // p002a1.b
    public synchronized void a(a aVar) {
        a[] aVarArr = this.f14382g;
        int i10 = this.f14381f;
        this.f14381f = i10 + 1;
        aVarArr[i10] = aVar;
        this.f14380e--;
        notifyAll();
    }

    @Override // p002a1.b
    public synchronized a b() {
        a aVar;
        try {
            this.f14380e++;
            int i10 = this.f14381f;
            if (i10 > 0) {
                a[] aVarArr = this.f14382g;
                int i11 = i10 - 1;
                this.f14381f = i11;
                aVar = (a) C1466a.e(aVarArr[i11]);
                this.f14382g[this.f14381f] = null;
            } else {
                aVar = new a(new byte[this.f14377b], 0);
                int i12 = this.f14380e;
                a[] aVarArr2 = this.f14382g;
                if (i12 > aVarArr2.length) {
                    this.f14382g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // p002a1.b
    public synchronized void c(b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f14382g;
                int i10 = this.f14381f;
                this.f14381f = i10 + 1;
                aVarArr[i10] = aVar.a();
                this.f14380e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // p002a1.b
    public synchronized void d() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, G.j(this.f14379d, this.f14377b) - this.f14380e);
            int i11 = this.f14381f;
            if (iMax >= i11) {
                return;
            }
            if (this.f14378c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = (a) C1466a.e(this.f14382g[i10]);
                    if (aVar.f14366a == this.f14378c) {
                        i10++;
                    } else {
                        a aVar2 = (a) C1466a.e(this.f14382g[i12]);
                        if (aVar2.f14366a != this.f14378c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f14382g;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f14381f) {
                    return;
                }
            }
            Arrays.fill(this.f14382g, iMax, this.f14381f, (Object) null);
            this.f14381f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p002a1.b
    public int e() {
        return this.f14377b;
    }

    public synchronized int f() {
        return this.f14380e * this.f14377b;
    }

    public synchronized void g() {
        if (this.f14376a) {
            h(0);
        }
    }

    public synchronized void h(int i10) {
        boolean z10 = i10 < this.f14379d;
        this.f14379d = i10;
        if (z10) {
            d();
        }
    }

    public f(boolean z10, int i10, int i11) {
        C1466a.a(i10 > 0);
        C1466a.a(i11 >= 0);
        this.f14376a = z10;
        this.f14377b = i10;
        this.f14381f = i11;
        this.f14382g = new a[i11 + 100];
        if (i11 <= 0) {
            this.f14378c = null;
            return;
        }
        this.f14378c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f14382g[i12] = new a(this.f14378c, i12 * i10);
        }
    }
}
