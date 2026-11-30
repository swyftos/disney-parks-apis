package yx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.i;
import tk0.j;
import yr.l;
import yr.o;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<tq.b<fr.c>> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<o, fr.c>> mapperProvider;
    private final a module;

    private b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<o, fr.c>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static b a(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<o, fr.c>> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static tq.b<fr.c> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<o, fr.c> modelMapper) {
        return (tq.b) i.e(aVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<fr.c> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
