package androidx.media3.exoplayer.source;

import M0.C1466a;
import M0.InterfaceC1472g;
import android.util.SparseArray;

/* JADX INFO: compiled from: SpannedData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class J<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1472g<V> f20537c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<V> f20536b = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20535a = -1;

    public J(InterfaceC1472g<V> interfaceC1472g) {
        this.f20537c = interfaceC1472g;
    }

    public void a(int i10, V v10) {
        if (this.f20535a == -1) {
            C1466a.g(this.f20536b.size() == 0);
            this.f20535a = 0;
        }
        if (this.f20536b.size() > 0) {
            SparseArray<V> sparseArray = this.f20536b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            C1466a.a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                InterfaceC1472g<V> interfaceC1472g = this.f20537c;
                SparseArray<V> sparseArray2 = this.f20536b;
                interfaceC1472g.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f20536b.append(i10, v10);
    }

    public void b() {
        for (int i10 = 0; i10 < this.f20536b.size(); i10++) {
            this.f20537c.accept(this.f20536b.valueAt(i10));
        }
        this.f20535a = -1;
        this.f20536b.clear();
    }

    public void c(int i10) {
        for (int size = this.f20536b.size() - 1; size >= 0 && i10 < this.f20536b.keyAt(size); size--) {
            this.f20537c.accept(this.f20536b.valueAt(size));
            this.f20536b.removeAt(size);
        }
        this.f20535a = this.f20536b.size() > 0 ? Math.min(this.f20535a, this.f20536b.size() - 1) : -1;
    }

    public void d(int i10) {
        int i11 = 0;
        while (i11 < this.f20536b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f20536b.keyAt(i12)) {
                return;
            }
            this.f20537c.accept(this.f20536b.valueAt(i11));
            this.f20536b.removeAt(i11);
            int i13 = this.f20535a;
            if (i13 > 0) {
                this.f20535a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public V e(int i10) {
        if (this.f20535a == -1) {
            this.f20535a = 0;
        }
        while (true) {
            int i11 = this.f20535a;
            if (i11 <= 0 || i10 >= this.f20536b.keyAt(i11)) {
                break;
            }
            this.f20535a--;
        }
        while (this.f20535a < this.f20536b.size() - 1 && i10 >= this.f20536b.keyAt(this.f20535a + 1)) {
            this.f20535a++;
        }
        return this.f20536b.valueAt(this.f20535a);
    }

    public V f() {
        SparseArray<V> sparseArray = this.f20536b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public boolean g() {
        return this.f20536b.size() == 0;
    }
}
