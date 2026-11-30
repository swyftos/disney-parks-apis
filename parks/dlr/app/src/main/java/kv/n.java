package kv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<tq.b<hr.a>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<yr.l, hr.a>> mapperProvider;
    private final m module;

    private n(m mVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.l, hr.a>> jVar2) {
        this.module = mVar;
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static n a(m mVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.l, hr.a>> jVar2) {
        return new n(mVar, jVar, jVar2);
    }

    public static tq.b<hr.a> c(m mVar, MagicAccessDynamicData<yr.l> magicAccessDynamicData, ModelMapper<yr.l, hr.a> modelMapper) {
        return (tq.b) tk0.i.e(mVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<hr.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
