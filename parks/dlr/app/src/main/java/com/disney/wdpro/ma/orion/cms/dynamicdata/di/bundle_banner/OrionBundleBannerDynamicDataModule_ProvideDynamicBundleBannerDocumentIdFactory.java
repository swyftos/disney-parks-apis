package com.disney.wdpro.ma.orion.cms.dynamicdata.di.bundle_banner;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionBundleBannerDynamicDataModule module;

    private OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdFactory(OrionBundleBannerDynamicDataModule orionBundleBannerDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionBundleBannerDynamicDataModule;
        this.channelProvider = jVar;
    }

    public static OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdFactory create(OrionBundleBannerDynamicDataModule orionBundleBannerDynamicDataModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdFactory(orionBundleBannerDynamicDataModule, jVar);
    }

    public static String provideDynamicBundleBannerDocumentId(OrionBundleBannerDynamicDataModule orionBundleBannerDynamicDataModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionBundleBannerDynamicDataModule.provideDynamicBundleBannerDocumentId(orionCouchbaseChannel));
    }

    public String get() {
        return provideDynamicBundleBannerDocumentId(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
