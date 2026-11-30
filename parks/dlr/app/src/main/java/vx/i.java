package vx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<tq.b<er.a>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<yr.j, er.a>> mapperProvider;
    private final g module;

    private i(g gVar, tk0.j<ModelMapper<yr.j, er.a>> jVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar2) {
        this.module = gVar;
        this.mapperProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static i a(g gVar, tk0.j<ModelMapper<yr.j, er.a>> jVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar2) {
        return new i(gVar, jVar, jVar2);
    }

    public static tq.b<er.a> c(g gVar, ModelMapper<yr.j, er.a> modelMapper, MagicAccessDynamicData<yr.l> magicAccessDynamicData) {
        return (tq.b) tk0.i.e(gVar.b(modelMapper, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<er.a> get() {
        return c(this.module, (ModelMapper) this.mapperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
