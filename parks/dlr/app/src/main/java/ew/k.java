package ew;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes32.dex */
public final class k implements tk0.e<tq.b<lr.b>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<lr.e, lr.b>> modelMapperProvider;
    private final i module;

    private k(i iVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<lr.e, lr.b>> jVar2) {
        this.module = iVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static k a(i iVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<lr.e, lr.b>> jVar2) {
        return new k(iVar, jVar, jVar2);
    }

    public static tq.b<lr.b> c(i iVar, MagicAccessDynamicData<yr.l> magicAccessDynamicData, ModelMapper<lr.e, lr.b> modelMapper) {
        return (tq.b) tk0.i.e(iVar.b(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<lr.b> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
