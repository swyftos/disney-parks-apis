package com.disney.wdpro.ma.orion.cms.dynamicdata.di.brc_common;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdSlugFactory implements e<String> {
    private final OrionBrcCommonDynamicDataModule module;

    private OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdSlugFactory(OrionBrcCommonDynamicDataModule orionBrcCommonDynamicDataModule) {
        this.module = orionBrcCommonDynamicDataModule;
    }

    public static OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdSlugFactory create(OrionBrcCommonDynamicDataModule orionBrcCommonDynamicDataModule) {
        return new OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdSlugFactory(orionBrcCommonDynamicDataModule);
    }

    public static String provideDynamicBrcCommonDocumentIdSlug(OrionBrcCommonDynamicDataModule orionBrcCommonDynamicDataModule) {
        return (String) i.e(orionBrcCommonDynamicDataModule.provideDynamicBrcCommonDocumentIdSlug());
    }

    public String get() {
        return provideDynamicBrcCommonDocumentIdSlug(this.module);
    }
}
