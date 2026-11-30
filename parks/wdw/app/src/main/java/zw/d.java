package zw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<hr.b<zr.b>> {
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<zr.e, zr.b>> modelMapperProvider;
    private final b module;

    private d(b bVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<zr.e, zr.b>> jVar2) {
        this.module = bVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static d a(b bVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<zr.e, zr.b>> jVar2) {
        return new d(bVar, jVar, jVar2);
    }

    public static hr.b<zr.b> c(b bVar, MagicAccessDynamicData<ms.l> magicAccessDynamicData, ModelMapper<zr.e, zr.b> modelMapper) {
        return (hr.b) jm0.i.e(bVar.b(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<zr.b> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
