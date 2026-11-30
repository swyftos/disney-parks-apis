package gx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<hr.b<ks.b>> {
    private final jm0.j<ModelMapper<ms.g, ks.b>> admissionCardContentModelMapperProvider;
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<ms.r, ks.b>> magicBandContentModelMapperProvider;
    private final jm0.j<ModelMapper<ms.u, ks.b>> mepContentModelMapperProvider;
    private final a module;

    private c(a aVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.r, ks.b>> jVar2, jm0.j<ModelMapper<ms.g, ks.b>> jVar3, jm0.j<ModelMapper<ms.u, ks.b>> jVar4) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.magicBandContentModelMapperProvider = jVar2;
        this.admissionCardContentModelMapperProvider = jVar3;
        this.mepContentModelMapperProvider = jVar4;
    }

    public static c a(a aVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.r, ks.b>> jVar2, jm0.j<ModelMapper<ms.g, ks.b>> jVar3, jm0.j<ModelMapper<ms.u, ks.b>> jVar4) {
        return new c(aVar, jVar, jVar2, jVar3, jVar4);
    }

    public static hr.b<ks.b> c(a aVar, MagicAccessDynamicData<ms.l> magicAccessDynamicData, ModelMapper<ms.r, ks.b> modelMapper, ModelMapper<ms.g, ks.b> modelMapper2, ModelMapper<ms.u, ks.b> modelMapper3) {
        return (hr.b) jm0.i.e(aVar.b(magicAccessDynamicData, modelMapper, modelMapper2, modelMapper3));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<ks.b> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.magicBandContentModelMapperProvider.get(), (ModelMapper) this.admissionCardContentModelMapperProvider.get(), (ModelMapper) this.mepContentModelMapperProvider.get());
    }
}
