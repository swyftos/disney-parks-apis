package com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_single_pass;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionModifySinglePassDynamicDataModule module;

    private OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdFactory(OrionModifySinglePassDynamicDataModule orionModifySinglePassDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionModifySinglePassDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdFactory create(OrionModifySinglePassDynamicDataModule orionModifySinglePassDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionModifySinglePassDynamicDataModule_ProvideDynamicModifySinglePassDocumentIdFactory(orionModifySinglePassDynamicDataModule, jVar);
    }

    public static String provideDynamicModifySinglePassDocumentId(OrionModifySinglePassDynamicDataModule orionModifySinglePassDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionModifySinglePassDynamicDataModule.provideDynamicModifySinglePassDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicModifySinglePassDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
