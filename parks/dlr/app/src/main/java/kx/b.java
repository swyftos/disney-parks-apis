package kx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.i;
import tk0.j;
import yr.l;
import yr.y;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<tq.b<xr.b>> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<y, xr.b>> modelMapperProvider;
    private final a module;

    private b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<y, xr.b>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static tq.b<xr.b> a(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<y, xr.b> modelMapper) {
        return (tq.b) i.e(aVar.a(magicAccessDynamicData, modelMapper));
    }

    public static b b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<y, xr.b>> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public tq.b<xr.b> get() {
        return a(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
