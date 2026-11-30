package pv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<tq.b<mr.b>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<yr.a0, mr.b>> modelMapperProvider;
    private final e module;

    private f(e eVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.a0, mr.b>> jVar2) {
        this.module = eVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static f a(e eVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.a0, mr.b>> jVar2) {
        return new f(eVar, jVar, jVar2);
    }

    public static tq.b<mr.b> c(e eVar, MagicAccessDynamicData<yr.l> magicAccessDynamicData, ModelMapper<yr.a0, mr.b> modelMapper) {
        return (tq.b) tk0.i.e(eVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<mr.b> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
