package qy;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<hr.b<ur.a>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final e module;

    private f(e eVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar2) {
        this.module = eVar;
        this.assetCacheProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static f a(e eVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<MagicAccessDynamicData<ms.l>> jVar2) {
        return new f(eVar, jVar, jVar2);
    }

    public static hr.b<ur.a> c(e eVar, MAAssetCache<ms.l> mAAssetCache, MagicAccessDynamicData<ms.l> magicAccessDynamicData) {
        return (hr.b) jm0.i.e(eVar.a(mAAssetCache, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<ur.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
