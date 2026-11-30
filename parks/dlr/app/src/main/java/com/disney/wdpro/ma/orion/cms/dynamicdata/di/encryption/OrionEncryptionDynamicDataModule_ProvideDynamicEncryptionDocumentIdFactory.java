package com.disney.wdpro.ma.orion.cms.dynamicdata.di.encryption;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionEncryptionDynamicDataModule module;

    private OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdFactory(OrionEncryptionDynamicDataModule orionEncryptionDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionEncryptionDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdFactory create(OrionEncryptionDynamicDataModule orionEncryptionDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionEncryptionDynamicDataModule_ProvideDynamicEncryptionDocumentIdFactory(orionEncryptionDynamicDataModule, jVar);
    }

    public static String provideDynamicEncryptionDocumentId(OrionEncryptionDynamicDataModule orionEncryptionDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionEncryptionDynamicDataModule.provideDynamicEncryptionDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicEncryptionDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
