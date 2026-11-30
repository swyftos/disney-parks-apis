package gp;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.g>> defaultsProvider;
    private final jm0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> sectionsProvider;

    private m(jm0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar, jm0.j<Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.g>> jVar2) {
        this.sectionsProvider = jVar;
        this.defaultsProvider = jVar2;
    }

    public static m a(jm0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar, jm0.j<Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.g>> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(Map<Integer, com.disney.wdpro.commons.adapter.c> map, Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.g> map2) {
        return new l(map, map2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((Map) this.sectionsProvider.get(), (Map) this.defaultsProvider.get());
    }
}
