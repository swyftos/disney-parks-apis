package sw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import yr.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<tq.b<ur.a>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<x, ur.a>> modelMapperProvider;
    private final a module;

    private d(a aVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<x, ur.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static d a(a aVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<x, ur.a>> jVar2) {
        return new d(aVar, jVar, jVar2);
    }

    public static tq.b<ur.a> c(a aVar, MagicAccessDynamicData<yr.l> magicAccessDynamicData, ModelMapper<x, ur.a> modelMapper) {
        return (tq.b) tk0.i.e(aVar.c(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<ur.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
