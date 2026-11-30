package pv;

import com.disney.wdpro.hawkeye.domain.guest.mapper.k;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.domain.guest.usecase.l;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class g implements jm0.e<ModelMapper<l, HawkeyeAssignableGuestsInfo.Guest>> {
    private final a module;
    private final j<k> profileInfoToGuestMapperProvider;

    private g(a aVar, j<k> jVar) {
        this.module = aVar;
        this.profileInfoToGuestMapperProvider = jVar;
    }

    public static g a(a aVar, j<k> jVar) {
        return new g(aVar, jVar);
    }

    public static ModelMapper<l, HawkeyeAssignableGuestsInfo.Guest> c(a aVar, k kVar) {
        return (ModelMapper) i.e(aVar.f(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<l, HawkeyeAssignableGuestsInfo.Guest> get() {
        return c(this.module, (k) this.profileInfoToGuestMapperProvider.get());
    }
}
