package au;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m implements dl0.e<l> {
    private final dl0.j<Map<w.a, bt.g>> defaultsProvider;
    private final dl0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> sectionsProvider;

    private m(dl0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar, dl0.j<Map<w.a, bt.g>> jVar2) {
        this.sectionsProvider = jVar;
        this.defaultsProvider = jVar2;
    }

    public static m a(dl0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar, dl0.j<Map<w.a, bt.g>> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(Map<Integer, com.disney.wdpro.commons.adapter.c> map, Map<w.a, bt.g> map2) {
        return new l(map, map2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((Map) this.sectionsProvider.get(), (Map) this.defaultsProvider.get());
    }
}
