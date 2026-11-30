package rv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.i;
import tk0.j;
import yr.s;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<ModelMapper<s, ir.a>> {
    private final j<rr.a> manageScreenContentMapperProvider;
    private final a module;

    private c(a aVar, j<rr.a> jVar) {
        this.module = aVar;
        this.manageScreenContentMapperProvider = jVar;
    }

    public static c a(a aVar, j<rr.a> jVar) {
        return new c(aVar, jVar);
    }

    public static ModelMapper<s, ir.a> c(a aVar, rr.a aVar2) {
        return (ModelMapper) i.e(aVar.b(aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<s, ir.a> get() {
        return c(this.module, (rr.a) this.manageScreenContentMapperProvider.get());
    }
}
