package cv;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: classes31.dex */
public final class c implements tk0.e<ModelMapper<com.disney.wdpro.hawkeye.domain.guest.repository.c.a, HawkeyeAssignableGuestsInfo>> {
    private final j<com.disney.wdpro.hawkeye.domain.guest.mapper.a> mapperProvider;
    private final a module;

    private c(a aVar, j<com.disney.wdpro.hawkeye.domain.guest.mapper.a> jVar) {
        this.module = aVar;
        this.mapperProvider = jVar;
    }

    public static c a(a aVar, j<com.disney.wdpro.hawkeye.domain.guest.mapper.a> jVar) {
        return new c(aVar, jVar);
    }

    public static ModelMapper<com.disney.wdpro.hawkeye.domain.guest.repository.c.a, HawkeyeAssignableGuestsInfo> c(a aVar, com.disney.wdpro.hawkeye.domain.guest.mapper.a aVar2) {
        return (ModelMapper) i.e(aVar.b(aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<com.disney.wdpro.hawkeye.domain.guest.repository.c.a, HawkeyeAssignableGuestsInfo> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.mapper.a) this.mapperProvider.get());
    }
}
