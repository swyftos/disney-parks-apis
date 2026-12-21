package M4;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class U5 extends Q5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient P5 f8106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f8107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f8108e;

    U5(P5 p10, Object[] objArr, int i10, int i11) {
        this.f8106c = p10;
        this.f8107d = objArr;
        this.f8108e = i11;
    }

    @Override // M4.M4
    final int a(Object[] objArr, int i10) {
        return i().a(objArr, 0);
    }

    @Override // M4.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f8106c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return i().listIterator(0);
    }

    @Override // M4.Q5
    final N5 j() {
        return new T5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8108e;
    }
}
