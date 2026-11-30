package pv;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.i;
import jm0.j;
import su.Product;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements jm0.e<ModelMapper<Product, HawkeyeProduct>> {
    private final j<o> crashHelperProvider;
    private final a module;

    private b(a aVar, j<o> jVar) {
        this.module = aVar;
        this.crashHelperProvider = jVar;
    }

    public static ModelMapper<Product, HawkeyeProduct> a(a aVar, o oVar) {
        return (ModelMapper) i.e(aVar.a(oVar));
    }

    public static b b(a aVar, j<o> jVar) {
        return new b(aVar, jVar);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelMapper<Product, HawkeyeProduct> get() {
        return a(this.module, (o) this.crashHelperProvider.get());
    }
}
