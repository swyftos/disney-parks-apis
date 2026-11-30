package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCacheV2DocumentRefreshListenerFactory implements e<MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document>> {
    private final j<MAAssetDocumentChangeListener<OrionCMSGeniePlusV2Document>> documentChangeListenerProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCacheV2DocumentRefreshListenerFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSGeniePlusV2Document>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.documentChangeListenerProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCacheV2DocumentRefreshListenerFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSGeniePlusV2Document>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCacheV2DocumentRefreshListenerFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document> provideMAAssetCacheV2DocumentRefreshListener(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MAAssetDocumentChangeListener<OrionCMSGeniePlusV2Document> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) i.e(orionDynamicDataConfigurationModule.provideMAAssetCacheV2DocumentRefreshListener(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document> m86get() {
        return provideMAAssetCacheV2DocumentRefreshListener(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
