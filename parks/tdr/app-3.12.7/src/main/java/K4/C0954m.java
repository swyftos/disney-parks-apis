package K4;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: K4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0954m extends AbstractC0947f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0955n f4549d;

    C0954m(C0955n c0955n) {
        this.f4549d = c0955n;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        Y.a(i10, this.f4549d.f4552e, "index");
        int i11 = i10 + i10;
        Object obj = this.f4549d.f4551d[i11];
        Objects.requireNonNull(obj);
        Object obj2 = this.f4549d.f4551d[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4549d.f4552e;
    }
}
