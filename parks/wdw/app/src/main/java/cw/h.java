package cw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<hr.b<List<bs.b>>> {
    private final jm0.j<MagicAccessDynamicData<os.a>> dynamicDataProvider;
    private final jm0.j<ModelMapper<os.a, List<bs.b>>> modelMapperProvider;
    private final e module;

    private h(e eVar, jm0.j<MagicAccessDynamicData<os.a>> jVar, jm0.j<ModelMapper<os.a, List<bs.b>>> jVar2) {
        this.module = eVar;
        this.dynamicDataProvider = jVar;
        this.modelMapperProvider = jVar2;
    }

    public static h a(e eVar, jm0.j<MagicAccessDynamicData<os.a>> jVar, jm0.j<ModelMapper<os.a, List<bs.b>>> jVar2) {
        return new h(eVar, jVar, jVar2);
    }

    public static hr.b<List<bs.b>> c(e eVar, MagicAccessDynamicData<os.a> magicAccessDynamicData, ModelMapper<os.a, List<bs.b>> modelMapper) {
        return (hr.b) jm0.i.e(eVar.c(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<List<bs.b>> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.modelMapperProvider.get());
    }
}
