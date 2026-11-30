package nx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import ms.l;
import ms.w;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<hr.b<hs.a>> {
    private final jm0.j<ModelMapper<w, hs.a>> contentModelMapperProvider;
    private final jm0.j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final a module;

    private c(a aVar, jm0.j<MagicAccessDynamicData<l>> jVar, jm0.j<ModelMapper<w, hs.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.contentModelMapperProvider = jVar2;
    }

    public static c a(a aVar, jm0.j<MagicAccessDynamicData<l>> jVar, jm0.j<ModelMapper<w, hs.a>> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static hr.b<hs.a> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<w, hs.a> modelMapper) {
        return (hr.b) jm0.i.e(aVar.b(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<hs.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.contentModelMapperProvider.get());
    }
}
