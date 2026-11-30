package xv;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import su.z;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<ModelMapper<z, List<HawkeyeProduct>>> {
    private final jm0.j<at.b> implProvider;
    private final a module;

    private e(a aVar, jm0.j<at.b> jVar) {
        this.module = aVar;
        this.implProvider = jVar;
    }

    public static e a(a aVar, jm0.j<at.b> jVar) {
        return new e(aVar, jVar);
    }

    public static ModelMapper<z, List<HawkeyeProduct>> c(a aVar, at.b bVar) {
        return (ModelMapper) jm0.i.e(aVar.d(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<z, List<HawkeyeProduct>> get() {
        return c(this.module, (at.b) this.implProvider.get());
    }
}
