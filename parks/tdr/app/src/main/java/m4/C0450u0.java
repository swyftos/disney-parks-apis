package M4;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: M4.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0450u0 extends AbstractC0297g0 {
    private final transient AbstractC0286f0 c;
    private final transient Object[] d;
    private final transient int e = 1;

    C0450u0(AbstractC0286f0 abstractC0286f0, Object[] objArr, int i, int i2) {
        this.c = abstractC0286f0;
        this.d = objArr;
    }

    @Override // M4.Y
    final int a(Object[] objArr, int i) {
        return j().a(objArr, i);
    }

    @Override // M4.Y, java.util.AbstractCollection, java.util.Collection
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

    @Override // M4.Y
    /* JADX INFO: renamed from: h */
    public final B0 iterator() {
        return j().listIterator(0);
    }

    @Override // M4.Y, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return j().listIterator(0);
    }

    @Override // M4.AbstractC0297g0
    final AbstractC0263d0 k() {
        return new C0439t0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.e;
    }
}
