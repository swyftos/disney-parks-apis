package K4;

import java.util.Iterator;

/* JADX INFO: renamed from: K4.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0956o extends AbstractC0951j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient AbstractC0950i f4553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient AbstractC0947f f4554d;

    C0956o(AbstractC0950i abstractC0950i, AbstractC0947f abstractC0947f) {
        this.f4553c = abstractC0950i;
        this.f4554d = abstractC0947f;
    }

    @Override // K4.AbstractC0944c
    final int a(Object[] objArr, int i10) {
        return this.f4554d.a(objArr, 0);
    }

    @Override // K4.AbstractC0944c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4553c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f4554d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f4553c.size();
    }
}
