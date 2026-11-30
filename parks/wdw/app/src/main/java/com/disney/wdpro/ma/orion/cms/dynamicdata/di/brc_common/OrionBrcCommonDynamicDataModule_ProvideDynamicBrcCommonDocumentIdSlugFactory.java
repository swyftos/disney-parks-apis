package com.disney.wdpro.ma.orion.cms.dynamicdata.di.brc_common;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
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
