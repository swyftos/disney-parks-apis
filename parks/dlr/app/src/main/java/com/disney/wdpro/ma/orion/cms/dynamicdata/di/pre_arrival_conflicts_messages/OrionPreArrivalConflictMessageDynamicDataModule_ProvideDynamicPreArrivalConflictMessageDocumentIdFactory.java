package com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_conflicts_messages;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionPreArrivalConflictMessageDynamicDataModule module;

    private OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdFactory(OrionPreArrivalConflictMessageDynamicDataModule orionPreArrivalConflictMessageDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionPreArrivalConflictMessageDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdFactory create(OrionPreArrivalConflictMessageDynamicDataModule orionPreArrivalConflictMessageDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdFactory(orionPreArrivalConflictMessageDynamicDataModule, jVar);
    }

    public static String provideDynamicPreArrivalConflictMessageDocumentId(OrionPreArrivalConflictMessageDynamicDataModule orionPreArrivalConflictMessageDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionPreArrivalConflictMessageDynamicDataModule.provideDynamicPreArrivalConflictMessageDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicPreArrivalConflictMessageDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
