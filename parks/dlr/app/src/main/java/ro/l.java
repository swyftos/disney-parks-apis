package ro;

import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
public class l {
    private final Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.h> defaults;
    private final Map<Integer, com.disney.wdpro.commons.adapter.c> sections;

    @Inject
    public l(Map<Integer, com.disney.wdpro.commons.adapter.c> map, Map<w.a, com.disney.wdpro.facilityui.fragments.detail.config.h> map2) {
        this.sections = map;
        this.defaults = map2;
    }

    public com.disney.wdpro.facilityui.fragments.detail.config.h a(w.a aVar) {
        com.disney.wdpro.facilityui.fragments.detail.config.h hVar = this.defaults.get(aVar);
        return hVar == null ? this.defaults.get(w.a.GUEST_SERVICES) : hVar;
    }

    public com.disney.wdpro.commons.adapter.c b(com.disney.wdpro.commons.adapter.g gVar) {
        return this.sections.get(Integer.valueOf(gVar.getViewType()));
    }
}
