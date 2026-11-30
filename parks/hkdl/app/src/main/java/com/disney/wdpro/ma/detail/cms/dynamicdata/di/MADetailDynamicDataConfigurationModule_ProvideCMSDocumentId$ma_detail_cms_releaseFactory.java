package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideCMSDocumentId$ma_detail_cms_releaseFactory implements e<String> {
    private final j<MADetailCouchbaseChannel> channelProvider;
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideCMSDocumentId$ma_detail_cms_releaseFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MADetailCouchbaseChannel> jVar) {
        this.module = mADetailDynamicDataConfigurationModule;
        this.channelProvider = jVar;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideCMSDocumentId$ma_detail_cms_releaseFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MADetailCouchbaseChannel> jVar) {
        return new MADetailDynamicDataConfigurationModule_ProvideCMSDocumentId$ma_detail_cms_releaseFactory(mADetailDynamicDataConfigurationModule, jVar);
    }

    public static String provideCMSDocumentId$ma_detail_cms_release(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, MADetailCouchbaseChannel mADetailCouchbaseChannel) {
        return (String) i.e(mADetailDynamicDataConfigurationModule.provideCMSDocumentId$ma_detail_cms_release(mADetailCouchbaseChannel));
    }

    public String get() {
        return provideCMSDocumentId$ma_detail_cms_release(this.module, (MADetailCouchbaseChannel) this.channelProvider.get());
    }
}
