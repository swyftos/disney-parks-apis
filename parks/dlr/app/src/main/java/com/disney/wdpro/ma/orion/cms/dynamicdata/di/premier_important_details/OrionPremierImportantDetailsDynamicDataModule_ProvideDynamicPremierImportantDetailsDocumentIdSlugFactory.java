package com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_important_details;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdSlugFactory implements e<String> {
    private final OrionPremierImportantDetailsDynamicDataModule module;

    private OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdSlugFactory(OrionPremierImportantDetailsDynamicDataModule orionPremierImportantDetailsDynamicDataModule) {
        this.module = orionPremierImportantDetailsDynamicDataModule;
    }

    public static OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdSlugFactory create(OrionPremierImportantDetailsDynamicDataModule orionPremierImportantDetailsDynamicDataModule) {
        return new OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdSlugFactory(orionPremierImportantDetailsDynamicDataModule);
    }

    public static String provideDynamicPremierImportantDetailsDocumentIdSlug(OrionPremierImportantDetailsDynamicDataModule orionPremierImportantDetailsDynamicDataModule) {
        return (String) i.e(orionPremierImportantDetailsDynamicDataModule.provideDynamicPremierImportantDetailsDocumentIdSlug());
    }

    public String get() {
        return provideDynamicPremierImportantDetailsDocumentIdSlug(this.module);
    }
}
