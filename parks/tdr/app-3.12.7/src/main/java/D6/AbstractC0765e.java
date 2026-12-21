package D6;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: D6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC0765e<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f1544a = new HashMap();

    protected abstract V a(K k10);

    public V b(K k10) {
        synchronized (this.f1544a) {
            try {
                if (this.f1544a.containsKey(k10)) {
                    return (V) this.f1544a.get(k10);
                }
                V vA = a(k10);
                this.f1544a.put(k10, vA);
                return vA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
