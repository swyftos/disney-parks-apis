package com.disney.wdpro.ma.orion.cms.dynamicdata.di.prearrival_media;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionPreArrivalMediaDynamicDataModule module;

    private OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdFactory(OrionPreArrivalMediaDynamicDataModule orionPreArrivalMediaDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionPreArrivalMediaDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdFactory create(OrionPreArrivalMediaDynamicDataModule orionPreArrivalMediaDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionPreArrivalMediaDynamicDataModule_ProvideDynamicPreArrivalMediaDocumentIdFactory(orionPreArrivalMediaDynamicDataModule, jVar);
    }

    public static String provideDynamicPreArrivalMediaDocumentId(OrionPreArrivalMediaDynamicDataModule orionPreArrivalMediaDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionPreArrivalMediaDynamicDataModule.provideDynamicPreArrivalMediaDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicPreArrivalMediaDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
