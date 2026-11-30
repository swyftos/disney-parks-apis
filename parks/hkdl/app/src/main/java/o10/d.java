package o10;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<Map<String, b>> sourcesProvider;

    private d(dl0.j<Map<String, b>> jVar) {
        this.sourcesProvider = jVar;
    }

    public static d a(dl0.j<Map<String, b>> jVar) {
        return new d(jVar);
    }

    public static c c(Map<String, b> map) {
        return new c(map);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Map) this.sourcesProvider.get());
    }
}
