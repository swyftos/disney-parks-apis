package M4;

import java.util.Objects;

/* JADX INFO: renamed from: M4.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0472w0 extends AbstractC0263d0 {
    private final transient Object[] d;
    private final transient int e;
    private final transient int f = 1;

    C0472w0(Object[] objArr, int i, int i2) {
        this.d = objArr;
        this.e = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C0384o.a(i, this.f, "index");
        Object obj = this.d[i + i + this.e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }
}
