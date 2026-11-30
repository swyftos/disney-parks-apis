package ax;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import yr.l;
import yr.w;

/* JADX INFO: loaded from: classes32.dex */
public final class c implements tk0.e<tq.b<tr.a>> {
    private final tk0.j<ModelMapper<w, tr.a>> contentModelMapperProvider;
    private final tk0.j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final a module;

    private c(a aVar, tk0.j<MagicAccessDynamicData<l>> jVar, tk0.j<ModelMapper<w, tr.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.contentModelMapperProvider = jVar2;
    }

    public static c a(a aVar, tk0.j<MagicAccessDynamicData<l>> jVar, tk0.j<ModelMapper<w, tr.a>> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static tq.b<tr.a> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<w, tr.a> modelMapper) {
        return (tq.b) tk0.i.e(aVar.b(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<tr.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.contentModelMapperProvider.get());
    }
}
