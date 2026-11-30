package com.disney.wdpro.ma.orion.cms.dynamicdata.di.bundle_banner;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdSlugFactory implements e<String> {
    private final OrionBundleBannerDynamicDataModule module;

    private OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdSlugFactory(OrionBundleBannerDynamicDataModule orionBundleBannerDynamicDataModule) {
        this.module = orionBundleBannerDynamicDataModule;
    }

    public static OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdSlugFactory create(OrionBundleBannerDynamicDataModule orionBundleBannerDynamicDataModule) {
        return new OrionBundleBannerDynamicDataModule_ProvideDynamicBundleBannerDocumentIdSlugFactory(orionBundleBannerDynamicDataModule);
    }

    public static String provideDynamicBundleBannerDocumentIdSlug(OrionBundleBannerDynamicDataModule orionBundleBannerDynamicDataModule) {
        return (String) i.e(orionBundleBannerDynamicDataModule.provideDynamicBundleBannerDocumentIdSlug());
    }

    public String get() {
        return provideDynamicBundleBannerDocumentIdSlug(this.module);
    }
}
