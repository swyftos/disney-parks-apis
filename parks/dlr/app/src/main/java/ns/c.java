package ns;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.Product;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements e<b> {
    private final j<ModelMapper<Product, HawkeyeProduct>> mapperProvider;

    private c(j<ModelMapper<Product, HawkeyeProduct>> jVar) {
        this.mapperProvider = jVar;
    }

    public static c a(j<ModelMapper<Product, HawkeyeProduct>> jVar) {
        return new c(jVar);
    }

    public static b c(ModelMapper<Product, HawkeyeProduct> modelMapper) {
        return new b(modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((ModelMapper) this.mapperProvider.get());
    }
}
