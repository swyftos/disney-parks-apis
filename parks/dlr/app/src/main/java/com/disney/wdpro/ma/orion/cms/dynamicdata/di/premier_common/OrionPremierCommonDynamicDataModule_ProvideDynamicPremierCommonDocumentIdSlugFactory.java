package com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_common;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdSlugFactory implements e<String> {
    private final OrionPremierCommonDynamicDataModule module;

    private OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdSlugFactory(OrionPremierCommonDynamicDataModule orionPremierCommonDynamicDataModule) {
        this.module = orionPremierCommonDynamicDataModule;
    }

    public static OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdSlugFactory create(OrionPremierCommonDynamicDataModule orionPremierCommonDynamicDataModule) {
        return new OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdSlugFactory(orionPremierCommonDynamicDataModule);
    }

    public static String provideDynamicPremierCommonDocumentIdSlug(OrionPremierCommonDynamicDataModule orionPremierCommonDynamicDataModule) {
        return (String) i.e(orionPremierCommonDynamicDataModule.provideDynamicPremierCommonDocumentIdSlug());
    }

    public String get() {
        return provideDynamicPremierCommonDocumentIdSlug(this.module);
    }
}
