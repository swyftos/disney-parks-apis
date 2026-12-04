package p008b1;

import N0.C0574a;
import N0.G;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultAllocator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f13155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f13157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f13161g;

    public f(boolean z4, int i5) {
        this(z4, i5, 0);
    }

    @Override // p008b1.b
    public synchronized a a() {
        a aVar;
        try {
            this.f13159e++;
            int i5 = this.f13160f;
            if (i5 > 0) {
                a[] aVarArr = this.f13161g;
                int i6 = i5 - 1;
                this.f13160f = i6;
                aVar = (a) C0574a.e(aVarArr[i6]);
                this.f13161g[this.f13160f] = null;
            } else {
                aVar = new a(new byte[this.f13156b], 0);
                int i7 = this.f13159e;
                a[] aVarArr2 = this.f13161g;
                if (i7 > aVarArr2.length) {
                    this.f13161g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // p008b1.b
    public synchronized void b(b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f13161g;
                int i5 = this.f13160f;
                this.f13160f = i5 + 1;
                aVarArr[i5] = aVar.a();
                this.f13159e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // p008b1.b
    public synchronized void c(a aVar) {
        a[] aVarArr = this.f13161g;
        int i5 = this.f13160f;
        this.f13160f = i5 + 1;
        aVarArr[i5] = aVar;
        this.f13159e--;
        notifyAll();
    }

    @Override // p008b1.b
    public synchronized void d() {
        try {
            int i5 = 0;
            int iMax = Math.max(0, G.j(this.f13158d, this.f13156b) - this.f13159e);
            int i6 = this.f13160f;
            if (iMax >= i6) {
                return;
            }
            if (this.f13157c != null) {
                int i7 = i6 - 1;
                while (i5 <= i7) {
                    a aVar = (a) C0574a.e(this.f13161g[i5]);
                    if (aVar.f13145a == this.f13157c) {
                        i5++;
                    } else {
                        a aVar2 = (a) C0574a.e(this.f13161g[i7]);
                        if (aVar2.f13145a != this.f13157c) {
                            i7--;
                        } else {
                            a[] aVarArr = this.f13161g;
                            aVarArr[i5] = aVar2;
                            aVarArr[i7] = aVar;
                            i7--;
                            i5++;
                        }
                    }
                }
                iMax = Math.max(iMax, i5);
                if (iMax >= this.f13160f) {
                    return;
                }
            }
            Arrays.fill(this.f13161g, iMax, this.f13160f, (Object) null);
            this.f13160f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p008b1.b
    public int e() {
        return this.f13156b;
    }

    public synchronized int f() {
        return this.f13159e * this.f13156b;
    }

    public synchronized void g() {
        if (this.f13155a) {
            h(0);
        }
    }

    public synchronized void h(int i5) {
        boolean z4 = i5 < this.f13158d;
        this.f13158d = i5;
        if (z4) {
            d();
        }
    }

    public f(boolean z4, int i5, int i6) {
        C0574a.a(i5 > 0);
        C0574a.a(i6 >= 0);
        this.f13155a = z4;
        this.f13156b = i5;
        this.f13160f = i6;
        this.f13161g = new a[i6 + 100];
        if (i6 <= 0) {
            this.f13157c = null;
            return;
        }
        this.f13157c = new byte[i6 * i5];
        for (int i7 = 0; i7 < i6; i7++) {
            this.f13161g[i7] = new a(this.f13157c, i7 * i5);
        }
    }
}
