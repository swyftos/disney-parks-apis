package my;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.i;
import jm0.j;
import ms.l;
import ms.o;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<hr.b<tr.c>> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<o, tr.c>> mapperProvider;
    private final a module;

    private b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<o, tr.c>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static b a(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<o, tr.c>> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static hr.b<tr.c> c(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<o, tr.c> modelMapper) {
        return (hr.b) i.e(aVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<tr.c> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
