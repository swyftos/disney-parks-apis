package com.disney.wdpro.ma.orion.cms.dynamicdata.di.prearrival_important_details;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionPreArrivalImportantDetailsDynamicDataModule module;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdFactory(OrionPreArrivalImportantDetailsDynamicDataModule orionPreArrivalImportantDetailsDynamicDataModule, j<OrionCouchbaseChannel> jVar, j<MAParkAppConfiguration> jVar2) {
        this.module = orionPreArrivalImportantDetailsDynamicDataModule;
        this.channelProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdFactory create(OrionPreArrivalImportantDetailsDynamicDataModule orionPreArrivalImportantDetailsDynamicDataModule, j<OrionCouchbaseChannel> jVar, j<MAParkAppConfiguration> jVar2) {
        return new OrionPreArrivalImportantDetailsDynamicDataModule_ProvideDynamicPreArrivalImportantDetailsDocumentIdFactory(orionPreArrivalImportantDetailsDynamicDataModule, jVar, jVar2);
    }

    public static String provideDynamicPreArrivalImportantDetailsDocumentId(OrionPreArrivalImportantDetailsDynamicDataModule orionPreArrivalImportantDetailsDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel, MAParkAppConfiguration mAParkAppConfiguration) {
        return (String) i.e(orionPreArrivalImportantDetailsDynamicDataModule.provideDynamicPreArrivalImportantDetailsDocumentId(orionCouchbaseChannel, mAParkAppConfiguration));
    }

    public String get() {
        return provideDynamicPreArrivalImportantDetailsDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
