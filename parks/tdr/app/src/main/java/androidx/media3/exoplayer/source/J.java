package androidx.media3.exoplayer.source;

import N0.C0574a;
import N0.InterfaceC0580g;
import android.util.SparseArray;

/* JADX INFO: compiled from: SpannedData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class J<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0580g<V> f11185c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<V> f11184b = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11183a = -1;

    public J(InterfaceC0580g<V> interfaceC0580g) {
        this.f11185c = interfaceC0580g;
    }

    public void a(int i5, V v4) {
        if (this.f11183a == -1) {
            C0574a.g(this.f11184b.size() == 0);
            this.f11183a = 0;
        }
        if (this.f11184b.size() > 0) {
            SparseArray<V> sparseArray = this.f11184b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            C0574a.a(i5 >= iKeyAt);
            if (iKeyAt == i5) {
                InterfaceC0580g<V> interfaceC0580g = this.f11185c;
                SparseArray<V> sparseArray2 = this.f11184b;
                interfaceC0580g.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f11184b.append(i5, v4);
    }

    public void b() {
        for (int i5 = 0; i5 < this.f11184b.size(); i5++) {
            this.f11185c.accept(this.f11184b.valueAt(i5));
        }
        this.f11183a = -1;
        this.f11184b.clear();
    }

    public void c(int i5) {
        for (int size = this.f11184b.size() - 1; size >= 0 && i5 < this.f11184b.keyAt(size); size--) {
            this.f11185c.accept(this.f11184b.valueAt(size));
            this.f11184b.removeAt(size);
        }
        this.f11183a = this.f11184b.size() > 0 ? Math.min(this.f11183a, this.f11184b.size() - 1) : -1;
    }

    public void d(int i5) {
        int i6 = 0;
        while (i6 < this.f11184b.size() - 1) {
            int i7 = i6 + 1;
            if (i5 < this.f11184b.keyAt(i7)) {
                return;
            }
            this.f11185c.accept(this.f11184b.valueAt(i6));
            this.f11184b.removeAt(i6);
            int i8 = this.f11183a;
            if (i8 > 0) {
                this.f11183a = i8 - 1;
            }
            i6 = i7;
        }
    }

    public V e(int i5) {
        if (this.f11183a == -1) {
            this.f11183a = 0;
        }
        while (true) {
            int i6 = this.f11183a;
            if (i6 <= 0 || i5 >= this.f11184b.keyAt(i6)) {
                break;
            }
            this.f11183a--;
        }
        while (this.f11183a < this.f11184b.size() - 1 && i5 >= this.f11184b.keyAt(this.f11183a + 1)) {
            this.f11183a++;
        }
        return this.f11184b.valueAt(this.f11183a);
    }

    public V f() {
        SparseArray<V> sparseArray = this.f11184b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public boolean g() {
        return this.f11184b.size() == 0;
    }
}
