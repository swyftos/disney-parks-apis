package com.disney.wdpro.ma.orion.cms.dynamicdata.di.configuration;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdSlugFactory implements e<String> {
    private final OrionConfigurationDynamicDataModule module;

    private OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdSlugFactory(OrionConfigurationDynamicDataModule orionConfigurationDynamicDataModule) {
        this.module = orionConfigurationDynamicDataModule;
    }

    public static OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdSlugFactory create(OrionConfigurationDynamicDataModule orionConfigurationDynamicDataModule) {
        return new OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdSlugFactory(orionConfigurationDynamicDataModule);
    }

    public static String provideDynamicConfigurationDocumentIdSlug(OrionConfigurationDynamicDataModule orionConfigurationDynamicDataModule) {
        return (String) i.e(orionConfigurationDynamicDataModule.provideDynamicConfigurationDocumentIdSlug());
    }

    public String get() {
        return provideDynamicConfigurationDocumentIdSlug(this.module);
    }
}
