package com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_important_details;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionPremierImportantDetailsDynamicDataModule module;

    private OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdFactory(OrionPremierImportantDetailsDynamicDataModule orionPremierImportantDetailsDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionPremierImportantDetailsDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdFactory create(OrionPremierImportantDetailsDynamicDataModule orionPremierImportantDetailsDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionPremierImportantDetailsDynamicDataModule_ProvideDynamicPremierImportantDetailsDocumentIdFactory(orionPremierImportantDetailsDynamicDataModule, jVar);
    }

    public static String provideDynamicPremierImportantDetailsDocumentId(OrionPremierImportantDetailsDynamicDataModule orionPremierImportantDetailsDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionPremierImportantDetailsDynamicDataModule.provideDynamicPremierImportantDetailsDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicPremierImportantDetailsDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
