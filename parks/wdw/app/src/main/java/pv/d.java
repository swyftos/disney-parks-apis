package pv;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class d implements jm0.e<ModelMapper<com.disney.wdpro.hawkeye.domain.avatar.d, List<HawkeyeHubGuest>>> {
    private final j<com.disney.wdpro.hawkeye.domain.guest.mapper.e> hubGuestMapperProvider;
    private final a module;

    private d(a aVar, j<com.disney.wdpro.hawkeye.domain.guest.mapper.e> jVar) {
        this.module = aVar;
        this.hubGuestMapperProvider = jVar;
    }

    public static d a(a aVar, j<com.disney.wdpro.hawkeye.domain.guest.mapper.e> jVar) {
        return new d(aVar, jVar);
    }

    public static ModelMapper<com.disney.wdpro.hawkeye.domain.avatar.d, List<HawkeyeHubGuest>> c(a aVar, com.disney.wdpro.hawkeye.domain.guest.mapper.e eVar) {
        return (ModelMapper) i.e(aVar.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<com.disney.wdpro.hawkeye.domain.avatar.d, List<HawkeyeHubGuest>> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.mapper.e) this.hubGuestMapperProvider.get());
    }
}
