package com.disney.wdpro.ma.orion.cms.dynamicdata.di.banner_v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionBannerGeniePlusV2DynamicDataModule module;

    private OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdFactory(OrionBannerGeniePlusV2DynamicDataModule orionBannerGeniePlusV2DynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionBannerGeniePlusV2DynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdFactory create(OrionBannerGeniePlusV2DynamicDataModule orionBannerGeniePlusV2DynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionBannerGeniePlusV2DynamicDataModule_ProvideDynamicBannerGeniePlusV2DocumentIdFactory(orionBannerGeniePlusV2DynamicDataModule, jVar);
    }

    public static String provideDynamicBannerGeniePlusV2DocumentId(OrionBannerGeniePlusV2DynamicDataModule orionBannerGeniePlusV2DynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionBannerGeniePlusV2DynamicDataModule.provideDynamicBannerGeniePlusV2DocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicBannerGeniePlusV2DocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
