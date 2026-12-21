package C6;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f1083a = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f1084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p007a6.b f1085b;

        public <RemoteT extends b> a(Class<RemoteT> cls, p007a6.b<Object> bVar) {
            this.f1084a = cls;
            this.f1085b = bVar;
        }

        final p007a6.b a() {
            return this.f1085b;
        }

        final Class b() {
            return this.f1084a;
        }
    }

    public c(Set<a> set) {
        for (a aVar : set) {
            this.f1083a.put(aVar.b(), aVar.a());
        }
    }
}
