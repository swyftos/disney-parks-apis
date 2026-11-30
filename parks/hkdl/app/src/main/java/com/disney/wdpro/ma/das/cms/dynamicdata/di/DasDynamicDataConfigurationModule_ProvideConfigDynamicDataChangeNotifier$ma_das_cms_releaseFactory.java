package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_das_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<FdsConfigDocument>> {
    private final DasDynamicDataConfigurationModule module;

    private DasDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_das_cms_releaseFactory(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule) {
        this.module = dasDynamicDataConfigurationModule;
    }

    public static DasDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_das_cms_releaseFactory create(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule) {
        return new DasDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_das_cms_releaseFactory(dasDynamicDataConfigurationModule);
    }

    public static MagicAccessDynamicDataChangeNotifier<FdsConfigDocument> provideConfigDynamicDataChangeNotifier$ma_das_cms_release(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(dasDynamicDataConfigurationModule.provideConfigDynamicDataChangeNotifier$ma_das_cms_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<FdsConfigDocument> m19get() {
        return provideConfigDynamicDataChangeNotifier$ma_das_cms_release(this.module);
    }
}
