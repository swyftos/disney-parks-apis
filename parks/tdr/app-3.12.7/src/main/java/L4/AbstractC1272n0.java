package L4;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: L4.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC1272n0 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f6412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Collection f6413b;

    AbstractC1272n0() {
    }

    abstract Set a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f6412a;
        if (set != null) {
            return set;
        }
        Set setA = a();
        this.f6412a = setA;
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f6413b;
        if (collection != null) {
            return collection;
        }
        C1261m0 c1261m0 = new C1261m0(this);
        this.f6413b = c1261m0;
        return c1261m0;
    }
}
