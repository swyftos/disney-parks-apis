package zx;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<hr.b<qr.a>> {
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<ms.m, qr.a>> mapperProvider;
    private final a module;

    private c(a aVar, jm0.j<ModelMapper<ms.m, qr.a>> jVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar2) {
        this.module = aVar;
        this.mapperProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static c a(a aVar, jm0.j<ModelMapper<ms.m, qr.a>> jVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static hr.b<qr.a> c(a aVar, ModelMapper<ms.m, qr.a> modelMapper, MagicAccessDynamicData<ms.l> magicAccessDynamicData) {
        return (hr.b) jm0.i.e(aVar.b(modelMapper, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<qr.a> get() {
        return c(this.module, (ModelMapper) this.mapperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
