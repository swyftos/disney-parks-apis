package cv;

import com.disney.wdpro.hawkeye.domain.guest.mapper.i;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.x;
import tk0.j;

/* JADX INFO: loaded from: classes31.dex */
public final class f implements tk0.e<ModelMapper<x, HawkeyeGuestProduct>> {
    private final j<i> mapperProvider;
    private final a module;

    private f(a aVar, j<i> jVar) {
        this.module = aVar;
        this.mapperProvider = jVar;
    }

    public static f a(a aVar, j<i> jVar) {
        return new f(aVar, jVar);
    }

    public static ModelMapper<x, HawkeyeGuestProduct> c(a aVar, i iVar) {
        return (ModelMapper) tk0.i.e(aVar.e(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<x, HawkeyeGuestProduct> get() {
        return c(this.module, (i) this.mapperProvider.get());
    }
}
