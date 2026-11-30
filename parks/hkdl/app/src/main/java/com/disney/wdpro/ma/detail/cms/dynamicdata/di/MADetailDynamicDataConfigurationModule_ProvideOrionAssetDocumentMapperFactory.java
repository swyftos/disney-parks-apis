package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.common.MAAssetDocumentToAssetTypeMapper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideOrionAssetDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument>> {
    private final j<MAAssetDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideOrionAssetDocumentMapperFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MAAssetDocumentToAssetTypeMapper> jVar) {
        this.module = mADetailDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideOrionAssetDocumentMapperFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MAAssetDocumentToAssetTypeMapper> jVar) {
        return new MADetailDynamicDataConfigurationModule_ProvideOrionAssetDocumentMapperFactory(mADetailDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument> provideOrionAssetDocumentMapper(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, MAAssetDocumentToAssetTypeMapper mAAssetDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(mADetailDynamicDataConfigurationModule.provideOrionAssetDocumentMapper(mAAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument> m8get() {
        return provideOrionAssetDocumentMapper(this.module, (MAAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
