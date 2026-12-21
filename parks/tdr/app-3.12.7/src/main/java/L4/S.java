package L4;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ T f5730a;

    S(T t10) {
        this.f5730a = t10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f5730a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        T t10 = this.f5730a;
        Map mapP = t10.p();
        return mapP != null ? mapP.values().iterator() : new L(t10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f5730a.size();
    }
}
