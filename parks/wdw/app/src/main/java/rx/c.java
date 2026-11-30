package rx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.i;
import jm0.j;
import ms.c0;
import ms.l;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<hr.b<js.a>> {
    private final j<ModelMapper<c0, js.a>> contentModelMapperProvider;
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final a module;

    private c(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<c0, js.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.contentModelMapperProvider = jVar2;
    }

    public static c a(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<c0, js.a>> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static hr.b<js.a> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<c0, js.a> modelMapper) {
        return (hr.b) i.e(aVar.b(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<js.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.contentModelMapperProvider.get());
    }
}
