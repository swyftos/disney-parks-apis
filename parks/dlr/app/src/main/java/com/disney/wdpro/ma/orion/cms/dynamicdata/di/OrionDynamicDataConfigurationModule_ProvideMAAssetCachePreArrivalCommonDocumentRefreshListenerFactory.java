package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalCommonDocumentRefreshListenerFactory implements e<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument>> {
    private final j<MAAssetDocumentChangeListener<OrionCMSPreArrivalCommonDocument>> documentChangeListenerProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalCommonDocumentRefreshListenerFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPreArrivalCommonDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.documentChangeListenerProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalCommonDocumentRefreshListenerFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPreArrivalCommonDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalCommonDocumentRefreshListenerFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument> provideMAAssetCachePreArrivalCommonDocumentRefreshListener(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MAAssetDocumentChangeListener<OrionCMSPreArrivalCommonDocument> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) i.e(orionDynamicDataConfigurationModule.provideMAAssetCachePreArrivalCommonDocumentRefreshListener(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument> m72get() {
        return provideMAAssetCachePreArrivalCommonDocumentRefreshListener(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
