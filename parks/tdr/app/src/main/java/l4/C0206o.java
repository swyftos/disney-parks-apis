package L4;

import java.util.Iterator;

/* JADX INFO: renamed from: L4.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0206o extends AbstractC0201j {
    private final transient AbstractC0200i c;
    private final transient AbstractC0197f d;

    C0206o(AbstractC0200i abstractC0200i, AbstractC0197f abstractC0197f) {
        this.c = abstractC0200i;
        this.d = abstractC0197f;
    }

    @Override // L4.AbstractC0194c
    final int a(Object[] objArr, int i) {
        return this.d.a(objArr, 0);
    }

    @Override // L4.AbstractC0194c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.c.size();
    }
}
