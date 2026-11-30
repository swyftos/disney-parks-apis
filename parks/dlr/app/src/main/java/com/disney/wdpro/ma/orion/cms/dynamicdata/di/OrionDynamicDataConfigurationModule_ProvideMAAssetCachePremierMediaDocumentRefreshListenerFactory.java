package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaDocumentRefreshListenerFactory implements e<MagicAccessDynamicDataChangeListener<OrionCMSPremierMediaDocument>> {
    private final j<MAAssetDocumentChangeListener<OrionCMSPremierMediaDocument>> documentChangeListenerProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaDocumentRefreshListenerFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPremierMediaDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.documentChangeListenerProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaDocumentRefreshListenerFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPremierMediaDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaDocumentRefreshListenerFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<OrionCMSPremierMediaDocument> provideMAAssetCachePremierMediaDocumentRefreshListener(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MAAssetDocumentChangeListener<OrionCMSPremierMediaDocument> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) i.e(orionDynamicDataConfigurationModule.provideMAAssetCachePremierMediaDocumentRefreshListener(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<OrionCMSPremierMediaDocument> m84get() {
        return provideMAAssetCachePremierMediaDocumentRefreshListener(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
