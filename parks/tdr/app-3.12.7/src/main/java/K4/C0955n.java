package K4;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: K4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0955n extends AbstractC0951j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient AbstractC0950i f4550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f4551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f4552e;

    C0955n(AbstractC0950i abstractC0950i, Object[] objArr, int i10, int i11) {
        this.f4550c = abstractC0950i;
        this.f4551d = objArr;
        this.f4552e = i11;
    }

    @Override // K4.AbstractC0944c
    final int a(Object[] objArr, int i10) {
        return i().a(objArr, 0);
    }

    @Override // K4.AbstractC0944c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f4550c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return i().listIterator(0);
    }

    @Override // K4.AbstractC0951j
    final AbstractC0947f j() {
        return new C0954m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f4552e;
    }
}
