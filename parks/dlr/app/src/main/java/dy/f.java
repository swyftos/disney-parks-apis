package dy;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes32.dex */
public final class f implements tk0.e<tq.b<gr.a>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final e module;

    private f(e eVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar2) {
        this.module = eVar;
        this.assetCacheProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static f a(e eVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<MagicAccessDynamicData<yr.l>> jVar2) {
        return new f(eVar, jVar, jVar2);
    }

    public static tq.b<gr.a> c(e eVar, MAAssetCache<yr.l> mAAssetCache, MagicAccessDynamicData<yr.l> magicAccessDynamicData) {
        return (tq.b) tk0.i.e(eVar.a(mAAssetCache, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<gr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
