package nc0;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class c {
    private final Map a = new HashMap();

    @KeepForSdk
    public static class a {
        private final Class a;
        private final rb0.b b;

        @KeepForSdk
        public <RemoteT extends b> a(Class<RemoteT> cls, rb0.b<Object> bVar) {
            this.a = cls;
            this.b = bVar;
        }

        final rb0.b a() {
            return this.b;
        }

        final Class b() {
            return this.a;
        }
    }

    @KeepForSdk
    public c(Set<a> set) {
        for (a aVar : set) {
            this.a.put(aVar.b(), aVar.a());
        }
    }
}
