package L4;

import java.util.Iterator;

/* JADX INFO: renamed from: L4.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1359v0 extends AbstractC1195g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient AbstractC1184f0 f6549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient AbstractC1161d0 f6550d;

    C1359v0(AbstractC1184f0 abstractC1184f0, AbstractC1161d0 abstractC1161d0) {
        this.f6549c = abstractC1184f0;
        this.f6550d = abstractC1161d0;
    }

    @Override // L4.Y
    final int a(Object[] objArr, int i10) {
        return this.f6550d.a(objArr, i10);
    }

    @Override // L4.Y, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6549c.get(obj) != null;
    }

    @Override // L4.Y
    /* JADX INFO: renamed from: h */
    public final B0 iterator() {
        return this.f6550d.listIterator(0);
    }

    @Override // L4.Y, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.f6550d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
