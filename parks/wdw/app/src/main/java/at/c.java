package at;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.j;
import su.x;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements e<b> {
    private final j<ModelMapper<x, HawkeyeProduct>> mapperProvider;

    private c(j<ModelMapper<x, HawkeyeProduct>> jVar) {
        this.mapperProvider = jVar;
    }

    public static c a(j<ModelMapper<x, HawkeyeProduct>> jVar) {
        return new c(jVar);
    }

    public static b c(ModelMapper<x, HawkeyeProduct> modelMapper) {
        return new b(modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((ModelMapper) this.mapperProvider.get());
    }
}
