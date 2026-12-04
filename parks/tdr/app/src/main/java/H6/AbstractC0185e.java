package H6;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: H6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0185e<K, V> {
    private final Map a = new HashMap();

    protected abstract V a(K k);

    public V b(K k) {
        synchronized (this.a) {
            try {
                if (this.a.containsKey(k)) {
                    return (V) this.a.get(k);
                }
                V vA = a(k);
                this.a.put(k, vA);
                return vA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
