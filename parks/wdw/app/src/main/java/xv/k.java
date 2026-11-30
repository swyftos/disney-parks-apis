package xv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements jm0.e<yv.a> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final jm0.j<yv.f> implProvider;
    private final g module;

    private k(g gVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<yv.f> jVar2) {
        this.module = gVar;
        this.assetCacheProvider = jVar;
        this.implProvider = jVar2;
    }

    public static k a(g gVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<yv.f> jVar2) {
        return new k(gVar, jVar, jVar2);
    }

    public static yv.a c(g gVar, MAAssetCache<ms.l> mAAssetCache, yv.f fVar) {
        return (yv.a) jm0.i.e(gVar.d(mAAssetCache, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yv.a get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yv.f) this.implProvider.get());
    }
}
