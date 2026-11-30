package xv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<tq.b<pr.b>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<yq.c> deeplinkCacheProvider;
    private final tk0.j<MagicAccessDynamicData<yr.l>> dynamicDataProvider;
    private final p module;

    private q(p pVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<MAAssetCache<yr.l>> jVar2, tk0.j<MagicAccessDynamicData<yr.l>> jVar3, tk0.j<yq.c> jVar4) {
        this.module = pVar;
        this.crashHelperProvider = jVar;
        this.assetCacheProvider = jVar2;
        this.dynamicDataProvider = jVar3;
        this.deeplinkCacheProvider = jVar4;
    }

    public static q a(p pVar, tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<MAAssetCache<yr.l>> jVar2, tk0.j<MagicAccessDynamicData<yr.l>> jVar3, tk0.j<yq.c> jVar4) {
        return new q(pVar, jVar, jVar2, jVar3, jVar4);
    }

    public static tq.b<pr.b> c(p pVar, com.disney.wdpro.analytics.o oVar, MAAssetCache<yr.l> mAAssetCache, MagicAccessDynamicData<yr.l> magicAccessDynamicData, yq.c cVar) {
        return (tq.b) tk0.i.e(pVar.a(oVar, mAAssetCache, magicAccessDynamicData, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<pr.b> get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MAAssetCache) this.assetCacheProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get(), (yq.c) this.deeplinkCacheProvider.get());
    }
}
