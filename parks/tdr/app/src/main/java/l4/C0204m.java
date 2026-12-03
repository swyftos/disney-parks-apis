package L4;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: L4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0204m extends AbstractC0197f {
    final /* synthetic */ C0205n d;

    C0204m(C0205n c0205n) {
        this.d = c0205n;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        Y.a(i, this.d.e, "index");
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
