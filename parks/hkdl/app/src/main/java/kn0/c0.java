package kn0;

import dl0.e;
import dl0.j;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c0 implements e<b0> {
    private final j<Map<String, Provider<z>>> genericMapDataSourcesProvider;

    private c0(j<Map<String, Provider<z>>> jVar) {
        this.genericMapDataSourcesProvider = jVar;
    }

    public static c0 a(j<Map<String, Provider<z>>> jVar) {
        return new c0(jVar);
    }

    public static b0 c(Map<String, Provider<z>> map) {
        return new b0(map);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((Map) this.genericMapDataSourcesProvider.get());
    }
}
