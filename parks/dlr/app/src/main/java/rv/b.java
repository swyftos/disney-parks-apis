package rv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.i;
import tk0.j;
import yr.l;
import yr.s;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<tq.b<ir.a>> {
    private final j<ModelMapper<s, ir.a>> contentModelMapperProvider;
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final a module;

    private b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<s, ir.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.contentModelMapperProvider = jVar2;
    }

    public static b a(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<s, ir.a>> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static tq.b<ir.a> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<s, ir.a> modelMapper) {
        return (tq.b) i.e(aVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<ir.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.contentModelMapperProvider.get());
    }
}
