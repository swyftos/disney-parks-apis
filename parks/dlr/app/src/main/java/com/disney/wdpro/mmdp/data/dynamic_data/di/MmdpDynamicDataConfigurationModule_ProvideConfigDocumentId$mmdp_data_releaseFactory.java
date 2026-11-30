package com.disney.wdpro.mmdp.data.dynamic_data.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDynamicDataConfigurationModule_ProvideConfigDocumentId$mmdp_data_releaseFactory implements e<String> {
    private final MmdpDynamicDataConfigurationModule module;

    private MmdpDynamicDataConfigurationModule_ProvideConfigDocumentId$mmdp_data_releaseFactory(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule) {
        this.module = mmdpDynamicDataConfigurationModule;
    }

    public static MmdpDynamicDataConfigurationModule_ProvideConfigDocumentId$mmdp_data_releaseFactory create(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule) {
        return new MmdpDynamicDataConfigurationModule_ProvideConfigDocumentId$mmdp_data_releaseFactory(mmdpDynamicDataConfigurationModule);
    }

    public static String provideConfigDocumentId$mmdp_data_release(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule) {
        return (String) i.e(mmdpDynamicDataConfigurationModule.provideConfigDocumentId$mmdp_data_release());
    }

    public String get() {
        return provideConfigDocumentId$mmdp_data_release(this.module);
    }
}
