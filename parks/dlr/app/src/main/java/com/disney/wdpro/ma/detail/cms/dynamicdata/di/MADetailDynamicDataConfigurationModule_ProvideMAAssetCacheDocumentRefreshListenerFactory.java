package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory implements e<MagicAccessDynamicDataChangeListener<MADetailCMSDocument>> {
    private final j<MAAssetDocumentChangeListener<MADetailCMSDocument>> documentChangeListenerProvider;
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<MADetailCMSDocument>> jVar) {
        this.module = mADetailDynamicDataConfigurationModule;
        this.documentChangeListenerProvider = jVar;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<MADetailCMSDocument>> jVar) {
        return new MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory(mADetailDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<MADetailCMSDocument> provideMAAssetCacheDocumentRefreshListener(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, MAAssetDocumentChangeListener<MADetailCMSDocument> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) i.e(mADetailDynamicDataConfigurationModule.provideMAAssetCacheDocumentRefreshListener(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<MADetailCMSDocument> m6get() {
        return provideMAAssetCacheDocumentRefreshListener(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
