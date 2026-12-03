package G6;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c {
    private final Map a = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static class a {
        private final Class a;
        private final p008d6.b b;

        public <RemoteT extends b> a(Class<RemoteT> cls, p008d6.b<Object> bVar) {
            this.a = cls;
            this.b = bVar;
        }

        final p008d6.b a() {
            return this.b;
        }

        final Class b() {
            return this.a;
        }
    }

    public c(Set<a> set) {
        for (a aVar : set) {
            this.a.put(aVar.b(), aVar.a());
        }
    }
}
