package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$ma_detail_cms_releaseFactory implements e<String> {
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$ma_detail_cms_releaseFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule) {
        this.module = mADetailDynamicDataConfigurationModule;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$ma_detail_cms_releaseFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule) {
        return new MADetailDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$ma_detail_cms_releaseFactory(mADetailDynamicDataConfigurationModule);
    }

    public static String provideCMSDocumentIdSlug$ma_detail_cms_release(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule) {
        return (String) i.e(mADetailDynamicDataConfigurationModule.provideCMSDocumentIdSlug$ma_detail_cms_release());
    }

    public String get() {
        return provideCMSDocumentIdSlug$ma_detail_cms_release(this.module);
    }
}
