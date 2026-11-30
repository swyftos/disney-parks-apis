package com.disney.wdpro.ma.orion.cms.dynamicdata.di.brc_common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionBrcCommonDynamicDataModule module;

    private OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdFactory(OrionBrcCommonDynamicDataModule orionBrcCommonDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionBrcCommonDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdFactory create(OrionBrcCommonDynamicDataModule orionBrcCommonDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionBrcCommonDynamicDataModule_ProvideDynamicBrcCommonDocumentIdFactory(orionBrcCommonDynamicDataModule, jVar);
    }

    public static String provideDynamicBrcCommonDocumentId(OrionBrcCommonDynamicDataModule orionBrcCommonDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionBrcCommonDynamicDataModule.provideDynamicBrcCommonDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicBrcCommonDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
