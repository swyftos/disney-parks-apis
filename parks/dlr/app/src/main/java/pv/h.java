package pv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<tq.b<List<nr.b>>> {
    private final tk0.j<MagicAccessDynamicData<as.a>> dynamicDataProvider;
    private final tk0.j<ModelMapper<as.a, List<nr.b>>> modelMapperProvider;
    private final e module;

    private h(e eVar, tk0.j<MagicAccessDynamicData<as.a>> jVar, tk0.j<ModelMapper<as.a, List<nr.b>>> jVar2) {
        this.module = eVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static h a(e eVar, tk0.j<MagicAccessDynamicData<as.a>> jVar, tk0.j<ModelMapper<as.a, List<nr.b>>> jVar2) {
        return new h(eVar, jVar, jVar2);
    }

    public static tq.b<List<nr.b>> c(e eVar, MagicAccessDynamicData<as.a> magicAccessDynamicData, ModelMapper<as.a, List<nr.b>> modelMapper) {
        return (tq.b) tk0.i.e(eVar.c(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<List<nr.b>> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
