package ew;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.i;
import jm0.j;
import ms.l;
import ms.s;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<hr.b<wr.a>> {
    private final j<ModelMapper<s, wr.a>> contentModelMapperProvider;
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final a module;

    private b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<s, wr.a>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.contentModelMapperProvider = jVar2;
    }

    public static b a(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<s, wr.a>> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static hr.b<wr.a> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<s, wr.a> modelMapper) {
        return (hr.b) i.e(aVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<wr.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.contentModelMapperProvider.get());
    }
}
