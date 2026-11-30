package pv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<ModelMapper<fu.w, List<ss.a>>> {
    private final tk0.j<rs.a> mapperProvider;
    private final k module;

    private n(k kVar, tk0.j<rs.a> jVar) {
        this.module = kVar;
        this.mapperProvider = jVar;
    }

    public static n a(k kVar, tk0.j<rs.a> jVar) {
        return new n(kVar, jVar);
    }

    public static ModelMapper<fu.w, List<ss.a>> c(k kVar, rs.a aVar) {
        return (ModelMapper) tk0.i.e(kVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<fu.w, List<ss.a>> get() {
        return c(this.module, (rs.a) this.mapperProvider.get());
    }
}
