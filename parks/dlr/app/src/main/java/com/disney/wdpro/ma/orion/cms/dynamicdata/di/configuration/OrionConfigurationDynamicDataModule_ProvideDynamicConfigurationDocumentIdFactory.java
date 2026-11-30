package com.disney.wdpro.ma.orion.cms.dynamicdata.di.configuration;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionConfigurationDynamicDataModule module;

    private OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdFactory(OrionConfigurationDynamicDataModule orionConfigurationDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionConfigurationDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdFactory create(OrionConfigurationDynamicDataModule orionConfigurationDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionConfigurationDynamicDataModule_ProvideDynamicConfigurationDocumentIdFactory(orionConfigurationDynamicDataModule, jVar);
    }

    public static String provideDynamicConfigurationDocumentId(OrionConfigurationDynamicDataModule orionConfigurationDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionConfigurationDynamicDataModule.provideDynamicConfigurationDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicConfigurationDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
