package tw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<tq.b<wr.b>> {
    private final tk0.j<ModelMapper<yr.g, wr.b>> admissionCardContentModelMapperProvider;
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final tk0.j<ModelMapper<yr.r, wr.b>> magicBandContentModelMapperProvider;
    private final tk0.j<ModelMapper<yr.u, wr.b>> mepContentModelMapperProvider;
    private final a module;

    private c(a aVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.r, wr.b>> jVar2, tk0.j<ModelMapper<yr.g, wr.b>> jVar3, tk0.j<ModelMapper<yr.u, wr.b>> jVar4) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.magicBandContentModelMapperProvider = jVar2;
        this.admissionCardContentModelMapperProvider = jVar3;
        this.mepContentModelMapperProvider = jVar4;
    }

    public static c a(a aVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar, tk0.j<ModelMapper<yr.r, wr.b>> jVar2, tk0.j<ModelMapper<yr.g, wr.b>> jVar3, tk0.j<ModelMapper<yr.u, wr.b>> jVar4) {
        return new c(aVar, jVar, jVar2, jVar3, jVar4);
    }

    public static tq.b<wr.b> c(a aVar, MagicAccessDynamicData<yr.l> magicAccessDynamicData, ModelMapper<yr.r, wr.b> modelMapper, ModelMapper<yr.g, wr.b> modelMapper2, ModelMapper<yr.u, wr.b> modelMapper3) {
        return (tq.b) tk0.i.e(aVar.b(magicAccessDynamicData, modelMapper, modelMapper2, modelMapper3));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<wr.b> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.magicBandContentModelMapperProvider.get(), (ModelMapper) this.admissionCardContentModelMapperProvider.get(), (ModelMapper) this.mepContentModelMapperProvider.get());
    }
}
