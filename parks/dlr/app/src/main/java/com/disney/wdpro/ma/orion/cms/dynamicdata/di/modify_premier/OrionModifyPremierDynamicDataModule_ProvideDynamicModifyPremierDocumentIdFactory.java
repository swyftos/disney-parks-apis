package com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_premier;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionModifyPremierDynamicDataModule module;

    private OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdFactory(OrionModifyPremierDynamicDataModule orionModifyPremierDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionModifyPremierDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdFactory create(OrionModifyPremierDynamicDataModule orionModifyPremierDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionModifyPremierDynamicDataModule_ProvideDynamicModifyPremierDocumentIdFactory(orionModifyPremierDynamicDataModule, jVar);
    }

    public static String provideDynamicModifyPremierDocumentId(OrionModifyPremierDynamicDataModule orionModifyPremierDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionModifyPremierDynamicDataModule.provideDynamicModifyPremierDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicModifyPremierDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
