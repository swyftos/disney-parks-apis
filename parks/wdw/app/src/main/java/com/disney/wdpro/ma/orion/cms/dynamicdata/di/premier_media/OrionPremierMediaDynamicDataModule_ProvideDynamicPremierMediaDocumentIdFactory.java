package com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_media;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionPremierMediaDynamicDataModule module;

    private OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdFactory(OrionPremierMediaDynamicDataModule orionPremierMediaDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionPremierMediaDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdFactory create(OrionPremierMediaDynamicDataModule orionPremierMediaDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionPremierMediaDynamicDataModule_ProvideDynamicPremierMediaDocumentIdFactory(orionPremierMediaDynamicDataModule, jVar);
    }

    public static String provideDynamicPremierMediaDocumentId(OrionPremierMediaDynamicDataModule orionPremierMediaDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionPremierMediaDynamicDataModule.provideDynamicPremierMediaDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicPremierMediaDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
