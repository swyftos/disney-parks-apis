package ey;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes32.dex */
public final class c implements tk0.e<tq.b<zr.a>> {
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<yr.a, zr.a>> mapperProvider;
    private final b module;

    private c(b bVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.a, zr.a>> jVar2) {
        this.module = bVar;
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static c a(b bVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.a, zr.a>> jVar2) {
        return new c(bVar, jVar, jVar2);
    }

    public static tq.b<zr.a> c(b bVar, MagicAccessDynamicData<yr.l> magicAccessDynamicData, ModelMapper<yr.a, zr.a> modelMapper) {
        return (tq.b) tk0.i.e(bVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<zr.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
