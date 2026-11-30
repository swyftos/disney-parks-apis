package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierImportantDetailsDocumentRefreshListenerFactory implements e<MagicAccessDynamicDataChangeListener<OrionCMSPremierImportantDetailsDocument>> {
    private final j<MAAssetDocumentChangeListener<OrionCMSPremierImportantDetailsDocument>> documentChangeListenerProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierImportantDetailsDocumentRefreshListenerFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPremierImportantDetailsDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.documentChangeListenerProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierImportantDetailsDocumentRefreshListenerFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MAAssetDocumentChangeListener<OrionCMSPremierImportantDetailsDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierImportantDetailsDocumentRefreshListenerFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<OrionCMSPremierImportantDetailsDocument> provideMAAssetCachePremierImportantDetailsDocumentRefreshListener(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MAAssetDocumentChangeListener<OrionCMSPremierImportantDetailsDocument> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) i.e(orionDynamicDataConfigurationModule.provideMAAssetCachePremierImportantDetailsDocumentRefreshListener(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<OrionCMSPremierImportantDetailsDocument> m80get() {
        return provideMAAssetCachePremierImportantDetailsDocumentRefreshListener(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
