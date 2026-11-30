package au;

import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class l {
    private final Map<w.a, bt.g> defaults;
    private final Map<Integer, com.disney.wdpro.commons.adapter.c> sections;

    @Inject
    public l(Map<Integer, com.disney.wdpro.commons.adapter.c> map, Map<w.a, bt.g> map2) {
        this.sections = map;
        this.defaults = map2;
    }

    public bt.g a(w.a aVar) {
        bt.g gVar = this.defaults.get(aVar);
        return gVar == null ? this.defaults.get(w.a.GUEST_SERVICES) : gVar;
    }

    public com.disney.wdpro.commons.adapter.c b(com.disney.wdpro.commons.adapter.g gVar) {
        return this.sections.get(Integer.valueOf(gVar.getViewType()));
    }
}
