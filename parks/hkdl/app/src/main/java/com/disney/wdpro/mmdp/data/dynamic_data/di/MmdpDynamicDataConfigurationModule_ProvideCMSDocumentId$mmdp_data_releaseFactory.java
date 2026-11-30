package com.disney.wdpro.mmdp.data.dynamic_data.di;

import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDynamicDataConfigurationModule_ProvideCMSDocumentId$mmdp_data_releaseFactory implements e<String> {
    private final MmdpDynamicDataConfigurationModule module;

    private MmdpDynamicDataConfigurationModule_ProvideCMSDocumentId$mmdp_data_releaseFactory(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule) {
        this.module = mmdpDynamicDataConfigurationModule;
    }

    public static MmdpDynamicDataConfigurationModule_ProvideCMSDocumentId$mmdp_data_releaseFactory create(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule) {
        return new MmdpDynamicDataConfigurationModule_ProvideCMSDocumentId$mmdp_data_releaseFactory(mmdpDynamicDataConfigurationModule);
    }

    public static String provideCMSDocumentId$mmdp_data_release(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule) {
        return (String) i.e(mmdpDynamicDataConfigurationModule.provideCMSDocumentId$mmdp_data_release());
    }

    public String get() {
        return provideCMSDocumentId$mmdp_data_release(this.module);
    }
}
