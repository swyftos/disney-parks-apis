package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataConfigurationModule_ProvideDetailMainDynamicDataChangeNotifier$ma_das_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument>> {
    private final DasDynamicDataConfigurationModule module;

    private DasDynamicDataConfigurationModule_ProvideDetailMainDynamicDataChangeNotifier$ma_das_cms_releaseFactory(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule) {
        this.module = dasDynamicDataConfigurationModule;
    }

    public static DasDynamicDataConfigurationModule_ProvideDetailMainDynamicDataChangeNotifier$ma_das_cms_releaseFactory create(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule) {
        return new DasDynamicDataConfigurationModule_ProvideDetailMainDynamicDataChangeNotifier$ma_das_cms_releaseFactory(dasDynamicDataConfigurationModule);
    }

    public static MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument> provideDetailMainDynamicDataChangeNotifier$ma_das_cms_release(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(dasDynamicDataConfigurationModule.provideDetailMainDynamicDataChangeNotifier$ma_das_cms_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument> m20get() {
        return provideDetailMainDynamicDataChangeNotifier$ma_das_cms_release(this.module);
    }
}
