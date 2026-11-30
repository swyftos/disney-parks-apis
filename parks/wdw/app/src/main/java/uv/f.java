package uv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.i;
import jm0.j;
import ms.l;
import ms.m;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<hr.b<qr.a>> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<m, qr.a>> mapperProvider;
    private final b module;

    private f(b bVar, j<ModelMapper<m, qr.a>> jVar, j<MagicAccessDynamicData<l>> jVar2) {
        this.module = bVar;
        this.mapperProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static f a(b bVar, j<ModelMapper<m, qr.a>> jVar, j<MagicAccessDynamicData<l>> jVar2) {
        return new f(bVar, jVar, jVar2);
    }

    public static hr.b<qr.a> c(b bVar, ModelMapper<m, qr.a> modelMapper, MagicAccessDynamicData<l> magicAccessDynamicData) {
        return (hr.b) i.e(bVar.d(modelMapper, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<qr.a> get() {
        return c(this.module, (ModelMapper) this.mapperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
