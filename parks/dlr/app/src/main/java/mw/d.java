package mw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<tq.b<lr.b>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<lr.e, lr.b>> modelMapperProvider;
    private final b module;

    private d(b bVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<lr.e, lr.b>> jVar2) {
        this.module = bVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static d a(b bVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<lr.e, lr.b>> jVar2) {
        return new d(bVar, jVar, jVar2);
    }

    public static tq.b<lr.b> c(b bVar, MagicAccessDynamicData<yr.l> magicAccessDynamicData, ModelMapper<lr.e, lr.b> modelMapper) {
        return (tq.b) tk0.i.e(bVar.b(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<lr.b> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
