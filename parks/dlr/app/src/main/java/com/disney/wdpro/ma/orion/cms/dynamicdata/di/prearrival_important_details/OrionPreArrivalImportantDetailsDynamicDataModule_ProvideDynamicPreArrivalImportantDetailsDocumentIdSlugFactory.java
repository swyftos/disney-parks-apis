package com.disney.wdpro.ma.orion.cms.dynamicdata.di.prearrival_important_details;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdSlugFactory implements e<String> {
    private final OrionPreArrivalImportantDetailsDynamicDataModule module;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdSlugFactory(OrionPreArrivalImportantDetailsDynamicDataModule orionPreArrivalImportantDetailsDynamicDataModule, j<MAParkAppConfiguration> jVar) {
        this.module = orionPreArrivalImportantDetailsDynamicDataModule;
        this.parkAppConfigurationProvider = jVar;
    }

    public static OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdSlugFactory create(OrionPreArrivalImportantDetailsDynamicDataModule orionPreArrivalImportantDetailsDynamicDataModule, j<MAParkAppConfiguration> jVar) {
        return new OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdSlugFactory(orionPreArrivalImportantDetailsDynamicDataModule, jVar);
    }

    public static String provideDynamicPreArrivalImportantDetailsDocumentIdSlug(OrionPreArrivalImportantDetailsDynamicDataModule orionPreArrivalImportantDetailsDynamicDataModule, MAParkAppConfiguration mAParkAppConfiguration) {
        return (String) i.e(orionPreArrivalImportantDetailsDynamicDataModule.provideDynamicPreArrivalImportantDetailsDocumentIdSlug(mAParkAppConfiguration));
    }

    public String get() {
        return provideDynamicPreArrivalImportantDetailsDocumentIdSlug(this.module, (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
