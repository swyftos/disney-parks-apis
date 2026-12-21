package L4;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: L4.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1337t0 extends AbstractC1161d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1348u0 f6490d;

    C1337t0(C1348u0 c1348u0) {
        this.f6490d = c1348u0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        C1282o.a(i10, this.f6490d.f6531e, "index");
        int i11 = i10 + i10;
        Object obj = this.f6490d.f6530d[i11];
        Objects.requireNonNull(obj);
        Object obj2 = this.f6490d.f6530d[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6490d.f6531e;
    }
}
