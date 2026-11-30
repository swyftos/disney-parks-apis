package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalMediaDocumentRefreshListenerFactory implements e<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalMediaDocument>> {
    private final j<MAAssetDocumentChangeListener<OrionCMSPreArrivalMediaDocument>> documentChangeListenerProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalMediaDocumentRefreshListenerFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPreArrivalMediaDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.documentChangeListenerProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalMediaDocumentRefreshListenerFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPreArrivalMediaDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalMediaDocumentRefreshListenerFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalMediaDocument> provideMAAssetCachePreArrivalMediaDocumentRefreshListener(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MAAssetDocumentChangeListener<OrionCMSPreArrivalMediaDocument> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) i.e(orionDynamicDataConfigurationModule.provideMAAssetCachePreArrivalMediaDocumentRefreshListener(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalMediaDocument> m78get() {
        return provideMAAssetCachePreArrivalMediaDocumentRefreshListener(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
