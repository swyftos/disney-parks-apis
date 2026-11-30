package kw;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<hr.b<ds.b>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<mr.c> deeplinkCacheProvider;
    private final jm0.j<MagicAccessDynamicData<ms.l>> dynamicDataProvider;
    private final p module;

    private q(p pVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<MAAssetCache<ms.l>> jVar2, jm0.j<MagicAccessDynamicData<ms.l>> jVar3, jm0.j<mr.c> jVar4) {
        this.module = pVar;
        this.crashHelperProvider = jVar;
        this.assetCacheProvider = jVar2;
        this.dynamicDataProvider = jVar3;
        this.deeplinkCacheProvider = jVar4;
    }

    public static q a(p pVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<MAAssetCache<ms.l>> jVar2, jm0.j<MagicAccessDynamicData<ms.l>> jVar3, jm0.j<mr.c> jVar4) {
        return new q(pVar, jVar, jVar2, jVar3, jVar4);
    }

    public static hr.b<ds.b> c(p pVar, com.disney.wdpro.analytics.o oVar, MAAssetCache<ms.l> mAAssetCache, MagicAccessDynamicData<ms.l> magicAccessDynamicData, mr.c cVar) {
        return (hr.b) jm0.i.e(pVar.a(oVar, mAAssetCache, magicAccessDynamicData, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<ds.b> get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MAAssetCache) this.assetCacheProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get(), (mr.c) this.deeplinkCacheProvider.get());
    }
}
