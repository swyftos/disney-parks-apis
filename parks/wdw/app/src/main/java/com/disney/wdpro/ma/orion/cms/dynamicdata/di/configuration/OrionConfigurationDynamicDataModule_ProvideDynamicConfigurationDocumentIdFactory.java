package com.disney.wdpro.ma.orion.cms.dynamicdata.di.configuration;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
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
