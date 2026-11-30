package com.disney.wdpro.ma.detail.domain.repositories.content;

import android.content.Context;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MARedemptionContentRepositoryImpl_Factory implements e<MARedemptionContentRepositoryImpl> {
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;
    private final j<Context> contextProvider;
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;

    private MARedemptionContentRepositoryImpl_Factory(j<Context> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2, j<MAAssetCache<MADetailCMSDocument>> jVar3) {
        this.contextProvider = jVar;
        this.dynamicDataProvider = jVar2;
        this.assetCacheProvider = jVar3;
    }

    public static MARedemptionContentRepositoryImpl_Factory create(j<Context> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2, j<MAAssetCache<MADetailCMSDocument>> jVar3) {
        return new MARedemptionContentRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MARedemptionContentRepositoryImpl newInstance(Context context, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData, MAAssetCache<MADetailCMSDocument> mAAssetCache) {
        return new MARedemptionContentRepositoryImpl(context, magicAccessDynamicData, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARedemptionContentRepositoryImpl m14get() {
        return newInstance((Context) this.contextProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
