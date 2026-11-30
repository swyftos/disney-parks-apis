package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSEncryptionDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideEncryptionDynamicDataChangeNotifier$orion_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<OrionCMSEncryptionDocument>> {
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideEncryptionDynamicDataChangeNotifier$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        this.module = orionDynamicDataConfigurationModule;
    }

    public static OrionDynamicDataConfigurationModule_ProvideEncryptionDynamicDataChangeNotifier$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        return new OrionDynamicDataConfigurationModule_ProvideEncryptionDynamicDataChangeNotifier$orion_cms_releaseFactory(orionDynamicDataConfigurationModule);
    }

    public static MagicAccessDynamicDataChangeNotifier<OrionCMSEncryptionDocument> provideEncryptionDynamicDataChangeNotifier$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(orionDynamicDataConfigurationModule.provideEncryptionDynamicDataChangeNotifier$orion_cms_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<OrionCMSEncryptionDocument> m57get() {
        return provideEncryptionDynamicDataChangeNotifier$orion_cms_release(this.module);
    }
}
