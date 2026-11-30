package cw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<hr.b<as.b>> {
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<ms.a0, as.b>> modelMapperProvider;
    private final e module;

    private f(e eVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.a0, as.b>> jVar2) {
        this.module = eVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static f a(e eVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.a0, as.b>> jVar2) {
        return new f(eVar, jVar, jVar2);
    }

    public static hr.b<as.b> c(e eVar, MagicAccessDynamicData<ms.l> magicAccessDynamicData, ModelMapper<ms.a0, as.b> modelMapper) {
        return (hr.b) jm0.i.e(eVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<as.b> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
