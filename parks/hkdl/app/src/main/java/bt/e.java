package bt;

import java.util.LinkedHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class e implements x1 {
    private final au.l facilityDetailScreenConfigsWrapper;

    @Inject
    public e(au.l lVar) {
        this.facilityDetailScreenConfigsWrapper = lVar;
    }

    private g b(zs.n nVar) {
        return this.facilityDetailScreenConfigsWrapper.a(nVar.n().F1().getType());
    }

    @Override // bt.x1
    public LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> a(zs.n nVar) {
        LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> linkedHashMap = new LinkedHashMap<>();
        for (com.disney.wdpro.commons.adapter.g gVar : b(nVar).a(nVar)) {
            linkedHashMap.put(gVar, this.facilityDetailScreenConfigsWrapper.b(gVar));
        }
        return linkedHashMap;
    }
}
