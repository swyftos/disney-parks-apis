package com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_multi_pass;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionModifyMultiPassDynamicDataModule module;

    private OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdFactory(OrionModifyMultiPassDynamicDataModule orionModifyMultiPassDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionModifyMultiPassDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdFactory create(OrionModifyMultiPassDynamicDataModule orionModifyMultiPassDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionModifyMultiPassDynamicDataModule_ProvideDynamicModifyMultiPassDocumentIdFactory(orionModifyMultiPassDynamicDataModule, jVar);
    }

    public static String provideDynamicModifyMultiPassDocumentId(OrionModifyMultiPassDynamicDataModule orionModifyMultiPassDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionModifyMultiPassDynamicDataModule.provideDynamicModifyMultiPassDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicModifyMultiPassDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
