package kv;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.z;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<ModelMapper<z, List<HawkeyeProduct>>> {
    private final tk0.j<ns.b> implProvider;
    private final a module;

    private e(a aVar, tk0.j<ns.b> jVar) {
        this.module = aVar;
        this.implProvider = jVar;
    }

    public static e a(a aVar, tk0.j<ns.b> jVar) {
        return new e(aVar, jVar);
    }

    public static ModelMapper<z, List<HawkeyeProduct>> c(a aVar, ns.b bVar) {
        return (ModelMapper) tk0.i.e(aVar.d(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<z, List<HawkeyeProduct>> get() {
        return c(this.module, (ns.b) this.implProvider.get());
    }
}
