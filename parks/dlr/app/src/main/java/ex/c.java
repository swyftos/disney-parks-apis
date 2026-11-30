package ex;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.i;
import tk0.j;
import yr.c0;
import yr.l;

/* JADX INFO: loaded from: classes32.dex */
public final class c implements tk0.e<tq.b<vr.a>> {
    private final j<ModelMapper<c0, vr.a>> contentModelMapperProvider;
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final a module;

    private c(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<c0, vr.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.contentModelMapperProvider = jVar2;
    }

    public static c a(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<c0, vr.a>> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static tq.b<vr.a> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<c0, vr.a> modelMapper) {
        return (tq.b) i.e(aVar.b(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<vr.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.contentModelMapperProvider.get());
    }
}
