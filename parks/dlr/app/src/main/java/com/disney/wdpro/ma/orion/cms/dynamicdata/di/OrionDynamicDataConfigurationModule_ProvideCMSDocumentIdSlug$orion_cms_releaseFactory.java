package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$orion_cms_releaseFactory implements e<String> {
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        this.module = orionDynamicDataConfigurationModule;
    }

    public static OrionDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        return new OrionDynamicDataConfigurationModule_ProvideCMSDocumentIdSlug$orion_cms_releaseFactory(orionDynamicDataConfigurationModule);
    }

    public static String provideCMSDocumentIdSlug$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        return (String) i.e(orionDynamicDataConfigurationModule.provideCMSDocumentIdSlug$orion_cms_release());
    }

    public String get() {
        return provideCMSDocumentIdSlug$orion_cms_release(this.module);
    }
}
