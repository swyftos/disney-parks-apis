package N4;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V5 extends Q5 {
    private final transient P5 c;
    private final transient N5 d;

    V5(P5 p9, N5 n9) {
        this.c = p9;
        this.d = n9;
    }

    @Override // N4.M4
    final int a(Object[] objArr, int i) {
        return this.d.a(objArr, 0);
    }

    @Override // N4.M4, java.util.AbstractCollection, java.util.Collection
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
