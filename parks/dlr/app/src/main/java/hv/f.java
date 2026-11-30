package hv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.i;
import tk0.j;
import yr.l;
import yr.m;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<tq.b<cr.a>> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<m, cr.a>> mapperProvider;
    private final b module;

    private f(b bVar, j<ModelMapper<m, cr.a>> jVar, j<MagicAccessDynamicData<l>> jVar2) {
        this.module = bVar;
        this.mapperProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static f a(b bVar, j<ModelMapper<m, cr.a>> jVar, j<MagicAccessDynamicData<l>> jVar2) {
        return new f(bVar, jVar, jVar2);
    }

    public static tq.b<cr.a> c(b bVar, ModelMapper<m, cr.a> modelMapper, MagicAccessDynamicData<l> magicAccessDynamicData) {
        return (tq.b) i.e(bVar.d(modelMapper, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<cr.a> get() {
        return c(this.module, (ModelMapper) this.mapperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
