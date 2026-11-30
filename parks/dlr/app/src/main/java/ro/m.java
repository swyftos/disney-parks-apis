package ro;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class m implements tk0.e<l> {
    private final tk0.j<Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.h>> defaultsProvider;
    private final tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> sectionsProvider;

    private m(tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar, tk0.j<Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.h>> jVar2) {
        this.sectionsProvider = jVar;
        this.defaultsProvider = jVar2;
    }

    public static m a(tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar, tk0.j<Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.h>> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(Map<Integer, com.disney.wdpro.commons.adapter.c> map, Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.h> map2) {
        return new l(map, map2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((Map) this.sectionsProvider.get(), (Map) this.defaultsProvider.get());
    }
}
