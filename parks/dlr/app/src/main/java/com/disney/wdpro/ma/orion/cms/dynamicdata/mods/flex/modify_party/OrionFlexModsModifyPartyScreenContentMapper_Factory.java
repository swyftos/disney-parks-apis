package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionFlexModsModifyPartyScreenContentMapper_Factory implements e<OrionFlexModsModifyPartyScreenContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;

    private OrionFlexModsModifyPartyScreenContentMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionFlexModsModifyPartyScreenContentMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar) {
        return new OrionFlexModsModifyPartyScreenContentMapper_Factory(jVar);
    }

    public static OrionFlexModsModifyPartyScreenContentMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionFlexModsModifyPartyScreenContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyPartyScreenContentMapper m200get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
