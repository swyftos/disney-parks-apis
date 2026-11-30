package fx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import ms.x;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<hr.b<is.a>> {
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<x, is.a>> modelMapperProvider;
    private final a module;

    private d(a aVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<x, is.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static d a(a aVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<x, is.a>> jVar2) {
        return new d(aVar, jVar, jVar2);
    }

    public static hr.b<is.a> c(a aVar, MagicAccessDynamicData<ms.l> magicAccessDynamicData, ModelMapper<x, is.a> modelMapper) {
        return (hr.b) jm0.i.e(aVar.c(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<is.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
