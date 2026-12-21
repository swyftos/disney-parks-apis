package M4;

import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class T5 extends N5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ U5 f8096c;

    T5(U5 u10) {
        this.f8096c = u10;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        G1.a(i10, this.f8096c.f8108e, "index");
        U5 u10 = this.f8096c;
        int i11 = i10 + i10;
        Object obj = u10.f8107d[i11];
        obj.getClass();
        Object obj2 = u10.f8107d[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8096c.f8108e;
    }
}
