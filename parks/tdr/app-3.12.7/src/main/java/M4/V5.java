package M4;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class V5 extends Q5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient P5 f8121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient N5 f8122d;

    V5(P5 p10, N5 n10) {
        this.f8121c = p10;
        this.f8122d = n10;
    }

    @Override // M4.M4
    final int a(Object[] objArr, int i10) {
        return this.f8122d.a(objArr, 0);
    }

    @Override // M4.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8121c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f8122d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8121c.size();
    }
}
