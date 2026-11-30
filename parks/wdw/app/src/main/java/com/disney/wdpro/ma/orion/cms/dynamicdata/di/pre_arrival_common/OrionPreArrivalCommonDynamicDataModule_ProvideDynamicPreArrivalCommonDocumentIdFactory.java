package com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionPreArrivalCommonDynamicDataModule module;

    private OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdFactory(OrionPreArrivalCommonDynamicDataModule orionPreArrivalCommonDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionPreArrivalCommonDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdFactory create(OrionPreArrivalCommonDynamicDataModule orionPreArrivalCommonDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionPreArrivalCommonDynamicDataModule_ProvideDynamicPreArrivalCommonDocumentIdFactory(orionPreArrivalCommonDynamicDataModule, jVar);
    }

    public static String provideDynamicPreArrivalCommonDocumentId(OrionPreArrivalCommonDynamicDataModule orionPreArrivalCommonDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionPreArrivalCommonDynamicDataModule.provideDynamicPreArrivalCommonDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicPreArrivalCommonDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
