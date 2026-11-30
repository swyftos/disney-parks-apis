package xx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.i;
import jm0.j;
import ms.l;
import ms.y;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<hr.b<ls.b>> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<y, ls.b>> modelMapperProvider;
    private final a module;

    private b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<y, ls.b>> jVar2) {
        this.module = aVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static hr.b<ls.b> a(a aVar, MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<y, ls.b> modelMapper) {
        return (hr.b) i.e(aVar.a(magicAccessDynamicData, modelMapper));
    }

    public static b b(a aVar, j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<y, ls.b>> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public hr.b<ls.b> get() {
        return a(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
