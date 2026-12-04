package M4;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: M4.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0439t0 extends AbstractC0263d0 {
    final /* synthetic */ C0450u0 d;

    C0439t0(C0450u0 c0450u0) {
        this.d = c0450u0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        C0384o.a(i, this.d.e, "index");
        int i2 = i + i;
        Object obj = this.d.d[i2];
        Objects.requireNonNull(obj);
        Object obj2 = this.d.d[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d.e;
    }
}
