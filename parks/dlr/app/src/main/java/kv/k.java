package kv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<lv.a> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<lv.f> implProvider;
    private final g module;

    private k(g gVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<lv.f> jVar2) {
        this.module = gVar;
        this.assetCacheProvider = jVar;
        this.implProvider = jVar2;
    }

    public static k a(g gVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<lv.f> jVar2) {
        return new k(gVar, jVar, jVar2);
    }

    public static lv.a c(g gVar, MAAssetCache<yr.l> mAAssetCache, lv.f fVar) {
        return (lv.a) tk0.i.e(gVar.d(mAAssetCache, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public lv.a get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (lv.f) this.implProvider.get());
    }
}
