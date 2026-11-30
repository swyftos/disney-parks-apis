package pv;

import com.disney.wdpro.hawkeye.domain.guest.mapper.i;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.j;
import su.Product;

/* JADX INFO: loaded from: classes37.dex */
public final class f implements jm0.e<ModelMapper<Product, HawkeyeGuestProduct>> {
    private final j<i> mapperProvider;
    private final a module;

    private f(a aVar, j<i> jVar) {
        this.module = aVar;
        this.mapperProvider = jVar;
    }

    public static f a(a aVar, j<i> jVar) {
        return new f(aVar, jVar);
    }

    public static ModelMapper<Product, HawkeyeGuestProduct> c(a aVar, i iVar) {
        return (ModelMapper) jm0.i.e(aVar.e(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<Product, HawkeyeGuestProduct> get() {
        return c(this.module, (i) this.mapperProvider.get());
    }
}
