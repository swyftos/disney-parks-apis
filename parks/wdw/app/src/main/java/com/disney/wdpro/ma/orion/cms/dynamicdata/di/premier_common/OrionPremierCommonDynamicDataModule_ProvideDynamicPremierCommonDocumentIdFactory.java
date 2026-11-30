package com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionPremierCommonDynamicDataModule module;

    private OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdFactory(OrionPremierCommonDynamicDataModule orionPremierCommonDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionPremierCommonDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdFactory create(OrionPremierCommonDynamicDataModule orionPremierCommonDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionPremierCommonDynamicDataModule_ProvideDynamicPremierCommonDocumentIdFactory(orionPremierCommonDynamicDataModule, jVar);
    }

    public static String provideDynamicPremierCommonDocumentId(OrionPremierCommonDynamicDataModule orionPremierCommonDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionPremierCommonDynamicDataModule.provideDynamicPremierCommonDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicPremierCommonDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
