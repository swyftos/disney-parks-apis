package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import android.content.Context;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideDeviceDpi$ma_detail_cms_releaseFactory implements e<String> {
    private final j<Context> contextProvider;
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideDeviceDpi$ma_detail_cms_releaseFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<Context> jVar) {
        this.module = mADetailDynamicDataConfigurationModule;
        this.contextProvider = jVar;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideDeviceDpi$ma_detail_cms_releaseFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<Context> jVar) {
        return new MADetailDynamicDataConfigurationModule_ProvideDeviceDpi$ma_detail_cms_releaseFactory(mADetailDynamicDataConfigurationModule, jVar);
    }

    public static String provideDeviceDpi$ma_detail_cms_release(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, Context context) {
        return (String) i.e(mADetailDynamicDataConfigurationModule.provideDeviceDpi$ma_detail_cms_release(context));
    }

    public String get() {
        return provideDeviceDpi$ma_detail_cms_release(this.module, (Context) this.contextProvider.get());
    }
}
