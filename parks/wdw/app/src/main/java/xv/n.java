package xv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<hr.b<vr.a>> {
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final jm0.j<ModelMapper<ms.l, vr.a>> mapperProvider;
    private final m module;

    private n(m mVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.l, vr.a>> jVar2) {
        this.module = mVar;
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static n a(m mVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar, jm0.j<ModelMapper<ms.l, vr.a>> jVar2) {
        return new n(mVar, jVar, jVar2);
    }

    public static hr.b<vr.a> c(m mVar, MagicAccessDynamicData<ms.l> magicAccessDynamicData, ModelMapper<ms.l, vr.a> modelMapper) {
        return (hr.b) jm0.i.e(mVar.a(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<vr.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
