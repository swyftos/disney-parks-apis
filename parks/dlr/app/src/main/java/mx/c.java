package mx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<tq.b<cr.a>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<yr.m, cr.a>> mapperProvider;
    private final a module;

    private c(a aVar, tk0.j<ModelMapper<yr.m, cr.a>> jVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar2) {
        this.module = aVar;
        this.mapperProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static c a(a aVar, tk0.j<ModelMapper<yr.m, cr.a>> jVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static tq.b<cr.a> c(a aVar, ModelMapper<yr.m, cr.a> modelMapper, MagicAccessDynamicData<yr.l> magicAccessDynamicData) {
        return (tq.b) tk0.i.e(aVar.b(modelMapper, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<cr.a> get() {
        return c(this.module, (ModelMapper) this.mapperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
