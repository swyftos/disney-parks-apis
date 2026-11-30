package com.disney.wdpro.ma.orion.cms.dynamicdata.di.genie_plus_v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionGeniePlusV2DynamicDataModule module;

    private OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdFactory(OrionGeniePlusV2DynamicDataModule orionGeniePlusV2DynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionGeniePlusV2DynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdFactory create(OrionGeniePlusV2DynamicDataModule orionGeniePlusV2DynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionGeniePlusV2DynamicDataModule_ProvideDynamicGeniePlusV2DocumentIdFactory(orionGeniePlusV2DynamicDataModule, jVar);
    }

    public static String provideDynamicGeniePlusV2DocumentId(OrionGeniePlusV2DynamicDataModule orionGeniePlusV2DynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionGeniePlusV2DynamicDataModule.provideDynamicGeniePlusV2DocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicGeniePlusV2DocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
