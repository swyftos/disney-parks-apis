package L4;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: L4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0205n extends AbstractC0201j {
    private final transient AbstractC0200i c;
    private final transient Object[] d;
    private final transient int e;

    C0205n(AbstractC0200i abstractC0200i, Object[] objArr, int i, int i2) {
        this.c = abstractC0200i;
        this.d = objArr;
        this.e = i2;
    }

    @Override // L4.AbstractC0194c
    final int a(Object[] objArr, int i) {
        return i().a(objArr, 0);
    }

    @Override // L4.AbstractC0194c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return i().listIterator(0);
    }

    @Override // L4.AbstractC0201j
    final AbstractC0197f j() {
        return new C0204m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.e;
    }
}
