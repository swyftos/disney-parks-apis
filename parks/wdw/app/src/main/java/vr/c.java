package vr;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import jm0.e;
import jm0.j;
import ms.l;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements e<b> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<mr.c> externalDeeplinkCacheProvider;

    private c(j<MAAssetCache<l>> jVar, j<mr.c> jVar2) {
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static c a(j<MAAssetCache<l>> jVar, j<mr.c> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(MAAssetCache<l> mAAssetCache, mr.c cVar) {
        return new b(mAAssetCache, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((MAAssetCache) this.assetCacheProvider.get(), (mr.c) this.externalDeeplinkCacheProvider.get());
    }
}
