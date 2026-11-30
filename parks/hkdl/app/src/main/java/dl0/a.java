package dl0;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
abstract class a<K, V, V2> implements e<Map<K, V2>> {
    private final Map<K, j<V>> a;

    /* JADX INFO: renamed from: dl0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0016a<K, V, V2> {
        final LinkedHashMap<K, j<V>> a;

        AbstractC0016a(int i) {
            this.a = b.c(i);
        }

        AbstractC0016a<K, V, V2> a(K k, j<V> jVar) {
            this.a.put((K) i.c(k, ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR), (j) i.c(jVar, "provider"));
            return this;
        }
    }

    a(Map<K, j<V>> map) {
        this.a = Collections.unmodifiableMap(map);
    }

    final Map<K, j<V>> a() {
        return this.a;
    }
}
