package jy;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<hr.b<sr.a>> {
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<ms.j, sr.a>> mapperProvider;
    private final g module;

    private i(g gVar, jm0.j<ModelMapper<ms.j, sr.a>> jVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar2) {
        this.module = gVar;
        this.mapperProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static i a(g gVar, jm0.j<ModelMapper<ms.j, sr.a>> jVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar2) {
        return new i(gVar, jVar, jVar2);
    }

    public static hr.b<sr.a> c(g gVar, ModelMapper<ms.j, sr.a> modelMapper, MagicAccessDynamicData<ms.l> magicAccessDynamicData) {
        return (hr.b) jm0.i.e(gVar.b(modelMapper, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<sr.a> get() {
        return c(this.module, (ModelMapper) this.mapperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
