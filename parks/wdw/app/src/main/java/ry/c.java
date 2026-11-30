package ry;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<hr.b<ns.a>> {
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<ms.a, ns.a>> mapperProvider;
    private final b module;

    private c(b bVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.a, ns.a>> jVar2) {
        this.module = bVar;
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static c a(b bVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.a, ns.a>> jVar2) {
        return new c(bVar, jVar, jVar2);
    }

    public static hr.b<ns.a> c(b bVar, MagicAccessDynamicData<ms.l> magicAccessDynamicData, ModelMapper<ms.a, ns.a> modelMapper) {
        return (hr.b) jm0.i.e(bVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<ns.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
