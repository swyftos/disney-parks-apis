package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory implements e<MagicAccessDynamicDataChangeListener<DasCMSDocument>> {
    private final j<MAAssetDocumentChangeListener<DasCMSDocument>> documentChangeListenerProvider;
    private final DasDynamicDataConfigurationModule module;

    private DasDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<DasCMSDocument>> jVar) {
        this.module = dasDynamicDataConfigurationModule;
        this.documentChangeListenerProvider = jVar;
    }

    public static DasDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory create(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<DasCMSDocument>> jVar) {
        return new DasDynamicDataConfigurationModule_ProvideMAAssetCacheDocumentRefreshListenerFactory(dasDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<DasCMSDocument> provideMAAssetCacheDocumentRefreshListener(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, MAAssetDocumentChangeListener<DasCMSDocument> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) i.e(dasDynamicDataConfigurationModule.provideMAAssetCacheDocumentRefreshListener(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<DasCMSDocument> m21get() {
        return provideMAAssetCacheDocumentRefreshListener(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
