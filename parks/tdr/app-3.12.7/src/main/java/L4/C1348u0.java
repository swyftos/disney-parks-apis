package L4;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: L4.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1348u0 extends AbstractC1195g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient AbstractC1184f0 f6529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f6530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f6531e = 1;

    C1348u0(AbstractC1184f0 abstractC1184f0, Object[] objArr, int i10, int i11) {
        this.f6529c = abstractC1184f0;
        this.f6530d = objArr;
    }

    @Override // L4.Y
    final int a(Object[] objArr, int i10) {
        return j().a(objArr, i10);
    }

    @Override // L4.Y, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f6529c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // L4.Y
    /* JADX INFO: renamed from: h */
    public final B0 iterator() {
        return j().listIterator(0);
    }

    @Override // L4.Y, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return j().listIterator(0);
    }

    @Override // L4.AbstractC1195g0
    final AbstractC1161d0 k() {
        return new C1337t0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6531e;
    }
}
